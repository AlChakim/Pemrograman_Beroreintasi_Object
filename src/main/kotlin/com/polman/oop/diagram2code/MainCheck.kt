package com.polman.oop.diagram2code

fun main() {
    println("=== TEMPLAT OOP: Semua kelas sudah diimplementasikan dengan benar ===")

    try {
        val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
        val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
        val lib = Librarian("L001", "Sari", "LIB-777")

        println(m1.showInfo())
        println(m2.showInfo())
        println(lib.showInfo())

        m1.name = "   Ani Putri   "
        println("Nama m1: '${m1.name}'")

        println("Fee REGULAR (3 hari): ${m1.calculateFee(3)}")
        println("Fee PLATINUM (3 hari): ${m2.calculateFee(3)}")
        println("Fee Librarian (3 hari): ${lib.calculateFee(3)}")

        val b1 = Book("B001", "Clean Code", "Robert C. Martin", 2008, 2)
        println(b1.info())
        println("loan(m1) = ${b1.loan(m1)} -> stok=${b1.available()}")
        println("loan(m2) = ${b1.loan(m2)} -> stok=${b1.available()}")
        println("loan(m1) (habis) = ${b1.loan(m1)} -> stok=${b1.available()}")
        b1.returnOne()
        println("Setelah returnOne -> stok=${b1.available()}")

        try {
            b1.returnOne() // masih aman
            b1.returnOne() // stok penuh -> lempar exception
        } catch (e: IllegalArgumentException) {
            println("OK: exception over-capacity -> ${e.message}")
        }

    } catch (e: Exception) {
        println("Terjadi error: ${e.message}")
    }
}
