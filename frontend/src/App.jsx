
import { useState, useEffect } from 'react';
import './App.css';

const API_URL = 'http://localhost:8080';

function App() {
  const [activePage, setActivePage] = useState('Dashboard');

  const [dashboard, setDashboard] = useState({
    totalSales: 0,
    grossProfit: 0,
    totalPaymentsReceived: 0,
    pendingPayments: 0,
    totalPurchases: 0,
    totalExpenses: 0,
    netProfitAfterExpenses: 0
  });

  const [categories, setCategories] = useState([]);
  const [categoryName, setCategoryName] = useState('');
  const [description, setDescription] = useState('');
  const [categoryMessage, setCategoryMessage] = useState('');
  const [categoryError, setCategoryError] = useState('');
  const [loadingCategories, setLoadingCategories] = useState(false);
  const [savingCategory, setSavingCategory] = useState(false);

  useEffect(() => {
    fetch(`${API_URL}/api/dashboard/summary`)
      .then(response => {
        if (!response.ok) {
          throw new Error('Failed to fetch dashboard data');
        }
        return response.json();
      })
      .then(data => setDashboard(data))
      .catch(error => console.error('Dashboard error:', error));
  }, []);

  const formatAmount = (amount) =>
    '₹ ' + Number(amount || 0).toLocaleString('en-IN');

  // Fetch categories from PostgreSQL through Spring Boot
  const fetchCategories = async () => {
    setLoadingCategories(true);
    setCategoryError('');

    try {
      const response = await fetch(`${API_URL}/api/categories`);

      if (!response.ok) {
        throw new Error('Unable to load categories');
      }

      const data = await response.json();
      setCategories(data);
    } catch (error) {
      setCategoryError(
        error.message + '. Please check whether the backend is running.'
      );
    } finally {
      setLoadingCategories(false);
    }
  };

  // Load categories whenever the category page is opened
  useEffect(() => {
    if (activePage === 'Machine Categories') {
      fetchCategories();
    }
  }, [activePage]);

  // Add a new category
  const handleAddCategory = async (event) => {
    event.preventDefault();

    if (!categoryName.trim()) {
      setCategoryError('Please enter a category name.');
      return;
    }

    setSavingCategory(true);
    setCategoryMessage('');
    setCategoryError('');

    try {
      const response = await fetch(`${API_URL}/api/categories`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify({
          categoryName: categoryName.trim(),
          description: description.trim()
        })
      });

      if (!response.ok) {
        throw new Error(
          response.status === 409 || response.status === 500
            ? 'Could not add category. It may already exist.'
            : 'Failed to add category.'
        );
      }

      setCategoryName('');
      setDescription('');
      setCategoryMessage('Category added successfully!');
      await fetchCategories();

    } catch (error) {
      setCategoryError(error.message);
    } finally {
      setSavingCategory(false);
    }
  };

  // Delete a category
  const handleDeleteCategory = async (id) => {
    const confirmed = window.confirm(
      'Are you sure you want to delete this category?'
    );

    if (!confirmed) return;

    setCategoryMessage('');
    setCategoryError('');

    try {
      const response = await fetch(`${API_URL}/api/categories/${id}`, {
        method: 'DELETE'
      });

      if (!response.ok) {
        throw new Error('Failed to delete category.');
      }

      setCategoryMessage('Category deleted successfully!');
      await fetchCategories();

    } catch (error) {
      setCategoryError(error.message);
    }
  };

  const menuItems = [
    'Dashboard',
    'Machine Categories',
    'Machines',
    'Purchases',
    'Sales',
    'Payments',
    'Expenses',
    'Maintenance',
    'Reports'
  ];

  return (
    <div className="app">
      <aside className="sidebar">
        <h2>⚙ MachineryPro</h2>

        <nav>
          {menuItems.map((page) => (
            <p
              key={page}
              className={activePage === page ? 'active' : ''}
              onClick={() => setActivePage(page)}
              style={{ cursor: 'pointer' }}
            >
              {page}
            </p>
          ))}
        </nav>
      </aside>

      <main className="main-content">
        <header>
          <div>
            <h1>{activePage}</h1>
            <p>Welcome to your Machinery Workshop</p>
          </div>

          <div className="owner">Owner</div>
        </header>

        {/* DASHBOARD */}
        {activePage === 'Dashboard' && (
          <section className="stats">
            <div className="stat-card">
              <h3>Total Sales</h3>
              <h2>{formatAmount(dashboard.totalSales)}</h2>
            </div>

            <div className="stat-card">
              <h3>Gross Profit</h3>
              <h2>{formatAmount(dashboard.grossProfit)}</h2>
            </div>

            <div className="stat-card">
              <h3>Payments Received</h3>
              <h2>{formatAmount(dashboard.totalPaymentsReceived)}</h2>
            </div>

            <div className="stat-card">
              <h3>Pending Payments</h3>
              <h2>{formatAmount(dashboard.pendingPayments)}</h2>
            </div>

            <div className="stat-card">
              <h3>Total Purchases</h3>
              <h2>{formatAmount(dashboard.totalPurchases)}</h2>
            </div>

            <div className="stat-card">
              <h3>Total Expenses</h3>
              <h2>{formatAmount(dashboard.totalExpenses)}</h2>
            </div>

            <div className="stat-card">
              <h3>Net Profit</h3>
              <h2>{formatAmount(dashboard.netProfitAfterExpenses)}</h2>
            </div>
          </section>
        )}

        {/* MACHINE CATEGORIES */}
        {activePage === 'Machine Categories' && (
          <section style={{ padding: '20px 0' }}>

            <div className="stat-card" style={{ marginBottom: '20px' }}>
              <h2>Add Machine Category</h2>

              <form onSubmit={handleAddCategory}>
                <div style={{ marginBottom: '15px' }}>
                  <label>Category Name</label>
                  <input
                    type="text"
                    value={categoryName}
                    onChange={(e) => setCategoryName(e.target.value)}
                    placeholder="Example: Flour Mills"
                    required
                    style={{
                      display: 'block',
                      width: '100%',
                      padding: '12px',
                      marginTop: '6px',
                      boxSizing: 'border-box'
                    }}
                  />
                </div>

                <div style={{ marginBottom: '15px' }}>
                  <label>Description</label>
                  <textarea
                    value={description}
                    onChange={(e) => setDescription(e.target.value)}
                    placeholder="Enter category description"
                    rows="3"
                    style={{
                      display: 'block',
                      width: '100%',
                      padding: '12px',
                      marginTop: '6px',
                      boxSizing: 'border-box'
                    }}
                  />
                </div>

                <button
                  type="submit"
                  disabled={savingCategory}
                  style={{ padding: '10px 20px', cursor: 'pointer' }}
                >
                  {savingCategory ? 'Saving...' : 'Add Category'}
                </button>
              </form>
            </div>

            {categoryMessage && (
              <p style={{ color: 'green' }}>{categoryMessage}</p>
            )}

            {categoryError && (
              <p style={{ color: 'red' }}>{categoryError}</p>
            )}

            <div className="stat-card">
              <h2>Existing Machine Categories</h2>

              {loadingCategories ? (
                <p>Loading categories...</p>
              ) : categories.length === 0 ? (
                <p>No categories found.</p>
              ) : (
                <div style={{ overflowX: 'auto' }}>
                  <table
                    style={{
                      width: '100%',
                      borderCollapse: 'collapse',
                      marginTop: '15px'
                    }}
                  >
                    <thead>
                      <tr>
                        <th style={{ padding: '12px', textAlign: 'left' }}>ID</th>
                        <th style={{ padding: '12px', textAlign: 'left' }}>Category Name</th>
                        <th style={{ padding: '12px', textAlign: 'left' }}>Description</th>
                        <th style={{ padding: '12px', textAlign: 'left' }}>Action</th>
                      </tr>
                    </thead>

                    <tbody>
                      {categories.map((category) => (
                        <tr key={category.id}>
                          <td style={{ padding: '12px' }}>
                            {category.id}
                          </td>

                          <td style={{ padding: '12px' }}>
                            {category.categoryName}
                          </td>

                          <td style={{ padding: '12px' }}>
                            {category.description || '-'}
                          </td>

                          <td style={{ padding: '12px' }}>
                            <button
                              onClick={() => handleDeleteCategory(category.id)}
                              style={{
                                padding: '7px 12px',
                                cursor: 'pointer'
                              }}
                            >
                              Delete
                            </button>
                          </td>
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
              )}
            </div>
          </section>
        )}

        {/* OTHER MODULES */}
        {activePage !== 'Dashboard' &&
         activePage !== 'Machine Categories' && (
          <section className="stats">
            <div className="stat-card">
              <h2>{activePage}</h2>
              <p>This section will be developed in the upcoming steps.</p>
            </div>
          </section>
        )}

      </main>
    </div>
  );
}

export default App;


