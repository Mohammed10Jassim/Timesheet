# 📊 Timesheet Application – Technical Documentation

---

## 🚀 Overview
The **Timesheet Application** is a Spring Boot–based enterprise workforce management system designed to manage users, employees, projects, assets, onboarding, and timesheet tracking.

The system follows a **modular, role-based architecture** with **UserEntity as the central domain entity**, ensuring strong data consistency and relationships across modules.

---

## 🏗️ Architecture

### 🔹 Architecture Style
- Layered Architecture:
  - Controller → Service → Repository → Database

### 🔹 Flow

Client (UI)
↓
Controller Layer (REST APIs)
↓
Service Layer (Business Logic)
↓
Repository Layer (JPA/Hibernate)
↓
MySQL Database


### 🔹 Key Principles
- Separation of Concerns  
- Centralized Identity (UserEntity)  
- Role-Based Access Control  
- Configuration-Driven Design  

---

## 🛠️ Tech Stack

| Layer        | Technology |
|--------------|-----------|
| Backend      | Spring Boot |
| ORM          | Hibernate (JPA) |
| Database     | MySQL |
| Build Tool   | Maven |
| Utilities    | Lombok |
| API          | REST |

---


## 📌 Data Flow Diagram

![Data Flow Diagram](TimesheetDfd.png)


## 📦 Modules

### 1. 👤 User & Role Management
- Admin manages users (CRUD)
- Assigns roles:
  - ADMIN
  - MANAGER
  - USER
  - ASSET_MANAGER

---

### 2. 🧑‍💼 Employee Management
- Converts User → Employee
- Assigns Department

**Flow:**

User → Employee → Department


---

### 3. 🏢 Customer & Project Management
- Admin creates customers
- Projects mapped with:
  - Customer
  - Project Manager (User)

**Flow:**

Customer → Project → User (Manager)



---

### 4. 💻 Asset Management
- Managed by Asset Manager
- Admin has read-only visibility

**Flow:**

Category → Asset → User



---

### 5. ⚙️ Configuration Module
- CategoryEntity → Asset classification
- MailConfigEntity → Email settings
- MailTemplateEntity → Templates
- UrlEntity → System configs

---

### 6. ⏱️ Timesheet Module (Core)

#### 📌 Purpose
Track employee work logs (daily/monthly)

#### 📌 Entities
- UserEntity
- ProjectEntity
- TaskEntity
- TimesheetEntity

#### 📌 User Actions
- Select Project
- Select Task
- Enter Description
- Enter Working Hours
- Submit Timesheet

#### 📌 Admin Capabilities
- View all timesheets
- Filter by user/date range
- Analyze performance

#### 📌 Flow

User → Project → Task → Enter Hours → Submit → Timesheet DB



---

### 7. 📋 Feedback / Appraisal
- Employees submit appraisal forms
- Reviewed by Manager/Admin

---

### 8. 📝 Onboarding Module
- New employees fill onboarding forms
- Eliminates manual paperwork

---

## 🔗 Entity Relationships

### 🔹 Core Entity
- **UserEntity** (Central Hub)

### 🔹 Relationships

| Source | Target | Relationship |
|--------|--------|-------------|
| User | Role | Many-to-One |
| User | Employee | One-to-One |
| User | Timesheet | One-to-Many |
| User | Asset | One-to-Many |
| User | Project | One-to-Many (Manager) |
| Project | Customer | Many-to-One |
| Asset | Category | Many-to-One |
| Timesheet | Task | Many-to-One |
| Timesheet | Project | Many-to-One |

---

## 🔄 Workflows

### 1. User → Employee Flow

Admin → Create User → Assign Role → Convert to Employee → Assign Department


---

### 2. Project Setup

Admin → Create Customer → Create Project → Assign Manager → Save


---

### 3. Asset Allocation

Asset Manager → Create Asset → Select Category → Assign to User → Save


---

### 4. Timesheet Submission

User → Select Project → Select Task → Enter Hours → Submit → Store


---

### 5. Timesheet Monitoring

Admin → Fetch Timesheets → Filter → Analyze



---

### 6. Onboarding

New User → Fill Forms → Submit → Store


---

### 7. Feedback Flow

User → Submit Appraisal → Store → Review


---

## 🔐 Access Control

| Role | Permissions |
|------|------------|
| Admin | Full access |
| Manager | Project & team management |
| User | Timesheet, onboarding, feedback |
| Asset Manager | Asset management |

---

## 📏 Business Rules

- User must exist before Employee creation  
- Employee must have a Department  
- Project must be linked to a Customer  
- Timesheet requires:
  - Valid User
  - Valid Project
  - Valid Task  
- Asset must belong to Category  
- Onboarding only for new users  

---

## 📈 Scalability & Extensibility

- Modular architecture  
- Configuration-driven behavior  
- Centralized identity model  
- Easily integrable with analytics tools  

---

## 🔮 Future Enhancements

- Timesheet Approval Workflow    
- Dashboard Analytics  
- Multi-tenant Support  

---

## ✅ Conclusion
This application provides a **robust enterprise solution** with strong entity relationships, modular design, and a centralized user-driven architecture. The Timesheet module acts as the operational backbone for tracking productivity and performance.

---

