package com.example.pwallet.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.pwallet.domain.security.PinPolicy
import com.example.pwallet.domain.usecase.RegisterField
import com.example.pwallet.domain.usecase.RegisterInput

@Composable
fun RegisterScreen(
    state: AuthUiState,
    onChange: (RegisterInput) -> Unit,
    onSubmit: () -> Unit,
) {
    val form = state.register
    val errors = state.registerErrors
    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
    ) {
        AuthHeader("Crea tu usuario", "Configura tu billetera en este celular", 160.dp)
        AuthCard(Modifier.weight(1f)) {
            AuthField(
                label = "Nombre completo",
                value = form.fullName,
                onValueChange = { onChange(form.copy(fullName = it)) },
                error = errors[RegisterField.FULL_NAME],
                capitalization = KeyboardCapitalization.Words,
            )

            SectionTitle("Tu PIN")
            PinField("PIN de ${PinPolicy.LENGTH} dígitos", form.pin, errors[RegisterField.PIN]) {
                onChange(form.copy(pin = it))
            }
            PinField("Confirmar PIN", form.confirmPin, errors[RegisterField.CONFIRM_PIN]) {
                onChange(form.copy(confirmPin = it))
            }

            SectionTitle("Pregunta de seguridad (para recuperar tu PIN)")
            AuthField(
                label = "Tu pregunta",
                value = form.question,
                onValueChange = { onChange(form.copy(question = it)) },
                error = errors[RegisterField.QUESTION],
                forceLowercase = true,
            )
            AuthField(
                label = "Tu respuesta",
                value = form.answer,
                onValueChange = { onChange(form.copy(answer = it)) },
                error = errors[RegisterField.ANSWER],
                forceLowercase = true,
                imeAction = ImeAction.Done,
                onDone = onSubmit,
            )
            Text(
                "Elige una respuesta que solo tú sepas: con ella se puede restablecer tu PIN.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            PrimaryButton("Crear usuario", state.isBusy, onSubmit)
        }
    }
}