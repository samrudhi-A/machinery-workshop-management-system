\# Machinery Workshop Management System



A full-stack web application designed to help machinery workshop owners manage business operations, inventory, purchases, sales, payments, expenses, and financial information.



\## Project Overview



The Machinery Workshop Management System aims to simplify daily workshop operations through a centralized dashboard and organized management modules.



The application is being developed for workshops involved in machinery purchasing, selling, manufacturing, and assembly.



\## Technologies Used



\*\*Backend\*\*

\- Java

\- Spring Boot

\- Spring Data JPA

\- Hibernate

\- Maven



\*\*Frontend\*\*

\- React.js

\- Vite

\- HTML

\- CSS

\- JavaScript



\*\*Database\*\*

\- PostgreSQL



\*\*Tools\*\*

\- IntelliJ IDEA

\- Postman

\- Git and GitHub



\## Modules



\- Dashboard

\- Machine Categories

\- Machine Models

\- Purchases

\- Sales

\- Stock Management

\- Customers and Suppliers

\- Payments

\- Expenses

\- Reports

\- Maintenance Management



\*Note: The application is currently under development. Module availability and functionality are being implemented progressively.\*



\## Project Structure



```text

machinery-workshop/

│

├── frontend/                 # React frontend

│

├── machinery-workshop/       # Spring Boot backend

│   ├── src/

│   ├── pom.xml

│   └── mvnw

│

├── .gitignore

└── README.md

```



\## Getting Started



\### Prerequisites



\- Java JDK 21

\- Node.js and npm

\- PostgreSQL

\- IntelliJ IDEA or another Java IDE



\### Backend Setup



1\. Navigate to the backend directory:



```bash

cd machinery-workshop

```



2\. Configure your PostgreSQL database.



3\. Set the following environment variables:



```text

DB\_URL=jdbc:postgresql://localhost:5432/machinery\_workshop

DB\_USERNAME=postgres

DB\_PASSWORD=your\_database\_password

```



4\. Run the Spring Boot application using IntelliJ IDEA or:



```bash

.\\mvnw.cmd spring-boot:run

```



The backend runs on:



`http://localhost:8080`



\### Frontend Setup



1\. Open another terminal.

2\. Navigate to the frontend directory:



```bash

cd frontend

```



3\. Install dependencies:



```bash

npm install

```



4\. Start the development server:



```bash

npm run dev

```



The frontend runs on:



`http://localhost:5173`



\## Development Status



This project is currently under active development. Additional modules, functionality, testing, and improvements are being added.



\## Author



\*\*Samrudhi Amble\*\*



GitHub: https://github.com/samrudhi-A

---

## Application Screenshots

### Dashboard

![Machinery Workshop Dashboard](screenshots/dashboard.png)

### Machine Categories

![Machine Categories](screenshots/categories.png)

