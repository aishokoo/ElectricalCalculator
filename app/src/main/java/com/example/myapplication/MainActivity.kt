package com.example.electricalcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.example.myapplication.R
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    // Equipment 1: Шліфувальний верстат
    private lateinit var efficiency1: TextInputEditText
    private lateinit var cosPhi1: TextInputEditText
    private lateinit var voltage1: TextInputEditText
    private lateinit var quantity1: TextInputEditText
    private lateinit var power1: TextInputEditText
    private lateinit var utilization1: TextInputEditText
    private lateinit var tanPhi1: TextInputEditText

    // Equipment 2: Свердлильний верстат
    private lateinit var efficiency2: TextInputEditText
    private lateinit var cosPhi2: TextInputEditText
    private lateinit var voltage2: TextInputEditText
    private lateinit var quantity2: TextInputEditText
    private lateinit var power2: TextInputEditText
    private lateinit var utilization2: TextInputEditText
    private lateinit var tanPhi2: TextInputEditText

    // Equipment 3: Фигувальний верстат
    private lateinit var efficiency3: TextInputEditText
    private lateinit var cosPhi3: TextInputEditText
    private lateinit var voltage3: TextInputEditText
    private lateinit var quantity3: TextInputEditText
    private lateinit var power3: TextInputEditText
    private lateinit var utilization3: TextInputEditText
    private lateinit var tanPhi3: TextInputEditText

    // Equipment 4: Циркулярна пила
    private lateinit var efficiency4: TextInputEditText
    private lateinit var cosPhi4: TextInputEditText
    private lateinit var voltage4: TextInputEditText
    private lateinit var quantity4: TextInputEditText
    private lateinit var power4: TextInputEditText
    private lateinit var utilization4: TextInputEditText
    private lateinit var tanPhi4: TextInputEditText

    // Equipment 5: Прес
    private lateinit var efficiency5: TextInputEditText
    private lateinit var cosPhi5: TextInputEditText
    private lateinit var voltage5: TextInputEditText
    private lateinit var quantity5: TextInputEditText
    private lateinit var power5: TextInputEditText
    private lateinit var utilization5: TextInputEditText
    private lateinit var tanPhi5: TextInputEditText

    // Equipment 6: Полірувальний верстат
    private lateinit var efficiency6: TextInputEditText
    private lateinit var cosPhi6: TextInputEditText
    private lateinit var voltage6: TextInputEditText
    private lateinit var quantity6: TextInputEditText
    private lateinit var power6: TextInputEditText
    private lateinit var utilization6: TextInputEditText
    private lateinit var tanPhi6: TextInputEditText

    // Equipment 7: Фрезерний верстат
    private lateinit var efficiency7: TextInputEditText
    private lateinit var cosPhi7: TextInputEditText
    private lateinit var voltage7: TextInputEditText
    private lateinit var quantity7: TextInputEditText
    private lateinit var power7: TextInputEditText
    private lateinit var utilization7: TextInputEditText
    private lateinit var tanPhi7: TextInputEditText

    // Equipment 8: Вентилятор
    private lateinit var efficiency8: TextInputEditText
    private lateinit var cosPhi8: TextInputEditText
    private lateinit var voltage8: TextInputEditText
    private lateinit var quantity8: TextInputEditText
    private lateinit var power8: TextInputEditText
    private lateinit var utilization8: TextInputEditText
    private lateinit var tanPhi8: TextInputEditText

    // Equipment 9: Зварювальний трансформатор
    private lateinit var efficiency9: TextInputEditText
    private lateinit var cosPhi9: TextInputEditText
    private lateinit var voltage9: TextInputEditText
    private lateinit var quantity9: TextInputEditText
    private lateinit var power9: TextInputEditText
    private lateinit var utilization9: TextInputEditText
    private lateinit var tanPhi9: TextInputEditText

    // Equipment 10: Сушильна шафа
    private lateinit var efficiency10: TextInputEditText
    private lateinit var cosPhi10: TextInputEditText
    private lateinit var voltage10: TextInputEditText
    private lateinit var quantity10: TextInputEditText
    private lateinit var power10: TextInputEditText
    private lateinit var utilization10: TextInputEditText

    private lateinit var resultsText: TextView
    private lateinit var calculateButton: Button
    private lateinit var clearButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        efficiency1 = findViewById(R.id.efficiency1)
        cosPhi1 = findViewById(R.id.cosPhi1)
        voltage1 = findViewById(R.id.voltage1)
        quantity1 = findViewById(R.id.quantity1)
        power1 = findViewById(R.id.power1)
        utilization1 = findViewById(R.id.utilization1)
        tanPhi1 = findViewById(R.id.tanPhi1)

        efficiency2 = findViewById(R.id.efficiency2)
        cosPhi2 = findViewById(R.id.cosPhi2)
        voltage2 = findViewById(R.id.voltage2)
        quantity2 = findViewById(R.id.quantity2)
        power2 = findViewById(R.id.power2)
        utilization2 = findViewById(R.id.utilization2)
        tanPhi2 = findViewById(R.id.tanPhi2)

        efficiency3 = findViewById(R.id.efficiency3)
        cosPhi3 = findViewById(R.id.cosPhi3)
        voltage3 = findViewById(R.id.voltage3)
        quantity3 = findViewById(R.id.quantity3)
        power3 = findViewById(R.id.power3)
        utilization3 = findViewById(R.id.utilization3)
        tanPhi3 = findViewById(R.id.tanPhi3)

        efficiency4 = findViewById(R.id.efficiency4)
        cosPhi4 = findViewById(R.id.cosPhi4)
        voltage4 = findViewById(R.id.voltage4)
        quantity4 = findViewById(R.id.quantity4)
        power4 = findViewById(R.id.power4)
        utilization4 = findViewById(R.id.utilization4)
        tanPhi4 = findViewById(R.id.tanPhi4)

        efficiency5 = findViewById(R.id.efficiency5)
        cosPhi5 = findViewById(R.id.cosPhi5)
        voltage5 = findViewById(R.id.voltage5)
        quantity5 = findViewById(R.id.quantity5)
        power5 = findViewById(R.id.power5)
        utilization5 = findViewById(R.id.utilization5)
        tanPhi5 = findViewById(R.id.tanPhi5)

        efficiency6 = findViewById(R.id.efficiency6)
        cosPhi6 = findViewById(R.id.cosPhi6)
        voltage6 = findViewById(R.id.voltage6)
        quantity6 = findViewById(R.id.quantity6)
        power6 = findViewById(R.id.power6)
        utilization6 = findViewById(R.id.utilization6)
        tanPhi6 = findViewById(R.id.tanPhi6)

        efficiency7 = findViewById(R.id.efficiency7)
        cosPhi7 = findViewById(R.id.cosPhi7)
        voltage7 = findViewById(R.id.voltage7)
        quantity7 = findViewById(R.id.quantity7)
        power7 = findViewById(R.id.power7)
        utilization7 = findViewById(R.id.utilization7)
        tanPhi7 = findViewById(R.id.tanPhi7)

        efficiency8 = findViewById(R.id.efficiency8)
        cosPhi8 = findViewById(R.id.cosPhi8)
        voltage8 = findViewById(R.id.voltage8)
        quantity8 = findViewById(R.id.quantity8)
        power8 = findViewById(R.id.power8)
        utilization8 = findViewById(R.id.utilization8)
        tanPhi8 = findViewById(R.id.tanPhi8)

        efficiency9 = findViewById(R.id.efficiency9)
        cosPhi9 = findViewById(R.id.cosPhi9)
        voltage9 = findViewById(R.id.voltage9)
        quantity9 = findViewById(R.id.quantity9)
        power9 = findViewById(R.id.power9)
        utilization9 = findViewById(R.id.utilization9)
        tanPhi9 = findViewById(R.id.tanPhi9)

        efficiency10 = findViewById(R.id.efficiency10)
        cosPhi10 = findViewById(R.id.cosPhi10)
        voltage10 = findViewById(R.id.voltage10)
        quantity10 = findViewById(R.id.quantity10)
        power10 = findViewById(R.id.power10)
        utilization10 = findViewById(R.id.utilization10)

        resultsText = findViewById(R.id.resultsText)
        calculateButton = findViewById(R.id.calculateButton)
        clearButton = findViewById(R.id.clearButton)
    }

    private fun setupClickListeners() {
        calculateButton.setOnClickListener {
            calculateAndDisplayResults()
        }

        clearButton.setOnClickListener {
            clearAllInputs()
        }
    }

    private fun calculateAndDisplayResults() {
        try {
            val equipmentList = getEquipmentList()
            val results = ElectricalCalculator.calculateAllLoads(equipmentList)
            displayResults(results)

        } catch (e: Exception) {
            resultsText.text = "Помилка: Перевірте правильність введених даних\n${e.message}"
        }
    }

    private fun getEquipmentList(): List<ElectricalEquipment> {
        return listOf(
            // Equipment 1: Шліфувальний верстат
            ElectricalEquipment(
                efficiency = efficiency1.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi1.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage1.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity1.text.toString().toDoubleOrNull() ?: 0.0,
                power = power1.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization1.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi1.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 2: Свердлильний верстат
            ElectricalEquipment(
                efficiency = efficiency2.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi2.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage2.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity2.text.toString().toDoubleOrNull() ?: 0.0,
                power = power2.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization2.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi2.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 3: Фигувальний верстат
            ElectricalEquipment(
                efficiency = efficiency3.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi3.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage3.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity3.text.toString().toDoubleOrNull() ?: 0.0,
                power = power3.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization3.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi3.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 4: Циркулярна пила
            ElectricalEquipment(
                efficiency = efficiency4.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi4.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage4.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity4.text.toString().toDoubleOrNull() ?: 0.0,
                power = power4.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization4.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi4.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 5: Прес
            ElectricalEquipment(
                efficiency = efficiency5.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi5.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage5.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity5.text.toString().toDoubleOrNull() ?: 0.0,
                power = power5.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization5.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi5.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 6: Полірувальний верстат
            ElectricalEquipment(
                efficiency = efficiency6.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi6.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage6.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity6.text.toString().toDoubleOrNull() ?: 0.0,
                power = power6.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization6.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi6.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 7: Фрезерний верстат
            ElectricalEquipment(
                efficiency = efficiency7.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi7.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage7.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity7.text.toString().toDoubleOrNull() ?: 0.0,
                power = power7.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization7.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi7.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 8: Вентилятор
            ElectricalEquipment(
                efficiency = efficiency8.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi8.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage8.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity8.text.toString().toDoubleOrNull() ?: 0.0,
                power = power8.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization8.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi8.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 9: Зварювальний трансформатор
            ElectricalEquipment(
                efficiency = efficiency9.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi9.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage9.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity9.text.toString().toDoubleOrNull() ?: 0.0,
                power = power9.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization9.text.toString().toDoubleOrNull() ?: 0.0,
                tanPhi = tanPhi9.text.toString().toDoubleOrNull() ?: 0.0
            ),
            // Equipment 10: Сушильна шафа (no tanPhi)
            ElectricalEquipment(
                efficiency = efficiency10.text.toString().toDoubleOrNull() ?: 0.0,
                cosPhi = cosPhi10.text.toString().toDoubleOrNull() ?: 0.0,
                voltage = voltage10.text.toString().toDoubleOrNull() ?: 0.0,
                quantity = quantity10.text.toString().toDoubleOrNull() ?: 0.0,
                power = power10.text.toString().toDoubleOrNull() ?: 0.0,
                utilization = utilization10.text.toString().toDoubleOrNull() ?: 0.0
            )
        )
    }

    private fun displayResults(results: CalculationResults) {
        val output = buildString {
            append("Розрахункові струми на І рівні електропостачання:\n\n")
            append("1. Шліфувальний верстат: ${results.ip1} A\n")
            append("2. Свердлильний верстат: ${results.ip2} A\n")
            append("3. Фигувальний верстат: ${results.ip3} A\n")
            append("4. Циркулярна пила: ${results.ip4} A\n")
            append("5. Прес: ${results.ip5} A\n")
            append("6. Полірувальний верстат: ${results.ip6} A\n")
            append("7. Фрезерний верстат: ${results.ip7} A\n")
            append("8. Вентилятор: ${results.ip8} A\n")
            append("9. Зварювальний трансформатор: ${results.ip9} A\n")
            append("10. Сушильна шафа: ${results.ip10} A\n\n")

            append("══════════════════════════════════════════\n")
            append("Всього ШР1 (аналогічно ШР2 та ШР3)\n\n")
            append("• Груповий коефіцієнт використання: ${results.kv}\n")
            append("• Ефективна кількість ЕП: ${results.ne}\n")
            append("• Розрахункове активне навантаження: ${results.pp} кВт\n")
            append("• Розрахункове реактивне навантаження: ${results.qp} кВар\n")
            append("• Повна потужність: ${results.sp} кВА\n")
            append("• Розрахунковий груповий струм: ${results.ipShr} A\n\n")

            append("══════════════════════════════════════════\n")
            append("Крупні ЕП, що живляться від ТП\n\n")
            append("• Груповий коефіцієнт використання: ${results.kv2}\n")
            append("• Ефективна кількість ЕП: ${results.ne2}\n")
            append("• Розрахункове активне навантаження: ${results.pp2} кВт\n")
            append("• Розрахункове реактивне навантаження: ${results.qp2} кВар\n")
            append("• Повна потужність: ${results.sp2} кВА\n")
            append("• Розрахунковий груповий струм: ${results.ipShr2} A\n\n")

            append("══════════════════════════════════════════\n")
            append("Всього, навантаження цеху\n\n")
            append("• Груповий коефіцієнт використання: ${results.kvAll}\n")
            append("• Ефективна кількість ЕП: ${results.neAll}\n")
            append("• Розрахункове активне навантаження: ${results.ppAll} кВт\n")
            append("• Розрахункове реактивне навантаження: ${results.qpAll} кВар\n")
            append("• Повна потужність: ${results.spAll} кВА\n")
            append("• Розрахунковий груповий струм: ${results.ipShrAll} A\n")
        }

        resultsText.text = output
    }

    private fun clearAllInputs() {

        val inputs = listOf(
            efficiency1, cosPhi1, voltage1, quantity1, power1, utilization1, tanPhi1,
            efficiency2, cosPhi2, voltage2, quantity2, power2, utilization2, tanPhi2,
            efficiency3, cosPhi3, voltage3, quantity3, power3, utilization3, tanPhi3,
            efficiency4, cosPhi4, voltage4, quantity4, power4, utilization4, tanPhi4,
            efficiency5, cosPhi5, voltage5, quantity5, power5, utilization5, tanPhi5,
            efficiency6, cosPhi6, voltage6, quantity6, power6, utilization6, tanPhi6,
            efficiency7, cosPhi7, voltage7, quantity7, power7, utilization7, tanPhi7,
            efficiency8, cosPhi8, voltage8, quantity8, power8, utilization8, tanPhi8,
            efficiency9, cosPhi9, voltage9, quantity9, power9, utilization9, tanPhi9,
            efficiency10, cosPhi10, voltage10, quantity10, power10, utilization10
        )

        inputs.forEach { it.text?.clear() }
        resultsText.text = "Результати будуть показані тут..."
    }
}