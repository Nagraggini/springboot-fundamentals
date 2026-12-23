Ez alapján a kurzus alapján készítem a jegyzeteimet: Udemy-NEW.Spring.Boot.3.Spring.6.&.Hibernate.for.Beginners (luv2code.com)

A kurzus célja, hogy megtanuljunk elkészíteni java alkalmazásokat Spring Boot és Hibernate-el.

Tartalomjegyzék

- [1. jejezet: Gyors talpaló](#1-jejezet-gyors-talpaló)
  - [Spring célja](#spring-célja)
  - [Teljes kép a Spring Framework-ről](#teljes-kép-a-spring-framework-ről)
    - [Infrastruktúra](#infrastruktúra)
    - [Adat hozzáférési réteg](#adat-hozzáférési-réteg)
    - [Web réteg](#web-réteg)
    - [Teszt réteg](#teszt-réteg)
  - [Spring Projektek](#spring-projektek)
  - [Maven](#maven)
    - [Maven könyvtár struktúra](#maven-könyvtár-struktúra)
    - [Maven kulcs koncepció](#maven-kulcs-koncepció)
      - [POM](#pom)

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

### Infrastruktúra

- AOP (Aspect Oriented Programming, deklaratív módon ad funkcionalitást az objektumokhoz. Loggolás, biztonság, tranzakciók, stb. Elég egy konfig, vagy annotóció és az előbb említett szolgáltatások egyiket elérhető az applikációban, pl.: loggolás.)
- Aspects (Egy olyan különálló komponens, amely összefogja az adott keresztmetszeti funkcionalitáshoz tartozó logikát.)
- Instrumentation (A Java alkalmazás futás közbeni megfigyelését és módosítását lehetővé tevő technológia.)
- Messaging (Különböző alkalmazások vagy alkalmazásrészek közötti kommunikációt tesz lehetővé üzenetek segítségével.) JMX (Java Management Extensions): Java-alkalmazások menedzselésére és monitorozására szolgáló technológia.

### Adat hozzáférési réteg

Kommunikál az adatbázissal (relációs, vagy NoSQL adatbázis).

- JDBC (50 %-al kevesebb kódot kell írnunk, előre megvannak írva az osztályok.)
- ORM (Object to Relational Mapping, alapból csatlakozik a Hibernate-hez, vagy JAP-hez.)
- Transactions (Kapunk tranzakció támogatást. Ez teszi nehezen használhatóvá az AOP-t a háttérben. Csinálhatod ezt nagyon egyszerű módon akár. Használhatjuk a tranzakciókat metódusokkal, adatbázis hívásokkal meg amivel szeretnénk, nagyon rugalmas. Nagyon sok másik projekt a világon és a weben használja a Spring transaction manager-t.)
- OXM || JSM (Java Message Service, üzeneteket küld az üzenet sorba aszinktron módon. Központi résza Java EE-nek. 50 %-al kevesebb kódot kell írnunk)

### Web réteg

Minden kapcsoló osztály alapja a Spring MVC framework-nek. Használhatjuk a Spring Core-t webalkalmazások készítésére, és szintén használhatjuk a Spring Controllers és a Spring View-t. Szóval rendelkezésünkre áll az egész MVC réteg. 

A Spring MVC segítségével rendelkezésünkre áll:
- Controller: fogadja és feldolgozza a HTTP-kéréseket.
- Model: tárolja a megjelenítéshez szükséges adatokat.
- View: megjeleníti az adatokat a felhasználónak.

Főbb modulok:
- Servler (A Java Servlet API-ra épülő webes alkalmazások fejlesztését támogatja. A Spring MVC is erre épül.)
- WebSocket (Kétirányú, folyamatos kommunikációt tesz lehetővé a kliens és a szerver között.)
- Web (Alapvető webes funkciókat biztosít, például HTTP-kommunikációt, webes integrációt és távoli elérést.)

Vannak itt még egyéb más modulok is, ahol tudunk kommunikálni különböző webes technológiákkal, mint például más keretrendszerekkel: JFS, vagy Strut, de nekünk elég a Spring MVC. Ezek azonban nem szükségesek ahhoz, hogy Spring MVC-alapú alkalmazást fejlesszünk.

**Mit jelent a Web modulnál a távoli kommunikáció?**

A Spring Web támogatja, hogy külső kliensek kommunikáljanak a Spring alkalmazással.

Például:
- Egy böngésző HTTP-kérést küld a Spring Boot alkalmazásnak.
- Egy mobilalkalmazás REST API-n keresztül lekérdezi a felhasználó adatait.
- Egy másik szerver kommunikál a Spring alkalmazással.

A kommunikáció történhet például HTTP-n vagy bizonyos esetekben RPC-alapú megoldásokkal.

RPC (Remote Procedure Call): távoli eljáráshívás. Lehetővé teszi, hogy egy másik gépen futó program úgy hívjon meg egy műveletet, mintha az helyben történne.

Distributed Computing (elosztott számítástechnika): olyan működés, amikor több, hálózaton keresztül összekapcsolt számítógép vagy szolgáltatás együtt végez feladatokat.

### Teszt réteg

Támogatja a Test-Driver-Development-t (TDD), vagyis a tesztvezérelt fejlesztést. Ennek lényege, hogy először megírjuk a tesztet, majd elkészítjük azt a kódot, amely teljesíti a tesztet. 

- Unit (Egységteszt. Egy kisebb kódrészletet, például egy metódust vagy osztályt tesztelünk, a többi függőséget gyakran Mock objektumokkal helyettesítjük.)
- Integration (Integrációs teszt. Több komponens együttműködését teszteljük, például a Controller, Service és Repository rétegek működését.)
- Mock (Egy valódi objektumot helyettesítő tesztobjektum, amely előre meghatározott viselkedést vagy válaszokat biztosít.)

**Mit jelent a konténeren kívüli tesztelés?**

Azt jelenti, hogy a teszteléshez nem feltétlenül kell elindítani a teljes Spring konténert.

Például:
- Egy Service osztályt önmagában tesztelünk.
- A Repository helyett Mock objektumot használunk.
- Nem kell valódi adatbázis-kapcsolatot létrehoznunk.
A Spring Test lehetőséget ad Servlet API-elemek és JNDI-hozzáférések mockolására is.

## Spring Projektek

A Spring Projects lényege, hogy a központi Spring Frameworkre épülő, különálló modulok (starterek / függőségek), amelyekből csak azt húzod be a pom.xml-be, amire az adott alkalmazásnak tényleg szüksége van:

- Spring Cloud – elosztott rendszerek, service discovery, config, gateway minták
- Spring Data – egységes adatelérési réteg (pl. JPA, MongoDB, Redis)
- Spring Batch – nagyméretű, ütemezett kötegelt feldolgozás
- Spring Security – autentikáció, autorizáció, JWT/OAuth2 védelem
- Spring Web Services – SOAP-alapú webszolgáltatások
- Spring LDAP – címtár-alapú azonosítás/elérés 
- stb.  

## Maven

A start.spring.io-n keresztül létrehozott projektek valójában maven projektek.  

**Mi az a Maven?**
Egy projekt menedzselő eszköz, a legnépszerűbb build menedzselő és függőségkezelő eszköz. Letölti helyettünk a Spring, Hibernate stb JAR fájlokat és beállítja a build path/classpath-t. Ha nem lenne nekünk kéne felmennünk a weboldalakra és egyesével letölteni a jar fájlokat és manuálisan hozzáadni a saját build path-hoz. 

Maven elérhetővé teszi ezeket a JAR fájlokat a fordítási/futási időben. Először lecsekkolja, hogy megvannak-e a fájlok a Maven Local Repository-ban a saját gépünkön, ha nincs, akkor a Maven Central Repository (remote)-ről szedi le a szükséges őket. 

**Alkalmazás összeállítása és futtatása**

Alkalmazás összeállítása és futtatásakor a maven kezeli az osztályokat/építési utat (build path) nekünk. 
Alapja a konfig fájl, maven ennek megfelelően hozzáadjak a JAR fájlokat. Nem kell manuálisan bekonfigurálnunk a class path-t. 

### Maven könyvtár struktúra

pom.xml a bevásárló lista kb.

```[cite: 1]
| Könyvtár             | Leírás                                                                  |
| :------------------- | :---------------------------------------------------------------------- |
| `src/main/java`      | A java forráskódunk.                                                    |
| `src/main/resources` | Az app által használt tulajdonságok/konfigurációs fájlok.               |
| `src/main/webapp`    | JSP-fájlok és webes konfigurációs fájlok, egyéb webes állományok (képek, CSS, JS stb.) |
| `src/test`           | Kód és tulajdonságok egységtesztelése.                                  |
| `target`             | A lefordított kód célkönyvtára. A Maven automatikusan létrehozza.       |
```

A JSP (JavaServer Pages) egy Java-alapú technológia, amellyel dinamikus weboldalakat lehet létrehozni a szerveroldalon. A Spring Boot projektekben a JSP-hez hasonló szerepet tölt be a Thymeleaf.

- JSP: Java-alapú szerveroldali sablontechnológia.
- Thymeleaf: modern szerveroldali sablonmotor, amely jól integrálható a Spring Boot alkalmazásokkal.

A standard könyvtár struktúra segít, hogy átláthatóbb legyen a projektünk és az IDE (Integrated Development Environmet) könnyen tujda importálni/olvasni a maven projektünket.

### Maven kulcs koncepció

#### POM

POM fájl: Project Object Model, konfigurációs fájl a projektünkhöz. Alapvetően ez egy bevásárlólista. Megmondjuk, hogy milyen függőségre van szükségünk és ő megkeresi és biztosítja a számunkra. Mindig a gyökér könyvtárban helyezkedik el.

pom.xml:
- project meta data (Projekt neve, verziója, kimenő fájl típusa: JAR, WAR,... )
- dependecies (Függőségek. Ez egy list, amire a szükségünk van a porjekthez, Spring, Hibernate stb.)
- plug ins (Hozzáad egyedi feladatokat, pl elindítja azt hogy generáljon a projekt JUnit teszt jelentéseket stb.)
  
```xml
<project ...>
	<modelVersion>4.0.0</modelVersion>

	<groupId>com.nagraggini.springboot.demo</groupId>
	<artifactId>mycoolapp</artifactId>
	<version>0.0.1-SNAPSHOT</version>
	<packaging>jar</packaging>
	<name>mycoolapp</name>

	<dependencies>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc</artifactId>
		</dependency>

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc-test</artifactId>
			<scope>test</scope>
		</dependency>
	</dependencies>

	<!-- add plugins for customization-->

</project>
```

Projekt koordináték egyedivé teszik a projektet:
```xml
  <groupId>com.nagraggini.springboot.demo</groupId>
	<artifactId>mycoolapp</artifactId>
	<version>0.0.1-SNAPSHOT</version>
```

GroupId: Cégnév, vagy csoportnév.Visszafelé kell írni a domain nevet pl.: com.google
ArtifactId: A projektneve. 
Version: Verzió szám. pl.: 1.0.FINAL, vagy 1.0.SNAPSHOT
  Snapshot jelentése, hogy épp aktív fejlesztés alatt áll a projekt. 
  Könnyebben követhető, hogy tesztelve van-e, meg validálva van-e a projekt (DevOps best practice).

A spring projekt függőségeinek is ugyanez a felépítése:
```xml
    <groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>4.2.0</version>
```

GAV=Group ID, Artifact ID, Version

A különböző függéseket itt találod meg:
- spring.io, hibernate.org stb.
- search.maven.org (könnyebbik megközelítés) Ez a jobbik választás, mert nem kell felmenni 20 weboldalra, hogy megtaláld a különböző kiegészítőket, amikre szükséged van. 

Következő: 014

