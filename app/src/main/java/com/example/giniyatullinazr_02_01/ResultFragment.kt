package com.example.giniyatullinazr_02_01

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment(R.layout.fragment_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvFigureName = view.findViewById<TextView>(R.id.tvFigureName)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnBack = view.findViewById<Button>(R.id.btnBackToReg)

        //получаем переданные данные со 2 экрана
        val figure = arguments?.getString("FIGURE") ?: "Фигура не выбрана"
        val result = arguments?.getString("RESULT") ?: "0"

        tvFigureName.text = figure
        tvResult.text = result

        //возврат на первый экран регистрации
        btnBack.setOnClickListener {
            (activity as MainActivity).openFragment(LoginFragment())
        }
    }
}