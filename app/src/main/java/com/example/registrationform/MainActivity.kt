package com.example.registrationform

import android.R.id.bold// Vous pouvez remplacer la ligne "package" ci-dessous par celle de votre projet si vous le souhaitez,
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

// mais ce code fonctionnera même sans cela grâce au thème autonome.

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.registrationform.ui.theme.RegistrationFormTheme

// --- DÉFINITION D'UN THÈME AUTONOME ---
// Cela évite les erreurs de type "Theme not found".
/*@Composable
fun AppTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (!useDarkTheme) {
        // Couleurs pour le thème clair
        lightColorScheme(
            primary = Color(0xFF3B82F6), // Bleu du bouton
            background = Color.White,
            surface = Color.White,
            onBackground = Color.Black,
            onSurface = Color.Black,
            outline = Color.Gray // Couleur de la bordure des champs
        )
    } else {
        // Couleurs pour le thème sombre
        darkColorScheme(
            primary = Color(0xFF3B82F6), // Bleu du bouton
            background = Color(0xFF111827),
            surface = Color(0xFF1F2937),
            onBackground = Color.White,
            onSurface = Color.White,
            outline = Color.LightGray
        )
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography(), // Utilise la typographie par défaut
        content = content
    )
}
// --- FIN DE LA DÉFINITION DU THÈME ---

*/
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // On utilise notre thème "AppTheme" défini juste au-dessus
            RegistrationFormTheme {
                Surface() {
                    Registration()
                }
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Registration() {
    // États pour stocker les valeurs des champs
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var acceptTerms by rememberSaveable { mutableStateOf(true) } // Coché par défaut comme sur l'image
    val genderOptions = listOf("Male", "Female")
    var selectedGender by rememberSaveable { mutableStateOf(genderOptions[0]) } // "Male" sélectionné
    var countryDropdownExpanded by remember { mutableStateOf(false) }
    val countries = listOf("Select country", "USA", "Canada", "France", "Germany", "Cameroon")
    var selectedCountry by rememberSaveable { mutableStateOf(countries[0]) }

    val context = LocalContext.current

    // `Box` pour centrer le formulaire verticalement sur les grands écrans
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()), // Permet le défilement sur petits écrans
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Titre du formulaire
            Text(
                text = "Registration Form",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // --- Section des champs de saisie ---
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start, // Aligne les labels à gauche
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Name
                Text("Name", fontWeight = FontWeight.Medium)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    modifier = Modifier.fillMaxWidth(),
                   // singleLine = true,
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "name"
                        )
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Email
                Text("Email", fontWeight = FontWeight.Medium)
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true,
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "email"
                        )
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Password
                Text("Password", fontWeight = FontWeight.Medium)
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "password"
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Terms and conditions
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(checked = acceptTerms, onCheckedChange = { acceptTerms = it })
                Text(text = "I accept the terms and conditions")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Gender
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
                Text("Gender", fontWeight = FontWeight.Medium)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    genderOptions.forEach { gender ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                selected = (gender == selectedGender),
                                onClick = { selectedGender = gender }
                            )
                            Text(
                                text = gender,
                                modifier = Modifier.padding(start = 2.dp, end = 20.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Country
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
                Text("Country", fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(4.dp))
                ExposedDropdownMenuBox(
                    expanded = countryDropdownExpanded,
                    onExpandedChange = { countryDropdownExpanded = !countryDropdownExpanded },
                ) {
                    OutlinedTextField(
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        readOnly = true,
                        value = selectedCountry,
                        onValueChange = {},
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = countryDropdownExpanded) },
                    )
                    ExposedDropdownMenu(
                        expanded = countryDropdownExpanded,
                        onDismissRequest = { countryDropdownExpanded = false }
                    ) {
                        countries.forEach { country ->
                            DropdownMenuItem(
                                text = { Text(country) },
                                onClick = {
                                    selectedCountry = country
                                    countryDropdownExpanded = false
                                },
                                enabled = (country != "Select country")
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Bouton d'inscription
            Button(
                onClick = {
                    val isCountrySelected = selectedCountry != "Select country"
                    if (name.isNotBlank() && email.isNotBlank() && password.isNotBlank() && acceptTerms && isCountrySelected) {
                        Toast.makeText(context, "Registration successful!", Toast.LENGTH_SHORT)
                            .show()
                    } else {
                        Toast.makeText(
                            context,
                            "Please fill all fields, select a country, and accept the terms.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = MaterialTheme.shapes.medium,
                enabled = name.isNotBlank() && email.isNotBlank() && password.isNotBlank() && acceptTerms && (selectedCountry != "Select country")
            ) {
                Text(
                    text = "Register",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
/*
// --- Preview pour visualiser le composant dans Android Studio ---
@Preview(showBackground = true, name = "Light Mode")
@Composable
fun RegistrationFormPreview() {
    AppTheme(useDarkTheme = false) {
        Surface {
            RegistrationScreen()
        }
    }
}

@Preview(showBackground = true, name = "Dark Mode")
@Composable
fun RegistrationFormDarkPreview() {
    AppTheme(useDarkTheme = true) {
        Surface {
            RegistrationScreen()
        }
    }


}

 */
