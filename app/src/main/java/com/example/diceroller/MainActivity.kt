package com.example.diceroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.diceroller.ui.theme.DiceRollerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceRollerTheme {
                DiceRollerApp()
            }
        }
    }
}

@Composable
fun DiceWithButtonAndImage(modifier: Modifier = Modifier) {
    var result by remember { mutableIntStateOf(1) }
    val imageResources = intArrayOf(
        R.drawable.dice_1,
        R.drawable.dice_2,
        R.drawable.dice_3,
        R.drawable.dice_4,
        R.drawable.dice_5,
        R.drawable.dice_6
    )
    val imageResource = if (result in 1..6) {
        imageResources[result - 1]
    } else {
        R.drawable.dice_6
    }
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(imageResource),
            contentDescription = "1"
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Button(
            onClick = {
                result = randomInRange(result, 1, 6)
            }
        ) {
            Text(stringResource(R.string.roll))
        }
        Spacer(
            modifier = Modifier.height(120.dp)
        )
        RollReportCard(
            imageResources = imageResources,
            result = result
        )
    }
}

@Composable
fun RollReportCard(imageResources: IntArray, result: Int) {
    val counts = remember(imageResources.size) {
        mutableStateMapOf<Int, Int>().apply {
            // 初始化 map，默认值都是 0。
            for (face in 1..imageResources.size) put(face, 0)
        }
    }
    LaunchedEffect(result) {
        if (result in 1..imageResources.size) {
            counts[result] = (counts[result] ?: 0) + 1
        }
    }

    Row {
        imageResources.forEachIndexed { index, resId ->
            val face = index + 1
            RollReportCardItem(
                imageResource = resId,
                count = counts[face] ?: 0
            )
        }
    }
}

@Composable
fun RollReportCardItem(imageResource: Int, count: Int) {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter =  painterResource(imageResource),
            contentDescription = count.toString(),
            modifier = Modifier
                .size(60.dp)
        )
        Text(
            text = "x$count",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

fun randomInRange(old: Int, min: Int, max: Int): Int {
    val temp = (min..max).random()
    return if (temp == old) {
        randomInRange(old, min, max)
    } else {
        temp
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun DiceRollerApp() {
    DiceWithButtonAndImage(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
}