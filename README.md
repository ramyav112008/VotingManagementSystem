# VOTING MANAGEMENT SYSTEM

## 1. INTERNSHIP DETAILS

Intern ID: CIS725  
Full Name: Ramya V  
No. of Weeks: 4 Weeks  
Project Name: Voting Management System

## 2. PROJECT OVERVIEW

The Voting Management System is a Java-based application designed to simplify and manage the voting process digitally.

The system allows voters to register, log in, view available candidates, cast their votes and view election results.

It provides administrator-controlled candidate management and maintains voting records using Java File Handling.

The application uses text files for permanent data storage without requiring an external database.

## 3. PROJECT SCOPE

The main objective of this project is to develop a simple and efficient voting management application using Java.

The system provides the following functionalities:

- Registering new voters.
- Authenticating voters through login credentials.
- Managing candidate information.
- Displaying available candidates and their party names.
- Allowing registered voters to cast their votes.
- Preventing voters from voting more than once.
- Calculating and displaying election results.
- Maintaining voting activity records.
- Storing application data using file handling.

## 4. TECHNOLOGIES USED

- **Java:** Application development.
- **Object-Oriented Programming:** Organising voter and candidate information.
- **ArrayList:** Managing voter and candidate records.
- **File Handling:** Storing and retrieving application data.
- **SHA-256 Hashing:** Hashing voter passwords.
- **Exception Handling:** Managing invalid inputs and file-related errors.
- **Visual Studio Code:** Writing and executing Java programs.

## 5. FEATURES OF THE PROJECT

### 5.1 Voter Registration

- Allows new voters to register.
- Accepts unique usernames and passwords.
- Checks for duplicate usernames.
- Stores registered voter information.

### 5.2 Voter Authentication

- Allows registered voters to log in.
- Verifies usernames and password hashes.
- Prevents unauthorised access to voting options.

### 5.3 Candidate Management

- Provides administrator access through a password.
- Allows the administrator to add candidates.
- Stores candidate names and party names.
- Maintains candidate information.

### 5.4 View Candidates

- Displays all available candidates.
- Shows candidate IDs and names.
- Displays their respective party names.

### 5.5 Vote Casting

- Allows authenticated voters to select a candidate.
- Records the selected candidate's ID.
- Prevents a registered voter from voting more than once.
- Updates the voter's voting status.

### 5.6 Election Results

- Calculates the total votes received by each candidate.
- Displays candidate names and their vote counts.
- Provides an organised election result summary.

### 5.7 Audit Logging

- Records important activities performed in the application.
- Maintains voting activity records.
- Stores relevant information in a separate log file.

### 5.8 Permanent Data Storage

The application automatically creates and manages the following text files:

- `voters.txt` – Stores voter account information.
- `candidates.txt` – Stores candidate details.
- `votes.txt` – Maintains voting records.
- `audit_logs.txt` – Records important system activities.

Previously saved information can be retrieved when the application is restarted.

## 6. VOTING PROCESS

The application follows these steps:

1. A new voter registers with a username and password.
2. The registered voter logs into the application.
3. The voter views the available candidates.
4. The voter selects a candidate.
5. The system records the vote.
6. The system updates the voter's voting status.
7. Election results can be viewed through the main menu.

## 7. HOW TO RUN THE PROJECT

1. Install the Java Development Kit (JDK).
2. Open Visual Studio Code.
3. Open the `voting_management_system` project folder.
4. Open `VotingManagementSystem.java`.
5. Open the integrated terminal.
6. Compile the program:

   `javac VotingManagementSystem.java`

7. Run the application:

   `java VotingManagementSystem`

8. Select the required option from the main menu.
9. Follow the instructions displayed in the terminal.

## 8. SOURCE CODE

The main source code is available in:

`VotingManagementSystem.java`

The application generates the required text files automatically when executed.

## 9. OUTPUT AND SCREENSHOTS

Screenshots of the application and its outputs can be included in this repository to demonstrate the working of the system.

The screenshots may include:

- Main menu.
- Voter registration.
- Voter login.
- Candidate management.
- Candidate list.
- Vote casting.
- Election results.

## 10. CONCLUSION

The Voting Management System provides a simple and organised approach to managing a digital voting process.

This project demonstrates the practical application of Java programming concepts such as classes, objects, methods, ArrayList, exception handling, file handling and password hashing.

It also provides practical experience in developing a menu-driven application, managing voter information, maintaining candidate records and calculating election results.

The project was developed as an educational demonstration and is not intended for conducting real-world elections.

---

**Project:** Voting Management System

**Programming Language:** Java

**Development Environment:** Visual Studio Code

**Data Storage:** Java File Handling 

**output and screenshots:**


**program execution:**


 <img width="954" height="545" alt="programexecution" src="https://github.com/user-attachments/assets/030b3198-5a3f-4b7d-9c34-f3c84375fe08" />






**voter registration:**



<img width="505" height="545" alt="program output1" src="https://github.com/user-attachments/assets/298e735b-7337-4481-b7a2-0857b202f268" />  




**voter login:**




<img width="489" height="539" alt="program output2" src="https://github.com/user-attachments/assets/31d90705-ab66-424d-abaf-93e91cb16403" />




**admin login:**



<img width="485" height="431" alt="program output3" src="https://github.com/user-attachments/assets/b1007aef-a774-4dbe-a05e-d731fe51ab75" />




**candidate list:**




<img width="493" height="421" alt="program output 4" src="https://github.com/user-attachments/assets/deec8a78-239b-45d9-8ece-f257784839d2" />




**vote casting:**



<img width="472" height="551" alt="program output5" src="https://github.com/user-attachments/assets/722f8248-e735-43fd-9823-b17d4142c446" />




**election result:**


<img width="484" height="548" alt="program output6" src="https://github.com/user-attachments/assets/77a50dbe-87f0-4c5d-b845-b243e5423443" />






