package exercises.e04

data class Employee(val name: String, val department: String, val salary: Int, val age: Int)

fun namesSortedBySalaryDesc(employees: List<Employee>): List<String> =
    employees.sortedByDescending { it.salary }.map { it.name }

fun averageSalaryByDepartment(employees: List<Employee>): Map<String, Double> =
    employees.groupBy { it.department }.mapValues { (_, list) -> list.map { it.salary }.average() }

fun oldestPerDepartment(employees: List<Employee>): Map<String, String> =
    employees.groupBy { it.department }.mapValues { (_, list) -> list.maxBy { it.age }.name }

fun departmentsWithMoreThan(employees: List<Employee>, n: Int): Set<String> =
    employees.groupingBy { it.department }.eachCount().filterValues { it > n }.keys

fun wordFrequency(text: String): Map<String, Int> =
    text.lowercase()
        .split(Regex("[^a-z]+"))
        .filter { it.isNotEmpty() }
        .groupingBy { it }
        .eachCount()

fun topWords(text: String, n: Int): List<String> =
    wordFrequency(text).entries
        .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key })
        .take(n)
        .map { it.key }

fun payrollReport(employees: List<Employee>): String =
    employees.sortedBy { it.name }.joinToString("\n") { "${it.name}: ${it.salary}" }
