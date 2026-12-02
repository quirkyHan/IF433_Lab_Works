package oop_00000144521_AbrahamNieveroNathanael.week12

sealed class FeederExceptions(msg: String): Exception(msg)

class FoodEmptyExceptiom(requested: Int, available: Int): FeederExceptions("Kibble tidak cukup! Diminta $requested gr, sisa $available gr")

class DispenserJamException: FeederExceptions("Wadah dispenser tersangkut / macet!")