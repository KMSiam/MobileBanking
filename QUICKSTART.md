# 🚀 Quick Start Guide

## Run the Application (3 Steps)

### Step 1: Open in IntelliJ IDEA
- Open IntelliJ IDEA
- File → Open → Select `MobileBanking` folder
- Wait for Maven to sync dependencies

### Step 2: Run the Application
- Navigate to: `src/main/java/com/example/mobilebanking/HelloApplication.java`
- Right-click on the file → Run 'HelloApplication.main()'
- Or press `Shift + F10`

### Step 3: Start Using
- Application opens with Login screen
- Click "Sign Up" to create your first account

---

## 📝 Quick Test Guide

### Create Test Users

**User 1:**
- Name: John Doe
- Mobile: 01711111111
- Password: 123
- Confirm: 123

**User 2:**
- Name: Jane Smith
- Mobile: 01722222222
- Password: 456
- Confirm: 456

### Test Workflow

1. **Sign up User 1** → Login
2. **Add Money**: ৳1000
3. **Send Money** to 01722222222: ৳200
4. **Make Payment** to "Amazon": ৳100
5. **Cash Out**: ৳50
6. **View Transaction History** → See all 4 transactions
7. **Logout**
8. **Login as User 2** → Check balance (should be ৳200)

---

## 🎨 Application Flow

```
Login Screen
    ↓
[Sign Up] → Create Account → Back to Login
    ↓
Enter Credentials → Login
    ↓
Home Dashboard
    ↓
├── Add Money → Enter Amount → Success → Back to Home
├── Cash Out → Enter Amount → Success → Back to Home
├── Send Money → Enter Mobile & Amount → Success → Back to Home
├── Payment → Enter Merchant & Amount → Success → Back to Home
├── Transaction History → View Table → Back to Home
└── Logout → Back to Login
```

---

## ⚡ Features at a Glance

| Feature | Description |
|---------|-------------|
| 💰 Add Money | Deposit funds to your wallet |
| 💵 Cash Out | Withdraw money from wallet |
| 📤 Send Money | Transfer to other users |
| 💳 Payment | Pay to merchants |
| 📊 History | View all transactions |
| 🔐 Secure | Password protected accounts |

---

## 🎯 Key Points

✅ **No Database Needed** - All data stored in memory  
✅ **Clean UI** - Modern gradient design with emojis  
✅ **Real-time Updates** - Balance updates instantly  
✅ **Transaction Tracking** - Every action is recorded  
✅ **User Validation** - Prevents errors and duplicates  

---

## 💡 Tips

- Use realistic mobile numbers (11 digits starting with 017, 018, 019, etc.)
- Add money before trying other operations
- Create multiple users to test Send Money feature
- Check Transaction History after each operation
- Data resets when you close the application

---

## 🐛 Common Issues

**Problem**: Application won't start  
**Solution**: Make sure JavaFX dependencies are downloaded (check Maven sync)

**Problem**: Can't find receiver when sending money  
**Solution**: Make sure the receiver's mobile number is registered

**Problem**: Insufficient balance error  
**Solution**: Add money to your wallet first

---

## 📞 Need Help?

Check the full README.md for detailed documentation!

---

**Happy Banking! 🏦**
