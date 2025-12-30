# Mobile Banking - Digital Wallet Management System

A JavaFX desktop application for managing digital wallet transactions with persistent JSON storage.

---

## 🚀 Quick Start

### Prerequisites
- Java JDK 17 or higher
- IntelliJ IDEA
- Maven (auto-configured)

### Run Application (3 Steps)

1. **Open Project**
   - File → Open → Select `MobileBanking` folder
   - Wait for Maven to sync

2. **Run**
   - Navigate to `HelloApplication.java`
   - Right-click → Run 'HelloApplication.main()'
   - Or press `Shift + F10`

3. **Start Using**
   - Click "Sign Up" to create account
   - Login and start banking

---

## 📱 Features

| Feature | Description |
|---------|-------------|
| 🔐 **Authentication** | Signup/Login with 11-digit mobile & 6+ char password |
| 💰 **Add Money** | Deposit funds to wallet |
| 💵 **Cash Out** | Withdraw with balance validation |
| 📤 **Send Money** | Transfer to other users |
| 💳 **Payment** | Pay merchants using Merchant ID |
| 📊 **Transaction History** | View all transactions with date/time |
| 💾 **Data Persistence** | JSON file storage (banking_data.json) |

---

## 🧪 Quick Test

### Create Users
**User 1:** John Doe | 01711111111 | 123456  
**User 2:** Jane Smith | 01722222222 | 123456

### Test Flow
1. Sign up User 1 → Login
2. Add Money: ৳1000
3. Send Money to 01722222222: ৳200
4. Make Payment to Merchant ID "M12345": ৳100
5. Cash Out: ৳50
6. View Transaction History
7. Logout → Login as User 2 → Check balance (৳200)

---

## 📁 Project Structure

```
MobileBanking/
├── src/main/
│   ├── java/com/example/mobilebanking/
│   │   ├── HelloApplication.java
│   │   ├── controller/          # All controllers
│   │   └── model/               # User, Transaction, DataStore
│   └── resources/com/example/mobilebanking/
│       └── *.fxml               # All UI files
├── banking_data.json            # Data storage
└── pom.xml
```

---

## 🏗️ Architecture

**MVC Pattern:**
- **Model:** User, Transaction, DataStore (Singleton)
- **View:** FXML files
- **Controller:** Controller classes

**Data Storage:** JSON file using Gson library

---

## 🔒 Validation Rules

- Mobile number: Exactly 11 digits, numeric only
- Password: Minimum 6 characters
- Amount: Positive numbers only
- Balance: Sufficient funds required
- Duplicate accounts: Prevented
- Self-transfer: Blocked

---

## 🎨 UI Design

- **Colors:** Purple-blue gradient (#667eea to #764ba2)
- **Layout:** Card-based with shadows
- **Icons:** Emoji-based
- **Responsive:** Scrollable screens

---

## 📦 Dependencies

```xml
<dependencies>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>17.0.6</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>17.0.6</version>
    </dependency>
    <dependency>
        <groupId>com.google.code.gson</groupId>
        <artifactId>gson</artifactId>
        <version>2.10.1</version>
    </dependency>
</dependencies>
```

---

## 🐛 Troubleshooting

**Issue:** JavaFX not found  
**Solution:** Reload Maven dependencies

**Issue:** Module errors  
**Solution:** Check module-info.java includes `requires com.google.gson;`

**Issue:** Data not persisting  
**Solution:** Check banking_data.json file is created in project root

---

## 💡 Key Points

✅ Data persists across sessions (JSON file)  
✅ Real-time balance updates  
✅ Comprehensive transaction tracking  
✅ Modern, intuitive UI  
✅ Input validation & error handling  

---

## 👨💻 Technical Stack

- **Language:** Java 17
- **Framework:** JavaFX 17.0.6
- **Build Tool:** Maven
- **Data Storage:** JSON (Gson)
- **IDE:** IntelliJ IDEA

---

**Student Project - Educational Purpose**
