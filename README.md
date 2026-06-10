# EventMate — Back-End Server 🗓️

The back-end server for **EventMate**, a mobile app to organize events and plans with friends. Built as a Java web application deployed on Apache Tomcat.

## About

This server handles the core business logic and data management for the EventMate platform. It exposes endpoints consumed by the [EventMate Android app](https://github.com/alaammari69/event-mate), managing events, users, and related operations.

## Tech Stack

- **Language:** Java 21
- **Server:** Apache Tomcat 9.0
- **IDE:** Eclipse (Dynamic Web Project)
- **Build Output:** `build/classes`

## Project Structure

```
event-mate-back-end-server/
├── src/main/java/     # Java source files (servlets, models, DAOs, etc.)
├── webapp/            # Web resources (web.xml, JSPs, static files)
├── build/classes/     # Compiled class files
├── .classpath         # Eclipse classpath configuration
└── .project           # Eclipse project configuration
```

## Getting Started

### Prerequisites

- Java JDK 21
- Apache Tomcat 9.0
- Eclipse IDE for Enterprise Java Developers (or any Java IDE)

### Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/alaammari69/event-mate-back-end-server-.git
   ```

2. Import the project into Eclipse:
   - Open Eclipse → **File → Import → Existing Projects into Workspace**
   - Select the cloned folder and click **Finish**

3. Configure the Tomcat server in Eclipse:
   - Go to **Window → Preferences → Server → Runtime Environments**
   - Add your Apache Tomcat 9.0 installation

4. Run the project:
   - Right-click the project → **Run As → Run on Server**
   - Select your configured Tomcat instance

### Manual Deployment

Alternatively, build and deploy the WAR file manually:

```bash
# Compile the project
javac -cp <tomcat-lib-path>/servlet-api.jar -d build/classes src/main/java/**/*.java

# Deploy to Tomcat webapps directory
cp -r webapp/ <tomcat-home>/webapps/event-mate/
```

## Related Projects

- [EventMate Android App](https://github.com/alaammari69/event-mate) — The mobile front-end that consumes this server.

## License

This project is open source. See the repository for details.
