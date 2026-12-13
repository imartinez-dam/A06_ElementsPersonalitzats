package com.imartinez.a06_elementspersonalitzats

import android.content.Context
import android.content.res.ColorStateList
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat

class DniValidator(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs),
    TextWatcher {
    // Variables per desar els elements de la vista
    lateinit var tvErrorText: TextView
    lateinit var tvSuccessText: TextView
    lateinit var etDni: EditText
    // Variables per desar els colors
    var errorColor: Int
    var successColor: Int
    // Variable per desar el color original del EditText
    var tintOriginal: ColorStateList?

    // Inicialitza els elements de la vista i els colors
    init {
        inflate(context, R.layout.dni_validator, this)
        tvErrorText = findViewById<TextView>(R.id.tvErrorText)
        tvSuccessText = findViewById<TextView>(R.id.tvSuccessText)
        etDni = findViewById<EditText>(R.id.etDni)
        tintOriginal = etDni.backgroundTintList

        // Inicialitza els colors a partir dels atributs de l'XML
        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DniValidator)

        tvErrorText.text = attributes.getString(R.styleable.DniValidator_textError)
        tvSuccessText.text = attributes.getString(R.styleable.DniValidator_textSuccess)
        errorColor = attributes.getColor(
            R.styleable.DniValidator_ErrorColor, ContextCompat.getColor(context, R.color.purple)
        )
        successColor = attributes.getColor(
            R.styleable.DniValidator_SuccessColor, ContextCompat.getColor(context, R.color.yellow)
        )
        attributes.recycle()
        // Afegeix el TextWatcher al EditText
        etDni.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }
    // Aquesta funció es crida quan el text del EditText és modificat
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        if(!s.isNullOrEmpty()) {
            if (dniValid(s.toString())) {
                tvErrorText.visibility = INVISIBLE
                tvSuccessText.visibility = VISIBLE
                etDni.backgroundTintList = ColorStateList.valueOf(successColor)
            } else {
                tvErrorText.visibility = VISIBLE
                tvSuccessText.visibility = INVISIBLE
                etDni.backgroundTintList = ColorStateList.valueOf(errorColor)
            }
        }
        else{
            tvErrorText.visibility = INVISIBLE
            tvSuccessText.visibility = INVISIBLE
            etDni.backgroundTintList = tintOriginal
        }
    }
    // Funció per validar el DNI
    fun dniValid(dni: String): Boolean {

        val dniValid = dni.trim().uppercase()
        val regex = Regex("^[0-9]{8}[A-Z]$")

        if (!dniValid.matches(regex)) {
            return false
        }

        val letters = "TRWAGMYFPDXBNJZSQVHLCKE"
        val dniNumber = dniValid.substring(0, 8).toInt()
        val dniLetter = letters[dniNumber % 23]

        return dniValid.last() == dniLetter
    }
}