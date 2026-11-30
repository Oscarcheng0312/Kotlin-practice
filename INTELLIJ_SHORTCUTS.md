# IntelliJ IDEA Shortcuts (快捷键) — for this course

Shortcuts below use the default **macOS** keymap. The default **Windows/Linux** keymap is shown in the last column.
`⌘` Cmd · `⌥` Option · `⌃` Control · `⇧` Shift

> **Two things to set up first on a Mac**
> 1. **F-keys:** many shortcuts use F1–F12. On a MacBook, either hold `fn` or enable
>    *System Settings → Keyboard → "Use F1, F2, etc. keys as standard function keys"*.
> 2. **Check your keymap:** *IntelliJ IDEA → Settings (⌘,) → Keymap* should say **macOS**.
>    This is also where you can search for and change any shortcut.

---

## 0. The only two you must remember

| Action | macOS | Win/Linux |
|---|---|---|
| **Find Action** (search any command by name and see its shortcut) | `⌘⇧A` | `Ctrl+Shift+A` |
| **Search Everywhere** (files, classes, actions, settings) | `⇧` `⇧` (double Shift) | `Shift` `Shift` |

Forgot a shortcut? Press `⌘⇧A`, type "run", "rename" or "bytecode", and the shortcut appears next to the result.

---

## 1. Running code ▶ (what you'll use most in this course)

| Action | macOS | Win/Linux |
|---|---|---|
| **Run the current file / test at caret** | `⌃⇧R` | `Ctrl+Shift+F10` |
| **Debug the current file / test at caret** | `⌃⇧D` | — (use the gutter ▶ → Debug) |
| Re-run the last configuration | `⌃R` | `Shift+F10` |
| Debug the last configuration | `⌃D` | `Shift+F9` |
| Choose what to run (popup) | `⌃⌥R` | `Alt+Shift+F10` |
| Stop | `⌘F2` | `Ctrl+F2` |
| Re-run only failed tests | `⌃R` in the test panel, or the ↻ "Rerun Failed Tests" button | |

> 💡 **About `Ctrl+Shift+E`:** that isn't the run shortcut. On macOS, "run the file" is **`⌃⇧R`**,
> and `⌘⇧E` is "Recent Locations". You may be remembering `Ctrl+Shift+F10` from Windows/Linux.

**"Context" matters.** `⌃⇧R` runs whatever the caret is in:
- caret inside `fun main()` in a lesson → runs that lesson
- caret inside one `@Test` function → runs **just that test**
- caret on the test class name → runs **all tests in the class**
- right-click a folder (such as `src/test/kotlin/exercises`) → *Run 'Tests in …'*

Clicking the green ▶ in the left gutter next to `fun main()` or a test does the same thing.

---

## 2. Navigating

| Action | macOS | Win/Linux |
|---|---|---|
| Go to class | `⌘O` | `Ctrl+N` |
| Go to file | `⌘⇧O` | `Ctrl+Shift+N` |
| Go to symbol (function/property) | `⌘⌥O` | `Ctrl+Alt+Shift+N` |
| Recent files | `⌘E` | `Ctrl+E` |
| Recent locations | `⌘⇧E` | `Ctrl+Shift+E` |
| **Jump between code ↔ its test** (exercise ↔ test file!) | `⌘⇧T` | `Ctrl+Shift+T` |
| Go to declaration (or `⌘`+click) | `⌘B` | `Ctrl+B` |
| Go to implementation | `⌘⌥B` | `Ctrl+Alt+B` |
| Find usages | `⌥F7` | `Alt+F7` |
| File structure (list functions in file) | `⌘F12` | `Ctrl+F12` |
| Back / forward | `⌘[` / `⌘]` | `Ctrl+Alt+←` / `→` |
| Next / previous error | `F2` / `⇧F2` | `F2` / `Shift+F2` |
| Go to line | `⌘L` | `Ctrl+G` |

---

## 3. Understanding Kotlin code (very useful while learning)

| Action | macOS | Win/Linux |
|---|---|---|
| **Show the inferred type** of an expression | `⌃⇧P` | `Ctrl+Shift+P` |
| Quick documentation | `F1` (or `⌃J`) | `Ctrl+Q` |
| Parameter info (inside `(...)`) | `⌘P` | `Ctrl+P` |
| **Show intention actions / quick-fix** | `⌥↩` | `Alt+Enter` |
| Show Kotlin bytecode → Decompile to Java | `⌘⇧A` → type "Kotlin Bytecode" | `Ctrl+Shift+A` → same |

> 💡 **`⌥↩` (Alt+Enter) is the most useful key for learning Kotlin.** On any yellow or red
> highlight it suggests the idiomatic fix, for example "Convert to expression body",
> "Replace with safe call `?.`" or "Add `when` branches".
>
> 💡 `⌃⇧P` answers "what type is this?" whenever Kotlin's type inference hides it.
> You can also turn on type hints: *Settings → Editor → Inlay Hints → Kotlin → Types*.

---

## 4. Editing

| Action | macOS | Win/Linux |
|---|---|---|
| Basic code completion | `⌃Space` | `Ctrl+Space` |
| Comment / uncomment line | `⌘/` | `Ctrl+/` |
| Duplicate line | `⌘D` | `Ctrl+D` |
| Delete line | `⌘⌫` | `Ctrl+Y` |
| Move line up/down | `⌥⇧↑` / `⌥⇧↓` | `Alt+Shift+↑` / `↓` |
| Expand / shrink selection | `⌥↑` / `⌥↓` | `Ctrl+W` / `Ctrl+Shift+W` |
| Select next occurrence (multi-cursor) | `⌃G` | `Alt+J` |
| Reformat code | `⌘⌥L` | `Ctrl+Alt+L` |
| Optimize imports | `⌃⌥O` | `Ctrl+Alt+O` |
| Generate (override, toString, …) | `⌘N` | `Alt+Insert` |
| Surround with (if / try / …) | `⌘⌥T` | `Ctrl+Alt+T` |
| Undo / redo | `⌘Z` / `⌘⇧Z` | `Ctrl+Z` / `Ctrl+Shift+Z` |

Live template: type `main` then `Tab` in an empty `.kt` file to create `fun main() {}`.

---

## 5. Refactoring

| Action | macOS | Win/Linux |
|---|---|---|
| **Rename** (everywhere, safely) | `⇧F6` | `Shift+F6` |
| Refactor This (menu of all refactorings) | `⌃T` | `Ctrl+Alt+Shift+T` |
| Extract variable | `⌘⌥V` | `Ctrl+Alt+V` |
| Extract function | `⌘⌥M` | `Ctrl+Alt+M` |
| Inline variable/function | `⌘⌥N` | `Ctrl+Alt+N` |
| Change signature | `⌘F6` | `Ctrl+F6` |

---

## 6. Debugging

| Action | macOS | Win/Linux |
|---|---|---|
| Toggle breakpoint | `⌘F8` (or click the gutter) | `Ctrl+F8` |
| Step over | `F8` | `F8` |
| Step into | `F7` | `F7` |
| Step out | `⇧F8` | `Shift+F8` |
| Resume | `⌘⌥R` | `F9` |
| **Evaluate expression** | `⌥F8` | `Alt+F8` |

Coroutines tip: while debugging Lesson 8, open the **Coroutines** tab in the Debug window to see
every coroutine and its state.

---

## 7. Windows and panels

| Action | macOS | Win/Linux |
|---|---|---|
| Project tree | `⌘1` | `Alt+1` |
| Run window | `⌘4` | `Alt+4` |
| Debug window | `⌘5` | `Alt+5` |
| Terminal | `⌥F12` | `Alt+F12` |
| Hide all panels (focus mode) | `⌘⇧F12` | `Ctrl+Shift+F12` |
| Back to the editor | `Esc` | `Esc` |
| Settings | `⌘,` | `Ctrl+Alt+S` |

---

## Suggested workflow for each chapter

1. `⌘O` → type `L03` → open the lesson. `⌃⇧R` to run it.
2. Not sure what a type is? `⌃⇧P`. Curious what it compiles to? `⌘⇧A` → "Kotlin Bytecode" → **Decompile**.
3. `⌘O` → `E03` → open the exercise and write your solution. Use `⌥↩` on every warning.
4. `⌘⇧T` → jump to the test → put the caret on the class name → `⌃⇧R` to run it.
5. Test failed? Click it in the Run panel to see expected vs. actual. Fix it, then `⌃R` to re-run.
6. Done? `⌘⇧O` → `solutions/E03` to compare.

**Practice tip:** IntelliJ has a free built-in trainer under *Help → Learn IDE Features*.
Also try the **Key Promoter X** plugin. It shows the shortcut each time you click a button with the
mouse, so you pick them up naturally.
