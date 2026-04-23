package com.example.geometrycalculator

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class RegistrationFragment : Fragment() {

    private lateinit var loginEdit: EditText
    private lateinit var passwordEdit: EditText
    private lateinit var regBtn: Button
    private lateinit var prefs: SharedPreferences
    private lateinit var view: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        view = inflater.inflate(R.layout.fragment_registration, container, false)

        loginEdit = view.findViewById(R.id.login)
        passwordEdit = view.findViewById(R.id.password)
        regBtn = view.findViewById(R.id.reg_btn)
        prefs = requireContext().getSharedPreferences("geometry_app", Context.MODE_PRIVATE)

        val savedLogin = prefs.getString("login", "")
        val savedPassword = prefs.getString("password", "")
        val isFirstEntry = savedLogin.isNullOrEmpty() && savedPassword.isNullOrEmpty()

        regBtn.setOnClickListener{
            val login = loginEdit.text.toString()
            val password = passwordEdit.text.toString()

            if (login.isEmpty() || password.isEmpty()){
                showSnackbar(view, "Введите логин и пароль")
            }
            else if (isFirstEntry && login == "ects" && password == "ects2026"){
                prefs.edit().putString("login", "ects").putString("password", "ects2026")
                val newFragment = MainFragment()
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, newFragment)
                    .commit()
            }
            else if (!isFirstEntry && login == "ects" && password == "ects2026") {
                val newFragment = MainFragment()
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, newFragment)
                    .commit()
            }
            else
                showSnackbar(view, "Введите логин и пароль")
        }

        return view
    }

    private fun showSnackbar(view: View, message: String){
        val snackbar = Snackbar.make(view, message, Snackbar.LENGTH_LONG)
        snackbar.setAction("Ок"){
            snackbar.dismiss()
        }
        snackbar.show()
    }

}