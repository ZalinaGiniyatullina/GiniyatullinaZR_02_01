package com.example.giniyatullinazr_02_01

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment

class CalcFragment : Fragment(R.layout.fragment_calc) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ivFigure = view.findViewById<ImageView>(R.id.ivFigure)
        val spinner = view.findViewById<Spinner>(R.id.spinnerFigure)
        val etData = view.findViewById<EditText>(R.id.etData)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        //заполняем выпадающий список
        val figures = arrayOf("Круг", "Треугольник")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, figures)
        spinner.adapter = adapter

        //меняем картинку и подсказку при выборе фигуры
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, v: View?, position: Int, id: Long) {
                if (position == 0)
                {
                    ivFigure.setImageResource(R.drawable.img_circle)
                    etData.hint = "Введите периметр P (например: 31.4)"
                }
                else
                {
                    ivFigure.setImageResource(R.drawable.img_triangle)
                    etData.hint = "Введите стороны a, b, c через пробел"
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        //расчет по кнопке
        btnCalculate.setOnClickListener {
            val input = etData.text.toString().trim()
            if (input.isEmpty()) {
                Toast.makeText(requireContext(), "Введите данные!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedFigure = spinner.selectedItem.toString()
            var resultText = ""

            try {
                if (selectedFigure == "Круг")
                {
                    //R = P / (2 * pi)
                    val p = input.toDouble()
                    val r = p / (2 * Math.PI)
                    resultText = String.format("R = %.2f", r)
                }
                else
                {
                    //P = a + b + c
                    val parts = input.split(" ")
                    val a = parts[0].toDouble()
                    val b = parts[1].toDouble()
                    val c = parts[2].toDouble()
                    val p = a + b + c
                    resultText = String.format("P = %.2f", p)
                }

                //передаем данные на 3 экран
                val resultFragment = ResultFragment().apply {
                    arguments = Bundle().apply {
                        putString("FIGURE", selectedFigure)
                        putString("RESULT", resultText)
                    }
                }
                (activity as MainActivity).openFragment(resultFragment)

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Ошибка ввода! Проверьте числа", Toast.LENGTH_SHORT).show()
            }
        }
    }
}