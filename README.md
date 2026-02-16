## <p align="center">URL Shortener Microservice</p>

URL Shortener is a backend microservice built using **Spring Boot and Kotlin** that generates short URLs and redirects users to the original destination using **HTTP 302**.  
It demonstrates RESTful API design, layered architecture, and database persistence. 



### Features ✅

- [x] Generate unique short URLs for long links.
- [x] Redirect users using HTTP 302 response.
- [x] Persist URL mappings using Spring Data JPA.
- [x] H2 in-memory database integration.
- [x] Clean Controller–Service–Repository architecture.



### Tech Stack 🛠️

`Kotlin` | `Spring Boot 3` | `Spring Web Spring Data JPA` | `H2 Database` | `Gradle`

---

### How to Run Locally 🏃‍♀️

1. Prerequisites
       
    `Java 17+` 

2. Clone Repository
       
      ```bash
      git clone https://github.com/sanskrutihere/url-shortener-microservice.git
      cd url-shortener-microservice
      ```
3. Run:
   
      ```
      ./gradlew bootRun
      ```

4. Open  [http://localhost:8080](http://localhost:8080) 🚀

---

### API Endpoints 📡

#### 1. Create Short URL :                    

POST `/shorten`

Example:

Request Body:

    
    {
      "originalUrl": "https://www.google.com"
    }
    

Response:
    
    {
      "id": 1,
      "originalUrl": "https://www.example.com",
      "shortCode": "abc123"
    }
    


#### 2. Redirect to Original URL
GET `/{shortCode}`

Example:

    ```http://localhost:8080/abc123```

Returns 

    ```HTTP 302```

Redirects to the original URL as here Location: `https://example.com`
 

---

### Database Console 🗄️

H2 Console available at:
```
http://localhost:8080/h2-console
```

**JDBC URL:**
```
jdbc:h2:mem:testdb
```

**Username:** `sa`

**Password:** (empty)

---

### Architecture 🏗️
**Controller** → Handles HTTP requests

**Service** → Business logic layer

**Repository** → Data access using Spring Data JPA

**Entity** → URL mapping model

---

<div> > ⭐️ If you found this helpful, give it a star! </div> 
