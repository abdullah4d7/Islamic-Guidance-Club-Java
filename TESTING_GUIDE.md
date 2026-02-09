## IGC App – End-to-End Testing Guide

This document describes **11 step-by-step points** to test the IGC Android application from scratch, including **how to register and become an admin**.

---

### 1. Prerequisites on Your Machine

- **Android Studio**: Installed and updated.
- **Android SDK & Emulator**:
  - In Android Studio, ensure you have:
    - At least one virtual device (AVD) created (Pixel / API 30+ recommended), or
    - A real Android device with Developer options and USB debugging enabled.
- **Internet connection**: Required for Firebase.

---

### 2. Firebase Project Setup (One-Time)

#### 2.1 Create Firebase Project

- Go to the Firebase console (`https://console.firebase.google.com`).
- Click **Add project**, give it a name (e.g., `IGC`), and complete the wizard.

#### 2.2 Add Your Android App

- In the Firebase project, go to **Project Overview → Add app → Android**.
- Enter:
  - **Android package name**: `com.example.igc`
  - **App nickname**: any (e.g., `IGC App`)
  - **SHA-1**: optional for now.
- Download **`google-services.json`** and place it in the project at:
  - `app/google-services.json` (replace the existing one if needed).

#### 2.3 Enable Authentication (Email/Password)

- In Firebase console: **Build → Authentication → Get started**.
- In **Sign-in method**:
  - Enable **Email/Password**.
  - Save.

#### 2.4 Set Up Realtime Database

- Go to **Build → Realtime Database → Create database**.
- Start in **test mode** (development only).
- The app will create nodes like `Users`, `Events`, `Announcements`, `Hierarchy`, `Feedback`, `Applications`, `EventMedia`.

#### 2.5 (Optional) Storage and FCM

- **Storage**: `Build → Storage → Get started` (for media uploads).
- **Cloud Messaging (FCM)**: `Build → Cloud Messaging` (for notifications).

---

### 3. Build and Run the App

- Open the project in Android Studio: `C:\Users\Hp\AndroidStudioProjects\IGC`.
- Let Gradle sync finish.
- Select a run device (emulator or physical device).
- Run the `app` configuration.
- App flow:
  - `SplashActivity` launches first.
  - If **not logged in** → goes to **LoginActivity**.
  - If **logged in** → goes to **MainActivity** (which immediately redirects admins to **AdminActivity**).

---

### 4. Login/Registration Constraints (Email & Password)

#### 4.1 Email Pattern (UCP Email)

- Pattern (from `Constants.EMAIL_PATTERN`):  
  `L1*##@@@@####@ucp.edu.pk`
  - `L1` – fixed prefix.
  - `*` – `F` (Fall) or `S` (Spring).
  - `##` – two digits `0–9`.
  - `@@@@` – four letters `A–Z`.
  - `####` – four digits `0–9`.
  - Domain: `@ucp.edu.pk`.
- Examples:
  - `L1F23ABCD1234@ucp.edu.pk`
  - `L1S19EFGH5678@ucp.edu.pk`
- Any mismatched format will be rejected with an **invalid email** error.

#### 4.2 Password Pattern

- Requirements (from `Constants.PASSWORD_PATTERN`):
  - Minimum **8 characters**.
  - At least **one uppercase** letter.
  - At least **one lowercase** letter.
  - At least **one digit**.
  - At least **one special character** from `@$!%*?&`.
- Example valid password: `Strong@123`.

---

### 5. Registering a New User (Normal User Account)

1. Launch the app → **Login screen**.
2. Tap the **Register** text/button (linked via `tvRegister`) to open `RegisterActivity`.
3. On the **Register screen**:
   - **Name**: any non-empty name (e.g., `Test User`).
   - **Email**: a valid UCP email, e.g., `L1F23ABCD1234@ucp.edu.pk`.
   - **Password**: e.g., `Strong@123`.
   - **Confirm Password**: same as password.
4. Tap **Register**.
5. Confirm:
   - Errors are shown as Toasts for:
     - Empty fields.
     - Invalid email.
     - Weak password.
     - Password mismatch.
     - Firebase failures (e.g., email already in use).
   - On success:
     - You see **registration success** toast.
     - You are redirected back to **LoginActivity**.
6. In Firebase:
   - **Authentication → Users**: the new user is listed.
   - **Realtime Database → Users/{userId}**: the user node exists with:
     - `userId`
     - `name`
     - `email`
     - `role = "user"`

---

### 6. Converting a User into an Admin

By default, all registered users have `role = "user"`.  
To make a user an admin, **change their role in Realtime Database**.

1. In Firebase console, open **Realtime Database → Data**.
2. Expand the **`Users`** node.
3. Find the user node by matching the `email` field (your registered email).
4. Edit the `role` field:
   - Change from `"user"` to `"admin"` (exact lowercase string).
5. Save the change.

After this, logging in with this account will mark it as admin in the app (`SessionManager.isAdmin()` will return `true`).

---

### 7. Logging In as Admin

1. If currently logged in as another account:
   - Use the app’s logout option (from user profile/more menu), or
   - Clear app data / reinstall the app.
2. Launch the app.
3. On the **Login screen**:
   - Enter your **admin email** (e.g., `L1F23ABCD1234@ucp.edu.pk`).
   - Enter your **password**.
   - Tap **Login**.
4. Flow:
   - `LoginActivity` validates and logs you in.
   - It fetches your `User` data (including `role`) and stores it in `SessionManager`.
   - It starts `MainActivity`.
   - `MainActivity` checks `sessionManager.isAdmin()`:
     - If **true**: redirects immediately to **AdminActivity**.
     - If **false**: stays in normal user interface.

If you see the normal user home instead of admin screens, verify:

- `role` in DB is `"admin"`.
- You logged in with the correct email/password.
- There is no stale session (try logout or reinstall).

---

### 8. Testing User Module (All Features as Normal User)

#### 8.1 Registration & Login Tests

- Use various cases:
  - Valid email + strong password → should succeed.
  - Invalid email (wrong pattern or domain) → should show invalid email toast.
  - Weak password → weak password toast.
  - Password mismatch → mismatch toast.
  - Wrong credentials on login → error toast from Firebase.

#### 8.2 View Events, Announcements, Gallery

- Once logged in as a normal user (`role = user`):
  - Use **bottom navigation** in `MainActivity`:
    - **Home** (`HomeFragment`): shows upcoming and past events.
    - **Events** (`EventsFragment`): full events list.
    - **Announcements** (`AnnouncementsFragment`): announcements list.
    - **Gallery** (`GalleryFragment`): event images/videos in a grid.
  - Verify:
    - Upcoming events appear above past events.
    - Clicking items (if supported) opens details.
    - Gallery items open `MediaViewerActivity` in full-screen.

#### 8.3 View Society Hierarchy and Member Profiles

- Open the **Hierarchy** section (`HierarchyFragment`).
- Confirm:
  - The hierarchy list (President, VP, etc.) appears.
  - Member details (name, role, contact, description) show correctly.

#### 8.4 Submit Suggestions and Feedback

- Go to the **Feedback** screen (`FeedbackFragment`).
- Enter feedback/suggestion text.
- Submit.
- Confirm:
  - Toast on success or error.
  - Entry appears under `Feedback` node in Realtime Database.

#### 8.5 Apply for Volunteer/Positions

- Open **Volunteer Application** (`VolunteerApplicationFragment`).
- Fill required fields (position, rationale, etc.).
- Submit.
- Confirm:
  - New entry under `Applications` in Realtime Database.
  - Status should be `"pending"` initially.

#### 8.6 Naat Background Player

- In **HomeFragment**, use the button to **start Naat playback**.
- Ensure the Naat URL in code is a real, accessible audio URL.
- Confirm:
  - `NaatService` starts as a foreground service.
  - A notification with playback controls appears.
  - Audio continues when navigating within the app or when the app goes to background.
  - Notification controls can pause/stop playback.

---

### 9. Testing Admin Module (AdminActivity and Admin Fragments)

Log in using the account whose role is `"admin"`.

#### 9.1 Admin Dashboard

- On entering **AdminActivity**, the default is `AdminDashboardFragment`.
- Confirm that:
  - It loads without access errors.
  - It shows links or navigation to other admin sections (events, hierarchy, feedback, applications).

#### 9.2 Create, Update, Delete Events

- Go to **Admin Events** (`AdminEventsFragment`).
- Create an event:
  - Tap the **Add** button (or FAB).
  - Enter event title, description, date/time, and choose status (upcoming/past).
  - Save.
- Confirm:
  - Event appears in `Events` node in Realtime Database.
  - Normal users see this event in `EventsFragment` and `HomeFragment`, ordered correctly.
- Test editing and deleting:
  - Use adapter controls (edit/delete).
  - Confirm changes are reflected both in DB and UI.

#### 9.3 Manage Hierarchy and Members

- Go to **Admin Hierarchy** (`AdminHierarchyFragment`).
- Add a member:
  - Use the **Add Member** dialog (`dialog_member.xml`).
  - Enter name, role, contact, and description.
  - Save.
- Confirm:
  - New member appears under `Hierarchy` in Realtime Database.
  - Users see updated hierarchy in `HierarchyFragment`.
- Edit/delete member entries and verify changes.

#### 9.4 View User Suggestions

- Navigate to **Admin Feedback** (`AdminFeedbackFragment`).
- Confirm:
  - All feedback/suggestions submitted by users are listed.
  - New feedback from the user side appears here.
  - Error conditions show appropriate Toast messages.

#### 9.5 Approve/Reject Volunteer Applications

- Open **Admin Applications** (`AdminApplicationsFragment`).
- For each pending application (`status = "pending"`):
  - Use **Approve** or **Reject** buttons (in `ApplicationAdapter`).
- Confirm:
  - Status in `Applications` node becomes `"approved"` or `"rejected"`.
  - User-side views (if implemented) reflect new status.

#### 9.6 Admin Logout and Access Control

- From **AdminActivity**, use logout (calls `SessionManager.logout()` and redirects to `LoginActivity`).
- Verify:
  - After logout, you cannot access admin screens directly.
  - Logging in as:
    - Admin → lands in Admin UI.
    - Normal user → lands in user `MainActivity` and is blocked from admin screens (`AdminActivity` checks `sessionManager.isAdmin()` and redirects on failure).

---

### 10. Offline and Sync Testing (SQLite)

- While **online**:
  - As admin, create events, announcements, and hierarchy entries.
  - In **HomeFragment**, use the **Sync** button (if visible) to sync Firebase data to local SQLite via `SyncService`.
- Turn **off** internet on the device/emulator.
- Restart the app:
  - Confirm events/announcements/hierarchy still load from the local SQLite database.
- Turn internet back on:
  - Trigger sync again and verify remote changes propagate to local storage.

---

### 11. Push Notifications (FCM)

- Client side is prepared via `NotificationService` for Firebase Cloud Messaging.
- In Firebase console:
  - Go to **Cloud Messaging**.
  - Create and send a **test notification** targeting your app.
- Confirm on the device:
  - Notification is shown (foreground/background behavior depending on implementation).
  - Tapping the notification opens the app as expected.

---

You can use this file as a checklist when testing the full IGC application, including **admin registration via role change**, user features, admin features, offline support, media, and notifications.

