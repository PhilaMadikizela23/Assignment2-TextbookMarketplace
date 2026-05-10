# EduMarket

EduMarket is an Android application that allows students to buy and sell second-hand textbooks. The app provides a simple marketplace where users can add book listings, search for books, and view detailed information about each listing.

---

## 📱 Features

* **Home Screen** – Displays available textbook listings.
* **Add Book Listing** – Users can add a new textbook for sale.
* **Search Books** – Search for textbooks by title or author.
* **Book Details** – View price, condition, and description of a selected book.
* **My Listings** – Shows books added by the current user.
* **Settings** – Basic application settings screen.
* **Bottom Navigation** – Easy movement between main sections of the app.

---

## 🛠️ Technologies Used

* **Java**
* **Android Studio**
* **Android SDK (Min SDK 24)**
* **Gradle (Kotlin DSL)**
* **RecyclerView**
* **Material Design Components**

---

## 📂 Project Structure

```text
EduMarket/
├── app/
│   ├── src/main/java/com/example/edumarket/
│   │   ├── MainActivity.java
│   │   ├── activities/
│   │   │   ├── AddBookActivity.java
│   │   │   ├── BookAdapter.java
│   │   │   ├── BookDetailActivity.java
│   │   │   ├── MyListingsActivity.java
│   │   │   ├── SearchActivity.java
│   │   │   └── SettingsActivity.java
│   │   ├── models/
│   │   │   └── Book.java
│   │   └── utils/
│   │       └── BookRepository.java
│   └── src/main/res/
│       ├── layout/
│       ├── drawable/
│       ├── menu/
│       └── values/
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

* urlAndroid Studio[https://developer.android.com/studio](https://developer.android.com/studio)
* Java 11 or higher
* Android Emulator or physical Android device

### Installation

1. Clone the repository:

```bash
git clone https://github.com/PhilaMadikizela23/Assignment2-TextbookMarketplace.git
```

2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Click **Run** to build and launch the app.

---

## ▶️ How to Use

1. Launch the app.
2. Browse the available textbook listings.
3. Tap **Add** to create a new listing.
4. Use **Search** to find specific textbooks.
5. Open a book to view more details.
6. Check **My Listings** to see your posted books.

---

## 📊 Use Case

EduMarket helps students save money by purchasing affordable second-hand textbooks while giving other students a way to sell books they no longer need.

---

## 🧩 Main Classes

| Class                | Description                                     |
| -------------------- | ----------------------------------------------- |
| `MainActivity`       | Displays the home screen and navigation         |
| `Book`               | Model class representing a textbook             |
| `BookRepository`     | Stores and manages book data                    |
| `BookAdapter`        | Binds book data to a RecyclerView               |
| `AddBookActivity`    | Handles creation of new listings                |
| `SearchActivity`     | Provides search functionality                   |
| `BookDetailActivity` | Displays full information about a selected book |
| `MyListingsActivity` | Shows books posted by the user                  |
| `SettingsActivity`   | Application settings screen                     |

---

## 🔮 Future Improvements

* User authentication
* Cloud database integration (e.g. urlFirebase[https://firebase.google.com](https://firebase.google.com))
* In-app messaging between buyers and sellers
* Image upload for book covers
* Favorites and wishlist functionality

---

## 👨‍💻 Authors

Developed as a student project for a Mobile Application Development course.

* Phila Madikizela – 202310277
* Njabulo Zondi – 224051280
* Elethu Mtyhaleka – 223022436
* Liyabona April – 202336859
* Asandiswa Maqam – 202380924
* Yonela Makaula – 202365204

---

## 📄 License

This project is for educational purposes.
