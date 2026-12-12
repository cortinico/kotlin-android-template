package com.ncorti.kotlin.template.library.android

import android.content.Context
import android.widget.Toast

object ToastUtil {

    fun showToast(context: Context, message: String): Toast {
        val toast = Toast.makeText(context, message, Toast.LENGTH_SHORT)
        toast.show()
        return toast
    }
}
