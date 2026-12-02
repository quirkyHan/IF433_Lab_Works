package oop_00000144521_AbrahamNieveroNathanael.week12

fun dispenseKibble(requestedGram: Int, availableGram: Int, isJammed: Boolean): Int{
     require(requestedGram > 0){
        "Porsi Kibble harus lebih dari 0 gr"
    }

    if (isJammed){
        throw DispenserJamException()
    }

    if(requestedGram > availableGram){
        throw FoodEmptyExceptiom(requestedGram, availableGram)
    }

    return availableGram - requestedGram
}

fun main(){
    var currentKibbleStock = 50;

    try{
        dispenseKibble(80, currentKibbleStock, false)
    } catch(e: DispenserJamException){
        println("Error: ${e.message}")
    } catch (e: FoodEmptyExceptiom) {
        println("Error: ${e.message}")
    } catch (e: Exception) {
        println("Terjadi kesalahan: ${e.message}")
    } finally {
        println("Siklus pengecekan dispenser pagi selesai")
    }
}