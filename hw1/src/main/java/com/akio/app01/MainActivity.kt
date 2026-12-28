package com.akio.app01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.akio.app01.ui.theme.NumberGridTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NumberGridTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NumberGrid(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun NumberGrid(modifier: Modifier = Modifier) {
    var itemCount by rememberSaveable { mutableIntStateOf(0) }
    val padding = dimensionResource(R.dimen.grid_padding)
    val gap = dimensionResource(R.dimen.item_spacing)

    Column(modifier.fillMaxSize()) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(integerResource(R.integer.column_count)),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(
                start = padding,
                end = padding,
                top = padding,
                bottom = dimensionResource(id = R.dimen.button_spacing)
            ),
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalArrangement = Arrangement.spacedBy(gap)
        ) {
            items(itemCount) { index ->
                NumberBox(number = index)
            }
        }

        Button(
            onClick = { itemCount++ },
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.button_padding))
        ) {
            Text(text = stringResource(id = R.string.add_item))
        }
    }
}

@Composable
fun NumberBox(number: Int) {
    val backgroundColor = if (number % 2 == 0) {
        colorResource(id = R.color.even_background)
    } else {
        colorResource(id = R.color.odd_background)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .background(backgroundColor)
            .border(dimensionResource(id = R.dimen.border_width), colorResource(id = R.color.border_color)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number.toString(),
            fontSize = dimensionResource(id = R.dimen.text_size).value.sp,
            color = colorResource(id = R.color.text_color)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NumberGridPreview() {
    NumberGridTheme {
        NumberGrid()
    }
}
