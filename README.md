# Mobile Banking / Digital Wallet Management System

A modern JavaFX-based banking application with a clean, intuitive interface for managing digital wallet transactions.

## 🎯 Features

### 1. User Authentication
- **Signup**: Create new account with name, mobile number, and password
- **Login**: Secure authentication with mobile number and password
- **Validation**: Password matching, duplicate mobile number prevention

### 2. Dashboard (Home Screen)
- Display user profile (name, mobile number)
- Show current balance with currency symbol (৳)
- Quick access to all banking operations
- Modern card-based UI design

### 3. Banking Operations

#### 💰 Add Money
- Add funds to wallet
- Real-time balance update
- Transaction recording

#### 💵 Cash Out
- Withdraw money from wallet
- Balance validation
- Insufficient balance protection

#### 📤 Send Money
- Transfer money to other users
- Receiver validation
- Prevents self-transfer
- Updates both sender and receiver balances

#### 💳 Payment
- Make payments to merchants
- Balance verification
- Transaction tracking

#### 📊 Transaction History
- View all transactions in a table
- Shows date/time, type, amount, and description
- Sortable columns

## 📁 Project Structure

```
MobileBanking/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/mobilebanking/
│       │       ├── HelloApplication.java          # Main application entry
│       │       ├── controller/
│       │       │   ├── SignupController.java      # Signup logic
│       │       │   ├── LoginController.java       # Login logic
│       │       │   ├── HomeController.java        # Dashboard logic
│       │       │   ├── AddMoneyController.java    # Add money logic
│       │       │   ├── CashOutController.java     # Cash out logic
│       │       │   ├── SendMoneyController.java   # Send money logic
│       │       │   ├── PaymentController.java     # Payment logic
│       │       │   └── TransactionHistoryController.java
│       │       └── model/
│       │           ├── User.java                  # User data model
│       │           ├── Transaction.java           # Transaction data model
│       │           └── DataStore.java             # In-memory data storage
│       └── resources/
│           └── com/example/mobilebanking/
│               ├── signup.fxml                    # Signup UI
│               ├── login.fxml                     # Login UI
│               ├── home.fxml                      # Dashboard UI
│               ├── add-money.fxml                 # Add money UI
│               ├── cash-out.fxml                  # Cash out UI
│               ├── send-money.fxml                # Send money UI
│               ├── payment.fxml                   # Payment UI
│               └── transaction-history.fxml       # Transaction history UI
└── pom.xml
```

## 🏗️ Architecture

**MVC Pattern Implementation:**

- **Model**: User, Transaction, DataStore (business logic and data)
- **View**: FXML files (UI presentation)
- **Controller**: Controller classes (user interaction handling)

## 💾 Data Storage

- **In-Memory Storage**: Uses HashMap and ArrayList
- **DataStore Singleton**: Centralized data management
- **No Database Required**: Perfect for learning and prototyping

## 🚀 How to Run in IntelliJ IDEA

### Prerequisites
- Java JDK 11 or higher
- IntelliJ IDEA (Community or Ultimate)
- JavaFX SDK (included in Maven dependencies)

### Steps

1. **Open Project**
   - Open IntelliJ IDEA
   - File → Open → Select the MobileBanking folder

2. **Maven Sync**
   - IntelliJ will automatically detect pom.xml
   - Wait for Maven to download dependencies

3. **Run Application**
   - Navigate to `HelloApplication.java`
   - Right-click → Run 'HelloApplication.main()'
   - Or click the green play button

4. **Alternative Run**
   - Use Maven: `mvn clean javafx:run`

## 📱 How to Use

### First Time Setup
1. **Launch Application** → Login screen appears
2. **Click "Sign Up"** → Create new account
3. **Fill Details**:
   - Full Name
   - Mobile Number (e.g., 01712345678)
   - Password
   - Confirm Password
4. **Click "Sign Up"** → Account created with ৳0.00 balance

### Using the Application

1. **Login** with your mobile number and password
2. **Dashboard** shows your balance and options
3. **Add Money** to start using the wallet
4. **Perform Transactions**:
   - Cash Out: Withdraw money
   - Send Money: Transfer to another user (use their mobile number)
   - Payment: Pay to merchants
5. **View History** to see all transactions
6. **Logout** when done

## 🎨 UI Design Features

- **Modern Gradient Backgrounds**: Purple-blue gradient theme
- **Card-Based Layout**: Clean, organized interface
- **Emoji Icons**: Visual indicators for each feature
- **Responsive Design**: Proper spacing and alignment
- **Shadow Effects**: Depth and modern look
- **Color Scheme**: 
  - Primary: #667eea (Purple-blue)
  - Secondary: #764ba2 (Deep purple)
  - Background: #f5f5f5 (Light gray)

## 🔒 Security Features

- Password validation
- Duplicate account prevention
- Balance verification before transactions
- User authentication required for all operations

## 📝 Code Highlights

### Key Classes

**DataStore.java** - Singleton pattern for data management
```java
- registerUser(): Create new user account
- login(): Authenticate user
- addTransaction(): Record transaction
- getTransactions(): Retrieve user transactions
```

**User.java** - User model with balance management
```java
- addBalance(): Increase wallet balance
- deductBalance(): Decrease balance with validation
```

**Transaction.java** - Transaction record with timestamp
```java
- Automatic date/time recording
- Type, amount, and description tracking
```

## 🧪 Testing the Application

### Test Scenario 1: User Registration
1. Create User A: Name="John", Mobile="01711111111", Password="123"
2. Create User B: Name="Jane", Mobile="01722222222", Password="456"

### Test Scenario 2: Money Transfer
1. Login as User A
2. Add Money: ৳1000
3. Send Money to 01722222222: ৳200
4. Check balance: Should be ৳800
5. Logout and login as User B
6. Check balance: Should be ৳200

### Test Scenario 3: Transaction History
1. Perform multiple transactions
2. Click "Transaction History"
3. Verify all transactions are recorded with correct details

## 🎓 Learning Outcomes

This project demonstrates:
- JavaFX application development
- FXML for UI design
- MVC architecture pattern
- Singleton design pattern
- Event handling in JavaFX
- Data validation
- In-memory data structures
- Scene navigation
- Alert dialogs
- TableView usage

## 🐛 Troubleshooting

**Issue**: JavaFX not found
- **Solution**: Ensure pom.xml has JavaFX dependencies and Maven is synced

**Issue**: FXML not loading
- **Solution**: Check resource paths match package structure

**Issue**: Scene not switching
- **Solution**: Verify FXML file names and paths in controllers

## 📦 Dependencies (pom.xml)

```xml
<dependencies>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>17.0.2</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>17.0.2</version>
    </dependency>
</dependencies>
```

## 🎯 Future Enhancements (Optional)

- Add profile picture upload
- Implement transaction filters
- Add PIN security
- Export transaction history to PDF
- Add dark mode theme
- Implement transaction limits
- Add notification system
- Multi-currency support

## 👨‍💻 Author

Student Project - JavaFX Banking Application
Built with ❤️ using JavaFX and Java

## 📄 License

This is a student project for educational purposes.

---

**Note**: This application uses in-memory storage. All data will be lost when the application closes. For production use, implement database integration (MySQL, PostgreSQL, etc.).
