package com.imartinez.a06_elementspersonalitzats

import android.content.Context
import android.content.res.ColorStateList
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.content.ContextCompat

class NumCorrecte : AppCompatEditText {
    constructor(context: Context) : super(context)
    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)
    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(
        context,
        attrs,
        defStyleAttr
    )

    val etNumCorrecte = this

    val tintOriginal = etNumCorrecte.backgroundTintList

    init {
        inputType = InputType.TYPE_CLASS_NUMBER
        addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                // Comprovem si hi ha text en el EditText
                if (!s.isNullOrEmpty()) {
                    // Utilitzem .endsWith("0") per comprovar si el número acaba en 0
                    // Si utilitzem %10=0 quan el número comença a ser molt llarg el Double arrodoneix el número i dona resultats erronis
                    if (s.toString().endsWith("0")) {
                        etNumCorrecte.backgroundTintList = ColorStateList.valueOf(
                            ContextCompat.getColor(
                                context,
                                R.color.purple
                            )
                        )
                    } else {
                        etNumCorrecte.backgroundTintList = ColorStateList.valueOf(
                            ContextCompat.getColor(
                                context,
                                R.color.yellow
                            )
                        )
                    }
                }
                else {
                    etNumCorrecte.backgroundTintList = tintOriginal
                }

            }
        })
    }
}
