package com.example.myapplication.ui.list

import androidx.compose.foundation.layout.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.VisitorEntity


@Composable
fun ApprovalDialog(
    visitor: VisitorEntity,
    onDismiss: () -> Unit,
    onApprove: (String) -> Unit,
    onReject: (String) -> Unit
) {

    var remarks by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = { Text("Approval Action") },

        text = {
            Column {

                Text(text = "Visitor: ${visitor.name}")

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = remarks,
                    onValueChange = {
                        remarks = it
                        error = if (it.isBlank()) "Remarks required" else null
                    },
                    label = { Text("Remarks") },
                    isError = error != null,
                    modifier = Modifier.fillMaxWidth()
                )

                error?.let {
                    Text(it, color = Color.Red)
                }
            }
        },

        confirmButton = {
            Row {

                TextButton(onClick = {
                    if (remarks.isBlank()) {
                        error = "Remarks required"
                    } else {
                        onApprove(remarks)
                    }
                }) {
                    Text("Approve", color = Color(0xFF4CAF50))
                }

                Spacer(modifier = Modifier.width(8.dp))

                TextButton(onClick = {
                    if (remarks.isBlank()) {
                        error = "Remarks required"
                    } else {
                        onReject(remarks)
                    }
                }) {
                    Text("Reject", color = Color.Red)
                }
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}