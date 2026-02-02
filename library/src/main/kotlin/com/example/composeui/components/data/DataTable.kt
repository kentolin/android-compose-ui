package com.example.composeui.components.data

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class TableColumn(
    val header: String,
    val weight: Float = 1f,
    val alignment: Alignment.Horizontal = Alignment.Start
)

@Composable
fun DataTable(
    columns: List<TableColumn>,
    rows: List<List<String>>,
    modifier: Modifier = Modifier,
    headerBackgroundColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    rowBackgroundColor: Color = MaterialTheme.colorScheme.surface,
    alternateRowColor: Color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
    showAlternatingRows: Boolean = true,
    showDividers: Boolean = true
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = rowBackgroundColor,
        tonalElevation = 1.dp
    ) {
        Column {
            // Header row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerBackgroundColor)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                columns.forEach { column ->
                    TableCell(
                        text = column.header,
                        weight = column.weight,
                        alignment = column.alignment,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (showDividers) {
                HorizontalDivider()
            }

            // Data rows
            rows.forEachIndexed { rowIndex, row ->
                val backgroundColor = if (showAlternatingRows && rowIndex % 2 == 1) {
                    alternateRowColor
                } else {
                    Color.Transparent
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(backgroundColor)
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    row.forEachIndexed { colIndex, cellValue ->
                        val column = columns.getOrNull(colIndex)
                        TableCell(
                            text = cellValue,
                            weight = column?.weight ?: 1f,
                            alignment = column?.alignment ?: Alignment.Start
                        )
                    }
                }

                if (showDividers && rowIndex < rows.lastIndex) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                }
            }
        }
    }
}

@Composable
private fun RowScope.TableCell(
    text: String,
    weight: Float,
    alignment: Alignment.Horizontal,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Box(
        modifier = Modifier.weight(weight),
        contentAlignment = when (alignment) {
            Alignment.Start -> Alignment.CenterStart
            Alignment.End -> Alignment.CenterEnd
            else -> Alignment.Center
        }
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = fontWeight,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun SimpleTable(
    headers: List<String>,
    rows: List<List<String>>,
    modifier: Modifier = Modifier
) {
    val columns = headers.map { TableColumn(header = it) }
    DataTable(
        columns = columns,
        rows = rows,
        modifier = modifier
    )
}

@Composable
fun KeyValueTable(
    data: List<Pair<String, String>>,
    modifier: Modifier = Modifier,
    keyHeader: String = "Property",
    valueHeader: String = "Value"
) {
    DataTable(
        columns = listOf(
            TableColumn(header = keyHeader, weight = 1f),
            TableColumn(header = valueHeader, weight = 1.5f, alignment = Alignment.End)
        ),
        rows = data.map { listOf(it.first, it.second) },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun DataTablePreview() {
    val columns = listOf(
        TableColumn("Name", 1.5f),
        TableColumn("Role", 1f),
        TableColumn("Status", 0.8f, Alignment.End)
    )

    val rows = listOf(
        listOf("John Doe", "Developer", "Active"),
        listOf("Jane Smith", "Designer", "Active"),
        listOf("Bob Johnson", "Manager", "Away"),
        listOf("Alice Brown", "Developer", "Active")
    )

    DataTable(
        columns = columns,
        rows = rows,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun KeyValueTablePreview() {
    val data = listOf(
        "Order ID" to "#12345",
        "Date" to "Jan 15, 2024",
        "Status" to "Shipped",
        "Total" to "$129.99"
    )

    KeyValueTable(
        data = data,
        keyHeader = "Detail",
        valueHeader = "Value",
        modifier = Modifier.padding(16.dp)
    )
}
