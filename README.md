# Cache Storage Management: Implementation Guide

**Course:** Software Development for Portable Devices (CS 10)  
**Topic:** Working with the File System  
 

---

## 📖 Overview
This repository provides a practical demonstration of **Cache Storage** in Android. Cache storage is a specialized directory within an application's private storage used for temporary data that can be recreated if deleted. It is an essential tool for optimizing app performance without consuming permanent device storage.

## 🎓 Instructional Objectives
The primary goal of this implementation is to illustrate:
* **Temporary Data Lifecycle:** Utilizing `cacheDir` for non-critical files that can be reclaimed by the Android system under low-storage conditions.
* **Manual vs. Automatic Cleanup:** Differentiating between the system's ability to delete cache and the developer's responsibility to provide manual cleanup options.
* **Resource Responsibility:** Reinforcing the practice of clearing temporary files to maintain device performance and a small storage footprint.

## 🏛️ Project Architecture
The application provides a complete interface for managing temporary files:
1. **Cache Writing:** Writing disposable data to the application's specific cache directory.
2. **Cache Reading:** Retrieving stored data from the temporary directory into the UI.
3. **Cache Deletion:** Using standard file logic to clear temporary storage and reset the data state.

## 🛠️ Usage for Students
Students should analyze the `MainActivity.kt` to observe:
1. The use of `context.cacheDir` for identifying the temporary storage partition.
2. The implementation of manual file deletion to ensure the app is a "good citizen" of device resources.
3. The comparison between temporary cache and permanent internal storage demonstrated in previous modules.

---

**Topic:** Working with the File System  
**Next Session:** CS 11 - Android Databases (SQLite)
