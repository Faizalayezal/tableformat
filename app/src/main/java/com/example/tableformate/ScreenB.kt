package com.example.tableformate

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ScreenB(number: Int, modifier: Modifier = Modifier) {
    var selectedRow by remember { mutableIntStateOf(-1) }
    var selectedCol by remember { mutableIntStateOf(-1) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Table of $number x $number", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(16.dp))

        // Calculate the size of each cell
        val cellSize = with(LocalDensity.current) { (LocalConfiguration.current.screenWidthDp - 32).dp.toPx() / number }
        val gridHeight = with(LocalDensity.current) { (cellSize * number).toDp() }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(gridHeight)
        ) {
            // Grid of clickable boxes
            Column {
                for (row in 1..number) {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        for (col in 1..number) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .border(1.dp, Color.Black)
                                    .clickable {
                                        selectedRow = row
                                        selectedCol = col
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                // Empty box, no background color
                            }
                        }
                    }
                }
            }
            Canvas(
                modifier = Modifier
                    .matchParentSize()
            ) {
                if (selectedRow != -1 && selectedCol != -1) {
                    val strokeWidth = 4f
                    val lineColor = Color.Red

                    // Calculate offsets for the grid
                    val startX = 0f
                    val startY = 0f
                    val endX = size.width
                    val endY = size.height

                    // Horizontal line for selected row
                    drawLine(
                        color = lineColor,
                        start = Offset(startX, (selectedRow - 0.5f) * cellSize),
                        end = Offset(endX, (selectedRow - 0.5f) * cellSize),
                        strokeWidth = strokeWidth
                    )

                    // Vertical line for selected column
                    drawLine(
                        color = lineColor,
                        start = Offset((selectedCol - 0.5f) * cellSize, startY),
                        end = Offset((selectedCol - 0.5f) * cellSize, endY),
                        strokeWidth = strokeWidth
                    )

                    // Left diagonal (if selectedRow == selectedCol)
                    if (selectedRow == selectedCol) {
                        drawLine(
                            color = lineColor,
                            start = Offset(startX, startY),
                            end = Offset(endX, endY),
                            strokeWidth = strokeWidth
                        )
                    }

                    // Right diagonal (if selectedRow + selectedCol == number + 1)
                    if (selectedRow + selectedCol == number + 1) {
                        drawLine(
                            color = lineColor,
                            start = Offset(startX, endY),
                            end = Offset(endX, startY),
                            strokeWidth = strokeWidth
                        )
                    }
                }
            }
        }
    }
}
