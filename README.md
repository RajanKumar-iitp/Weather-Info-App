# Weather-Info-App

# 🌦️ Weather Info App (Java Full Stack)

A lightweight Java web application that provides real-time weather information using the OpenWeatherMap API. Built using JSP, Servlets, and a layered architecture to demonstrate good full stack practices.

---
## 📌 Features
✅ Get real-time weather info by entering any city name.
✅ Uses layered architecture: Model → Service → Controller → UI.
✅ Saves all search logs to a local text file (search_log.txt).
✅ Simple, clean JSP front-end.
✅ Built using Maven and deployable on Apache Tomcat.

---

## 📋 Requirements

- Java JDK 8 or above
- Apache Maven
- Apache Tomcat (v9 or v10 recommended)
- Internet connection (for API access)
- OpenWeatherMap API Key (free signup: https://openweathermap.org/api)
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

## 📁 Folder Structure
```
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
```
---

## ⚙️ How to Run the Project

### 1. Prerequisites

- Java JDK 8 or above
- Apache Tomcat 9+
- Maven installed and configured
- Internet connection (for API access)

### 2. Clone the Repository

```bash
git clone https://github.com/your-username/weather-info-app.git
cd weather-info-app
```

### 3. API Key Configuration
- Go to OpenWeatherMap

- Sign up and generate your API key

- Open src/main/java/com/yourname/weatherapp/service/WeatherService.java

Replace the line:
```private static final String API_KEY = "YOUR_API_KEY_HERE"; ```

with your actual API key:```
private static final String API_KEY = "your_api_key_here";```

### 4. Build the Project 
``` mvn clean install ```

### 5. Deploy on Tomcat
. Copy ```target/weather-info-app.war``` to the ```webapps/``` folder of Tomcat

. Start Tomcat

. Open browser and go to: ```
http://localhost:8080/weather-info-app/ ```

## 🧪 Sample Output
Input: Mumbai
Output: Temperature: 30.5°C — Condition: Haze

## 📝 Log File
Each user search is saved in search_log.txt automatically.

Example Log Entry:
``` Search for Mumbai at Mon Aug 04 14:30:10 IST 2025 ```

## 🧾 Maven Dependencies
```
<dependencies>
  <dependency>
    <groupId>javax.servlet</groupId>
    <artifactId>javax.servlet-api</artifactId>
    <version>4.0.1</version>
    <scope>provided</scope>
  </dependency>
  <dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.13.0</version>
  </dependency>
</dependencies>
 
```


