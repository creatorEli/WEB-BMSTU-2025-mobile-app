package com.example.timesandarmies

import android.provider.ContactsContract
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage


@Composable
fun ArmyCard(
    army: Army,
    modifier: Modifier = Modifier,
    onDetailsClick: () -> Unit = {},
    backHandle: () -> Unit = {},
    isFull: Boolean = false
) {
    BackHandler {
        backHandle()
    }
    Column(
        verticalArrangement = Arrangement.spacedBy(0.dp, Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(top = 12.dp)
            .fillMaxWidth()
            .wrapContentHeight()
            .shadow(
                elevation = 200.dp,
                ambientColor = Color(0x14000000)
            )
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            .background(color = Color(0xFFFFFFFF), shape = RoundedCornerShape(size = 16.dp))
    ) {// Кнопка "Назад" только на детальной странице
        if (isFull) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, start = 8.dp, bottom = 10.dp)
            ) {
                Button(
                    onClick = backHandle,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .height(40.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB52600), // Красный цвет
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp), // Закругленные углы
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 0.dp,
                        pressedElevation = 2.dp
                    )
                ) {
                    Text(
                        text = "← Назад",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.W500
                    )
                }
            }
        }
        AsyncImage(
            model = army.ImageArmyUrl,
            contentDescription = "image description",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
//                .padding(top = 12.dp)
                .width(328.dp)
                .height(301.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Text(
            text = army.NameArmy,
            style = TextStyle(
                fontSize = 15.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight(400),
                color = Color(0xFF000000),
                letterSpacing = 0.2.sp,
            ),
            modifier = Modifier.padding(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 16.dp)
        )
//        Button() {
//            Text(text = "Увеличить")
//        }
        if (!isFull)
        // Кнопка "Подробнее" в режиме списка
            Button(
                onClick = onDetailsClick,
                modifier = Modifier
                    .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFB52600), // Красный цвет
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Подробнее",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W600
                )
            } else {
            // Детальная информация
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Описание
                if (army.DescriptionArmy.isNotEmpty()) {
                    Text(
                        text = army.DescriptionArmy,
                        style = TextStyle(
                            fontSize = 16.sp,
                            lineHeight = 22.sp,
                            fontWeight = FontWeight.W400,
                            color = Color(0xFF666666)
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }

//                // Основные параметры
//                Column(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .background(
//                            color = Color(0xFFF8F9FA),
//                            shape = RoundedCornerShape(12.dp)
//                        )
//                        .padding(16.dp),
//                    verticalArrangement = Arrangement.spacedBy(8.dp)
//                ) {
//                    InfoRow(title = "ID", value = army.ArmyID.toString())
//                    InfoRow(title = "Класс", value = army.ClassArmy)
//                    InfoRow(title = "Статус", value = army.StatusArmy)
//                }

                // Скорости
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color(0xFFF8F9FA),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Скорости перемещения",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.W600,
                            color = Color(0xFF333333)
                        ),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    SpeedInfoRow(
                        title = "Равнина",
                        min = army.MinPlainSpeed,
                        max = army.MaxPlainSpeed
                    )
                    SpeedInfoRow(
                        title = "Горы",
                        min = army.MinMountSpeed,
                        max = army.MaxMountSpeed
                    )
                    SpeedInfoRow(
                        title = "Лес",
                        min = army.MinForestSpeed,
                        max = army.MaxForestSpeed
                    )
                    SpeedInfoRow(
                        title = "Река",
                        min = army.MinRiverSpeed,
                        max = army.MaxRiverSpeed
                    )
                    SpeedInfoRow(
                        title = "Пустыня",
                        min = army.MinDesertSpeed,
                        max = army.MaxDesertSpeed
                    )
                }
            }
        }
    }
}


@Composable
fun InfoRow(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.W500,
                color = Color(0xFF666666)
            )
        )

        Text(
            text = value,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.W600,
                color = Color(0xFF333333)
            )
        )
    }
}

@Composable
fun SpeedInfoRow(title: String, min: Int, max: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.W400,
                color = Color(0xFF666666)
            )
        )

        Text(
            text = "$min - $max",
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.W500,
                color = Color(0xFF333333)
            )
        )
    }
}