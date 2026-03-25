package com.example.kotlincrashcourse.weatherapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlincrashcourse.R
import kotlinx.coroutines.CoroutineScope

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationDrawerWrapper(screenContent: @Composable (drawerState: DrawerState, scope: CoroutineScope) -> Unit)
{
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color(0xFF3C6FD1),
            ) {
                Text(
                    "current location",
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Default,
                    modifier = Modifier.padding(start = 22.dp, top = 29.dp),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFFFFFFFF),
                )
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    modifier =
                        Modifier.padding(start = 16.dp),
                ) {
                    Row(
                        modifier = Modifier,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            tint = Color(0xFFFFFFFF),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Berlin, Germany",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Spacer(modifier = Modifier.height(150.dp))
                    Row(
                        modifier = Modifier.padding(start = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.addlocation),
                            contentDescription = "location Image",
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Add Location",
                            fontSize = 18.sp,
                            color = Color.Yellow,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    LocationName(R.drawable.location, "Berlin, Germany")
                    LocationName(R.drawable.location, "Liverpool, UK")
                    LocationName(R.drawable.location, "Washington, USA")
                    Spacer(modifier = Modifier.height(150.dp))
                    Text(
                        "Settings",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "Share this app",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "Rate this app",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                    )
                }
            }
        },
    ) {
        screenContent(drawerState, scope)
    }
}
@Composable
fun LocationName(
    icon: Int,
    location: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(start = 3.dp),
    ) {
        Image(painterResource(icon), null, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(location, fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Medium)
    }
    Spacer(modifier = Modifier.height(24.dp))
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun NavigationDrawerWrapperPreview() {
    NavigationDrawerWrapper {
        drawerState,
        scope,
    ->
    }
}

