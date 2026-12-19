Ez alapján a kurzus alapján készítem a jegyzeteimet: Udemy-NEW.Spring.Boot.3.Spring.6.&.Hibernate.for.Beginners (luv2code.com)

A kurzus célja, hogy megtanuljunk elkészíteni java alkalmazásokat Spring Boot és Hibernate-el.

Tartalomjegyzék

- [1. jejezet: Gyors talpaló](#1-jejezet-gyors-talpaló)
  - [Spring célja](#spring-célja)
  - [Teljes kép a Spring Framework-ről](#teljes-kép-a-spring-framework-ről)
  - [Infrastruktúra](#infrastruktúra)
  - [Adat hozzáférési réteg](#adat-hozzáférési-réteg)
  - [Web réteg](#web-réteg)

# 1. jejezet: Gyors talpaló

Meg fogjuk tanulni ezeket:
- Spring Boot appok fejlesztése.
- Hibernate/JPA adatbázis hozzáférés.
- készítünk REST API-t Spring Boot-al.
- létrehozunk Spring MVC appot Spring Boot-al.
- Csatlakoztatjuk a Spring Boot appot az adatbázishoz, amelyben lesznek CRUD műveletek.
- Engedélyezzük a Spring Security-nek, hogy kontrollálj az applikációban hozzáférést.
- Elkészítjük a teljes java konfigurációt (xml nélkül) és Maven-el.

Forrás kódok: https://github.com/darbyluv2code/spring-boot-3-spring-6-hibernate-for-beginners

A Spring Boot célja, hogy egyszerűbbé és gyorsabbá tegye a Spring alkalmazások létrehozását és konfigurálását.
1. Auto-Configuration: automatikusan konfigurálja az alkalmazást a függőségek és beállítások alapján.
2. Embedded Server: például Tomcatet biztosít, így nem kell külön telepítenünk és konfigurálnunk.
3. Executable JAR: egyetlen futtatható JAR-ba csomagolhatod az alkalmazást a szükséges függőségekkel és a beágyazott szerverrel.

Itt tudunk létrehozni spring boot projektet: https://start.spring.io/

./mvnw spring-boot:run

## Spring célja

Teljes dokumentáció: https://spring.io/

- könnyű a fejlesztés java POJO-val (Plain Old Java Objects)
- régebben nehezebb volt az EJB-vel, ami a J2EE korai verzióban volt használatos
-  függőség injektálás könnyebb a konfigurációs fájllal és annotóciókkal
-  minimalizálja a boilerplate java kódot (pl.: getter/setter-ek helyet lombok)

## Teljes kép a Spring Framework-ről

Core Container:

- Beans (Bean gyártási üzem, menedzseli a bean függőségeket. Kiolvassa a konfigurációt a setting properties és dependeciens-ből.)
- Core (Elérhetővé teszi a Beans-ket.)
- SpEL (Spring Expression Language,ezt a nyelvet használjuk a konfigban fájlokban és hivatkozik másik beans-re.)
- Context (Tartja a beans-t a memóriában.)

## Infrastruktúra

- AOP (Aspect Oriented Programming, deklaratív módon ad funkcionalitást az objektumokhoz. Loggolás, biztonság, tranzakciók, stb. Elég egy konfig, vagy annotóció és az előbb említett szolgáltatások egyiket elérhető az applikációban, pl.: loggolás.)
- Aspects (Egy olyan különálló komponens, amely összefogja az adott keresztmetszeti funkcionalitáshoz tartozó logikát.)
- Instrumentation (A Java alkalmazás futás közbeni megfigyelését és módosítását lehetővé tevő technológia.)
- Messaging (Különböző alkalmazások vagy alkalmazásrészek közötti kommunikációt tesz lehetővé üzenetek segítségével.)

## Adat hozzáférési réteg

Kommunikál az adatbázissal (relációs, vagy NoSQL adatbázis).

- JDBC (50 %-al kevesebb kódot kell írnunk, előre megvannak írva az osztályok.)
- ORM (Object to Relational Mapping, alapból csatlakozik a Hibernate-hez, vagy JAP-hez.)
- Transactions (Kapunk tranzakció támogatást. Ez teszi nehezen használhatóvá az AOP-t a háttérben. Csinálhatod ezt nagyon egyszerű módon akár. Használhatjuk a tranzakciókat metódusokkal, adatbázis hívásokkal meg amivel szeretnénk, nagyon rugalmas. Nagyon sok másik projekt a világon és a weben használja a Spring transaction manager-t.)
- OXM || JSM (Java Message Service, üzeneteket küld az üzenet sorba aszinktron módon. Központi résza Java EE-nek. 50 %-al kevesebb kódot kell írnunk)

## Web réteg

- Servler
- WebSocket
- Web

./mvnw spring-boot:run

Következő: 009 közepe

