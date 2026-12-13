# CAMSEN – Smart Security (JavaFX)

## Run
Requires JDK 17+ and Maven.

    mvn javafx:run

## Demo accounts
| Role  | Email             | Password |
|-------|-------------------|----------|
| Admin | admin@camsen.com  | admin123 |
| User  | user@camsen.com   | user123  |

(The "User" sidebar item is disabled for standard users.)

## OOP concepts used
- Encapsulation: private fields, hashed passwords (User, Device)
- Abstraction: abstract User, Device, BaseView, DeviceRow
- Inheritance: AdminUser/StandardUser, Camera/PersonalizedControl, StatusRow/SwitchRow, Sidebar extends VBox
- Polymorphism: Role permissions, Device.describe(), DeviceRow.createControl()
- Interfaces: Controllable, AuthService, VitalsService, View
- Composition: Room has a Camera, DashboardView composes components
- Design patterns: Singleton (SceneManager, SessionManager), Observer (JavaFX properties), Template Method (BaseView), Dependency Injection
- Custom exception: AuthenticationException

## Open in VS Code
1. Extract camsen.zip
2. VS Code -> File -> Open Folder -> select the "camsen" folder
3. Install the suggested "Extension Pack for Java" when prompted
4. Open a terminal and run: mvn javafx:run
