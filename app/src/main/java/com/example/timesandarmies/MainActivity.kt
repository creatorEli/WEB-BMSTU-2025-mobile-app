package com.example.timesandarmies

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.timesandarmies.ui.theme.TimesAndArmiesTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.android.identity.cbor.Uint
import com.example.timesandarmies.ui.theme.SearchButton
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        val armies = listOf<Army>(
            Army(
                ArmyID = 1,
                NameArmy = "Пехота",
                DescriptionArmy= "",
                StatusArmy = "действует",
                ImageArmyUrl= "http://192.168.1.187:9000/armies/infantry.jpg",
                ClassArmy = "step",
                MinPlainSpeed = 20,
                MaxPlainSpeed = 30,
                MinMountSpeed = 10,
                MaxMountSpeed = 15,
                MinForestSpeed = 8,
                MaxForestSpeed = 12,
                MinRiverSpeed = 5,
                MaxRiverSpeed = 15,
                MinDesertSpeed = 15,
                MaxDesertSpeed = 25,
            ),
            Army(
                ArmyID = 2,
                NameArmy = "Егеря",
                DescriptionArmy= "",
                StatusArmy = "действует",
                ImageArmyUrl= "http://192.168.1.187:9000/armies/Yeger.jpg",
                ClassArmy = "step",
                MinPlainSpeed = 20,
                MaxPlainSpeed = 30,
                MinMountSpeed = 10,
                MaxMountSpeed = 15,
                MinForestSpeed = 8,
                MaxForestSpeed = 12,
                MinRiverSpeed = 5,
                MaxRiverSpeed = 15,
                MinDesertSpeed = 15,
                MaxDesertSpeed = 25,
            ),
            Army(
                ArmyID = 3,
                NameArmy = "Артиллерия",
                DescriptionArmy= "",
                StatusArmy = "действует",
                ImageArmyUrl= "http://192.168.1.187:9000/armies/artillery.jpg",
                ClassArmy = "wheel",
                MinPlainSpeed = 20,
                MaxPlainSpeed = 30,
                MinMountSpeed = 10,
                MaxMountSpeed = 15,
                MinForestSpeed = 8,
                MaxForestSpeed = 12,
                MinRiverSpeed = 5,
                MaxRiverSpeed = 15,
                MinDesertSpeed = 15,
                MaxDesertSpeed = 25,
            )
        )

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TimesAndArmiesTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) {innerPadding ->
                    // Ваш контент здесь
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        ArmiesScreen()
//                        LazyColumn(horizontalAlignment = Alignment.CenterHorizontally) {
//                            items(armies, key = {it.hashCode()}){
//                            ArmyCard(army = it)
//                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Counter(){
    var counterValue by remember {
        mutableStateOf(0)
    }
    Card {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            OutlinedTextField(value = counterValue.toString(), onValueChange = {counterValue = it.toInt()})
            Row {
                Button(onClick = {counterValue+=1}) {
                    Text(text = "Увеличить")
                }
                Button(onClick = {counterValue-=1}) {
                    Text(text = "Уменьшить")
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TimesAndArmiesTheme {
        Greeting("Android")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun ArmiesScreen(modifier: Modifier = Modifier.fillMaxSize(1f)){
    var selected by remember {
        mutableStateOf(-1)
    }
    //val scope = rememberCoroutineScope()
    val viewModel: ArmyViewModel = viewModel()
    LaunchedEffect(Unit) {
        //scope.launch {
        viewModel.getAllArmies()
        //}
    }


    val armies by viewModel.armyUIState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

//    var filteredArmies by remember {
//        mutableStateOf(armies)
//    }
    var filterText by remember {mutableStateOf("")}

    // Синхронизируем локальное состояние с состоянием ViewModel
    LaunchedEffect(searchQuery) {
        filterText = searchQuery
    }


    // Автоматически обновляем filteredArmies при изменении armies или filterText
    val filteredArmies by derivedStateOf {
        if (filterText.isEmpty()) {
            armies
        } else {
            // КЛЮЧЕВОЕ ИСПРАВЛЕНИЕ: используйте armies, а не filteredArmies
            armies.filter { army ->
                army.NameArmy.contains(filterText, ignoreCase = true)
            }
        }
    }


    if(selected != -1){
        armies.find{ it.ArmyID == selected}
            ?.let{
                ArmyCard(
                    army = it,
                    backHandle = {selected = -1},
                    isFull = true
                )
            }
    } else {
        Column(modifier = modifier) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                OutlinedTextField(
                    value = filterText,
                    textStyle = TextStyle(
                        fontSize = 16.sp,
                        lineHeight = 20.sp,
                        fontWeight = FontWeight(400),
                        color = Color(0xFF818C99),
                        //color: #B52600;
                        letterSpacing = 0.1.sp,
                    ),
                    shape = RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = 12.dp,
                        bottomEnd = 12.dp
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFB52600).copy(alpha = 0.5f),
                        unfocusedBorderColor = Color(0xFFF2F3F5),
                        focusedContainerColor = Color(0xFFF2F3F5),
                        unfocusedContainerColor = Color(0xFFF2F3F5),
                        disabledContainerColor = Color(0xFFF2F3F5),
                        cursorColor = Color(0xFFB52600),
                        focusedTextColor = Color(0xFF333333),
                        unfocusedTextColor = Color(0xFF818C99)
                    ),
                    placeholder = {
                        Text(
                            "Род войск",
                            color = Color(0xFF818C99)
                        )
                    },
                    singleLine = true,
                    //При изменении состояния поля (ввод символов), ищем карточки
                    onValueChange = {
                        filterText = it
////                    scope.launch {
//                         filteredArmies = armies.filter { army ->
//                            army.NameArmy.contains(filterText)
//                        }
////                    }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp)
                        .fillMaxWidth()
                        .background(
                            color = Color(0xFFF2F3F5),
                            shape = RoundedCornerShape(size = 12.dp)
                        )
                )

            // Кнопка поиска
            SearchButton(
                onClick = {
                    // При нажатии кнопки делаем запрос с фильтром
                    viewModel.getAllArmies(
                        searchNameArmy = if (filterText.isNotEmpty()) filterText else null
                    )
                },
                modifier = Modifier.height(56.dp),
                text = "Найти",
                enabled = !isLoading
            )
            }

            //Добавим заглушку, если не нашли нужную карточку
            LazyColumn {
                items(filteredArmies.ifEmpty {
                    if (filterText.isEmpty()) armies else listOf(
                        Army(
                            -1,
                            "Ничего не найдено",
                            DescriptionArmy = "",
                            StatusArmy = "",
                            ClassArmy = "",
                            MinPlainSpeed = 0,
                            MaxPlainSpeed = 0,
                            MinMountSpeed = 0,
                            MaxMountSpeed = 0,
                            MinForestSpeed = 0,
                            MaxForestSpeed = 0,
                            MinRiverSpeed = 0,
                            MaxRiverSpeed = 0,
                            MinDesertSpeed = 0,
                            MaxDesertSpeed = 0,
                            ImageArmyUrl = ""
                        )
                    )
                }) {
                    //ArmyCard(army = it, Modifier.clickable { selected = it.ArmyID })
                    army ->
                        // 🔴 ИСПРАВЛЕНИЕ: УБИРАЕМ .clickable И ДОБАВЛЯЕМ onDetailsClick
                        ArmyCard(
                            army = army,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            onDetailsClick = { if (army.ArmyID != -1) { // ✅ Только если это реальная армия
                                selected = army.ArmyID
                            } } // ✅ Добавляем обработчик кнопки
                        )

                }

            }

        }
    }
}
