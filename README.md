# Shop Catalog Backend

Backend aplikacji katalogu sklepowego. Projekt udostępnia publiczne API produktów i ustawień sklepu oraz chronione endpointy administracyjne i synchronizacyjne.

## Funkcjonalności

- pobieranie listy produktów z paginacją, wyszukiwaniem i filtrami,
- pobieranie szczegółów produktu,
- pobieranie grup i cech produktów,
- logowanie administratora i autoryzacja JWT,
- synchronizacja produktów z systemu Subiekt,
- sprawdzanie różnic (`checksum`) produktów,
- ręczne wywoływanie synchronizacji,
- pobieranie i aktualizacja ustawień strony sklepu.

## Wymagania

- Java 21 lub nowsza,
- Maven 3.9+ lub użycie Maven Wrappera,
- działająca baza MongoDB.

## Uruchomienie

### 1. Skonfiguruj MongoDB

Domyślna konfiguracja wskazuje bazę:

```text
mongodb://192.168.100.167:27017/shop_catalog
```

Adres można zastąpić zmienną środowiskową:

```bash
export SPRING_MONGODB_URI="mongodb://localhost:27017/shop_catalog"
```

### 2. Ustaw wymagane wartości bezpieczeństwa

```bash
export SYNC_API_KEY="twoj-klucz-api"
export JWT_SECRET="bardzo-dlugie-losowe-haslo-podpisujace-tokeny-jwt"
export CORS_ALLOWED_ORIGINS="http://localhost:5173,http://localhost:3000"
```

`JWT_SECRET` powinien mieć co najmniej 64 bajty dla używanej konfiguracji podpisywania HS512.

### 3. Uruchom aplikację

Jeśli Maven Wrapper jest dostępny:

```bash
./mvnw spring-boot:run
```

Można też użyć zainstalowanego Maven:

```bash
mvn spring-boot:run
```

Aplikacja będzie domyślnie dostępna pod adresem:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

Dokumentacja OpenAPI:

```text
http://localhost:8080/v3/api-docs
```

## Konfiguracja

| Zmienna | Domyślna wartość | Opis |
|---|---|---|
| `SPRING_MONGODB_URI` | `mongodb://192.168.100.167:27017/shop_catalog` | Adres bazy MongoDB |
| `SYNC_API_KEY` | `apiKey` | Klucz API dla endpointów synchronizacji |
| `JWT_SECRET` | Wartość demonstracyjna z `application.properties` | Sekret podpisujący tokeny JWT |
| `CORS_ALLOWED_ORIGINS` | `http://localhost:5173,http://localhost:3000` | Lista dozwolonych źródeł CORS |

## Pierwszy użytkownik administratora

Aplikacja automatycznie tworzy konto administratora, jeśli użytkownik `admin` nie istnieje:

```text
login: admin
hasło: admin
```

Dla środowiska produkcyjnego należy zmienić domyślne hasło lub zapewnić własną procedurę inicjalizacji użytkowników.

## Autoryzacja

### Logowanie JWT

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin"}'
```

Odpowiedź zawiera pole `token`. Kolejne chronione endpointy wymagają nagłówka:

```text
Authorization: Bearer <token>
```

### API Key dla synchronizacji

Endpointy rozpoczynające się od `/api/sync` używają nagłówka:

```text
X-API-KEY: <SYNC_API_KEY>
```

API Key jest również zastępowany przez poprawnie uwierzytelniony użytkownik JWT.

## Testy

Uruchomienie testów:

```bash
mvn test
```

Przy dostępnym Maven Wrapperze: `./mvnw test`.

Testy obejmują m.in. mapowanie produktów, operacje synchronizacji i repozytorium MongoDB.

## Budowanie

Wygenerowanie pliku JAR:

```bash
mvn clean package
```

Przy dostępnym Maven Wrapperze: `./mvnw clean package`.

Uruchomienie wygenerowanej aplikacji:

```bash
java -jar target/shop-catalog-backend-1.0.0-SNAPSHOT.jar
```
## Autor

**Dawid Góra**

- GitHub: [Mikuu-252](https://github.com/Mikuu-252)
- Repozytorium: [Mikuu-252/shop-catalog-backend](https://github.com/Mikuu-252/shop-catalog-backend)