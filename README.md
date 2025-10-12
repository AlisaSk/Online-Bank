# Online Bank — Database Systems Team Project

A compact Java + PostgreSQL application built by a **team** for a **Database Systems** course.  
It demonstrates relational modeling, integrity constraints, JPA/Hibernate mappings, and transaction handling in an online-banking domain.

---

## ✨ Tech stack

- **Language/Build:** Java (Maven)
- **ORM & APIs:** Hibernate Core **6.4.4.Final** (JPA **3.1.0**), Jakarta Validation **3.0.2**, JAXB **4.0.3**
- **Database driver:** PostgreSQL JDBC **42.7.4**
- **Testing:** JUnit Jupiter **5.10.0**
- **Java level:** Maven properties set 11, but the compiler plugin targets **15** → use **JDK 15+**

_Dependency highlights from `pom.xml`:_
- `org.hibernate : hibernate-core : 6.4.4.Final`
- `jakarta.persistence : jakarta.persistence-api : 3.1.0`
- `jakarta.validation : jakarta.validation-api : 3.0.2`
- `org.glassfish.jaxb : jaxb-runtime : 4.0.3`
- `org.postgresql : postgresql : 42.7.4`
- `org.junit.jupiter : junit-jupiter-api/engine : 5.10.0`
- `org.jetbrains : annotations : RELEASE`

---

## 🗂 Repository structure

```
.
├─ pom.xml
├─ DBS.iml
├─ src/
│  └─ main/
│     ├─ java/
│     │  ├─ DAO/
│     │  │  ├─ BaseDAO.java
│     │  │  ├─ AccountDAO.java
│     │  │  ├─ AddressDAO.java
│     │  │  ├─ CardDAO.java
│     │  │  ├─ PersonalDataDAO.java
│     │  │  ├─ TransactionDAO.java
│     │  │  └─ UserDAO.java
│     │  ├─ entities/
│     │  │  ├─ Account.java
│     │  │  ├─ Address.java
│     │  │  ├─ ATM.java
│     │  │  ├─ BankBranch.java
│     │  │  ├─ BankEmployee.java
│     │  │  ├─ BankEmployeeBranch.java
│     │  │  ├─ BankEmployeeBranchId.java
│     │  │  ├─ Card.java
│     │  │  ├─ Client.java
│     │  │  ├─ Close.java
│     │  │  ├─ CloseId.java
│     │  │  ├─ Confirm.java
│     │  │  ├─ ConfirmId.java
│     │  │  ├─ Message.java
│     │  │  ├─ Operate.java
│     │  │  ├─ OperateId.java
│     │  │  ├─ PersonalData.java
│     │  │  ├─ Transaction.java
│     │  │  └─ User.java
│     │  ├─ service/
│     │  │  ├─ AddressService.java
│     │  │  ├─ CardService.java
│     │  │  ├─ ReportService.java
│     │  │  └─ TransferService.java
│     │  └─ Main.java
│     └─ resources/
│        └─ META-INF/
│           └─ persistence.xml
└─ target/                      # build artifacts (classes, resources)
```

---

## 🧱 Data model (overview)

**Inheritance & core user tables**
- **User** (`"user"` — quoted because `user` is reserved):
  - `user_id` (PK), `login` (unique), `password`
  - `@Inheritance(strategy = JOINED)` with one-to-one `PersonalData`
- **Client** (extends `User`):
  - `passport_number` (unique)
  - One-to-many `Account` (accounts removed on client delete via DB-level `ON DELETE`)
- **BankEmployee** (extends `User`):
  - `contract_number` (unique), `position`

**Personal data & address**
- **PersonalData** (`personal_data`):
  - `@MapsId` → PK = FK to `User`
  - Unique composite `(birth_date, first_name, last_name)`
  - One-to-one **Address**
- **Address**:
  - `municipality`, `street`, `postcode`
  - `@MapsId` to `PersonalData`, DB-level cascade delete

**Banking domain**
- **Account**:
  - `account_id` (PK), `account_number` (unique), `IBAN` (unique), `balance`, `account_type`, `currency`
  - Many-to-one `Client`
  - One-to-many `Card`, `Close`
- **Card**:
  - `card_id` (PK), `card_number` (unique), `expiry_date`, `cvv`
  - `type ∈ {debit, credit}` (Jakarta Validation)
  - `online_purchase_limit`, `credit_limit`
  - Many-to-one `Account`
  - Many-to-many with **ATM** via **Operate**
- **Transaction**:
  - `transaction_id` (PK), `from_account_id`, `to_account_id`, `transaction_date`, `transaction_status`, `amount`
  - Validations: `amount ≥ 0`, `transaction_status ∈ {processing, approved, denied}`, `transaction_date` in past/present
  - Unique composite `(from_account_id, transaction_date)`
  - One-to-many `Confirm`
- **Confirm** (join entity):
  - Composite PK `(transaction_id, user_id)`
  - Links `Transaction` ↔ `BankEmployee`
- **Close** (join entity):
  - Composite PK `(account_id, user_id)`
  - Links `Account` ↔ `BankEmployee`
- **ATM**:
  - `atm_id` (PK), `location` (unique)
  - One-to-many `Operate`
- **Operate** (join entity, `@IdClass`):
  - Composite key `(id_card, id_atm, date)`
  - `operation_type ∈ {deposit, withdraw}`
  - Links `Card` ↔ `ATM`
- **Message**:
  - `message_id` (PK), `sender_id` (employee), `receiver_id` (employee), `send_time`, `text`
  - Unique composite `(sender_id, receiver_id, send_time)`
- **BankBranch** and **BankEmployeeBranch** (M:N):
  - `BankBranch.location` unique
  - Join table `bank_employee_branch` with composite PK `(user_id, branch_id)`

> The model exercises JOINED inheritance, composite primary keys, many-to-many via join entities, uniqueness/validation constraints, and DB-level cascades.

---

## 🔌 Persistence configuration

File: `src/main/resources/META-INF/persistence.xml` (PU name: `default`)

**Replace classroom connection with local settings before running:**
```
<property name="jakarta.persistence.jdbc.driver"   value="org.postgresql.Driver"/>
<property name="jakarta.persistence.jdbc.url"      value="jdbc:postgresql://localhost:5432/online_bank"/>
<property name="jakarta.persistence.jdbc.user"     value="postgres"/>
<property name="jakarta.persistence.jdbc.password" value="YOUR_PASSWORD"/>
<property name="hibernate.hbm2ddl.auto"            value="validate"/>
<property name="hibernate.dialect"                 value="org.hibernate.dialect.PostgreSQLDialect"/>
```
_Tip: use `update` for quick local prototyping; keep `validate` when you manage schema externally._

---

## 🧩 DAO & services

**DAO layer**
- `BaseDAO<T>`: generic CRUD (`insert`, `findById`, `update`, `delete`, `findAll`) using `EntityManager`
- Specific DAOs: `AccountDAO`, `AddressDAO`, `CardDAO`, `PersonalDataDAO`, `TransactionDAO`, `UserDAO`

**Service layer**
- `TransferService`:
  - `performSecureTransfer(fromId, toId, amount)` — persists `Transaction`, updates balances, commits/rolls back on error
  - `badTransfer(...)` — intentionally triggers failure (with `SERIALIZABLE`) to demonstrate rollback/ACID
- `CardService`: create/delete card with validations & transaction boundaries
- `AddressService`: update address fields safely (e.g., street)
- `ReportService`: sample JPQL reports (inheritance & many-to-many joins)

---

## 🚀 Build & run

**Prerequisites**
- **JDK 15+**
- **PostgreSQL 14+**
- **Maven 3.8+**

**Build**
```
mvn clean package
```

**Run**
- Recommended: run `Main` from your IDE (PU name: `default`).
- Alternatively, add a packaging plugin (`exec-maven-plugin` or a fat-jar plugin) if you want `mvn exec:java` or a runnable JAR.

**Demo actions (set in `Main.java`)**
- `insert` — create a new card for an account
- `update` — update an address (street)
- `delete` — delete a card by number
- `inheritance` — list clients with their user logins
- `manytomany` — list employees and their branches
- `transaction` — normal transfer (balance updates + transaction row)
- `bad_transaction` — forced failure to show rollback behavior

---

## ✅ Integrity & validation examples

- **Unique columns:** `User.login`, `Client.passport_number`, `Account.account_number`, `Account.IBAN`, `ATM.location`, `BankBranch.location`, etc.
- **Composite uniques:** `Transaction (from_account_id, transaction_date)`, `Message (sender_id, receiver_id, send_time)`, `PersonalData (birth_date, first_name, last_name)`.
- **Validation rules:**  
  `Transaction.amount ≥ 0`, `Transaction.status ∈ {processing, approved, denied}`,  
  `Operate.operation_type ∈ {deposit, withdraw}`, `Card.type ∈ {debit, credit}`.

---

## 👥 Teamwork

This repository is a **team project** for the Database Systems course.  

---

## 📄 License

MIT License
