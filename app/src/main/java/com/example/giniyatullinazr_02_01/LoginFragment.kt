package com.example.giniyatullinazr_02_01
import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar

class LoginFragment : Fragment(R.layout.fragment_login) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)

        val prefs = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        btnRegister.setOnClickListener {
            val login = etLogin.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            //проверяем, входил ли пользователь ранее
            val savedLogin = prefs.getString("login", null)
            val savedPass = prefs.getString("pass", null)

            if (savedLogin == null)
            {
                //первый вход: проверяем, что поля не пустые
                if (login.isNotEmpty() && pass.isNotEmpty())
                {
                    //сохраняем данные
                    prefs.edit().putString("login", login).putString("pass", pass).apply()
                    (activity as MainActivity).openFragment(CalcFragment())
                }
                else
                {
                    showTopSnackbar(view, "Введите логин и пароль")
                }
            }
            else
            {
                //повторный вход
                if ((login == savedLogin && pass == savedPass) || (login == "ects" && pass == "ects2026"))
                {
                    (activity as MainActivity).openFragment(CalcFragment())
                }
                else
                {
                    showTopSnackbar(view, "Введите логин и пароль")
                }
            }
        }
    }

    //вывод Snackbar вверху экрана с кнопкой OK
    private fun showTopSnackbar(view: View, text: String) {
        val snackbar = Snackbar.make(view, text, Snackbar.LENGTH_LONG)
        snackbar.setAction("OK") { snackbar.dismiss() }

        //перемещаем Snackbar наверх экрана
        val params = snackbar.view.layoutParams as FrameLayout.LayoutParams
        params.gravity = Gravity.TOP
        snackbar.view.layoutParams = params

        snackbar.show()
    }
}