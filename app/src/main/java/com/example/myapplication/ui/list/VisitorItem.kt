package com.example.myapplication.ui.list

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.*
import androidx.core.net.toUri
import com.example.myapplication.data.local.entity.VisitorEntity


@Composable
fun VisitorItem(visitor: VisitorEntity, onClick: () -> Unit, onItemClick: (VisitorEntity) -> Unit) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Box(modifier = Modifier.padding(12.dp)) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                // 🔵 Profile Image
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE0F7FA)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF00796B)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // 🧾 Details
                Column(modifier = Modifier.weight(1f)) {

                    Text(
                        text = visitor.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = visitor.mobile,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        modifier = Modifier.clickable {
                            val intent = Intent(Intent.ACTION_DIAL)
                            intent.data = "tel:${visitor.mobile}".toUri()
                            context.startActivity(intent)
                        }
                    )

                    Text(
                        text = "User: ${visitor.approverId}",
                        style = MaterialTheme.typography.bodySmall
                    )

                    Text(
                        text = "Category: ${visitor.categoryId}",
                        style = MaterialTheme.typography.bodySmall
                    )

                    Text(
                        text = "Remarks: ${visitor.remarks}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

            }


            // 🔴 Status Badge (Top Right)
            StatusBadge(
                status = visitor.status,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .clickable {
                        onClick()
                    }
            )
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Edit",
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .clickable {
                        onItemClick(visitor)
                    },
                tint = Color(0xFF00796B)
            )


        }
    }
}