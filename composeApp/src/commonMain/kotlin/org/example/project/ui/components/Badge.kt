package org.example.project.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class BadgeVariant {
    Default,
    Secondary,
    Outline,
    Destructive
}

@Composable
fun Badge(
    text: String,
    modifier: Modifier = Modifier,
    variant: BadgeVariant = BadgeVariant.Default
) {
    val backgroundColor = when (variant) {
        BadgeVariant.Default -> MaterialTheme.colorScheme.primary
        BadgeVariant.Secondary -> MaterialTheme.colorScheme.secondaryContainer
        BadgeVariant.Destructive -> MaterialTheme.colorScheme.error
        BadgeVariant.Outline -> Color.Transparent
    }

    val contentColor = when (variant) {
        BadgeVariant.Default -> MaterialTheme.colorScheme.onPrimary
        BadgeVariant.Secondary -> MaterialTheme.colorScheme.onSecondaryContainer
        BadgeVariant.Destructive -> MaterialTheme.colorScheme.onError
        BadgeVariant.Outline -> MaterialTheme.colorScheme.onSurface
    }

    val borderModifier = if (variant == BadgeVariant.Outline) {
        Modifier.border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(4.dp))
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .then(borderModifier)
            .background(backgroundColor, RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Text(
            text = text,
            color = contentColor,
            fontSize = 12.sp,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
