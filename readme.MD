# 🏏 Kreeda-Ankana  
### Smart Village Sports Ground & Match Organizer App

Kreeda-Ankana is an Android application developed to organize village-level sports activities digitally.  
The app helps teams book sports grounds, find opponents, organize friendly matches, and maintain match records in a simple and modern mobile application.

This project was developed using **Android Studio**, **Kotlin**, **Jetpack Compose**, **Room Database**, and **Firebase**.

---

# 📌 Problem Statement

Many villages have good sports grounds for games like:

- Cricket
- Volleyball
- Football
- Kabaddi

But the grounds are often occupied by the same teams throughout the day.  
There is usually:

- No system to book a time slot
- No organized match scheduling
- No way to challenge nearby teams
- No digital sports coordination system

Because of this:
- Ground conflicts happen frequently
- Teams struggle to organize matches
- Sports activities remain unorganized

---

# 💡 Solution

Kreeda-Ankana provides a digital sports management platform where teams can:

✅ View available ground slots  
✅ Book time slots  
✅ Post match challenges  
✅ Reply to challenges  
✅ Maintain score history  
✅ Manage team profiles  
✅ Organize village sports efficiently  

The app converts traditional village sports management into a modern digital ecosystem.

---

# 🚀 Features

# 1️⃣ Ground Slot Booking

- View daily sports ground schedule
- Book available slots
- Prevent duplicate bookings
- Show booked team names
- Time-based booking system

### Example:
| Time Slot | Status |
|-----------|--------|
| 4 PM - 5 PM | Available |
| 5 PM - 6 PM | Booked |
| 6 PM - 7 PM | Available |

---

# 2️⃣ Challenge Board

Teams can post sports challenges such as:

> “Our team is ready for a Volleyball match this Sunday. Who wants to play?”

Other teams can:
- Reply to challenges
- Accept friendly matches
- Communicate match details

### Real-time Updates
Firebase is used to sync challenge posts instantly.

---

# 3️⃣ Score Wall

Users can post:
- Match scores
- Winners
- Match dates
- Team names
- Sport types

Example:

| Team A | Team B | Score | Winner |
|--------|--------|--------|--------|
| Tigers | Warriors | 2-1 | Tigers |

---

# 4️⃣ Team Profiles

Each team can maintain:
- Team name
- Captain name
- Village name
- Preferred sport
- Contact information
- Match history

---

# 5️⃣ Modern Sports UI

The app uses:
- Jetpack Compose UI
- Material 3 Design
- Sports-themed interface
- Bold colors
- Card-based layouts
- Responsive screens

---

# 🛠️ Tech Stack

| Technology | Purpose |
|------------|----------|
| Kotlin | Main Programming Language |
| Android Studio | Development IDE |
| Jetpack Compose | UI Development |
| MVVM Architecture | Clean Architecture |
| Room Database | Local Data Storage |
| Firebase Realtime Database / Firestore | Real-time Sync |
| Navigation Compose | Screen Navigation |
| Coroutines & Flow | Async Operations |

---

# 🧱 Architecture

The application follows **MVVM Architecture**.

```text
UI Layer (Compose Screens)
        ↓
ViewModel Layer
        ↓
Repository Layer
        ↓
Room Database / Firebase
```

### Advantages:
- Clean code structure
- Easy maintenance
- Better scalability
- Proper separation of concerns

---

# 📂 Project Structure

```text
com.kreedaankana
│
├── data
│   ├── local
│   │   ├── dao
│   │   ├── database
│   │   └── entities
│   │
│   ├── remote
│   │   └── firebase
│   │
│   └── repository
│
├── ui
│   ├── screens
│   ├── components
│   ├── navigation
│   └── theme
│
├── viewmodel
│
├── utils
│
└── MainActivity.kt
```

---

# 📱 Screens in the Application

| Screen | Description |
|--------|-------------|
| Home Screen | Main dashboard |
| Book Slot Screen | Ground slot booking |
| Challenge Board | Match challenges |
| Score Wall | Match results |
| Team Profile | Team information |
| Match History | Previous matches |

---

# 🗄️ Database Design

## Room Database Entities

### Team Entity
```kotlin
Team(
    teamId,
    teamName,
    captainName,
    villageName,
    sportType,
    phoneNumber
)
```

### BookingSlot Entity
```kotlin
BookingSlot(
    slotId,
    date,
    startTime,
    endTime,
    bookedByTeam
)
```

### ChallengePost Entity
```kotlin
ChallengePost(
    postId,
    teamName,
    message,
    sportType,
    timestamp
)
```

### MatchResult Entity
```kotlin
MatchResult(
    matchId,
    teamA,
    teamB,
    score,
    winner,
    date
)
```

---

# 🔥 Firebase Integration

Firebase is used for:
- Real-time challenge updates
- Challenge replies
- Live synchronization

## Firebase Services Used
- Firebase Authentication (Optional)
- Firebase Realtime Database / Firestore

---

# ⚙️ Setup Instructions

# 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/Kreeda-Ankana.git
```

---

# 2️⃣ Open in Android Studio

- Open Android Studio
- Click **Open**
- Select project folder

---

# 3️⃣ Sync Gradle

Allow Gradle to:
- Download dependencies
- Build project files

---

# 4️⃣ Setup Firebase

## Steps:
1. Open Firebase Console
2. Create a new project
3. Add Android App
4. Download `google-services.json`
5. Paste file inside:

```text
app/google-services.json
```

---

# 5️⃣ Run the App

- Connect Android device or emulator
- Click ▶ Run

---

# 📦 Dependencies Used

```gradle
// Jetpack Compose
implementation "androidx.compose.ui:ui"

// Navigation
implementation "androidx.navigation:navigation-compose"

// Room Database
implementation "androidx.room:room-runtime"
kapt "androidx.room:room-compiler"

// Firebase
implementation platform('com.google.firebase:firebase-bom')
implementation 'com.google.firebase:firebase-database'

// Coroutines
implementation "org.jetbrains.kotlinx:kotlinx-coroutines-android"
```

---

# ✅ Validation Rules

The app includes proper validation for:

- Empty fields
- Invalid phone numbers
- Duplicate slot booking
- Invalid challenge posts
- Network/database errors

---

# 🔐 Error Handling

The application handles:
- Database failures
- Firebase sync issues
- Invalid bookings
- Duplicate entries
- Internet connectivity problems

---

# 🎯 Success Criteria

✅ No double booking of slots  
✅ Real-time challenge updates  
✅ Users can reply to challenges  
✅ Match results stored properly  
✅ Modern responsive UI  
✅ Clean architecture implementation  

---

# 🌍 Impact Goals

## Sports Culture
Encourages organized sports activities in villages.

## Youth Harmony
Builds connections between teams from different communities.

## Fitness Promotion
Encourages more people to participate in sports.

---

# 📸 Future Enhancements

Possible future upgrades:

- User Authentication
- Tournament Management
- Live Score Updates
- Push Notifications
- GPS-based Ground Discovery
- AI Match Recommendations
- Team Rankings
- Admin Dashboard

---

# 👨‍💻 Developed By

### Your Name
Android App Developer

---

# 📄 License

This project is developed for educational and internship purposes.

---

# ⭐ Support

If you like this project:

⭐ Star the repository  
🍴 Fork the repository  
📢 Share with others  

---

# 🙌 Acknowledgements

Special thanks to:
- VTU Internship Program
- MindMatrix
- Android Developer Community
- Firebase Documentation Team

---

# 📧 Contact

For queries or collaboration:

- Email: your-email@example.com
- GitHub: https://github.com/your-username

---

# 🏁 Conclusion

Kreeda-Ankana helps villages digitally organize sports activities through:
- Smart booking
- Match organization
- Team collaboration
- Real-time sports communication

The app aims to modernize grassroots sports management using Android technology.
