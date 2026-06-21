package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun QuickAddChip(
    name: String,
    proteinAmount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    SuggestionChip(
        onClick = onClick,
        label = {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(text = name, fontWeight = FontWeight.Medium)
                Text(
                    text = "+${proteinAmount}g",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
    )
}
