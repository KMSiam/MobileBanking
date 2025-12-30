# PROJECT PROPOSAL REPORT

## Mobile Banking / Digital Wallet Management System

---

## 1. PROJECT OVERVIEW

### 1.1 Project Title
**Mobile Banking / Digital Wallet Management System**

### 1.2 Project Type
Desktop Application - Financial Management System

### 1.3 Development Platform
- **Language:** Java 17
- **Framework:** JavaFX 17
- **IDE:** IntelliJ IDEA
- **Build Tool:** Maven
- **Data Storage:** JSON File-based Persistence (Gson Library)

### 1.4 Project Duration
Development Period: [Start Date] - [End Date]

---

## 2. EXECUTIVE SUMMARY

The Mobile Banking / Digital Wallet Management System is a comprehensive desktop application designed to simulate real-world digital banking operations. This system provides users with a secure platform to manage their digital wallets, perform financial transactions, and track their transaction history. Built using JavaFX, the application features a modern, intuitive user interface with gradient designs and responsive layouts.

The system implements core banking functionalities including user registration, authentication, money deposits, withdrawals, peer-to-peer transfers, merchant payments, and detailed transaction tracking. All data is persisted using JSON file storage, ensuring data integrity across application sessions.

---

## 3. PROJECT OBJECTIVES

### 3.1 Primary Objectives
1. Develop a fully functional digital wallet management system
2. Implement secure user authentication and authorization
3. Enable seamless financial transactions between users
4. Provide comprehensive transaction history tracking
5. Create an intuitive and user-friendly interface
6. Ensure data persistence across application sessions

### 3.2 Secondary Objectives
1. Demonstrate MVC (Model-View-Controller) architecture implementation
2. Apply object-oriented programming principles
3. Implement design patterns (Singleton, Observer)
4. Showcase JavaFX UI development capabilities
5. Demonstrate file-based data persistence using JSON

---

## 4. PROBLEM STATEMENT

### 4.1 Background
In the modern digital economy, mobile banking and digital wallets have become essential tools for financial management. However, understanding the underlying architecture and implementation of such systems requires practical experience.

### 4.2 Identified Problems
1. **Learning Gap:** Students lack hands-on experience with real-world banking system architecture
2. **Complexity:** Existing banking systems are too complex for educational purposes
3. **Accessibility:** Need for a simplified yet functional banking system for learning
4. **Data Management:** Understanding persistent data storage in desktop applications

### 4.3 Proposed Solution
A simplified yet fully functional mobile banking application that:
- Demonstrates core banking operations
- Implements industry-standard design patterns
- Provides persistent data storage
- Offers an intuitive user interface
- Serves as an educational tool for software development

---

## 5. SYSTEM FEATURES

### 5.1 User Authentication Module
**Features:**
- User Registration (Signup)
  - Name validation
  - 11-digit mobile number validation
  - Minimum 6-character password requirement
  - Password confirmation matching
  - Duplicate account prevention
  
- User Login
  - Mobile number and password authentication
  - Input validation
  - Session management

### 5.2 Dashboard (Home Screen)
**Features:**
- User profile display (Name, Mobile Number)
- Real-time balance display (৳ currency)
- Quick access navigation to all banking operations
- Modern card-based UI design
- Logout functionality

### 5.3 Banking Operations

#### 5.3.1 Add Money
- Deposit funds to wallet
- Amount validation (positive numbers only)
- Real-time balance update
- Automatic transaction recording

#### 5.3.2 Cash Out
- Withdraw money from wallet
- Balance sufficiency validation
- Insufficient balance protection
- Transaction logging

#### 5.3.3 Send Money
- Peer-to-peer money transfer
- Receiver validation (account existence check)
- Self-transfer prevention
- Dual transaction recording (sender & receiver)
- Balance updates for both parties

#### 5.3.4 Payment
- Merchant payment processing
- Merchant ID validation
- Balance verification
- Payment transaction tracking

#### 5.3.5 Transaction History
- Comprehensive transaction table view
- Displays: Date/Time, Type, Amount, Description
- Sortable columns
- Empty state handling
- Scrollable interface

---

## 6. TECHNICAL ARCHITECTURE

### 6.1 Architecture Pattern
**MVC (Model-View-Controller) Pattern**

#### Model Layer
- **User.java:** User entity with balance management
- **Transaction.java:** Transaction entity with timestamp
- **DataStore.java:** Singleton data management class

#### View Layer
- **FXML Files:** UI definitions for all screens
  - login.fxml
  - signup.fxml
  - home.fxml
  - add-money.fxml
  - cash-out.fxml
  - send-money.fxml
  - payment.fxml
  - transaction-history.fxml

#### Controller Layer
- **LoginController.java:** Authentication logic
- **SignupController.java:** Registration logic
- **HomeController.java:** Dashboard management
- **AddMoneyController.java:** Deposit operations
- **CashOutController.java:** Withdrawal operations
- **SendMoneyController.java:** Transfer operations
- **PaymentController.java:** Payment processing
- **TransactionHistoryController.java:** History display

### 6.2 Design Patterns

#### 6.2.1 Singleton Pattern
**Implementation:** DataStore class
**Purpose:** Ensure single instance of data management system
**Benefits:**
- Centralized data access
- Memory efficiency
- Global state management

#### 6.2.2 MVC Pattern
**Purpose:** Separation of concerns
**Benefits:**
- Maintainable code structure
- Reusable components
- Testable modules

### 6.3 Data Persistence

#### JSON File Storage
**File:** banking_data.json
**Library:** Google Gson 2.10.1
**Structure:**
```json
{
  "users": {
    "mobileNumber": {
      "name": "string",
      "mobileNumber": "string",
      "password": "string",
      "balance": number
    }
  },
  "transactions": {
    "mobileNumber": [
      {
        "dateTime": "string",
        "type": "string",
        "amount": number,
        "description": "string"
      }
    ]
  }
}
```

**Operations:**
- Automatic save on data modification
- Automatic load on application startup
- Human-readable format
- Easy backup and restore

---

## 7. SYSTEM REQUIREMENTS

### 7.1 Hardware Requirements
**Minimum:**
- Processor: Intel Core i3 or equivalent
- RAM: 4 GB
- Storage: 500 MB free space
- Display: 1024x768 resolution

**Recommended:**
- Processor: Intel Core i5 or higher
- RAM: 8 GB or more
- Storage: 1 GB free space
- Display: 1920x1080 resolution

### 7.2 Software Requirements
**Development Environment:**
- Java JDK 17 or higher
- IntelliJ IDEA (Community or Ultimate Edition)
- Maven 3.6 or higher
- JavaFX SDK 17.0.6

**Runtime Environment:**
- Java Runtime Environment (JRE) 17 or higher
- Operating System: Windows 10/11, macOS, or Linux

**Dependencies:**
- JavaFX Controls 17.0.6
- JavaFX FXML 17.0.6
- Google Gson 2.10.1

---

## 8. USER INTERFACE DESIGN

### 8.1 Design Principles
- **Simplicity:** Clean, uncluttered interface
- **Consistency:** Uniform design across all screens
- **Responsiveness:** Scrollable content for various screen sizes
- **Accessibility:** Clear labels and intuitive navigation
- **Visual Hierarchy:** Important elements prominently displayed

### 8.2 Color Scheme
- **Primary Gradient:** #667eea to #764ba2 (Purple-Blue)
- **Background:** #f7f8fc (Light Gray)
- **Cards:** #ffffff (White)
- **Text Primary:** #333333 (Dark Gray)
- **Text Secondary:** #888888 (Medium Gray)
- **Success:** #4caf50 (Green)
- **Error:** #f44336 (Red)

### 8.3 Typography
- **Headers:** 24-28px, Bold
- **Subheaders:** 16-18px, Bold
- **Body Text:** 13-15px, Regular
- **Labels:** 12-14px, Bold

### 8.4 UI Components
- **Buttons:** Rounded corners (10-12px), gradient backgrounds, shadow effects
- **Input Fields:** Bordered (2px), rounded corners (10-12px), placeholder text
- **Cards:** White background, rounded corners (15-20px), drop shadows
- **Icons:** Emoji-based for visual appeal and clarity

---

## 9. SECURITY FEATURES

### 9.1 Authentication Security
- Password-based authentication
- Session management
- Logout functionality

### 9.2 Data Validation
- Input sanitization (trim whitespace)
- Mobile number format validation (11 digits, numeric only)
- Password strength requirement (minimum 6 characters)
- Amount validation (positive numbers only)
- Balance sufficiency checks

### 9.3 Business Logic Security
- Duplicate account prevention
- Self-transfer prevention
- Insufficient balance protection
- Receiver existence validation

### 9.4 Data Integrity
- Atomic transaction operations
- Automatic data persistence
- Transaction logging for audit trail

---

## 10. TESTING STRATEGY

### 10.1 Unit Testing
**Test Cases:**
1. User registration with valid data
2. User registration with duplicate mobile number
3. Login with valid credentials
4. Login with invalid credentials
5. Add money with valid amount
6. Cash out with sufficient balance
7. Cash out with insufficient balance
8. Send money to existing user
9. Send money to non-existing user
10. Payment processing

### 10.2 Integration Testing
**Test Scenarios:**
1. Complete user journey: Signup → Login → Add Money → Send Money → View History
2. Data persistence: Create data → Close app → Reopen → Verify data
3. Multi-user scenario: User A sends money to User B → Verify both balances

### 10.3 UI Testing
**Test Areas:**
1. Navigation between screens
2. Form validation messages
3. Button functionality
4. Table data display
5. Responsive layout on different window sizes

### 10.4 Test Data
**Sample Users:**
- User 1: Name="John Doe", Mobile="01711111111", Password="123456"
- User 2: Name="Jane Smith", Mobile="01722222222", Password="password123"

**Sample Transactions:**
- Add Money: ৳1000
- Cash Out: ৳200
- Send Money: ৳300 (User 1 to User 2)
- Payment: ৳150 to Merchant ID "M12345"

---

## 11. IMPLEMENTATION DETAILS

### 11.1 Project Structure
```
MobileBanking/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/mobilebanking/
│       │       ├── HelloApplication.java
│       │       ├── controller/
│       │       │   ├── SignupController.java
│       │       │   ├── LoginController.java
│       │       │   ├── HomeController.java
│       │       │   ├── AddMoneyController.java
│       │       │   ├── CashOutController.java
│       │       │   ├── SendMoneyController.java
│       │       │   ├── PaymentController.java
│       │       │   └── TransactionHistoryController.java
│       │       └── model/
│       │           ├── User.java
│       │           ├── Transaction.java
│       │           └── DataStore.java
│       └── resources/
│           └── com/example/mobilebanking/
│               ├── signup.fxml
│               ├── login.fxml
│               ├── home.fxml
│               ├── add-money.fxml
│               ├── cash-out.fxml
│               ├── send-money.fxml
│               ├── payment.fxml
│               └── transaction-history.fxml
├── pom.xml
├── banking_data.json
└── README.md
```

### 11.2 Key Classes

#### 11.2.1 User.java
**Responsibilities:**
- Store user information (name, mobile, password, balance)
- Manage balance operations (add, deduct)
- Trigger data persistence on balance changes

**Key Methods:**
- `addBalance(double amount)`: Increase wallet balance
- `deductBalance(double amount)`: Decrease balance with validation
- Getters for all properties

#### 11.2.2 Transaction.java
**Responsibilities:**
- Store transaction details
- Automatic timestamp generation
- Provide transaction information

**Key Methods:**
- Constructor with type, amount, description
- Getters for all properties

#### 11.2.3 DataStore.java
**Responsibilities:**
- Singleton instance management
- User registration and authentication
- Transaction management
- Data persistence (save/load JSON)

**Key Methods:**
- `getInstance()`: Get singleton instance
- `registerUser(User)`: Register new user
- `login(String, String)`: Authenticate user
- `addTransaction(String, Transaction)`: Add transaction
- `getTransactions(String)`: Retrieve user transactions
- `saveData()`: Persist data to JSON file
- `loadData()`: Load data from JSON file

### 11.3 Navigation Flow
```
Login Screen
    ↓
    ├─→ [Sign Up] → Signup Screen → [Back to Login]
    ↓
    [Login Success]
    ↓
Home Dashboard
    ↓
    ├─→ Add Money → Add Money Screen → [Back] → Home
    ├─→ Cash Out → Cash Out Screen → [Back] → Home
    ├─→ Send Money → Send Money Screen → [Back] → Home
    ├─→ Payment → Payment Screen → [Back] → Home
    ├─→ Transaction History → History Screen → [Back] → Home
    └─→ Logout → Login Screen
```

---

## 12. CHALLENGES AND SOLUTIONS

### 12.1 Challenge: Data Persistence
**Problem:** In-memory data lost on application close
**Solution:** Implemented JSON file-based storage using Gson library
**Result:** All data persists across application sessions

### 12.2 Challenge: Module System Compatibility
**Problem:** JavaFX modules not accessible to Gson
**Solution:** Updated module-info.java to require Gson and open model package
**Result:** Seamless JSON serialization/deserialization

### 12.3 Challenge: UI Responsiveness
**Problem:** Fixed window size causing content overflow
**Solution:** Implemented ScrollPane for all screens
**Result:** Content accessible on various screen sizes

### 12.4 Challenge: XML Parsing Errors
**Problem:** Special characters in FXML causing parse errors
**Solution:** Replaced problematic characters with plain text
**Result:** All FXML files load successfully

### 12.5 Challenge: Real-time Balance Updates
**Problem:** Balance not updating immediately after transactions
**Solution:** Trigger saveData() after every balance modification
**Result:** Instant balance updates and data persistence

---

## 13. FUTURE ENHANCEMENTS

### 13.1 Short-term Enhancements
1. **Profile Management**
   - Edit user profile
   - Change password
   - Upload profile picture

2. **Transaction Filters**
   - Filter by date range
   - Filter by transaction type
   - Search transactions

3. **Enhanced Security**
   - PIN-based authentication
   - Password encryption
   - Session timeout

4. **UI Improvements**
   - Dark mode theme
   - Customizable themes
   - Animation effects

### 13.2 Medium-term Enhancements
1. **Reporting Features**
   - Export transaction history to PDF
   - Generate monthly statements
   - Transaction analytics dashboard

2. **Notification System**
   - Transaction alerts
   - Low balance warnings
   - Payment reminders

3. **Multi-currency Support**
   - Currency conversion
   - Multiple wallet support
   - Exchange rate integration

4. **Transaction Limits**
   - Daily transaction limits
   - Per-transaction limits
   - Configurable limits

### 13.3 Long-term Enhancements
1. **Database Integration**
   - MySQL/PostgreSQL support
   - Multi-user concurrent access
   - Advanced query capabilities

2. **Web/Mobile Version**
   - RESTful API backend
   - Web application frontend
   - Mobile app (Android/iOS)

3. **Advanced Features**
   - Scheduled payments
   - Recurring transactions
   - Bill payment integration
   - QR code payments

4. **Enterprise Features**
   - Role-based access control
   - Audit logging
   - Compliance reporting
   - API for third-party integration

---

## 14. LEARNING OUTCOMES

### 14.1 Technical Skills Acquired
1. **JavaFX Development**
   - FXML-based UI design
   - Scene navigation
   - Event handling
   - TableView implementation

2. **Design Patterns**
   - Singleton pattern implementation
   - MVC architecture
   - Observer pattern concepts

3. **Data Management**
   - JSON serialization/deserialization
   - File I/O operations
   - Data persistence strategies

4. **Software Engineering**
   - Project structure organization
   - Code modularity
   - Error handling
   - Input validation

### 14.2 Soft Skills Developed
1. Problem-solving and debugging
2. Code documentation
3. User interface design
4. Project planning and execution

---

## 15. CONCLUSION

The Mobile Banking / Digital Wallet Management System successfully demonstrates a comprehensive implementation of a financial management application using JavaFX. The project achieves all primary objectives including secure authentication, transaction management, data persistence, and an intuitive user interface.

The application serves as an excellent educational tool for understanding:
- Desktop application development with JavaFX
- MVC architecture implementation
- Design pattern applications
- Data persistence mechanisms
- User interface design principles

The system is fully functional, well-documented, and ready for demonstration. It provides a solid foundation for future enhancements and can be extended to include more advanced features as needed.

### 15.1 Project Success Metrics
✅ All core features implemented and functional
✅ Data persists across application sessions
✅ User-friendly interface with modern design
✅ Comprehensive validation and error handling
✅ Well-structured and maintainable codebase
✅ Complete documentation and testing

### 15.2 Final Remarks
This project demonstrates the practical application of software engineering principles in developing a real-world application. The skills and knowledge gained through this project are directly applicable to professional software development and provide a strong foundation for future projects.

---

## 16. REFERENCES

### 16.1 Technical Documentation
1. JavaFX Documentation: https://openjfx.io/
2. Gson Documentation: https://github.com/google/gson
3. Maven Documentation: https://maven.apache.org/
4. Java SE Documentation: https://docs.oracle.com/en/java/

### 16.2 Design Resources
1. Material Design Guidelines
2. JavaFX CSS Reference Guide
3. UI/UX Best Practices

### 16.3 Learning Resources
1. Oracle Java Tutorials
2. JavaFX Tutorials by Oracle
3. Design Patterns: Elements of Reusable Object-Oriented Software

---

## APPENDICES

### Appendix A: Installation Guide
See README.md for detailed installation instructions

### Appendix B: User Manual
See QUICKSTART.md for user guide

### Appendix C: API Documentation
See inline code documentation (Javadoc)

### Appendix D: Test Cases
See Testing Strategy section (Section 10)

### Appendix E: Source Code
Available in project repository

---

**Project Prepared By:**
[Your Name]
[Your Student ID]
[Your Department]
[Your Institution]

**Date:** [Current Date]

**Supervisor:** [Supervisor Name]

---

**END OF REPORT**
