# IT Club Management System

## Domain description
A university IT club. Members belong to one of three directions
(**Programming**, **WebDeveloper**, **Cybersecurity**), are placed in groups,
take part in club projects, and new students send join requests that the admin
processes by priority (seniors first).

**OOP model**
- `ClubMember` (abstract) -> `Programming`, `WebDeveloper`, `Cybersecurity` (inheritance + polymorphism: `learnSkill()`, `doProject()`)
- Interfaces `ProjectWork`, `Codingable`
- `ClubGroup` 1:N `ClubMember` (aggregation)
- `ClubMember` N:M `ClubProject` (table `member_project`)
- `ClubProject` *-- `ProjectPlan` (composition)
- `equals()`, `hashCode()`, `toString()` in every entity; `Comparators` for sorting
- `MemberFactory` creates the right subclass (Factory)

**Architecture:** Controller -> Service -> Repository (interface) -> JdbcTemplate -> H2.
Constructor injection everywhere. Custom exceptions: `NotFoundException`, `ValidationException`
handled by `GlobalExceptionHandler`.

**Business rules:** unique member code, join date not in the future, cannot join an expired
project, cannot join the same project twice, seniors (course >= 3) get higher request priority.

## Tech
Java 25, Spring Boot 4, Spring JDBC (JdbcTemplate), H2, Thymeleaf, Bean Validation

## Build and run
```
mvn spring-boot:run
```
Open http://localhost:8080 (H2 console: http://localhost:8080/h2-console, JDBC URL `jdbc:h2:mem:clubDB`, user `sa`, empty password).

## Endpoints
**Customer**
| Method | URL | Description |
|---|---|---|
| GET | `/` | Home |
| GET | `/projects` | Project list |
| GET | `/projects/{id}` | Project details and participants |
| POST | `/projects/{id}/join` | Join a project with member code |
| GET/POST | `/apply` | Send a join request |

**Admin**
| Method | URL | Description |
|---|---|---|
| GET | `/admin/members` | List, filter (`?department=`), sort (`?sort=name/course/dept`), statistics |
| GET/POST | `/admin/members/new`, `/admin/members` | Create member |
| GET/POST | `/admin/members/{id}/edit`, `/admin/members/{id}` | Update member |
| POST | `/admin/members/{id}/delete` | Delete member |
| GET | `/admin/projects` | Project list |
| GET/POST | `/admin/projects/new`, `/admin/projects` | Create project |
| GET/POST | `/admin/projects/{id}/edit`, `/admin/projects/{id}` | Update project |
| POST | `/admin/projects/{id}/delete` | Delete project |
| GET | `/admin/requests` | Join requests |
| POST | `/admin/requests/process` | Process next N requests by priority |
| POST | `/admin/requests/{id}/accept` / `reject` | Accept or reject |

## Database
`schema.sql` (tables) and `data.sql` (seed data) are loaded automatically at startup.

## Repository
GitHub: <paste your link here>  GitHub: https://github.com/samiluranov24-coder/it-club
