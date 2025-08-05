package com.example.chefsflavor.ui.bottomBar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class BottomTab {
    Home,
    Favorite
}


@Composable
fun BottomBar(
//    modifier: Modifier = Modifier,
//    onClickHome: () -> Unit,
//    onClickFavorite: () -> Unit,
//    selected:String
    selectedTab: BottomTab,
    onTabSelected: (BottomTab) -> Unit,
    modifier: Modifier = Modifier
) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Transparent)
                //.padding(bottom = 36.dp) // مسافة من الأسفل
        ) {
            Card(
                shape = RoundedCornerShape(40.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = modifier
                    .height(90.dp)
                    .width(170.dp).padding(bottom =30.dp),
                //ظل للكارت
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Transparent)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = {onTabSelected(BottomTab.Home)} ){
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home",
                            tint = Color(0xFFFF9800),
                           // tint = if (selected == "Home")  Color(0xFFFF9800) else Color(0xFFFDD8B5),
                            modifier = Modifier.size(29.dp),

                            )
                    }

                    IconButton(onClick = {onTabSelected(BottomTab.Favorite)}) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Favorite",
                            tint = Color(0xFFFF9800),
                            modifier = Modifier.size(29.dp)

                                    //tint = if (selected == "Favorite")  Color(0xFFFF9800) else Color(0xFFFDD8B5)  ,
                        )

                    }
                }
            }
        }
    }


@Composable
fun BottomBarm(
    selectedTab: BottomTab,
    onTabSelected: (BottomTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Transparent)
        //.padding(bottom = 36.dp) // مسافة من الأسفل
    ) {
    Card(
        shape = RoundedCornerShape(40.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = modifier
            .height(90.dp)
            .width(170.dp).padding(bottom = 30.dp),
        //ظل للكارت
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 8.dp,
            modifier = modifier.padding(top = 12.dp)
        ) {

            this@NavigationBar.NavigationBarItem(
                selected = selectedTab == BottomTab.Home,
                onClick = { onTabSelected(BottomTab.Home) },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "Home",
                        modifier = Modifier.size(29.dp)
                        //   tint = Color(0x85FF8D00)
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,   // ← لون الأيقونة عند التحديد
                    unselectedIconColor = Color(0x80FF8D00),        // ← لون الأيقونة غير المحددة
                    indicatorColor = Color(0xFFFF8D00),
                ),
                //         colors = NavigationBarItemDefaults.colors(Color(0x85FF8D00)),
//                label = { Text("Home") },
//                alwaysShowLabel = true
            )



            this@NavigationBar.NavigationBarItem(
                selected = selectedTab == BottomTab.Favorite,
                onClick = { onTabSelected(BottomTab.Favorite) },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Favorite",
                        modifier = Modifier.size(29.dp)
                        //  tint = Color(0x85FF8D00),


                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,   // ← لون الأيقونة عند التحديد
                    unselectedIconColor = Color(0x80FF8E00),        // ← لون الأيقونة غير المحددة
                    indicatorColor = Color(0xFFFF8D00)
                ),

//                label = { Text("Favorite") },
//                alwaysShowLabel = true
            )
        }
    }
  }
}