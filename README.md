# Smart Home System (Java / Maven)

Demonstrates:
- Observer pattern: SmartHomeHub (subject) notifies devices (observers).
- Factory Method: DeviceFactory creates different device types.
- Proxy pattern: DeviceProxy controls access and logs commands to devices.

Features:
- Initialize devices (light, thermostat, door lock).
- Turn devices on/off, set thermostat temperature.
- Schedule tasks and triggers (e.g., turn off light when temperature > threshold).
- Add/remove devices dynamically.

How to build:
mvn -q -DskipTests package
java -cp target/smart-home-system-1.0-SNAPSHOT.jar com.example.smarthome.App

The `App` class shows sample usage including schedules and triggers.
