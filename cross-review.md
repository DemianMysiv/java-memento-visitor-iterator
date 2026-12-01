# Крос-рев'ю Лабораторної роботи №16 / Cross-Review of Laboratory Work #16

## Частина I. Українська версія

### 1. Загальна характеристика проєкту та розподіл відповідальності

Проєкт `java-memento-visitor-iterator` реалізує три поведінкові шаблони проєктування (*Visitor*, *Memento*, *Iterator*) у домені інформаційної системи аеропорту без залучення графічного інтерфейсу, баз даних і сторонніх бібліотек. Розподіл реалізації та взаємного рецензування виконано таким чином:
* **Завдання 1 (Visitor — «Операції над об'єктами аеропорту»)** та **Завдання 2 (Memento — «Чернетка розкладу»)** реалізовано Дем'яном Мисівим; рецензування проведено Едуардом.
* **Завдання 3 (Iterator — «Обхід пасажирів рейсу»)** реалізовано Едуардом; рецензування проведено Дем'яном Мисівим.

---

### 2. Рецензія на Завдання 1 (*Visitor*) та Завдання 2 (*Memento*)
**Автор реалізації:** Дем'ян Мисів  
**Рецензент:** Едуард

#### 2.1. Завдання 1 — Операції над об'єктами аеропорту (*Visitor*)

* **Усунення проблеми з умови ситуації:** Архітектура розділяє стабільну ієрархію об'єктів інфраструктури (`Runway`, `Terminal`, `JetBridge`, `FuelStorage`, що реалізують `AirportElement`) і змінні операції над ними (`MaintenanceCostVisitor`, `FireSafetyVisitor`, `AviationAuthorityReportVisitor`, що реалізують `AirportVisitor`). Механізм подвійної диспетчеризації (`accept` → `visitX`) забезпечує виконання кожної операції над усією колекцією інфраструктури за один прохід та дозволяє інтегрувати операцію «звіт для державної авіаслужби» окремим класом без зміни логіки класів елементів.
* **Відповідність UML-діаграми коду:** Діаграма `docs/diagrams/task1_visitor.puml` (`task1_visitor.png`) точно відображає всі 10 класів та інтерфейсів пакета `org.example.task1`, їхні поля, сигнатури методів, модифікатори доступу (`+`, `-`), статичні методи `Task1Demo`, стереотипи ролей (`<<Element>>`, `<<Concrete Element>>`, `<<Visitor>>`, `<<Concrete Visitor>>`, `<<Client>>`) і зв'язки реалізації та залежності.
* **Відтворення демонстраційного сценарію та журнал подій:** Метод `Task1Demo.run()` послідовно виконує розрахунок вартості обслуговування, перевірку пожежної безпеки тих самих об'єктів та формування звіту для Державіаслужби. Журнал ведеться у форматі `[HH:mm:ss] [Джерело] подія` з фіксацією стану об'єктів до і після кожного проходу через `getStatusSnapshot()`.
* **Академічні зауваження та особливості реалізації:**
  * Класи елементів містять поля результатів (`lastMaintenanceCost`, `fireSafetyStatus`, `lastReportTag`), що дозволяє наочно фіксувати зміну стану об'єктів у журналі. Водночас із позиції принципу відкритості/закритості (OCP) зберігання специфічних для конкретної операції міток у самих елементах створює зв'язаність між структурою даних і майбутніми відвідувачами, якщо нова операція вимагатиме збереження власного стану всередині елемента.
  * У діаграмі `task1_visitor.puml` кратність `"0..*"` між `Task1Demo` та `AirportElement` оформлена як частина текстового підпису зв'язку (`обходить ("0..*")`), а не як окремий атрибут кратності на кінці асоціації.
  * У відвідувачах `DateTimeFormatter.ofPattern("HH:mm:ss")` ініціалізується під час кожного виклику приватного методу `log(...)`, тоді як винесення форматера у `private static final` константу зменшило б кількість повторних алокацій.

#### 2.2. Завдання 2 — Чернетка розкладу (*Memento*)

* **Усунення проблеми з умови ситуації:** Інкапсуляція внутрішньої структури розкладу (`Map<String, FlightEntry> flights`) реалізована через підхід вузького інтерфейсу (*Narrow Interface*): зовнішні класи взаємодіють лише з інтерфейсом `ScheduleMemento` (`getName()`, `getCreatedAt()`), тоді як конкретний знімок `ScheduleSnapshot` оголошено як `private static final` внутрішній клас усередині `ScheduleEditor`. Опікун `ScheduleHistory` зберігає довільну кількість іменованих версій без технічної можливості читання чи модифікації їхнього вмісту. Незмінність об'єкта-значення `FlightEntry` у поєднанні з `Collections.unmodifiableMap(new LinkedHashMap<>(...))` у `ScheduleSnapshot` виключає побічні мутації збережених станів.
* **Відповідність UML-діаграми коду:** Діаграма `docs/diagrams/task2_memento.puml` (`task2_memento.png`) повністю узгоджена з кодом пакета `org.example.task2`: відображено всі 6 типів, їхні атрибути й методи з модифікаторами доступу, статичні поля (`TIME_FORMATTER`), стереотипи (`<<Originator>>`, `<<Memento>>`, `<<Concrete Memento>>`, `<<Caretaker>>`, `<<Value Object>>`, `<<Client>>`), відношення вкладеності (`+--`), композиції (`*-->`), агрегації (`o-->`) і кратності (`0..*`).
* **Відтворення демонстраційного сценарію та журнал подій:** `Task2Demo.run()` формує розклад із 4 рейсів, зберігає варіант «базовий», вносить зміни та зберігає варіант «ранковий пік», виконує додаткові ризиковані зміни, після чого послідовно відновлює «базовий» і «ранковий пік» із виведенням повного розкладу після кожного відновлення. Формат журналу `[HH:mm:ss] [Джерело] подія` дотримано; для кожної зміни рейсу фіксується стан ДО і ПІСЛЯ.
* **Академічні зауваження та особливості реалізації:**
  * У методі `ScheduleHistory.saveSnapshot(...)` повторне збереження під існуючою назвою версії перезаписує попередній знімок у `LinkedHashMap` без попередження чи версіонування.
  * Час вильоту в `FlightEntry` представлено типом `String`, що достатньо для моделювання предметної області, однак не забезпечує типізованої валідації часових значень на рівні моделі.

---

### 3. Рецензія на Завдання 3 (*Iterator*)
**Автор реалізації:** Едуард  
**Рецензент:** Дем'ян Мисів

* **Усунення проблеми з умови ситуації:** Внутрішня структура салону літака (`TreeMap<Integer, List<Passenger>> seatsByRow` та окремий список `List<Passenger> infantsWithoutSeats`) повністю інкапсульована у `FlightCabin`. Клієнтський код працює з пасажирами через інтерфейси `PassengerCollection` і `PassengerIterator`, не залежачи від внутрішнього представлення колекції. Кожен спосіб обходу винесено в окремий клас: `BoardingIterator` (від задніх рядів до передніх), `CateringIterator` (спереду по рядах із включенням немовлят) і `SecurityIterator` (фільтрація пасажирів за наявністю спецпозначок серед сидячих пасажирів і немовлят). Незалежність одночасних обходів гарантується власним курсором (`cursor`) та ізольованим списком обходу в кожному екземплярі ітератора.
* **Відповідність UML-діаграми коду:** Діаграма `docs/diagrams/task3.puml` (`task3.png`) коректно відображає всі 8 класів та інтерфейсів пакета `org.example.task3`, їхні поля, методи, модифікатори доступу (`+`, `-`), статичні члени `Main`, стереотипи (`<<Aggregate>>`, `<<ConcreteAggregate>>`, `<<Iterator>>`, `<<ConcreteIterator>>`, `<<Client>>`), зв'язки реалізації, агрегації, асоціації та залежності з кратностями (`1`, `0..*`).
* **Відтворення демонстраційного сценарію та журнал подій:** Метод `Main.runCabinTraversalDemo()` послідовно виконує обхід посадки від хвоста літака, обхід кейтерингу спереду з немовлятами та паралельний покроковий обхід двома незалежними ітераторами (`CateringIterator` і `SecurityIterator`), демонструючи відсутність взаємного впливу. Журнал відповідає формату `[HH:mm:ss] [Джерело] подія` і відображає стан колекції до реєстрації, після реєстрації та після завершення обходів.
* **Академічні зауваження та особливості реалізації:**
  * *Структура точки входу:* У пакеті `org.example.task3` створено власний клас `Main` замість окремого демонстраційного класу (на кшталт `Task3Demo`), інтегрованого в метод `runSituation3()` кореневого раннера `org.example.Main`, що створює асиметрію структури пакетів у межах спільного проєкту.
  * *Невідповідність типізації між діаграмою та кодом:* На діаграмі `task3.puml` клієнт `Main` має залежність від інтерфейсу `PassengerCollection`, однак у коді `org.example.task3.Main` змінна оголошена конкретним типом `FlightCabin` (оскільки методи `addPassenger` і `getTotalPassengersCount` відсутні в інтерфейсі `PassengerCollection`). Крім того, для класу `Passenger` на діаграмі відсутній стереотип ролі (наприклад, `<<Element>>` або `<<Domain Model>>`).
  * *Стратегія обходу та предметне припущення:* Усі три ітератори формують проміжний плаский список пасажирів у конструкторі (*eager snapshot*). Такий підхід надійно захищає паралельні обходи від конкурентних змін і спрощує індексацію, проте потребує O(N) додаткової пам'яті на кожен активний ітератор. Також `BoardingIterator` приймає лише `seatsByRow` без `infantsWithoutSeats`, що логічно відповідає посадці немовлят разом із супроводжуючими дорослими, але не зафіксовано явно у журналі посадки.

---

### 4. Аргументація вибору шаблонів проєктування для захисту

| Завдання | Обраний шаблон | Ключове архітектурне обґрунтування | Чому альтернативні шаблони не підходять |
| :--- | :--- | :--- | :--- |
| **Завдання 1.** Операції над об'єктами аеропорту | **Visitor** (*Відвідувач*) | Набір типів об'єктів інфраструктури є стабільним (4 класи), тоді як перелік операцій постійно розширюється. Шаблон виносить кожну операцію в окремий клас і через подвійну диспетчеризацію забезпечує поліморфну обробку без модифікації класів елементів. | *Iterator* відповідає лише за порядок обходу колекції, але не вирішує проблему розширення типізованих операцій; *Memento* призначений для збереження та відновлення стану. |
| **Завдання 2.** Чернетка розкладу | **Memento** (*Знімок*) | Потрібно зберігати кілька версій внутрішнього стану редактора й повертатися до будь-якої з них, суворо зберігаючи інкапсуляцію. Поділ ролей на `Originator`, `Memento` (вузький інтерфейс) і `Caretaker` ізолює дані розкладу від зовнішніх класів. | *Visitor* і *Iterator* не забезпечують механізмів фіксації, ізольованого зберігання та відкату внутрішнього стану об'єкта. |
| **Завдання 3.** Обхід пасажирів рейсу | **Iterator** (*Ітератор*) | Колекція має складну складену структуру (ряди з місцями + окремий список немовлят), а різним службам потрібні різні незалежні алгоритми її обходу. Шаблон інкапсулює логіку перебору та стан курсора в окремих класах ітераторів. | *Visitor* не керує порядком та фільтрацією обходу складеної структури й не підтримує покрокову паралельну навігацію; *Memento* не стосується обходу колекцій. |

---

### 5. Зведена таблиця відповідності вимогам

| Критерій перевірки | Завдання 1 (*Visitor*) | Завдання 2 (*Memento*) | Завдання 3 (*Iterator*) |
| :--- | :---: | :---: | :---: |
| Коректність визначення шаблону | Виконано | Виконано | Виконано |
| Усунення проблеми з опису ситуації | Виконано | Виконано | Виконано |
| Відсутність UI, БД та сторонніх бібліотек | Виконано | Виконано | Виконано |
| Відтворення демонстраційного сценарію | Виконано | Виконано | Виконано |
| Формат журналу `[час] [джерело] подія` | Виконано | Виконано | Виконано |
| Відображення стану об'єктів до і після | Виконано | Виконано | Виконано |
| UML-діаграма в `docs/diagrams/` (`.puml` + `.png`) | Виконано | Виконано | Виконано |
| Відповідність UML-діаграми коду | Висока (незначні зауваження) | Повна | Висока (незначні зауваження) |

---
---

## Part II. English Version

### 1. Project Overview and Responsibility Distribution

The `java-memento-visitor-iterator` project models three behavioral design patterns (*Visitor*, *Memento*, and *Iterator*) within an airport information system domain without UI, databases, or external libraries. Implementation and peer-review responsibilities are distributed as follows:
* **Task 1 (Visitor — "Operations on Airport Infrastructure")** and **Task 2 (Memento — "Flight Schedule Draft")** were implemented by Demian Mysiv and reviewed by Eduard.
* **Task 3 (Iterator — "Flight Passenger Traversal")** was implemented by Eduard and reviewed by Demian Mysiv.

---

### 2. Peer Review of Task 1 (*Visitor*) and Task 2 (*Memento*)
**Author:** Demian Mysiv  
**Reviewer:** Eduard

#### 2.1. Task 1 — Operations on Airport Infrastructure (*Visitor*)

* **Resolution of the Problem Statement:** The design separates the stable infrastructure hierarchy (`Runway`, `Terminal`, `JetBridge`, `FuelStorage` implementing `AirportElement`) from evolving domain operations (`MaintenanceCostVisitor`, `FireSafetyVisitor`, `AviationAuthorityReportVisitor` implementing `AirportVisitor`). Double dispatch (`accept` → `visitX`) allows each operation to traverse the entire infrastructure in a single pass and enables introducing the aviation authority reporting operation as a standalone class without modifying element business logic.
* **UML Diagram-to-Code Alignment:** The diagram `docs/diagrams/task1_visitor.puml` (`task1_visitor.png`) accurately captures all 10 classes and interfaces in `org.example.task1`, including fields, method signatures, visibility modifiers (`+`, `-`), static methods in `Task1Demo`, role stereotypes (`<<Element>>`, `<<Concrete Element>>`, `<<Visitor>>`, `<<Concrete Visitor>>`, `<<Client>>`), and realization/dependency relationships.
* **Scenario Reproduction and Logging:** `Task1Demo.run()` sequentially executes maintenance cost calculation, fire safety inspection on the same elements, and aviation authority report generation. Console logs adhere to the `[HH:mm:ss] [Source] event` format and print element state snapshots before and after each pass via `getStatusSnapshot()`.
* **Academic Observations and Implementation Nuances:**
  * Element classes store operation-related fields (`lastMaintenanceCost`, `fireSafetyStatus`, `lastReportTag`), which clearly demonstrates state transitions in the log. From a strict Open/Closed Principle (OCP) perspective, however, persisting operation-specific tags directly inside element classes introduces coupling if future visitors require dedicated persistent fields on elements.
  * In `task1_visitor.puml`, the `"0..*"` multiplicity between `Task1Demo` and `AirportElement` is embedded inside the label text (`обходить ("0..*")`) rather than declared as a formal UML association-end multiplicity.
  * Concrete visitors instantiate `DateTimeFormatter.ofPattern("HH:mm:ss")` on every `log(...)` invocation instead of reusing a `private static final` constant.

#### 2.2. Task 2 — Flight Schedule Draft (*Memento*)

* **Resolution of the Problem Statement:** Strict encapsulation of the internal schedule representation (`Map<String, FlightEntry> flights`) is enforced via the Narrow Interface pattern: external classes interact solely with `ScheduleMemento` (`getName()`, `getCreatedAt()`), while the concrete snapshot `ScheduleSnapshot` is declared as a `private static final` inner class inside `ScheduleEditor`. The caretaker `ScheduleHistory` manages multiple named versions without technical access to inspect or mutate their contents. Combining the immutable `FlightEntry` value object with `Collections.unmodifiableMap(new LinkedHashMap<>(...))` in `ScheduleSnapshot` eliminates aliasing side effects.
* **UML Diagram-to-Code Alignment:** The diagram `docs/diagrams/task2_memento.puml` (`task2_memento.png`) completely matches `org.example.task2`, accurately depicting all 6 types, visibility modifiers, static members (`TIME_FORMATTER`), stereotypes (`<<Originator>>`, `<<Memento>>`, `<<Concrete Memento>>`, `<<Caretaker>>`, `<<Value Object>>`, `<<Client>>`), inner-class nesting (`+--`), composition (`*-->`), aggregation (`o-->`), and multiplicities (`0..*`).
* **Scenario Reproduction and Logging:** `Task2Demo.run()` builds a 4-flight schedule, saves the `"базовий"` snapshot, applies edits, saves `"ранковий пік"`, performs additional risky edits, and then restores `"базовий"` followed by `"ранковий пік"`, printing the full schedule after each restoration. Logs conform to `[HH:mm:ss] [Source] event` and explicitly record BEFORE/AFTER flight states for each edit.
* **Academic Observations and Implementation Nuances:**
  * `ScheduleHistory.saveSnapshot(...)` overwrites an existing entry in `LinkedHashMap` silently when a duplicate version name is supplied.
  * `FlightEntry` models `departureTime` as a `String`, which is sufficient for domain demonstration but lacks type-level temporal validation compared to `java.time.LocalTime`.

---

### 3. Peer Review of Task 3 (*Iterator*)
**Author:** Eduard  
**Reviewer:** Demian Mysiv

* **Resolution of the Problem Statement:** The composite cabin storage (`TreeMap<Integer, List<Passenger>> seatsByRow` and a separate `List<Passenger> infantsWithoutSeats`) is fully encapsulated inside `FlightCabin`. Services traverse passengers strictly through `PassengerCollection` and `PassengerIterator` without knowledge of internal data structures. Distinct traversal algorithms are isolated into `BoardingIterator` (back-to-front rows), `CateringIterator` (front-to-back rows including infants), and `SecurityIterator` (filtering passengers with special security notes across both seated passengers and infants). Concurrent traversal independence is guaranteed by each iterator maintaining its own `cursor` and isolated traversal list.
* **UML Diagram-to-Code Alignment:** The diagram `docs/diagrams/task3.puml` (`task3.png`) faithfully represents all 8 classes and interfaces in `org.example.task3`, including fields, methods, visibility modifiers (`+`, `-`), static members of `Main`, stereotypes (`<<Aggregate>>`, `<<ConcreteAggregate>>`, `<<Iterator>>`, `<<ConcreteIterator>>`, `<<Client>>`), and relationships with multiplicities (`1`, `0..*`).
* **Scenario Reproduction and Logging:** `Main.runCabinTraversalDemo()` reproduces back-to-front boarding traversal, front-to-back catering traversal with infants, and interleaved step-by-step execution of two simultaneous iterators (`CateringIterator` and `SecurityIterator`), proving non-interference. Console output follows `[HH:mm:ss] [Source] event` and reports cabin state before registration, after registration, and after traversals.
* **Academic Observations and Implementation Nuances:**
  * *Entry-Point Structure:* Package `org.example.task3` defines a standalone `Main` class rather than a `Task3Demo` class invoked from `org.example.Main.runSituation3()`, introducing structural asymmetry across the repository's task packages.
  * *Diagram-to-Code Typing Nuance:* While `task3.puml` models a client dependency on `PassengerCollection`, `org.example.task3.Main` declares the collection variable using the concrete type `FlightCabin` because `addPassenger` and `getTotalPassengersCount` are not part of `PassengerCollection`. Additionally, the `Passenger` class on the diagram omits a role stereotype (such as `<<Element>>` or `<<Domain Model>>`).
  * *Traversal Strategy and Domain Assumption:* All three concrete iterators materialize a flattened copy of passengers in their constructors (*eager snapshot*). This design guarantees isolation and immunity to concurrent modification at the cost of O(N) auxiliary memory per active iterator. Furthermore, `BoardingIterator` accepts only `seatsByRow` and excludes `infantsWithoutSeats`, which aligns with infants boarding alongside accompanying adults, though this assumption is implicit in the boarding log.

---

### 4. Architectural Justification of Design Pattern Selection

| Task | Selected Pattern | Primary Architectural Justification | Inapplicability of Alternative Patterns |
| :--- | :--- | :--- | :--- |
| **Task 1.** Operations on Airport Infrastructure | **Visitor** | The set of infrastructure element types is stable (4 classes), whereas operations over them expand frequently. Separating operations into visitor classes with double dispatch enables type-specific processing without altering element classes. | *Iterator* addresses traversal order rather than polymorphic operation extensibility; *Memento* addresses state capture and restoration. |
| **Task 2.** Flight Schedule Draft | **Memento** | Multiple checkpoints of an editor's internal state must be saved and restored arbitrarily without exposing internal fields. Splitting responsibilities into `Originator`, narrow `Memento`, and `Caretaker` preserves strict encapsulation. | *Visitor* and *Iterator* do not provide encapsulated state snapshotting or rollback semantics. |
| **Task 3.** Flight Passenger Traversal | **Iterator** | Passenger data is stored in a composite structure (row-indexed map plus a separate infant list), while services require multiple independent traversal orders. Encapsulating traversal logic and cursor state decouples clients from storage changes. | *Visitor* does not abstract custom traversal order, filtering, or concurrent step-by-step iteration; *Memento* is unrelated to collection traversal. |

---

### 5. Requirements Compliance Summary

| Evaluation Criterion | Task 1 (*Visitor*) | Task 2 (*Memento*) | Task 3 (*Iterator*) |
| :--- | :---: | :---: | :---: |
| Correct pattern identification | Met | Met | Met |
| Problem statement resolution | Met | Met | Met |
| No UI, DB, or third-party libraries | Met | Met | Met |
| Demonstration scenario coverage | Met | Met | Met |
| Log format `[time] [source] event` | Met | Met | Met |
| Before/after object state visibility | Met | Met | Met |
| UML diagram in `docs/diagrams/` (`.puml` + `.png`) | Met | Met | Met |
| UML-to-code fidelity | High (minor remarks) | Complete | High (minor remarks) |