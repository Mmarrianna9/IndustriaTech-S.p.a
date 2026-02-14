# IndustriaTech S.p.A. - Sistema Gestionale REST

Sistema gestionale interno sviluppato in **Spring Boot** per l'amministrazione di dipendenti, reparti e progetti aziendali.

## 🚀 Caratteristiche
- **Architettura Multilivello**: Separazione netta tra Entity, Repository, Service e Controller.
- **Relazioni Complesse**: Gestione di relazioni One-to-Many (Reparti-Dipendenti) e Many-to-Many (Progetti-Dipendenti).
- **Logica di Business**: Validazioni personalizzate su stipendi, email univoche e gestione dei trasferimenti.
- **REST API**: Endpoint documentati per operazioni CRUD complete.

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA** (Hibernate)
- **MySQL** (via XAMPP)
- **Lombok** & **Bean Validation**

## 📂 Struttura del Progetto
- `src/main/java/.../controller`: Esposizione degli endpoint REST.
- `src/main/java/.../service`: Logica di business e regole aziendali.
- `src/main/java/.../entity`: Modellazione del database e relazioni.
- `src/main/resources/data.sql`: Script per il popolamento iniziale del database.

## ⚙️ Configurazione
1. Avvia MySQL da XAMPP.
2. Crea un database chiamato `industria_db`.
3. Configura le credenziali in `application.properties`.
4. Avvia l'applicazione (le tabelle verranno create automaticamente).

## 🧪 Testing
Nella cartella `/postman` del repository è presente la collezione per testare tutti gli endpoint.