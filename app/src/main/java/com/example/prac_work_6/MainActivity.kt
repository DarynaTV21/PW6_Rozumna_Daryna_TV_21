package com.example.prac_work_6

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import kotlin.math.pow
import kotlin.math.sqrt

class MainActivity : ComponentActivity(), View.OnClickListener {

    private lateinit var btnRes: Button
    private lateinit var btnBack: Button
    private lateinit var ph: EditText       // PhEP1
    private lateinit var kvEP6: EditText    // KvEP6
    private lateinit var tgFEP4: EditText   // tgFEP4

    // Постійні величини
    private val nH = 0.92 // Номінальне значення коефіцієнта корисної дії ЕП: ηн;
    private val cosF = 0.9 // Коефіцієнт потужності навантаження: cos φ;
    private val uH = 0.38 // Напруга навантаження: Uн, кВ;

    private val nEP1 = 4 // Кількість ЕП: n, шт;
    private val nEP2 = 2
    private val nEP3 = 4
    private val nEP4 = 1
    private val nEP5 = 1
    private val nEP6 = 1
    private val nEP7 = 2
    private val nEP8 = 1
    private val PhEP2 = 14.0
    private val PhEP3 = 42.0
    private val PhEP4 = 36.0
    private val PhEP5 = 20.0
    private val PhEP6 = 40.0
    private val PhEP7 = 32.0
    private val PhEP8 = 20.0

    private val KvEP1 = 0.15 // Коефіцієнт використання
    private val KvEP2 = 0.12
    private val KvEP3 = 0.15
    private val KvEP4 = 0.3
    private val KvEP5 = 0.5
    private val KvEP7 = 0.2
    private val KvEP8 = 0.65
    private val tgFEP1 = 1.33 // Коефіцієнт реактивної потужності
    private val tgFEP2 = 1.0
    private val tgFEP3 = 1.33
    private val tgFEP5 = 0.75
    private val tgFEP6 = 1.0
    private val tgFEP7 = 1.0
    private val tgFEP8 = 0.75

    // Дані для цеху в цілому
    private val nShop = 81.0
    private val nPhShop = 2330.0
    private val nPhKvShop = 752.0
    private val nPhKvTgFShop = 657.0
    private val nPhPowShop = 96388.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnRes = findViewById(R.id.btn_res)
        btnBack = findViewById(R.id.btn_back)
        ph = findViewById(R.id.ph)
        kvEP6 = findViewById(R.id.kvEP6)
        tgFEP4 = findViewById(R.id.tgFEP4)

        btnRes.setOnClickListener(this)
        btnBack.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {

            R.id.btn_res -> {

                val PhEP1 = ph.text.toString().toDouble()
                val KvEP6 = kvEP6.text.toString().toDouble()
                val tgFEP4 = tgFEP4.text.toString().toDouble()

                // Визначимо розрахункові струми
                val mul1 = nEP1 * PhEP1 // Добутки
                val mul2 = nEP2 * PhEP2
                val mul3 = nEP3 * PhEP3
                val mul4 = nEP4 * PhEP4
                val mul5 = nEP5 * PhEP5
                val mul6 = nEP6 * PhEP6
                val mul7 = nEP7 * PhEP7
                val mul8 = nEP8 * PhEP8

                val sumMul = mul1 + mul2 + mul3 + mul4 + mul5 + mul6 + mul7 + mul8

                val sumMulPow =
                    nEP1 * PhEP1.pow(2) +
                            nEP2 * PhEP2.pow(2) +
                            nEP3 * PhEP3.pow(2) +
                            nEP4 * PhEP4.pow(2) +
                            nEP5 * PhEP5.pow(2) +
                            nEP6 * PhEP6.pow(2) +
                            nEP7 * PhEP7.pow(2) +
                            nEP8 * PhEP8.pow(2)

                // Розрахунки
                val Kv = (
                        mul1 * KvEP1 +
                                mul2 * KvEP2 +
                                mul3 * KvEP3 +
                                mul4 * KvEP4 +
                                mul5 * KvEP5 +
                                mul6 * KvEP6 +
                                mul7 * KvEP7 +
                                mul8 * KvEP8
                        ) / sumMul // Знаходимо груповий коефіцієнт використання

                val nE = sumMul.pow(2) / sumMulPow // Знаходимо ефективну кількість ЕП
                val Kr = 1.25 // Знаходимо розрахунковий коефіцієнт активної потужності

                val Pp = Kr * (
                        mul1 * KvEP1 +
                                mul2 * KvEP2 +
                                mul3 * KvEP3 +
                                mul4 * KvEP4 +
                                mul5 * KvEP5 +
                                mul6 * KvEP6 +
                                mul7 * KvEP7 +
                                mul8 * KvEP8
                        ) // Знаходимо розрахункове активне навантаження

                val Qp = (
                        mul1 * KvEP1 * tgFEP1 +
                                mul2 * KvEP2 * tgFEP2 +
                                mul3 * KvEP3 * tgFEP3 +
                                mul4 * KvEP4 * tgFEP4 +
                                mul5 * KvEP5 * tgFEP5 +
                                mul6 * KvEP6 * tgFEP6 +
                                mul7 * KvEP7 * tgFEP7 +
                                mul8 * KvEP8 * tgFEP8
                        ) // Знаходимо розрахункове реактивне навантаження

                val Sp = sqrt(Pp.pow(2) + Qp.pow(2)) // Знаходимо повну потужність
                val Ip = Pp / uH // Знаходимо розрахунковий груповий струм ШР1

                val KvShop = nPhKvShop / nPhShop // Знаходимо коефіцієнти використання цеху в цілому
                val nEShop = nPhShop.pow(2) / nPhPowShop // Знаходимо ефективну кількість ЕП цеху в цілому
                val KrShop = 0.7 // Знаходимо розрахунковий коефіцієнт активної потужності
                val PpShop = KrShop * nPhKvShop // Знаходимо розрахункове активне навантаження на шинах 0,38 кВ ТП
                val QpShop = KrShop * nPhKvTgFShop // Знаходимо розрахункове реактивне навантаження на шинах 0,38 кВ ТП
                val SpShop = sqrt(PpShop.pow(2) + QpShop.pow(2)) // Знаходимо повну потужність на шинах 0,38 кВ ТП
                val IpShop = PpShop / uH // Знаходимо розрахунковий груповий струм на шинах 0,38 кВ ТП

                val resultText = """
                    Для заданого складу ЕП та їх характеристик цехової мережі силове навантаження становитиме:
                    1.1. Груповий коефіцієнт використання для ШР1=ШР2=ШР3: ${"%.4f".format(Kv)}
                    1.2. Ефективна кількість ЕП для ШР1=ШР2=ШР3: ${"%.4f".format(nE)}
                    1.3. Розрахунковий коефіцієнт активної потужності для ШР1=ШР2=ШР3: ${"%.2f".format(Kr)}
                    1.4. Розрахункове активне навантаження для ШР1=ШР2=ШР3: ${"%.2f".format(Pp)}
                    1.5. Розрахункове реактивне навантаження для ШР1=ШР2=ШР3: ${"%.2f".format(Qp)}
                    1.6. Повна потужність для ШР1=ШР2=ШР3: ${"%.3f".format(Sp)}
                    1.7. Розрахунковий груповий струм для ШР1=ШР2=ШР3: ${"%.2f".format(Ip)}
                    1.8. Коефіцієнти використання цеху в цілому: ${"%.2f".format(KvShop)}
                    1.9. Ефективна кількість ЕП цеху в цілому: ${"%.1f".format(nEShop)}
                    1.10. Розрахунковий коефіцієнт активної потужності цеху в цілому: ${"%.1f".format(KrShop)}
                    1.11. Розрахункове активне навантаження на шинах 0,38 кВ ТП: ${"%.1f".format(PpShop)}
                    1.12. Розрахункове реактивне навантаження на шинах 0,38 кВ ТП: ${"%.1f".format(QpShop)}
                    1.13. Повна потужність на шинах 0,38 кВ ТП: ${"%.1f".format(SpShop)}
                    1.14. Розрахунковий груповий струм на шинах 0,38 кВ ТП: ${"%.1f".format(IpShop)}
                """.trimIndent()

                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("RESULT_TEXT", resultText)
                startActivity(intent)
            }

            R.id.btn_back -> {
                finish()
            }
        }
    }
}
