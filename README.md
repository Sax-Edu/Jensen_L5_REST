# L5 – REST API och HTTP
Bygger vidare på L4. Java 21, Maven, Spring Boot (samma version som L4), PostgreSQL. 
Databasinställningarna är kvar. 

Starta databasen med `docker compose up -d` (eller använd redan körande L4-databas på port 5433). 
Starta sedan `mvn spring-boot:run` eller huvudklassen i IntelliJ. 
GUI: http://localhost:8080/games. 
API: http://localhost:8080/api/games. 

Kör requests.http i IntelliJ HTTP Client eller kopiera förfrågningarna till Postman. 

Ändra id till en testpost som du själv skapat. DELETE raderar faktiskt data i samma databas som GUI:t använder.

## Livekodning
1. Visa L4:s befintliga GET och JSON. Skapa GameRequest och GameResponse (records).
2. Ändra GameService till GameRequest; mappa GameForm i GamePageController. Båda använder samma service. Kontrollera GUI.
3. Bygg GET list/detail, POST (201 + Location), PUT (200), DELETE (204).
4. Lägg till GameNotFoundException och GameApiExceptionHandler. Testa 400/404 och kontrollera GUI efter varje skrivning.

PUT ersätter alla skrivbara fält; PATCH ingår inte. API:t är avsiktligt utan autentisering och avsett för lokal undervisning, inte publik drift. ProblemDetail ger strukturerade API-fel; HTML-vyerna påverkas inte av det avgränsade advice:t. Databasen återfylls vid start om tabellen är helt tom, enligt L4:s initializer. Egna ändringar i L4, t.ex. error.html och bild, finns inte i ursprungszippen och måste kopieras separat om de önskas.
