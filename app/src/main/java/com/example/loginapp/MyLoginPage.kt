package com.example.loginapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.loginapp.ui.theme.LoginAppTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController


@Composable
fun MyLoginPage(innerPadding: PaddingValues, navController : NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        AsyncImage(
            model = "https://i.pinimg.com/736x/57/ab/6d/57ab6ddb43331c11f3b4b201fae5edc9.jpg",
            contentDescription = "Background Image",
            placeholder = painterResource(R.drawable.ic_launcher_background),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
        ){

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                AsyncImage(
                    model = "https://i.pinimg.com/1200x/53/ea/7a/53ea7aaac02c8f4abd698d0164eb1f0b.jpg",
                    contentDescription = "Icon Image",
                    placeholder = painterResource(R.drawable.ic_launcher_foreground),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .clip(RoundedCornerShape(topStart = 30.dp, bottomStart = 30.dp ,bottomEnd = 30.dp))
                        .height(100.dp)
                        .width(100.dp),
                )
            } // Final Column 1


            Column(
                modifier = Modifier
                    .weight(2f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 100.dp))
                    .background(Color(0xFFF5F5F5)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Login",
                    color = (Color.Black),
                    fontSize = 32.sp,
                    modifier = Modifier.padding(top = 30.dp)
                )

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .padding(top = 50.dp)
                        .clip(RoundedCornerShape(topStart = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp))
                        .background(Color.White)
                ){
                    Text(
                        text = "Email",
                        color = (Color.Black),
                        fontSize = 20.sp,
                        modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 10.dp)
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("example@gmail.com") },
                        modifier = Modifier.fillMaxWidth()
                            .padding(8.dp)
                    )
                }


                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .padding(top = 10.dp)
                        .clip(RoundedCornerShape(topStart = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp))
                        .background(Color.White)
                ){
                    Text(
                        text = "Password",
                        color = (Color.Black),
                        fontSize = 20.sp,
                        modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 10.dp)
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("example123") },
                        singleLine = false,
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                            .padding(8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .padding(horizontal = 20.dp)
                        .padding(top = 10.dp)
                        .clip(RoundedCornerShape(
                            topStart = 20.dp,
                            bottomStart = 20.dp,
                            bottomEnd = 20.dp
                        ))
                        .background(Color.Black)
                        .clickable {

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Login",
                        color = Color.White,
                        fontSize =16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }



                Spacer(modifier = Modifier.weight(1f))


                Text(
                    text = "Don’t have any account yet? Sign up",
                    modifier = Modifier
                        .clickable {
                            navController.navigate(SignUpViewRoute::class.simpleName!!)
                        }
                        .padding(8.dp),
                    color = Color.Blue
                )






            } // Final 2 row




        } // Final Row



    }
}


