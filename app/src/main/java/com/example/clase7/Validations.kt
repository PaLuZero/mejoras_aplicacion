package com.example.clase7

import android.util.Patterns
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.clase7.R

@Composable
fun validateEmail(value: String): Pair<Boolean, String> {
    return when {
        value.isEmpty() -> Pair(false, stringResource(R.string.validation_email_required))
        !Patterns.EMAIL_ADDRESS.matcher(value).matches() -> Pair(false, stringResource(R.string.validation_email_invalid))
        else -> Pair(true, "")
    }
}

@Composable
fun validatePassword(value: String): Pair<Boolean, String> {
    return when {
        value.isEmpty() -> Pair(false, stringResource(R.string.validation_password_required))
        value.length < 6 -> Pair(false, stringResource(R.string.validation_password_length))
        else -> Pair(true, "")
    }
}
