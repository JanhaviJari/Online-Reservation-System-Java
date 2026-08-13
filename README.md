# 🚆 Online Reservation System

A desktop-based **Online Train Reservation System** developed using **Java Swing, JDBC, and SQLite**. The application provides a user-friendly interface for authentication, train reservation, PNR generation, reservation search, booking history, ticket cancellation, and receipt generation.

## 📌 Project Overview

The Online Reservation System is designed to digitize the basic train ticket reservation workflow through a Java-based desktop application.

The system follows a modular approach where the graphical user interface communicates with the SQLite database through JDBC. Users can authenticate themselves, enter passenger and journey details, book tickets, retrieve reservations using a PNR number, view reservation records, and cancel bookings.

## ✨ Key Features

- 🔐 **User Authentication**
  - Login using username and password
  - Invalid credentials are rejected

- 🎫 **Ticket Reservation**
  - Passenger name
  - Train number
  - Automatic train name retrieval
  - Class selection
  - Journey date
  - Source and destination

- 🔢 **PNR Generation**
  - Automatically generates a unique PNR for successful bookings

- 🔍 **PNR Search**
  - Retrieve complete booking details using a PNR number

- 📋 **Reservation History**
  - Displays stored reservations in a tabular format

- ❌ **Ticket Cancellation**
  - Fetch reservation details
  - Confirmation dialog before cancellation
  - Removes cancelled reservation from the database

- 🧾 **Receipt Generation**
  - Generates a booking receipt containing passenger and journey information

- 📊 **Reservation Counter**
  - Displays the total number of reservations

- ✅ **Input Validation**
  - Required-field validation
  - Numeric train number validation
  - Date format validation
  - Source and destination validation
  - PNR validation

- 🚪 **Logout**
  - Allows users to securely return to the login screen

## 🛠️ Technology Stack

| Technology | Usage |
|------------|-------|
| **Java** | Application development |
| **Java Swing** | Graphical User Interface |
| **JDBC** | Database connectivity |
| **SQLite** | Data persistence |
| **SQL** | Database operations |
| **Eclipse IDE** | Development environment |
| **Git** | Version control |
| **GitHub** | Source code management |

## 🏗️ Application Architecture

The application follows a simple layered structure:

```text
┌──────────────────────────────┐
│       Java Swing GUI         │
│                              │
│ Login │ Reservation │ Search │
│ Cancellation │ History       │
└──────────────┬───────────────┘
               │
               │ JDBC
               ▼
┌──────────────────────────────┐
│       Database Layer         │
│                              │
│        SQLite Database       │
└──────────────────────────────┘
