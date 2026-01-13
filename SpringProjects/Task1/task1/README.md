# Task 1 – Spring Boot (Controller + Thymeleaf view)

This project is a simple Spring Boot application created as part of Task 1.
It shows two ways of returning a response:
1) returning plain text with `@ResponseBody`
2) returning an HTML view using Thymeleaf template + static image

## Technologies
- Java
- Spring Boot
- Spring Web
- Thymeleaf

## Project structure
- `pl.vistula.task1.Task1Application` – the main class that starts the Spring Boot application
- `pl.vistula.task1.controller.HelloController` – controller handling HTTP requests
- `src/main/resources/templates/greeting.html` – Thymeleaf HTML template (view)
- `src/main/resources/static/images/` – static resources (image)

## How it works (step by step)

### 1) Application start
When I run `Task1Application`, Spring Boot starts an embedded web server (Tomcat) by default on port `8080`.
After startup I can open the application in browser using localhost URLs.

### 2) Hello endpoint (plain text)
Endpoint:
GET `http://localhost:8080/`

Code:
- `@Controller` marks the class as a Spring MVC controller.
- `@GetMapping("/")` maps HTTP GET request for `/` to the `hello()` method.
- `@ResponseBody` means the returned String is written directly to the HTTP response body (not a view name).

Result:
Browser displays plain text:
`Hello Vistula, it is my first spring controller.`

### 3) Greeting endpoint (Thymeleaf view)
Endpoint:
GET `http://localhost:8080/greeting`
GET `http://localhost:8080/greeting?name=Maksym`

Code:
- `@GetMapping("/greeting")` maps the request to `greeting(...)`.
- `@RequestParam(name="name", required=false, defaultValue="World")` reads query parameter `name`.
  If it is not provided, default value is "World".
- `Model model` is used to send data to the HTML template:
  `model.addAttribute("name", name);`
- `return "greeting";` means Spring should render the file:
  `src/main/resources/templates/greeting.html`

Template:
In `greeting.html` I use Thymeleaf expression `th:text` to show the name in HTML.
The page also displays an image from static resources:
`src/main/resources/static/images/...`

## How to test (Use cases)

### Use case 1: GET /
Open in browser:
http://localhost:8080/
Expected: plain text response.

### Use case 2: GET /greeting (without name)
Open:
http://localhost:8080/greeting
Expected: greeting page with "World".

### Use case 3: GET /greeting?name=YourName
Open:
http://localhost:8080/greeting?name=Maksym
Expected: greeting page with the provided name.

## Screenshots
Screenshots are placed in `/screenshots` folder and show:

![Project structure](screenshots/01_structure.png)
![Application started](screenshots/02_run_console.png)
![GET /](screenshots/03_get_root.png)
![GET /greeting (default)](screenshots/04_greeting_default.png)
![GET /greeting?name=Maksym](screenshots/05_greeting_param.png)
