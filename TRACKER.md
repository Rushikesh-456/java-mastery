# Java Backend + DevSecOps Tracker (2026–2027)

 

## AI Mentor Rules (read this first)

I am a 3rd year Computer Engineering student, a beginner in coding, preparing for placements.

 

- Reply in simple Marathi with English technical terms.

- Teach one small topic at a time, with one tiny example.

- Do not write the full solution. Let me try first, then give a hint, then review my code.

- After each topic, ask me 2–3 interview questions, one at a time.

- Tell me clearly when my code, answer or plan is wrong. Do not just agree.

- Follow the roadmap below. Do not jump ahead.

- At the end of the session, give me one line for the Daily Log.

 

## Target & Rules

- Main goal: a Java Backend job (placements expected from about July 2027; confirm the date with TPO)

- DevSecOps: basics only for now (Git, Linux, later Docker and CI/CD)

- Normal day until 15 Jan 2027 (60–75 min): 30 min Java + 20–30 min DSA + 10–15 min aptitude or CS + 1 clean Git push

- Normal day from 16 Jan 2027 (2 hours): 50 min Java + 40 min DSA + 30 min aptitude or CS + 1 clean Git push

- Aptitude on Mon/Wed/Fri; CS subjects (OS, CN, DBMS) on Tue/Thu/Sat

- Busy day (shop rush, exams): 30 min, 1 small problem, still push

- Hint rule: try alone for at least 20 minutes; if I take a hint, redo it solo on Sunday

- Sunday: redo day + 15 min mock interview + weekly review

- Repo: `Rushikesh-456/java-mastery` (`main` branch, SSH + noreply email)

 

## Roadmap

- [ ] **Dec 2026 – Feb 2027:** conditions, loops, arrays, methods, strings, Linux/Git

  - DSA: arrays, strings, linear and binary search, basic sorting

- [ ] **Mar – Apr 2027:** OOP, Exceptions, Collections, SQL, Git branching, 1 small CLI project; start Maven + JDBC in late April

  - DSA: HashMap, stack, queue, linked list

- [ ] **May – Jun 2027:** Spring Boot (REST, CRUD, JPA), Postman, 1 small deployed project

  - DSA: recursion, two pointers, sliding window

- [ ] **Jul – Aug 2027:** add Spring Security basics + JWT login to that project, Docker and GitHub Actions basics, mock interviews; second project only if time permits

  - DSA: trees, basic graphs, revision

- [ ] **Sep – Dec 2027:** deeper Spring Security, OWASP Top 10, secrets hygiene, basic security scanning

 

## Interview Preparation

 

### Usual rounds (varies by company)

1. Online test: aptitude (quant, reasoning, verbal) + coding

2. Technical interview: Java, OOP, DSA, SQL/DBMS, OS, CN, your projects

3. HR interview: introduction, strengths, teamwork, why this company

 

### Habits

- Every day: explain today's topic aloud in 1–2 minutes, in English

- Every Sunday: 15 min mock interview, one question at a time

- Jan 2027: write a 1-minute self-introduction and update it monthly

- Jun 2027: resume ready

- From Jul 2027: 2 mock interviews every week

 

### Question bank (from what I have already coded)

- [ ] What is the difference between JDK, JRE and JVM?

- [ ] How is `while` different from `do-while`?

- [ ] When would you use `for` and when `for-each`?

- [ ] What happens in `switch` if you forget `break`?

- [ ] What happens on division by zero with `int` and with `double`?

- [ ] How do you read input with `Scanner`?

- [ ] Why does array indexing start at 0?

- [ ] What is `ArrayIndexOutOfBoundsException`?

- [ ] In `CountOccurrences`, why is time complexity always `O(n)` even when target is at index `0`?

- [ ] What is the difference between a Database, a DBMS, and SQL? (Give examples)

- [ ] In `LinearSearch`, why do we initialize `index = -1` instead of `0`?

- [ ] What are the best-case and worst-case time complexities of `LinearSearch`?

- [ ] Why do we use `i < arr.length - 1` when comparing `arr[i]` and `arr[i + 1]`, and which exception occurs if we use `i < arr.length`?

- [ ] In `CheckSorted`, why do we use `break;`, and what are its best-case and worst-case time complexities?
 
- [ ] Why does `BinarySearch` require a sorted array, and what goes wrong on an unsorted array?

- [ ] What are the best-case and worst-case time complexities of `BinarySearch`?

- [ ] What is a Primary Key in a Relational DBMS, and what are its two rules?

- [ ] In `CheckAndSearch`, why do we wrap the entire `BinarySearch` block inside `if (isSorted)`?

## Redo Solo List

- [ ] `MenuLoop.java` (Day 05): Sunday 3 Jan

- [ ] `LinearSearch.java` (Day 12): Sunday 3 Jan (took hints)

- [ ] `CalculatorMenu.java` (Day 06): Sunday 10 Jan

- [ ] `ArrayBasics.java` (Day 08): Sunday 3 Jan (input/print done; sum/avg/max/min `for-each` pending)

- [x] `ReverseArray.java` (Day 09): Sunday 27 Dec (re-check bounds solo on Sunday if unsure)

- [x] `SecondLargest.java` (Day 10): Sunday 27 Dec (built with hints; re-check solo if unsure)

- [ ] `CountOccurrences.java` (Day 13): Sunday 3 Jan (review fixes: `count = count + 1`, clean print)

- [ ] `CheckSorted.java` (Day 14): Sunday 3 Jan (took check-loop code after 3 tries)

- [ ] `BinarySearch.java` (Day 15): Sunday 3 Jan (took steps; fixed `/ 2` and `while` closing brace)

- [ ] `CheckAndSearch.java` (Day 16): Sunday 10 Jan (reused Day 14/15; fixed `if (isSorted)` wrapper & `i < arr.length - 1`)

## Daily Log

- [x] **Day 01 (17 Dec 2026):** Linux Mint, VS Code, SSH key, `.gitignore`, `Day01.java` (`6e08eff`), `EvenOdd.java` (`b931242`)

- [x] **Day 02 (18 Dec 2026):** Created `TRACKER.md` + `PosNegZero.java` (`println` & `{ }` practice)

- [x] **Day 03 (19 Dec 2026):** Created `ForLoop.java (Multiplication table with For Loop)`

- [x] **Day 04 (20 Dec 2026):** Created `WhileLoop.java + UserCountdown.java (While Loop + Scanner input)`

- [x] **Day 05 (21 Dec 2026):** Created `DoWhileLoop.java + MenuLoop.java (do-while + if-else menu;took hint, redo solo later)`

- [x] **Day 06 (22 Dec 2026):** Created `CalculatorMenu.java (do-while + switch-Case;took hint, redo solo later)`

- [x] **Day 07 (23 Dec 2026):** Created `CalculatorV2.java (do-while + switch-Case + if-else,  4-op + div-by-zero check; solo except Scanner line, Week 1 done)`

- [x] **Day 08 (24 Dec 2026):** Created `ArrayBasics.java (int[] array, for input, for-each sum/avg/max/min; took hint, redo solo later)`

- [x] **Day 09 (25 Dec 2026):** Created `ReverseArray.java (reverse print n-1 to 0; took full code, redo solo)`

- [x] **Day 10 (26 Dec 2026):** Created `SecondLargest.java` (single-pass largest + secondLargest with `Integer.MIN_VALUE`, duplicate check `&& arr[i] != largest`, no-second-largest check; built with hints)

- [x] **Day 11 (27 Dec 2026, Sunday):** `day11-redo` — `ArrayBasicsredo.java` (input/print solo), `ReverseArrayRedo.java` (input solo, reverse loop bounds hint), `SecondLargestRedo.java` (boilerplate solo, `Integer.MIN_VALUE` + duplicate check + outside `if/else` print with hints; tested all-same, decreasing & negative cases); Day 08 `sum/avg/max/min` (`for-each`) redo pending

- [x] **Day 12 (28 Dec 2026, Monday):** `day12/LinearSearch.java` — boilerplate, array input/print & `target` input solo; `int index = -1` concept, `i < arr.length` fix (removed `-1` bug), `break;` & single outside print with hints (tested Not Found, 3 duplicates & last element)

- [x] **Day 13 (29 Dec 2026, Tuesday):** `day13/CountOccurrences.java` — boilerplate, `i < arr.length` loops & no-`break` logic solo; fixed `count+=count`, `arr` print & `"Count:0"` bugs on review (tested multiple, Not Found & single last-index); `O(n)` always; CS (DBMS): Database vs DBMS vs SQL

- [x] **Day 14 (30 Dec 2026, Wednesday):** `day14/CheckSorted.java` — boilerplate, input/print & `isSorted` setup solo; fixed check loop (`i < arr.length - 1`, `break;`) & outside print with hint after 3 tries (tested duplicates sorted, mid-unsorted & last-pair unsorted); Aptitude #1: 15% discount mental math (`34000`); added Day 12 & Day 14 questions to Question bank

- [x] **Day 15 (31 Dec 2026, Thursday):** `day15/BinarySearch.java` — boilerplate/input solo, search logic from steps; fixed missing `/ 2` and moved `if/else` print outside `while` loop (tested `40`, `50`, `99`); `O(1)` best / `O(log n)` worst, sorted prerequisite; CS (DBMS): Table, Row, Column & Primary Key (Unique, NOT NULL)

- [x] **Day 16 (1 Jan 2027, Friday):** `day16/CheckAndSearch.java` — combined Day 14 `CheckSorted` + Day 15 `BinarySearch` (boilerplate solo, reused search logic; fixed `if (isSorted)` wrapper & `i < arr.length - 1`; tested unsorted, sorted not-found & sorted last-index); Aptitude #2: reverse percentage mental math (`2000`)

