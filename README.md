# L5 – REST API och HTTP
Bygger vidare på L4. Java 21, Maven, Spring Boot (samma version som L4), PostgreSQL. 
Databasinställningarna är kvar. 

Starta databasen med `docker compose up -d` (eller använd redan körande L4-databas på port 5433). 
Starta sedan `mvn spring-boot:run` eller huvudklassen i IntelliJ. 
GUI: http://localhost:8080/games. 
API: http://localhost:8080/api/games. 

Kör requests.http i IntelliJ HTTP Client eller kopiera förfrågningarna till Postman. 

Ändra id till en testpost som du själv skapat. DELETE raderar faktiskt data i samma databas som GUI:t använder.

## Titta extra på följande i demokoden
1. GameRequest och GameResponse (records).
2. Ändringar i GamePageController & GameApiController. Båda använder samma service.
3. GET list/detail, POST, PUT & DELETE.
4. API-Felhantering: GameNotFoundException och GameApiExceptionHandler.

ProblemDetail ger strukturerade API-fel; HTML-vyerna påverkas inte.

API:t är avsiktligt utan autentisering och avsett för lokal demo, inte publik drift!

