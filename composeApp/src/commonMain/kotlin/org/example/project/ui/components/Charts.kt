package org.example.project.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas

@Composable
fun BarChart(
    data: List<Pair<String, Float>>,
    modifier: Modifier = Modifier,
    barColor: Color = MaterialTheme.colorScheme.primary
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        if (data.isEmpty()) return@Canvas

        val maxVal = data.maxOf { it.second }
        val barWidth = size.width / (data.size * 2)
        val space = size.width / data.size

        data.forEachIndexed { index, (label, value) ->
            val barHeight = (value / maxVal) * size.height
            val x = index * space + (space - barWidth) / 2
            val y = size.height - barHeight

            drawRect(
                color = barColor,
                topLeft = Offset(x, y),
                size = Size(barWidth, barHeight)
            )
        }
    }
}

@Composable
fun LineChart(
    data: List<Pair<String, Int>>,
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        if (data.isEmpty()) return@Canvas

        val maxVal = data.maxOf { it.second }.toFloat()
        val space = size.width / (data.size - 1)

        val points = data.mapIndexed { index, (_, value) ->
            val x = index * space
            val y = size.height - (value / maxVal) * size.height
            Offset(x, y)
        }

        for (i in 0 until points.size - 1) {
            drawLine(
                color = lineColor,
                start = points[i],
                end = points[i + 1],
                strokeWidth = 4f
            )
        }
        
        points.forEach { point ->
            drawCircle(
                color = lineColor,
                center = point,
                radius = 8f
            )
        }
    }
}
