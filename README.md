# Smart Traffic Controller – Backend

A Spring Boot-based backend application for managing a two-road traffic intersection with automatic signal control, pedestrian crossing requests, and emergency vehicle priority.

## Features

- Automatic traffic signal management for two roads.
- Sequential green, yellow, and all-red signals.
- Pedestrian crossing request handling.
- Emergency override with highest priority.
- Real-time traffic status through REST APIs.
- Automatic signal transitions using Spring Scheduling.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Maven
- REST APIs
- JSON

## Traffic Signal Sequence

The normal traffic cycle follows:

1. Road A – Green
2. Road A – Yellow
3. Both Roads – Red
4. Road B – Green
5. Road B – Yellow
6. Both Roads – Red
7. Cycle repeats

## API Endpoints

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/traffic/status` | Retrieve current traffic status |
| POST | `/api/traffic/pedestrian` | Request pedestrian crossing |
| POST | `/api/traffic/emergency?active=true` | Activate emergency mode |
| POST | `/api/traffic/emergency?active=false` | Deactivate emergency mode |

## Project Structure

```text
src/main/java/com/example/
├── Main.java
├── controller/
│   ├── SampleController.java
│   └── TrafficController.java
├── model/
│   ├── TrafficSignal.java
│   ├── TrafficState.java
│   └── TrafficStatus.java
└── service/
    ├── TrafficControllerService.java
    └── TrafficScheduler.java
```

## How to Run

**Prerequisites:** Java 21 and Maven.

1. Clone the repository:

```bash
git clone https://github.com/Bhanu-1001/smart-traffic-controller-backend.git
```

2. Navigate into the project:

```bash
cd smart-traffic-controller-backend
```

3. Run the application:

```bash
./mvnw spring-boot:run
```

For Windows:

```bash
mvnw.cmd spring-boot:run
```

4. Access the traffic status API:

```text
http://localhost:8080/api/traffic/status
```

## Frontend Repository

The frontend dashboard is maintained separately:

[Smart Traffic Controller – Frontend](https://github.com/Bhanu-1001/smart-traffic-controller-frontend)

For local integration, place the frontend `index.html` inside `src/main/resources/static/` and start the backend application.

## Testing

The following functionalities have been tested:

- Automatic traffic signal transitions.
- Pedestrian crossing requests.
- Emergency override activation and release.
- Safe all-red operation.
- Frontend and backend API communication.

## Project Information

This is an academic software-based traffic control simulation. It is not connected to actual road traffic infrastructure.

## Author

**Bhanu**
