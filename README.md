# Kotlin for Java Developers — Beginner → Intermediate

A hands-on course: **read a lesson → solve exercises (tests tell you when you're right) → build a real backend-style project.**

Designed for someone with solid Java who's moving onto a Kotlin backend team.

---

## How this repo works

```
src/main/kotlin/
├── lessons/      L01..L08  — runnable, heavily commented lessons (click ▶ on main)
├── exercises/    E01..E08  — your work: replace every TODO()
└── project/                — capstone: Media Transcode Job Service (reference implementation)
src/test/kotlin/
├── exercises/              — tests that check your exercise answers
└── project/                — tests for the capstone
solutions/                  — reference answers (not compiled; peek only when stuck!)
```

**The loop for each chapter**

1. Open `lessons/L0X_*.kt`, read top to bottom, run its `main()` and compare the output to the code.
2. Change things and break things on purpose. Look at what the compiler says.
3. Open `exercises/E0X_*.kt` and replace each `TODO()`.
4. Run that chapter's tests (click ▶ next to the test class in IntelliJ, or use the terminal):
   ```bash
   ./gradlew test --tests "exercises.E01*"
   ```
5. When everything's green, compare your answer with `solutions/E0X_*.kt`. There's usually more than one good answer.

> ⚠️ Running a plain `./gradlew test` runs *every* exercise test, and the ones you haven't solved will fail. That's expected.
> Filter by chapter like above, or run just the project tests with `./gradlew test --tests "project.*"`.

**IntelliJ tips that speed up learning** (full shortcut guide: [`INTELLIJ_SHORTCUTS.md`](INTELLIJ_SHORTCUTS.md))
- **`⌃⇧R`** (macOS) / **`Ctrl+Shift+F10`** (Win/Linux) runs the file or test under the caret. **`⌃R`** / **`Shift+F10`** re-runs the last one.
- **Tools → Kotlin → Show Kotlin Bytecode → Decompile** turns any Kotlin file into the equivalent Java. This is the best way to see what `data class`, `val`, `object`, `by lazy` and so on actually generate.
- **Paste Java code into a `.kt` file.** IntelliJ offers to convert it to Kotlin. It's great for learning, but always tidy up the result.
- **Alt+Enter** on yellow highlights shows the idiomatic rewrite.

---

## Study plan (about 2–3 weeks at 1–2 h/day)

| # | Lesson | Exercise | Key ideas | Time |
|---|--------|----------|-----------|------|
| 1 | `L01_Basics` | `E01_Basics` | `val`/`var`, type inference, string templates, functions, default/named args, `if`/`when` as expressions, ranges | 2 h |
| 2 | `L02_NullSafety` | `E02_NullSafety` | `T?`, `?.`, `?:`, smart casts, `let`, why to avoid `!!`, Java platform types | 2 h |
| 3 | `L03_Classes` | `E03_Classes` | primary constructors, properties, `data class`, `open`/`override`, interfaces, `object`, `companion object`, `enum`, visibility | 3 h |
| 4 | `L04_CollectionsLambdas` | `E04_Collections` | read-only vs mutable collections, lambdas, `it`, trailing lambdas, `map`/`filter`/`groupBy`/`associate`, sequences | 3 h |
| 5 | `L05_SealedAndErrors` | `E05_Sealed` | sealed types, exhaustive `when`, no checked exceptions, `require`/`check`, `Result`, `Nothing` | 2 h |
| 6 | `L06_ExtensionsAndScopeFunctions` | `E06_Extensions` | extension functions/properties, `infix`, operators, `let`/`run`/`with`/`apply`/`also`, DSLs | 3 h |
| 7 | `L07_GenericsDelegationInterop` | `E07_Generics` | generics, `in`/`out` variance, `inline`/`reified`, `by lazy`, class delegation, value classes, `@JvmStatic` and friends | 3 h |
| 8 | `L08_Coroutines` | `E08_Coroutines` | `suspend`, `launch`/`async`, structured concurrency, cancellation, dispatchers, `Flow`, `Channel` | 4 h |
| 9 | **Capstone project** | — | everything above, combined | 6–10 h |

Chapters 1–4 are **beginner**, 5–7 are **lower-intermediate** and 8–9 are **intermediate**. Chapters 4, 5 and 8 show up most in real backend code, so don't rush them.

---

## Java → Kotlin cheat sheet

| Java | Kotlin |
|---|---|
| `final String s = "a";` | `val s = "a"` |
| `int n = 0;` | `var n = 0` |
| `public String f(int a) {...}` | `fun f(a: Int): String {...}` |
| `void` | `Unit` (usually omitted) |
| `Object` | `Any` |
| `new Foo()` | `Foo()` |
| `x instanceof Foo` + cast | `x is Foo` (smart cast) |
| `(Foo) x` | `x as Foo` / `x as? Foo` (null on failure) |
| `cond ? a : b` | `if (cond) a else b` |
| `switch` | `when` |
| `a.equals(b)` / `a == b` | `a == b` / `a === b` |
| `for (int i = 0; i < n; i++)` | `for (i in 0 until n)` |
| `static` members | `companion object` or top-level functions |
| Singleton pattern | `object` |
| POJO / `record` | `data class` |
| `extends` / `implements` | `: Base()` / `: Interface` |
| Classes open by default | Classes **final** by default (`open` to allow subclassing) |
| package-private default | **public** default; `internal` = module-wide |
| `Optional<T>` | `T?` |
| `list.stream().filter(..).map(..).collect(toList())` | `list.filter {..}.map {..}` |
| `CompletableFuture` | `suspend` / `async` / `await` |
| `throws IOException` | no checked exceptions |
| `String.format("%s has %d", a, b)` | `"$a has $b"` |
| Lombok `@Builder` | named + default arguments, `copy()` |

---

## Capstone: Media Transcode Job Service

A small version of what a media backend does: accept transcode jobs, validate them, queue them, process them on a pool of concurrent workers, track their state, and publish events.

```
 CreateJobRequest ──▶ JobService ──save──▶ JobRepository (in-memory, Mutex-protected)
                         │                        ▲
                         └──send JobId──▶ Channel │ update status
                                             │    │
                                   TranscodeWorkerPool (N coroutines) ──▶ SharedFlow<JobEvent>
```

Run the finished version:

```bash
./gradlew run                       # demo: submits jobs, one fails, one gets cancelled
./gradlew test --tests "project.*"  # 9 tests, including concurrency tests on virtual time
```

### Build it yourself (recommended)

The code in `src/main/kotlin/project/` is the **reference implementation**. To get the most out of it, build your own version first in a new package, e.g. `src/main/kotlin/myproject/`, one milestone at a time. Only peek at the reference when you're stuck. Each milestone is marked with a comment in the reference files.

**Milestone 1: Domain model** (`domain/Models.kt`) · *Lessons 3, 5, 7*
- `JobId` as a `@JvmInline value class` with a `random()` factory in a companion object
- `Preset` enum with `width`, `height`, `bitrateKbps` and a computed `workUnits`
- `JobStatus` as a sealed interface: `Queued`, `Running(progress)`, `Completed(outputUri)`, `Failed(reason)`, `Cancelled`, plus `isTerminal` and `label`
- `Job` data class, and a `CreateJobRequest` holding raw input

**Milestone 2: Errors as values** (`domain/Outcome.kt`) · *Lessons 5, 7*
- `JobError` sealed interface: `Validation`, `NotFound`, `InvalidTransition`
- a generic `Outcome<out T>` with `Ok`/`Err`, and `map`, `getOrNull`, `getOrThrow` extensions
- ✋ Ask yourself: why is `Err` an `Outcome<Nothing>`? (Hint: variance.)

**Milestone 3: Repository** (`repository/JobRepository.kt`) · *Lessons 3, 8*
- `interface JobRepository` with suspend `save`, `findById`, `findAll`, `update(id, transform)`
- `InMemoryJobRepository` that guards a private `MutableMap` with a coroutine `Mutex`
- ✋ Why `Mutex` instead of `synchronized`? (`synchronized` blocks the thread, while `Mutex` suspends.)

**Milestone 4: Service** (`service/JobService.kt`) · *Lessons 2, 4, 5*
- `submit()` validates the request and collects **all** problems with `buildList`, then saves and queues
- `get()`, `list(status)` (sorted by priority desc, then createdAt), `cancel()` (rejects terminal jobs), `stats()`
- inject `clock` and `idGenerator` as function types so tests are deterministic
- write `JobServiceTest` **before** looking at the reference test

**Milestone 5: Worker pool** (`worker/TranscodeWorkerPool.kt`) · *Lesson 8*
- N coroutines consume from a `Channel<JobId>`
- each job runs `preset.workUnits` steps, updates progress, and finishes as `Completed` or `Failed`
- skip jobs cancelled while queued, and stop if a job is cancelled mid-flight
- publish a `JobEvent` on a `MutableSharedFlow` while exposing only `SharedFlow`
- rethrow `CancellationException`
- test it with `runTest`, using `currentTime` to *prove* the workers run in parallel

**Milestone 6: Wire it up** (`Main.kt`)
- build every component by hand in `main` (manual dependency injection)
- subscribe to events, submit jobs, wait for completion, print a report, then shut down cleanly (close the channel, join the workers)

### Extension challenges (intermediate+)

Pick any once the base project works:
1. **Retries:** retry a failed step up to 3 times with exponential backoff (reuse your `retry` from E08).
2. **Priority scheduling:** higher-priority jobs should start first. Hint: replace the FIFO `Channel` with a `PriorityQueue` guarded by a `Mutex`, plus a signal channel.
3. **Timeouts:** fail any job that runs longer than X seconds, using `withTimeout`.
4. **Progress streaming:** add `fun watch(id: JobId): Flow<JobStatus>` that emits until the job is terminal (`events.filter{}.map{}.transformWhile{}`).
5. **HTTP API:** add [Ktor](https://ktor.io) and expose `POST /jobs`, `GET /jobs/{id}`, `GET /jobs?status=`, `DELETE /jobs/{id}`. Map `JobError` to 400/404/409.
6. **Persistence:** add a second `JobRepository` implementation that saves to a JSON file using `kotlinx.serialization`. The service shouldn't change at all.

---

## After this course

- **[Kotlin Koans](https://play.kotlinlang.org/koans):** short in-browser exercises, a good review
- **[Kotlin docs: Coroutines guide](https://kotlinlang.org/docs/coroutines-guide.html):** read it after Lesson 8
- **[Kotlin idioms](https://kotlinlang.org/docs/idioms.html)** and **[coding conventions](https://kotlinlang.org/docs/coding-conventions.html)**
- *Kotlin in Action, 2nd ed.* is the best book for Java developers
- At work: read your team's code with the decompiler trick, and look for the patterns from Lessons 5, 6 and 8. You'll see them everywhere.
