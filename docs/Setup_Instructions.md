# Java Development Kit (JDK) Setup Instructions

## Prerequisites

- Windows 10/11 operating system
- Administrator privileges for installation
- Internet connection for downloading JDK

## Step 1: Download JDK

1. Open your web browser and navigate to the official Oracle JDK download page:
   `https://www.oracle.com/java/technologies/downloads/`
2. Scroll down to find the latest LTS (Long Term Support) version of JDK (currently JDK 17 or 21)
3. Click on the "Windows" tab under the JDK download section
4. Accept the Oracle Technology Network License Agreement
5. Click the download link for "Windows x64 Installer" (jdk-XX_windows-x64_bin.exe)

## Step 2: Install JDK

1. Locate the downloaded JDK installer file (e.g., jdk-17_windows-x64_bin.exe)
2. Right-click the installer and select "Run as administrator"
3. If prompted by User Account Control, click "Yes"
4. The JDK installer will open. Click "Next" to continue
5. Choose the installation directory or keep the default. Click "Next"
6. Wait for the installation to complete
7. Click "Close" when installation finishes

## Step 3: Verify Installation

1. Open a new Command Prompt window (important: use a new window to load environment variables)
2. Type the following commands and press Enter after each:
   `cmd java -version `
   Expected output:
   `java version "17.0.6" 2023-01-17 LTS Java(TM) SE Runtime Environment (build 17.0.6+9-LTS-190) Java HotSpot(TM) 64-Bit Server VM (build 17.0.6+9-LTS-190, mixed mode, sharing)`
   `cmd javac -version `
   Expected output:
   `javac 17.0.6`

## Step 4: Set Up Development Environment

### Configure IDE (Optional but Recommended)

#### For IntelliJ IDEA:

1. Open IntelliJ IDEA
2. Go to File ? Project Structure ? Project SDK
3. Click the "+" button and select "Add JDK"
4. Navigate to your JDK installation directory (e.g., C:\Program Files\Java\jdk-17)
5. Click "OK"

## Step 6: Test Compilation and Execution

1. Create a simple test Java file:
   `java public class HelloWorld { public static void main(String[] args) { System.out.println("Hello, World!"); } } `
2. Save it as HelloWorld.java
3. Open Command Prompt in the same directory
4. Compile the program:
   `cmd javac HelloWorld.java `
5. Run the program:
   `cmd java HelloWorld `
   Expected output:
   `Hello, World!`
