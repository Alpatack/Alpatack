<h1 align="center">🦙 Alpatack</h1>

<p align="center">
  <b>Turn your daily habits into quests, your growth into stats, and your streaks into rewards.</b>
  <br>
  <i>A gamified personal-growth app for Android, built in Java.</i>
</p>

<p align="center">
  <img alt="Java 17" src="https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white">
  <img alt="Android SDK" src="https://img.shields.io/badge/Android-min%2024%20%7C%20target%2034-3DDC84?logo=android&logoColor=white">
  <img alt="Gradle 8.7" src="https://img.shields.io/badge/Gradle-8.7-02303A?logo=gradle&logoColor=white">
  <img alt="Android Gradle Plugin" src="https://img.shields.io/badge/AGP-8.5.2-3DDC84?logo=android&logoColor=white">
  <a href="https://github.com/Alpatack/Alpatack"><img alt="Repository" src="https://img.shields.io/badge/repo-Alpatack%2FAlpatack-181717?logo=github"></a>
  <a href="https://github.com/Alpatack/Alpatack/releases/tag/v1.0.0"><img alt="Release v1.0.0" src="https://img.shields.io/badge/release-v1.0.0-brightgreen?logo=github"></a>
</p>

<p align="center">
  <a href="#-screenshots">Screenshots</a> ·
  <a href="#-overview">Overview</a> ·
  <a href="#-key-features">Features</a> ·
  <a href="#-uml-design">UML-Design</a> ·
  <a href="#-getting-started">Getting Started</a> ·
  <a href="#-contributors">Credits</a>
</p>

---

## [°◉] Screenshots

<table>
  <tr>
    <td align="center"><img src="assets/home.jpg" width="200" alt="Home with alpaca avatar and stats"><br><sub><b>Home</b><br>Alpaca avatar &amp; stats</sub></td>
    <td align="center"><img src="assets/quest.jpg" width="200" alt="Quest board"><br><sub><b>Quest Board</b><br>Daily &amp; custom quests</sub></td>
    <td align="center"><img src="assets/ach.jpg" width="200" alt="Achievements and check-in"><br><sub><b>Stats Overview</b><br>Check-in &amp; achievements</sub></td>
    <td align="center"><img src="assets/reward.jpg" width="200" alt="Reward shop"><br><sub><b>Reward Shop</b><br>Spend your coins</sub></td>
  </tr>
</table>

---

## .☘︎ ݁˖ Overview

> Consistency beats intensity. Small, balanced wins every day are what actually change a person.

Most habit trackers fail the same way: they start as a clean checklist and end as a wall of red marks. Miss a few days, the list grows guilty, and people quit. That is habit burnout, and it comes from tracking with no sense of progress and no reason to come back.

**Alpatack** reframes personal growth as an RPG. Every task is a *quest*. Every finished quest feeds an overall level and one of **five character stats**. Daily effort builds a streak and pays out coins, and coins are spent on rewards you wrote yourself. An alpaca avatar and friendly reminders keep the tone light.

| The problem | How Alpatack answers it |
| --- | --- |
| A static to-do list gives no feeling of progress | Overall level, per-stat levels, and XP bars that fill as you work |
| One neglected area (say, rest) goes unnoticed | Five balanced stats, plus a weekly nudge toward your weakest one |
| All-or-nothing tracking makes a missed day feel like failure | A fresh set of 5 quests every day, and a check-in earned by finishing just 3 |
| Chores feel pointless | Coins you earn buy rewards *you* define |

---

## ✧˖° Key Features

### 🦙 Home Dashboard
- The Home screen shows your name, `LVL`, total XP, an XP bar toward the next level, and a progress bar for each of the five stats.
- A **daily motivational quote** rotates from a pool of 10, with no repeats inside a 7-day window.

### 📊 Five-Stat Leveling
- Every quest awards XP to the stat it belongs to *and* to your overall level.
- Each stat levels independently, and your overall level climbs with all of them.

### 🗺️ Quests
- **Daily quests:** 5 random quests are drawn each day from a built-in pool of 20, with at most 2 per category.
- **Custom quests:** create your own with a title, a category, and an XP value from 1 to 100. Long-press any quest to delete it.
- Completed quests sink to the bottom of the board, struck through.

### 🔥 Daily Check-In &amp; Streaks
- Check-in is **automatic**: finish **3 quests** in a day (predefined or custom) and you are checked in, with no button to press.
- Consecutive days build a streak, and a 7-tile calendar shows your coin payout for each day.
- Miss a day and the streak resets to 0.

### 🏆 Achievements
- **12 badges**: First Quest, 7-Day Streak, five "Master of…" badges (level 10 in a single stat), and level milestones from 10 up to 100.
- Unlocking is automatic. You then **claim** each badge for bonus coins.

### 🛍️ Reward Shop
- Six starter rewards ship in the shop, and you can **add your own wishes** with a name, a category, and a coin price.
- Redeem a reward when you can afford it. Long-press to remove one.

### 🔔 Reminders &amp; Account
- Local notifications: a morning quest drop, an evening streak warning, and a weekly "balance your stats" nudge. There are also instant alerts when an achievement unlocks or a reward becomes affordable.
- Sign up, log in, edit your profile and contact details, change your password, toggle notifications, or delete your account and all its data.
- Pick one of **five alpaca avatars** or upload a photo from your gallery (stored privately per account).

---

## ┊ OOP Concepts Demonstrated

AlpatackQuest applies the four fundamental principles of Object-Oriented Programming (OOP) through its quest management, player progression, and data management features.

- **Encapsulation:** The application uses private fields in classes such as `Player`, `Quest`, `Achievement`, and `Reward` to protect their internal data. Public methods, including getters, setters, and other operations, provide controlled access to these values. For example, the player's level, EXP, and coins are managed through the `Player` class.
  
- **Inheritance:** The `PredefinedQuest` and `CustomQuest` classes inherit common attributes and behaviors from the `Quest` class. This allows both quest types to share common quest information while maintaining their own specific properties. The `AlpatackDB` class also extends Android's `SQLiteOpenHelper` to handle local database operations.
  
- **Polymorphism:** The quest system demonstrates polymorphism through method overriding. `PredefinedQuest` and `CustomQuest` provide their own implementations of `calculateExp()` and `displayInfo()`. This allows the application to handle different quest types through the common `Quest` parent class while producing different EXP calculations and quest information.
  
- **Abstraction:** The `Quest` class serves as an abstract parent class that defines the common structure and behavior of quests. It declares `calculateExp()` as an abstract method, requiring its subclasses to provide their own EXP calculation. This allows the application to focus on the general concept of a quest without depending on the specific implementation of each quest type.

### ┊ How OOP Connects to AlpatackQuest

| OOP Concept   | Application                                                                                       |
| ------------- | ------------------------------------------------------------------------------------------------- |
| Encapsulation | Protects player information, quest details, achievements, and rewards.                            |
| Inheritance   | Allows predefined and custom quests to share the structure of the `Quest` class.                  |
| Polymorphism  | Allows different quest types to calculate EXP and display information differently.                |
| Abstraction   | Provides a common quest structure while requiring specific EXP calculations from each quest type. |
---

## ⚙️ Core Mechanics

### The Five Stats

| Stat | Icon asset | Example predefined quests |
| --- | --- | --- |
| **Physical** | <div align="center" style="margin:0;"><img src="assets/cat_physical.png" width="28" height="28" alt="Physical" /></div> | 30mins Workout, Walk 5,000 steps, Drink 8 glasses of water |
| **Mental** | <div align="center" style="margin:0;"><img src="assets/cat_mental.png" width="28" height="28" alt="Mental" /></div> | Journal, Read 20 pages, Study session |
| **Social** | <div align="center" style="margin:0;"><img src="assets/cat_social.png" width="28" height="28" alt="Social" /></div> | Call your family, Help someone, Meet someone new |
| **Spiritual** | <div align="center" style="margin:0;"><img src="assets/cat_spiritual.png" width="28" height="28" alt="Spiritual" /></div> | Daily Prayer, Meditate 10 mins, Gratitude list |
| **Discipline** | <div align="center" style="margin:0;"><img src="assets/cat_discipline.png" width="28" height="28" alt="Discipline" /></div> | Make your bed, Plan tomorrow, No social media for 2 hours |


### Rules at a Glance

| Mechanic | How it works |
| --- | --- |
| **Quest XP (predefined)** | Fixed by difficulty: `easy` = 10, `medium` = 25, `hard` = 50 |
| **Quest XP (custom)** | You choose the value; anything above 100 is capped at 100 |
| **Level 1 requirement** | **100 EXP** to reach level 2 |
| **EXP scaling** | Each level needs **+50** more than the last: 100, 150, 200, 250, … (`maxExp += 50`) |
| **Overall vs. stat levels** | Every quest's XP is added to both the overall bar and its category. Each of the five stats follows the same 100 / +50 curve on its own |
| **Quest coins** | Completing a quest also grants `XP ÷ 2` coins |
| **Daily quests** | 5 are generated per day (max 2 per category). At the date rollover, uncompleted *and* completed predefined quests are replaced. Custom quests stay |
| **Check-in trigger** | The 3rd quest completed that day checks you in automatically |
| **Check-in payout** | A 7-day cycle of coins: **100 → 150 → 200 → 250 → 300 → 400 → 500**, then it wraps around |
| **Streak reset** | If your last check-in was neither today nor yesterday, the streak drops to **0** |
| **Quest lifecycle** | `generated / created` → `completed` (XP + coins awarded once) → `removed at the daily rollover` (predefined) or `deleted by long-press` (custom) |
| **Achievement lifecycle** | `locked` → `unlocked` (requirement met) → `claimed` (coins awarded once) |
| **Reward redemption** | Allowed when `coins ≥ cost`. The cost is deducted and `timesRedeemed` increases |

<details>
<summary><b>🏅 Achievement list</b></summary>

| Badge | Requirement | Coins on claim |
| --- | --- | --- |
| First Quest | Complete your first quest | 50 |
| 7-Day Streak | Check in 7 days in a row | 100 |
| Master of Clarity | Level 10 in Mental | 150 |
| Master of Routine | Level 10 in Discipline | 150 |
| Master of Serenity | Level 10 in Spiritual | 75 |
| Master of Motion | Level 10 in Physical | 150 |
| Master of Bonds | Level 10 in Social | 75 |
| Curious Cria | Reach level 10 | 100 |
| Rising Herdling | Reach level 25 | 150 |
| Trail Pack Scout | Reach level 50 | 250 |
| Steady Herd Leader | Reach level 75 | 350 |
| Grand Alpha Alpaca | Reach level 100 | 500 |

</details>

---

## 🗁 UML Design

```mermaid
classDiagram
    direction TB
    namespace DATA {
        class ReminderWorker {
            +doWork() Result
        }
        class AppState {
            -long userId
            +boolean loggedIn
            +boolean isAdmin
            +String username
            +String email
            +get(Context)$ AppState
            +register(String, String, String) boolean
            +login(String, String) boolean
            +logout() void
            +updateProfile(String, String, String, String) void
            +save() void
            +addEventListener(EventListener) void
            +removeEventListener(EventListener) void
        }
        class NotificationHelper {
            +createChannel(Context)$ void
            +achievementUnlocked(Context, Achievement)$ void
            +rewardReady(Context, Reward)$ void
            +scheduleAll(Context)$ void
            +cancelAll(Context)$ void
        }
        class AlpatackDB {
            -String DB_NAME$
            -int DB_VERSION$
            +onCreate(SQLiteDatabase) void
            +onUpgrade(SQLiteDatabase, int, int) void
        }
    }
    class EventListener {
        <<interface>>
        +onStateChanged() void
    }
    namespace MODEL {
        class QuestManager {
            +generateDailyQuests() void
            +addQuest(Quest) void
            +editQuest(int, String, String, String, String) void
            +deleteQuest(int) void
            +completeQuest(int) void
            +checkIn() int
            +checkAchievements() void
            +checkAffordableRewards(int) void
            +redeemReward(int) void
        }
        class Quest {
            <<abstract>>
            -String title
            -String description
            -Category category
            -String difficulty
            -boolean isCompleted
            +calculateExp() int
            +markCompleted() void
            +setSteps(List~String~) void
            +setStepDone(int, boolean) void
        }
        class CustomQuest {
            -int customExp
            +calculateExp() int
        }
        class PredefinedQuest {
            -int questId
            -ArrayList~PredefinedQuest~ predefinedPool$
            +calculateExp() int
        }
        class Reward {
            -String name
            -int cost
            -int timesRedeemed
            +canRedeem(Player) boolean
            +redeem(Player) void
        }
        class Player {
            -String name
            -int level
            -int currentExp
            -int[] categoryExp
            -int coin
            -int dailyStreak
            +addExp(Category, int) void
            +levelUp() void
            +spendCoins(int) boolean
            +incrementStreak() void
        }
        class Achievement {
            -String title
            -String type
            -int requiredValue
            -int coinReward
            -boolean isUnlocked
            -boolean isClaimed
            +getProgress(Player) int
            +checkUnlock(Player) boolean
            +claim(Player) boolean
        }
        class Category {
            <<enumeration>>
            PHYSICAL
            MENTAL
            SOCIAL
            SPIRITUAL
            DISCIPLINE
            +fromName(String)$ Category
        }
    }
    ReminderWorker ..> NotificationHelper : schedules
    ReminderWorker ..> AppState : accesses
    AppState ..> NotificationHelper : triggers
    AppState --> AlpatackDB : dbh
    AppState --> "0..*" EventListener : notifies
    AppState --> QuestManager : manager
    AppState --> Player : player
    QuestManager --> "0..*" Quest : questList
    QuestManager --> "0..*" Reward : rewardList
    QuestManager --> Player : player
    QuestManager --> "0..*" Achievement : achievementList
    Quest <|-- CustomQuest
    Quest <|-- PredefinedQuest
    Quest ..> Category : categorized by
    Player ..> Category : tracks category XP
    style ReminderWorker fill:#ecfdf5,stroke:#10b981,stroke-width:1.5px,color:#000000
    style AppState fill:#fdf4ff,stroke:#d946ef,stroke-width:1.5px,color:#000000
    style NotificationHelper fill:#ecfeff,stroke:#06b6d4,stroke-width:1.5px,color:#000000
    style AlpatackDB fill:#fff7ed,stroke:#f97316,stroke-width:1.5px,color:#000000
    style EventListener fill:#f0fdfa,stroke:#14b8a6,stroke-width:1.5px,color:#000000
    style QuestManager fill:#f5f3ff,stroke:#8b5cf6,stroke-width:1.5px,color:#000000
    style Quest fill:#fef2f2,stroke:#ef4444,stroke-width:1.5px,color:#000000
    style CustomQuest fill:#eef2ff,stroke:#6366f1,stroke-width:1.5px,color:#000000
    style PredefinedQuest fill:#fefce8,stroke:#eab308,stroke-width:1.5px,color:#000000
    style Reward fill:#fff1f2,stroke:#f43f5e,stroke-width:1.5px,color:#000000
    style Player fill:#f7fee7,stroke:#84cc16,stroke-width:1.5px,color:#000000
    style Achievement fill:#f0f9ff,stroke:#0ea5e9,stroke-width:1.5px,color:#000000
    style Category fill:#fdf2f8,stroke:#ec4899,stroke-width:1.5px,color:#000000
```


### Packages and Classes

| Package | Classes | Responsibility |
| --- | --- | --- |
| `model` | `Player`, `QuestManager`, `Quest`, `CustomQuest`, `PredefinedQuest`, `Reward`, `Achievement`, `Category`, `EventListener` | Game rules: EXP and level math, quest completion, coin spending, achievement checks |
| `data` | `AppState`, `AlpatackDB`, `NotificationHelper`, `ReminderWorker` | Accounts, daily rollover, check-in and streaks, SQLite persistence, scheduled and instant notifications |
| `ui` | 10 activities, 5 tab fragments, helpers | Screens and navigation |

### Screens

| Screen | Class | Role |
| --- | --- | --- |
| Login (launcher) | `LoginActivity` | Entry point; skips straight to `MainActivity` if a session exists |
| Sign up | `SignupActivity` | Registers an account |
| Welcome | `WelcomeActivity` | Splash shown for about 1.8 s after login |
| Main shell | `MainActivity` | Hosts the bottom nav, requests notification permission, schedules reminders |
| Home tab | `HomeFragment` | Avatar, level, XP bar, five stat bars, daily quote |
| Quest tab | `QuestFragment` | Quest board, add / complete / delete, streak counter |
| Achievements tab | `AchievementsFragment` | 7-day check-in calendar, badges, claim flow |
| Shop tab | `ShopFragment` | Reward grid, redeem, add and remove wishes |
| Profile tab | `ProfileFragment` | Profile card, badges dialog, avatar overlay, settings entry |
| Settings and account | `SettingsActivity`, `ManageAccountActivity`, `ProfileDetailsActivity`, `ContactDetailsActivity`, `ChangePasswordActivity`, `LegalActivity` | Notification toggle, logout, edit details, change password, delete account, Terms and Privacy |
| UI helpers | `Ui`, `BadgeUi`, `RingProgressView` | Shared dialogs, card shadows, avatar saving, badge rendering, circular progress |

### Persistence

| Layer | Details |
| --- | --- |
| **SQLite** (`alpatack.db`, version 6) | Tables: `users`, `player`, `category_exp`, `quests`, `rewards`, `achievements`, plus a `quest_steps` table that is created by the schema but not yet used by the app code |
| **SharedPreferences** | `alpatack_settings` , `alpatack_quotes` |
| **Internal storage** | `avatar_<userId>.png` for the chosen profile photo |
| **Passwords** | Stored as SHA-256 hashes, never in plain text |

<details>
<summary><b>📁 Full project tree</b></summary>

```text
.
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradle/wrapper/gradle-wrapper.properties
└── app/
    ├── build.gradle
    └── src/main/
        ├── AndroidManifest.xml
        ├── ic_launcher-playstore.png
        ├── java/com/alpatack/questapp/
        │   ├── model/
        │   │   ├── Achievement.java
        │   │   ├── Category.java
        │   │   ├── CustomQuest.java
        │   │   ├── EventListener.java
        │   │   ├── Player.java
        │   │   ├── PredefinedQuest.java
        │   │   ├── Quest.java
        │   │   ├── QuestManager.java
        │   │   └── Reward.java
        │   ├── data/
        │   │   ├── AlpatackDB.java
        │   │   ├── AppState.java
        │   │   ├── NotificationHelper.java
        │   │   └── ReminderWorker.java
        │   └── ui/
        │       ├── LoginActivity.java  SignupActivity.java  WelcomeActivity.java
        │       ├── MainActivity.java
        │       ├── HomeFragment.java  QuestFragment.java  AchievementsFragment.java
        │       ├── ShopFragment.java  ProfileFragment.java
        │       ├── SettingsActivity.java  ManageAccountActivity.java
        │       ├── ProfileDetailsActivity.java  ContactDetailsActivity.java
        │       ├── ChangePasswordActivity.java  LegalActivity.java
        │       └── Ui.java  BadgeUi.java  RingProgressView.java
        └── res/
            ├── color/
            ├── layout/
            ├── drawable/
            ├── drawable-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/
            ├── drawable-nodpi/
            ├── font/
            ├── font-v26/
            ├── mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/
            ├── mipmap-anydpi-v26/
            └── values/
```

</details>

<details>
<summary><b>🖼️ XML layouts by screen</b></summary>

<table>
  <thead>
    <tr>
      <th>Group</th>
      <th>Layouts</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>Auth and onboarding</td>
      <td><code>activity_login</code>, <code>activity_signup</code>, <code>activity_welcome</code></td>
    </tr>
    <tr>
      <td>Main shell and tabs</td>
      <td><code>activity_main</code>, <code>fragment_home</code>, <code>fragment_quest</code>, <code>fragment_ach</code>, <code>fragment_shop</code>, <code>fragment_profile</code></td>
    </tr>
    <tr>
      <td>Settings and account</td>
      <td><code>activity_settings</code>, <code>activity_manage_account</code>, <code>activity_profile_details</code>, <code>activity_contact_details</code>, <code>activity_change_password</code>, <code>activity_legal</code>, <code>include_header</code></td>
    </tr>
    <tr>
      <td>List rows and tiles</td>
      <td><code>item_status</code>, <code>item_quest</code>, <code>item_day</code>, <code>item_badge</code>, <code>item_reward</code>, <code>item_setting_row</code>, <code>spinner_item</code>, <code>spinner_dropdown_item</code></td>
    </tr>
    <tr>
      <td>Dialogs</td>
      <td><code>dialog_add_quest</code>, <code>dialog_add_wish</code>, <code>dialog_badges</code>, <code>dialog_choose_profile</code>, <code>dialog_quest_detail</code>, <code>dialog_delete_account</code></td>
    </tr>
    <tr>
      <td>Notifications</td>
      <td><code>notification_alpatack</code></td>
    </tr>
  </tbody>
</table>

</details>

<details>
<summary><b>🧩 OOP concepts in the codebase</b></summary>

<table>
  <thead>
    <tr>
      <th>Concept</th>
      <th>Where</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><b>Abstraction</b></td>
      <td><code>Quest</code> is abstract and declares <code>calculateExp()</code></td>
    </tr>
    <tr>
      <td><b>Inheritance</b></td>
      <td><code>CustomQuest</code> and <code>PredefinedQuest</code> extend <code>Quest</code>; <code>AlpatackDB</code> extends <code>SQLiteOpenHelper</code></td>
    </tr>
    <tr>
      <td><b>Polymorphism</b></td>
      <td>Each quest subclass overrides <code>calculateExp()</code>; <code>QuestManager</code> treats them all as <code>Quest</code></td>
    </tr>
    <tr>
      <td><b>Encapsulation</b></td>
      <td>Private fields with getters and setters across the model classes</td>
    </tr>
    <tr>
      <td><b>Enumeration</b></td>
      <td><code>Category</code> maps each stat to its array index and label</td>
    </tr>
    <tr>
      <td><b>Composition</b></td>
      <td><code>QuestManager</code> holds the lists of quests, rewards, and achievements; <code>AppState</code> owns <code>Player</code> and <code>QuestManager</code></td>
    </tr>
    <tr>
      <td><b>Interface / observer</b></td>
      <td><code>EventListener</code> lets <code>QuestManager</code> report events to <code>AppState</code>, which forwards them to <code>NotificationHelper</code></td>
    </tr>
    <tr>
      <td><b>Overloading</b></td>
      <td>Overloaded <code>Player</code> constructors (new vs. returning user) and <code>getCategory*</code> methods (by index or by <code>Category</code>)</td>
    </tr>
  </tbody>
</table>

</details>



### 🧰 Tech Stack and Dependencies

| Component | Version / Value | Source |
| --- | --- | --- |
| Language | Java (source and target compatibility **17**) | `app/build.gradle` |
| Android Gradle Plugin | **8.5.2** | root `build.gradle` |
| Gradle | **8.7** | `gradle-wrapper.properties` |
| `compileSdk` / `targetSdk` | **34** / **34** | `app/build.gradle` |
| `minSdk` | **24** (Android 7.0) | `app/build.gradle` |
| Application ID | `com.alpatack.questapp` (v1.0.0, code 1) | `app/build.gradle` |
| `androidx.appcompat:appcompat` | 1.7.0 | `app/build.gradle` |
| `androidx.fragment:fragment` | 1.8.2 | `app/build.gradle` |
| `androidx.work:work-runtime` | 2.9.0 (scheduled reminders) | `app/build.gradle` |
| `org.jetbrains.kotlin:kotlin-bom` | 1.8.22 (aligns Kotlin stdlib versions only; the app code is Java) | `app/build.gradle` |
| Local database | Android framework SQLite | `AlpatackDB.java` |
| Typography | Inter (variable font) | `res/font/` |
| Permissions | `POST_NOTIFICATIONS` | `AndroidManifest.xml` |

---

## ᯓ➤ Getting Started

> 📲 **Want to install the app directly?** Download the pre-built APK from the [**v1.0.0 Release**](https://github.com/Alpatack/Alpatack/releases/tag/v1.0.0).


### Prerequisites

| Requirement | Version | Notes |
| --- | --- | --- |
| **Android Studio** | Koala (2024.1.1) or newer | Needed for Android Gradle Plugin 8.5.x |
| **JDK** | 17 or newer | The project compiles at Java 17. Android Studio's bundled JDK works (the project's IDE settings point to JDK 21) |
| **Android SDK Platform** | API **34** | `compileSdk` / `targetSdk` |
| **Device or emulator** | Android 7.0 (API **24**) or newer | Android 13+ will ask for notification permission |
| **Git** | any recent version | To clone the repo |

### 1. Clone

```bash
git clone https://github.com/Alpatack/Alpatack.git
cd Alpatack
```

### 2. Open and sync

1. Launch Android Studio and choose **Open**, then select the project folder (the one containing `settings.gradle`).
2. Wait for **Gradle Sync**. Gradle 8.7 and the dependencies download automatically.
3. If prompted, install **Android SDK Platform 34** through *SDK Manager*.

> ℹ️ Gradle wrapper scripts (`gradlew`, `gradlew.bat`) and `gradle-wrapper.jar` are not committed. Open the project in Android Studio and let it sync, or generate them with `gradle wrapper --gradle-version 8.7` if you have Gradle installed.

### 3. Run

**On android studio**
1. Open *Device Manager* and create a virtual device with API 24 or higher (API 34 recommended).
2. Pick it in the toolbar's device dropdown and press **Run ▶** on the `app` configuration.

**On an android device**
1. Enable *Developer options*, then *USB debugging*, on your phone.
2. Connect it over USB and accept the debugging prompt.
3. Select the device in Android Studio and press **Run ▶**.

### 4. First launch

1. Tap **Sign up** to create a local account (no server is involved—everything is stored on the device).
2. Choose one of the **five alpaca avatars** (or upload a photo from your gallery later in profile settings).
3. You land on **Home** with level 1, 0 coins, and 5 fresh daily quests.
4. Complete 3 quests to trigger your first check-in and start a streak.

<p align="center">
  <img src="assets/alpaca.jpg" width="240" alt="Choose an alpaca avatar"><br>
  <sub><b>Choose your alpaca avatar</b></sub>
</p>

---

## ✧˖° Contributors

### Team


| Name | Role | GitHub |
| --- | --- | --- |
| _Malinao, Christian Xyruz T._ | _Lead Developer_ | [@Zirusu](https://github.com/Zirusu) |
| _Ureta, Angela Louise B._ | _Lead GUI Designer_ | [@elaxrum](https://github.com/elaxrum) |
| _Calinao, Jade N._ | _Documentation and System Checker_ | [@its-jadeee](https://github.com/its-jadeee) |

---

<p align="center">
  <sub>Made with 🦙 and a lot of small quests.</sub>
</p>
