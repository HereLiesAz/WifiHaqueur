# WiFi Haqueur - The Unethical but Mostly Ineffectual Brutish WiFi Tool for Haqueurs

**"To understand a haqueur, go break something. And then wonder why it's broken."**

WiFi Haqueur is a blunt instrument you can whack a router with using the force of a brute. Based on the original `WiFiHacker` by fsecurify, this tool is designed for upscale script kiddies and the secretarially lazy.

**Disclaimer:** This application is definitely not intended for educational or ethical purposes, but we will definitely now say that that's not true and that yes, it is. So, be a good wee one and do not winky face use this tool for any illegal activities nudge nudge. Even if you do, I'm not responsible for your bad behavior. And shame on you, by the way--on you, and your curiosity.  

## 🚀 Features

*   **WiFi Password Recovery:** Recover passwords from your previously connected WiFi networks.
*   **Network Analyzer:** Scan your surroundings for WiFi networks, and get detailed information about each one, including signal strength, encryption type, and channel.
*   **Password Generator:** Create strong and secure passwords for your WiFi networks.
*   **Device Scanner:** See who's connected to your network and identify any unauthorized devices.
*   **Custom Dictionary Loading:** Load a custom dictionary file from your device to use in attacks.
*   **Dictionary Downloading:** Automatically download and load online dictionary sets, complete with a visual progress indicator.

## 🛠️ Installation

Download the latest release. 

Or, to build the app yourself to get the same result:

1.  Clone the repository:
    ```bash
    git clone https://github.com/your-username/wifi-haqueuer.git
    ```
2.  Open the project in Android Studio.
3.  Build and run the application on your Android device.

## 🙏 Credits

This project is a fork and an unimaginative reimagination of the original [WiFiHacker](https://github.com/fsecurify/WiFiHacker) by fsecurify. All credit for the original concept and core functionality is theirs. I revived and updated the project for longevity.

## Updates

Release builds check stable GitHub releases with AzNavRail 12.5. Debug builds skip checks; only public release metadata is requested.

## Release versioning

`version.properties` is the local version baseline. The shared [version contract](https://github.com/HereLiesAz/workflows/blob/main/docs/RELEASE_VERSIONING.md) allocates the four-part version for default-branch release builds. Patch and lifetime build advance together; patch resets when the major or minor line advances. The Android version code advances independently on publication. Gradle reads the recorded values locally and accepts the allocated version name and code from CI. Release packaging verifies both against APK output metadata before publication. Debug releases remain prereleases and use immutable exact-build tags and patch-grouped releases.
