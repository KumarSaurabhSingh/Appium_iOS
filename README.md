# Appium iOS – First Automation Script 🚀

This repository contains my **very first Appium automation script for iOS**, written in **Java**.  
It demonstrates how to set up **desired capabilities** and launch an app on the iOS simulator using Appium.

---

## 📌 What’s Inside
- Java + Appium project setup
- Desired capabilities for iOS (device name, platform version, automation engine, app path)
- Sample script to launch an iOS app
- Explanation of exceptions (`MalformedURLException`, `InterruptedException`)

---

## ⚙️ Prerequisites
Before running this project, make sure you have:
- **macOS** with Xcode installed
- **Java JDK (11 or higher)**
- **Maven** (for dependency management)
- **Appium server** (installed globally via npm)
- **Appium Inspector** (for locating elements)
- iOS Simulator (configured via Xcode)
- An `.app` file (iOS application build to test)

---

## 🚀 How to Run
1. **Clone this repo**  
   ```bash
   git clone https://github.com/KumarSaurabhSingh/Appium_iOS.git
   cd Appium_iOS

2. **Start the Appium server**  
   ```bash
   appium

3. **Open iOS Simulator**  
   - Launch from Xcode or use:  
   ```bash
   xcrun simctl list devices
   xcrun simctl boot "iPhone 12"


4. **Run the test script**  
   - Open the project in your IDE (**IntelliJ / VS Code / Eclipse**)  
   - Execute the code  

