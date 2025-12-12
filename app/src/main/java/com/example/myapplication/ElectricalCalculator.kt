package com.example.electricalcalculator

import kotlin.math.sqrt
import kotlin.math.pow

object ElectricalCalculator {

    fun calculateAllLoads(equipmentList: List<ElectricalEquipment>): CalculationResults {
        require(equipmentList.size == 10) { "Expected 10 equipment items" }

        val individualCurrents = mutableListOf<Double>()
        for (i in 0 until 10) {
            val eq = equipmentList[i]
            val current = calculateIndividualCurrent(eq)
            individualCurrents.add(current)
        }

        val kv = calculateGroupUtilizationFactor(equipmentList.subList(0, 8))
        val ne = calculateEffectiveEquipmentCount(equipmentList.subList(0, 8))
        val pp = calculateActivePower(equipmentList.subList(0, 8))
        val qp = calculateReactivePower(equipmentList.subList(0, 8))
        val sp = calculateApparentPower(pp, qp)
        val ipShr = pp / equipmentList[0].voltage

        val kv2 = calculateGroupUtilizationFactor(equipmentList.subList(8, 10))
        val ne2 = calculateEffectiveEquipmentCount(equipmentList.subList(8, 10))
        val pp2 = calculateActivePower(equipmentList.subList(8, 10))
        val qp2 = calculateReactivePower(equipmentList.subList(8, 10))
        val sp2 = calculateApparentPower(pp2, qp2)
        val ipShr2 = pp2 / equipmentList[8].voltage


        val kvAll = calculateWorkshopUtilizationFactor(equipmentList)
        val neAll = calculateWorkshopEffectiveCount(equipmentList)
        val ppAll = calculateWorkshopActivePower(equipmentList)
        val qpAll = calculateWorkshopReactivePower(equipmentList)
        val spAll = calculateApparentPower(ppAll, qpAll)
        val ipShrAll = ppAll / equipmentList[8].voltage

        return CalculationResults(
            ip1 = individualCurrents[0].format(2),
            ip2 = individualCurrents[1].format(2),
            ip3 = individualCurrents[2].format(2),
            ip4 = individualCurrents[3].format(2),
            ip5 = individualCurrents[4].format(2),
            ip6 = individualCurrents[5].format(2),
            ip7 = individualCurrents[6].format(2),
            ip8 = individualCurrents[7].format(2),
            ip9 = individualCurrents[8].format(2),
            ip10 = individualCurrents[9].format(2),
            kv = kv.format(2),
            ne = ne.format(2),
            pp = pp.format(2),
            qp = qp.format(2),
            sp = sp.format(2),
            ipShr = ipShr.format(2),
            kv2 = kv2.format(2),
            ne2 = ne2.format(2),
            pp2 = pp2.format(2),
            qp2 = qp2.format(2),
            sp2 = sp2.format(2),
            ipShr2 = ipShr2.format(2),
            kvAll = kvAll.format(2),
            neAll = neAll.format(2),
            ppAll = ppAll.format(2),
            qpAll = qpAll.format(2),
            spAll = spAll.format(2),
            ipShrAll = ipShrAll.format(2)
        )
    }

    private fun calculateIndividualCurrent(equipment: ElectricalEquipment): Double {
        val denominator = sqrt(3.0) * equipment.voltage * equipment.cosPhi * equipment.efficiency
        return if (denominator != 0.0) {
            (equipment.quantity * equipment.power) / denominator
        } else {
            0.0
        }
    }

    private fun calculateGroupUtilizationFactor(equipmentList: List<ElectricalEquipment>): Double {
        var numerator = 0.0
        var denominator = 0.0

        for (eq in equipmentList) {
            numerator += eq.quantity * eq.power * eq.utilization
            denominator += eq.quantity * eq.power
        }

        return if (denominator != 0.0) numerator / denominator else 0.0
    }

    private fun calculateEffectiveEquipmentCount(equipmentList: List<ElectricalEquipment>): Double {
        var sumQuantityPower = 0.0
        var sumQuantityPowerSquared = 0.0

        for (eq in equipmentList) {
            sumQuantityPower += eq.quantity * eq.power
            sumQuantityPowerSquared += eq.quantity * eq.power.pow(2)
        }

        val numerator = sumQuantityPower.pow(2)
        return if (sumQuantityPowerSquared != 0.0) numerator / sumQuantityPowerSquared else 0.0
    }

    private fun calculateActivePower(equipmentList: List<ElectricalEquipment>): Double {
        val kp = 1.25
        var sum = 0.0

        for (eq in equipmentList) {
            sum += eq.quantity * eq.power * eq.utilization
        }

        return kp * sum
    }

    private fun calculateReactivePower(equipmentList: List<ElectricalEquipment>): Double {
        val kp = 1.25
        var sum = 0.0

        for (eq in equipmentList) {
            val tanPhi = eq.tanPhi ?: 0.0
            sum += eq.quantity * eq.power * eq.utilization * tanPhi
        }

        return kp * sum
    }

    private fun calculateApparentPower(activePower: Double, reactivePower: Double): Double {
        return sqrt(activePower.pow(2) + reactivePower.pow(2))
    }

    private fun calculateWorkshopUtilizationFactor(equipmentList: List<ElectricalEquipment>): Double {
        var numerator = 0.0
        var denominator = 0.0

        for (i in 0 until 8) {
            val eq = equipmentList[i]
            numerator += (eq.quantity * eq.power * eq.utilization) * 3
            denominator += (eq.quantity * eq.power) * 3
        }

        for (i in 8 until 10) {
            val eq = equipmentList[i]
            numerator += eq.quantity * eq.power * eq.utilization
            denominator += eq.quantity * eq.power
        }

        return if (denominator != 0.0) numerator / denominator else 0.0
    }

    private fun calculateWorkshopEffectiveCount(equipmentList: List<ElectricalEquipment>): Double {
        var numerator = 0.0
        var denominator = 0.0

        for (i in 0 until 8) {
            val eq = equipmentList[i]
            numerator += (eq.quantity * eq.power) * 3
            denominator += (eq.quantity * eq.power.pow(2)) * 3
        }

        for (i in 8 until 10) {
            val eq = equipmentList[i]
            numerator += eq.quantity * eq.power
            denominator += eq.quantity * eq.power.pow(2)
        }

        val sumQuantityPower = numerator
        return if (denominator != 0.0) sumQuantityPower.pow(2) / denominator else 0.0
    }

    private fun calculateWorkshopActivePower(equipmentList: List<ElectricalEquipment>): Double {
        val kpAll = 0.7
        var sum = 0.0

        for (i in 0 until 8) {
            val eq = equipmentList[i]
            sum += (eq.quantity * eq.power * eq.utilization) * 3
        }

        for (i in 8 until 10) {
            val eq = equipmentList[i]
            sum += eq.quantity * eq.power * eq.utilization
        }

        return kpAll * sum
    }

    private fun calculateWorkshopReactivePower(equipmentList: List<ElectricalEquipment>): Double {
        val kpAll = 0.7
        var sum = 0.0

        for (i in 0 until 8) {
            val eq = equipmentList[i]
            val tanPhi = eq.tanPhi ?: 0.0
            sum += (eq.quantity * eq.power * eq.utilization * tanPhi) * 3
        }

        for (i in 8 until 10) {
            val eq = equipmentList[i]
            val tanPhi = eq.tanPhi ?: 0.0
            sum += eq.quantity * eq.power * eq.utilization * tanPhi
        }

        return kpAll * sum
    }

    private fun Double.format(digits: Int): String = "%.${digits}f".format(this)
}


data class ElectricalEquipment(
    val efficiency: Double,          // ηн
    val cosPhi: Double,              // cos φ
    val voltage: Double,             // Uн (кВ)
    val quantity: Double,            // n (шт)
    val power: Double,               // Рн (кВт)
    val utilization: Double,         // Кв
    val tanPhi: Double? = null       // tg φ
)

data class CalculationResults(

    val ip1: String,
    val ip2: String,
    val ip3: String,
    val ip4: String,
    val ip5: String,
    val ip6: String,
    val ip7: String,
    val ip8: String,
    val ip9: String,
    val ip10: String,

    val kv: String,
    val ne: String,
    val pp: String,
    val qp: String,
    val sp: String,
    val ipShr: String,

    val kv2: String,
    val ne2: String,
    val pp2: String,
    val qp2: String,
    val sp2: String,
    val ipShr2: String,

    val kvAll: String,
    val neAll: String,
    val ppAll: String,
    val qpAll: String,
    val spAll: String,
    val ipShrAll: String
)