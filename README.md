
# 🚗 Smart Car Supervision Project

## 📌 Objective
This project implements a **smart supervision system** for vehicles, allowing users to monitor their car’s safety status in real time through an **Android application** connected to IoT sensors and a **Spring Boot + MySQL backend**.

---

## ⚙️ System Components

### 1. IoT Sensors & Actuators (ESP32/Arduino)
- **Ultrasonic sensors (front & rear)** → facilitate parking and help avoid collisions with other cars.  
- **Rain sensor** → detects rain and automatically activates the **wiper (servo motor)**.  
- **MQ2 smoke sensor** → monitors smoke near the engine; if smoke is detected, a **notification is generated in the app** to alert the driver.  

### 2. Backend (Spring Boot + MySQL)
- **REST APIs** for user management and sensor data transfer.  
- **Secure authentication** with BCrypt.  
- **MySQL database** stores user accounts and sensor readings.  

### 3. Android Application
- **Signup & Signin** → user authentication.  
- **Supervision dashboard** → displays:  
  - Distance to obstacles (for parking & collision avoidance).  
  - Rain detection & wiper activation status.  
  - Smoke detection alerts (driver notifications).  

---

## 🔄 Workflow
1. Sensors collect data from the car environment.  
2. ESP32 sends readings via HTTP to the backend.  
3. Backend stores data in MySQL and makes it available to the app.  
4. The Android app authenticates the user and shows a **real-time supervision board** with alerts when necessary.  

---

## 🌟 Key Features
- Real-time smoke detection with driver alerts. 
- Parking assistance and collision avoidance with ultrasonic sensors.  
- Automatic wiper activation via rain sensor.   
- Secure login and supervision through the Android app.  
- Data storage and management with Spring Boot + MySQL.  

---

## 👩‍💻 Author
**Eya Zaoui**  

💼 AI & Software Engineer | Passionate about Machine Learning, Expert Systems, and Optimization Algorithms  
📧 Email: [zaouieya2@gmail.com](mailto:zaouieya2@gmail.com)  
🔗 LinkedIn: [linkedin.com/in/eya-zaoui](https://www.linkedin.com/in/eya-zaoui)  
