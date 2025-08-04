# Weather-Info-App

# 🌦️ Weather Info App (Java Full Stack)

A lightweight Java web application that provides real-time weather information using the OpenWeatherMap API. Built using JSP, Servlets, and a layered architecture to demonstrate good full stack practices.

---

## 📋 Requirements

- Java JDK 8 or above
- Apache Maven
- Apache Tomcat (v9 or v10 recommended)
- Internet connection (for API access)
- OpenWeatherMap API Key (free signup: https://openweathermap.org/api)

---
---

## 🛠️ Technologies Used

- Java (JDK 8+)
- JSP & Servlets
- Maven
- Apache Tomcat (v9+)
- OpenWeatherMap API
- File I/O (BufferedWriter, FileReader)
- Jackson (for JSON parsing)

---

## 🛠️ Setup Instructions

1. **Clone the repository**

   ```bash
   git clone https://github.com/yourusername/weather-info-app.git
   cd weather-info-app

##📁 Folder Structure

weather-info-app/
├── README.md
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/yourname/weatherapp/
│       │       ├── model/Weather.java
│       │       ├── service/WeatherService.java
│       │       └── controller/WeatherServlet.java
│       └── webapp/
│           ├── index.jsp
│           └── WEB-INF/web.xml
└── target/
    └── weather-info-app.war

#2._Get Your API Key
Sign up at OpenWeatherMap



#3. Insert the API Key
