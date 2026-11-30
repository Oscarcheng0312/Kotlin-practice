package exercises.e04

// =====================================================================
// EXERCISES 04 — Collections & Lambdas  (after lessons/L04_CollectionsLambdas.kt)
// Challenge: solve each one as a single expression chain — no for-loops!
// Check: ./gradlew test --tests "exercises.E04*"
// =====================================================================

data class Employee(val name: String, val department: String, val salary: Int, val age: Int)

// 1. Names ordered by salary, highest first.
fun namesSortedBySalaryDesc(employees: List<Employee>): List<String> = TODO()

// 2. department -> average salary. Hint: groupBy + mapValues + average()
fun averageSalaryByDepartment(employees: List<Employee>): Map<String, Double> = TODO()

// 3. department -> name of the oldest employee in it. Hint: maxBy
fun oldestPerDepartment(employees: List<Employee>): Map<String, String> = TODO()

// 4. Departments that have MORE than n employees.
fun departmentsWithMoreThan(employees: List<Employee>, n: Int): Set<String> = TODO()

// 5. Count words, case-insensitive. Words are runs of letters a-z;
//    everything else is a separator. "Hi, hi! Bye." -> {hi=2, bye=1}
//    Hint: lowercase(), split(Regex("[^a-z]+")), groupingBy { it }.eachCount()
fun wordFrequency(text: String): Map<String, Int> = TODO()

// 6. The n most frequent words; ties broken alphabetically.
//    Hint: sortedWith(compareByDescending<...> { it.value }.thenBy { it.key })
fun topWords(text: String, n: Int): List<String> = TODO()

// 7. One line per employee, sorted by name: "<name>: <salary>", joined with "\n".
//    Hint: joinToString(separator) { transform }
fun payrollReport(employees: List<Employee>): String = TODO()
