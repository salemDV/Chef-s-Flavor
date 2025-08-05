package com.example.chefsflavor.ui.Screens

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit,
    onLogInClick: () -> Unit,
) {
    // كائن فايربيس انشاء المصادقات
    val auth = FirebaseAuth.getInstance()
    //نستخدمه لحفظ البيانات أو قراءتها من السحابة.
    val db = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column (
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Sign Up", Modifier.padding(5.dp))

        Card(
            colors = CardDefaults.cardColors(Color(0x7AFFFFFF)),
            modifier = Modifier.padding(16.dp)
            //.height(190.dp)
        ) {


            TextField(
                value = name,
                onValueChange = {name = it},
                placeholder = { Text("name ...") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth().padding(3.dp),
//                    .padding(horizontal = 16.dp)
                colors = TextFieldDefaults.colors(
                    cursorColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    // لون الحقل بعد التركيز علية
                    focusedContainerColor = Color(0x41FF8D00),
                    //لون الحقل قبل التركيز علية
                    unfocusedContainerColor = Color(0xA8E7E7E7)

                ),
                shape = RoundedCornerShape(20.dp)
            )

       // Spacer(modifier = Modifier.height(12.dp))

            TextField(
                value = email,
                onValueChange = {email = it},
                placeholder = { Text("email ...") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth().padding(3.dp),
//                    .padding(horizontal = 16.dp)
                colors = TextFieldDefaults.colors(
                    cursorColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    // لون الحقل بعد التركيز علية
                    focusedContainerColor = Color(0x41FF8D00),
                    //لون الحقل قبل التركيز علية
                    unfocusedContainerColor = Color(0xA8E7E7E7)

                ),
                shape = RoundedCornerShape(20.dp)
            )

       // Spacer(modifier = Modifier.height(12.dp))

            TextField(
                value = password,
                onValueChange = {password = it},
                placeholder = { Text("password ...") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth().padding(3.dp),
//                    .padding(horizontal = 16.dp)
                colors = TextFieldDefaults.colors(
                    cursorColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    // لون الحقل بعد التركيز علية
                    focusedContainerColor = Color(0x41FF8D00),
                    //لون الحقل قبل التركيز علية
                    unfocusedContainerColor = Color(0xA8E7E7E7)

                ),
                shape = RoundedCornerShape(20.dp)
            )
        }

       // Spacer(modifier = Modifier.height(24.dp))

        Text("Log in", Modifier.padding(5.dp).clickable { onLogInClick() })

        Button(
            onClick = {
               // onSignUpSuccess()
                if (email.isNotBlank() && password.isNotBlank() && name.isNotBlank()) {


                    if (password.length < 6) {
                        message = "كلمة المرور يجب أن تكون على الأقل 6 أحرف"
                        return@Button
                    }
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val userId = auth.currentUser?.uid ?: return@addOnCompleteListener

                                val userData = hashMapOf(
                                    "name" to name,
                                    "email" to email,
                                    "password" to password
                                )

                                db.collection("users").document(userId).set(userData)

                                auth.currentUser?.sendEmailVerification()
                                    ?.addOnCompleteListener { verifyTask ->
                                        if (verifyTask.isSuccessful) {
                                            message = "   تم إرسال رابط التحقق إلى إميلك \n بعد التاكيد قم بتسجيل الدخول مرة اخرى  "

                                        } else {
                                            message = "فشل إرسال رسالة التحقق: ${verifyTask.exception?.message}"
                                            Log.e("EMAIL_VERIFY", "فشل الإرسال", verifyTask.exception)

                                        }
                                    }

                            }
                        }
//                    auth.createUserWithEmailAndPassword(email, password)
//                        .addOnCompleteListener { task ->
//                            if (task.isSuccessful) {
//                                val userId = auth.currentUser?.uid ?: return@addOnCompleteListener
//
//                                val userData = hashMapOf(
//                                    "name" to name,
//                                    "email" to email
//                                )
//
//                                db.collection("users").document(userId)
//                                    .set(userData)
//                                    .addOnSuccessListener {
//                                       // message = "تم إنشاء الحساب ${task.result.user?.uid}"
//                                        onSignUpSuccess()
//
//                                    }
//                                    .addOnFailureListener {
//                                        message = "تم إنشاء الحساب لكن فشل حفظ البيانات"
//                                    }
//                            } else {
//                                Log.e("SignUp", "فشل: ${task.exception}", task.exception)
//                                 message = "فشل إنشاء الحساب: ${task.exception?.message}"
//                            }
//
//                        }
                } else {
                    message = "يرجى ملء جميع الحقول"
                }
            },
            colors = ButtonColors(
                contentColor = Color.White,
                containerColor = Color(0xFFFF8D00),
                disabledContainerColor = Color.Transparent,
                disabledContentColor = Color.Transparent,
            ), modifier = Modifier.padding(16.dp).fillMaxWidth(),
            // enabled = isFormValid,
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("إنشاء الحساب")
        }


        Spacer(modifier = Modifier.height(16.dp))

        Text(text = message, color = if (message == "تم إرسال رابط التحقق إلى بريدك") Color.Green else Color.Red)
    }
}

@Composable
fun LogInScreen(
    onLoginSuccess: () -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier
){

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }


    val auth = FirebaseAuth.getInstance()
   // val db = FirebaseFirestore.getInstance()


    Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally ) {

        Text("Log in", Modifier.padding(5.dp))

        Card(
            colors = CardDefaults.cardColors(Color(0x7AFFFFFF)),
            modifier = modifier.padding(16.dp)
                //.height(190.dp)
        ) {


            TextField(
                value = email,
                onValueChange = {email = it},
                placeholder = { Text("email ...") },
                singleLine = true,
                modifier = modifier
                    .fillMaxWidth().padding(3.dp),
//                    .padding(horizontal = 16.dp)
                colors = TextFieldDefaults.colors(
                    cursorColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    // لون الحقل بعد التركيز علية
                    focusedContainerColor = Color(0x41FF8D00),
                    //لون الحقل قبل التركيز علية
                    unfocusedContainerColor = Color(0xA8E7E7E7)

                ),
                shape = RoundedCornerShape(20.dp)
            )


            TextField(
                value = password,
                onValueChange = {password = it},
                placeholder = { Text("Password...")  },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = false,
                modifier = modifier
                    .fillMaxWidth().padding(3.dp),
                colors = TextFieldDefaults.colors(
                    cursorColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    // لون الحقل بعد التركيز علية
                    focusedContainerColor = Color(0x41FF8D00),
                    //لون الحقل قبل التركيز علية
                    unfocusedContainerColor = Color(0xA8E7E7E7)

                ),
                shape = RoundedCornerShape(20.dp)
            )


        }

        Text("Sign Up", Modifier.padding(5.dp).clickable { onSignUpClick() })
        Button(onClick = {
            if(email.isNotBlank()||password.isNotBlank()) {

                if (password.length < 6){
                    message = "كلمة المرور يجب أن تكون على الأقل 6 أحرف"
                    return@Button
                }
                // هنا نستعمل خدمة المصادقة من فاربيس لمطابقة بيانات تسجيل الدخول
                auth.signInWithEmailAndPassword(email,password)
                    //هذا مستمع النقر لينفذ المطابقة
                    .addOnCompleteListener{ task ->
                    if (task.isSuccessful) {
                        if (auth.currentUser?.isEmailVerified==true){
                        message = "تم تسجيل الدخول"
                        onLoginSuccess()
                        }else{
                            message = "تحقق من البريد"

                            auth.signOut()
                        }
                    } else {
                        message = "فشل تسجيل الدخول: ${task.exception?.message}"
                    }
                }

            }else{ message = "يرجى ملء جميع الحقول"}
        },

            colors = ButtonColors(
                contentColor = Color.White,
                containerColor = Color(0xFFFF8D00),
                disabledContainerColor = Color.Transparent,
                disabledContentColor = Color.Transparent,
            ), modifier = Modifier.padding(16.dp).fillMaxWidth(),
           // enabled = isFormValid,
            shape = RoundedCornerShape(14.dp)

        ) {
            Text(" تسجيل الدخول")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = message, color =if (message=="تم تسجيل الدخول") Color.Green else Color.Red)
    }
}