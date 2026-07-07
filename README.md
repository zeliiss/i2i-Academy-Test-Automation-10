# Test Automation Project

This project was created for my summer internship at i2i Systems. It includes basic UI, API, and performance testing automation.

## Project Features

- **UI Testing:** Automated a website login process using Selenium WebDriver.
- **API Testing:** Sent GET and POST requests to a server and checked the responses using REST Assured.
- **Performance Testing:** Started a local Nginx web server with Docker and sent 1000 requests with 100 users using Apache JMeter.

## Technologies Used

- Java & Maven
- Selenium WebDriver
- REST Assured
- Docker & Nginx
- Apache JMeter

## How to Run the Project

**1. Running UI and API Tests:**
Open the terminal and type:
`mvn test`

**2. Starting the Test Server:**
To start the local Nginx server for performance testing, run:
`docker run --name i2i-nginx-server -p 8080:80 -d nginx`

**3. Running the Performance Test:**
- Open Apache JMeter.
- Open the `nginx-test.jmx` file.
- Click the start button to see the test results.
