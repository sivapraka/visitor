package com.example.myapplication.ui.list

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.example.myapplication.data.local.entity.VisitorEntity
import com.example.myapplication.domain.model.MainViewModel
import com.example.myapplication.ui.login.UiState

@Composable
fun ListingScreen(vm: MainViewModel, onAdd: () -> Unit,onItemClick: (VisitorEntity) -> Unit) {
    var selectedVisitor by remember { mutableStateOf<VisitorEntity?>(null) }
    LaunchedEffect(Unit) {
        vm.loadVisitors()
    }
    val uiState = vm.uiState

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            when (uiState) {
                is UiState.Loading -> {
                    Text("Loading...")
                }

                is UiState.Error -> {
                    Text("Something went wrong")
                }

                is UiState.Success<*> -> {
                    val list = uiState.data as List<VisitorEntity>

                    if (list.isEmpty()) {
                        Column(
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "No Records Found",

                                modifier = Modifier
                                    .align(Alignment.CenterHorizontally)
                                    .padding(16.dp),
                            )
                        }
                    } else {
                        LazyColumn(Modifier.padding(top = 10.dp)) {
                            items(list, key = { it.id }) {
                               VisitorItem(it,onClick={
                                   selectedVisitor=it
                               },onItemClick={onItemClick(it)})
                            }
                        }

                        selectedVisitor?.let { visitor ->
                            ApprovalDialog(
                                visitor = visitor,
                                onDismiss = { selectedVisitor = null },

                                onApprove = { remarks ->
                                    vm.update(
                                        visitor.appointmentId,
                                        "APPROVED",
                                        remarks
                                    )
                                    selectedVisitor = null
                                },

                                onReject = { remarks ->
                                    vm.update(
                                        visitor.appointmentId,
                                        "REJECTED",
                                        remarks
                                    )
                                    selectedVisitor = null
                                }
                            )
                        }
                    }
                }

            }

        }
        FloatingActionButton(
            onClick = { onAdd() },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Text("Add")
        }
    }


}