# checkers-game

Prosta, konsolowa gra w warcaby dla dwóch graczy. Klienci łączą się z serwerem, który sprawdza poprawność ruchów. Ruch wpisuje się w formacie `A3-B4`.

## Wymagania

- Java 17 lub nowsza
- Maven

## Uruchomienie

Otwórz terminal w katalogu `checkers-app` i zbuduj projekt:

```
mvn clean package
```
Uruchom serwer w pierwszym terminalu:

```
java -cp target/classes pl.checkers.app.CheckersServer
```

W dwóch kolejnych terminalach, również w katalogu checkers-app, uruchom klientów:

```
java -cp target/classes pl.checkers.app.CheckersClient
```

Pierwszy połączony gracz otrzymuje białe piony i zaczyna. Drugi gra czarnymi. Wpisuj ruchy w oknie swojego klienta, na przykład: A3-B4
