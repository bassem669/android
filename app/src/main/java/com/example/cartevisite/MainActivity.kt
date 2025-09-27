package com.example.cartevisite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.cartevisite.ui.theme.CarteVisiteTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarteVisiteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Cyan
                ){
                    Greeting(
                        stringResource(R.string.fullName),
                        stringResource(R.string.titre),
                        stringResource(R.string.tel),
                        stringResource(R.string.email),
                        stringResource(R.string.address)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingHeader(fullName: String, titre : String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.logo)
    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = image,
            contentDescription = "Logo de l'application",
            modifier = Modifier
                .size(height = 170.dp, width = 250.dp)
                .clip(RoundedCornerShape(10.dp))
        )
        Text(
            text = fullName,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(15.dp)
        )
        Text(
            text = titre,
            fontSize = 15.sp,
        )
    }
}


@Composable
fun GreetingFooter(telephone: String, email: String, address: String, modifier: Modifier = Modifier) {
    Column {
        Text(
            text = "Cordonnée : ",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
        Column(
            modifier = modifier.padding(start = 30.dp, top = 8.dp)
            ){
            Row (
                modifier = modifier.padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Phone,
                    contentDescription = "Tel",
                    modifier = Modifier.size(30.dp),
                    tint = Color.Black
                )
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Tel : ")
                        }
                        append(telephone)
                    }
                )
            }

            Row (
                modifier = modifier.padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    imageVector = Icons.Filled.Email,
                    contentDescription = "Email",
                    modifier = Modifier.size(30.dp),
                    tint = Color.Black
                )
                Spacer(modifier = modifier.width(8.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Email : ")
                        }
                        append(email)
                    }
                )
            }
            Row (
                modifier = modifier.padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = "Address",
                    modifier = Modifier.size(30.dp),
                    tint = Color.Black
                )
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Address : ")
                        }
                        append(address)

                    },
                    modifier = modifier.padding(top = 8.dp)
                )
            }
        }
    }
}


@Composable
fun Greeting(
    fullName: String,
    titre: String,
    telephone: String,
    email: String,
    address: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceAround,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GreetingHeader(fullName, titre)
        GreetingFooter(telephone, email, address)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CarteVisiteTheme {
        Greeting(
            stringResource(R.string.fullName),
            stringResource(R.string.titre),
            stringResource(R.string.tel),
            stringResource(R.string.email),
            stringResource(R.string.address)
        )

    }
}