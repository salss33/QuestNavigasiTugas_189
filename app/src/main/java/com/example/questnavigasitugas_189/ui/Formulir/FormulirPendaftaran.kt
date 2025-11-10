package com.example.questnavigasitugas_189.ui.FormulirPendaftaran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.questnavigasitugas_189.ui.theme.PurplePrimary
import com.example.questnavigasitugas_189.ui.theme.SoftWhite

data class FormulirData(
    val namaLengkap: String,
    val jenisKelamin: String,
    val statusPerkawinan: String,
    val alamat: String
)

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun FormulirPendaftaranScreen(
    onKembaliClicked: () -> Unit,
    onSubmitClicked: (data: FormulirData) -> Unit
) {
    // State untuk menyimpan data formulir
    var namaLengkap by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf("Laki-laki") }
    var statusPerkawinan by remember { mutableStateOf("Pilih status kawin") }
    var alamat by remember { mutableStateOf("") }

    var showDialog by remember { mutableStateOf(false) }
    var submittedData by remember { mutableStateOf<FormulirData?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftWhite)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .padding(top = 24.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Formulir Pendaftaran",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 16.dp) // Memberi jarak ke Card
            )
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                border = BorderStroke(1.dp, Color(0xFFE0E0E0)),
                shape = RoundedCornerShape(12.dp)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f) // Mengambil sisa ruang
                        .padding(horizontal = 16.dp, vertical = 20.dp), // Padding di dalam area input
                    contentPadding = PaddingValues(top = 8.dp, bottom = 8.dp)
                ) {
                    item {
                        // 1. INPUT NAMA LENGKAP
                        FormulirTextField(
                            label = "NAMA LENGKAP",
                            placeholder = "Isikan nama lengkap",
                            value = namaLengkap,
                            onValueChange = { namaLengkap = it }
                        )
                    }

                    item {
                        Spacer(Modifier.height(16.dp))
                        // 2. INPUT JENIS KELAMIN (Radio Button)
                        Text(
                            text = "JENIS KELAMIN",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = Color.Black,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            JenisKelaminRadioButton(
                                label = "Laki-laki",
                                selected = jenisKelamin == "Laki-laki",
                                onSelect = { jenisKelamin = "Laki-laki" }
                            )
                            JenisKelaminRadioButton(
                                label = "Perempuan",
                                selected = jenisKelamin == "Perempuan",
                                onSelect = { jenisKelamin = "Perempuan" }
                            )
                        }
                    }

                    item {
                        Spacer(Modifier.height(16.dp))
                        // 3. INPUT STATUS PERKAWINAN (Dropdown)
                        StatusPerkawinanDropdown(
                            selectedStatus = statusPerkawinan,
                            onStatusSelected = { statusPerkawinan = it }
                        )
                    }

                    item {
                        Spacer(Modifier.height(16.dp))
                        // 4. INPUT ALAMAT
                        FormulirTextField(
                            label = "ALAMAT",
                            placeholder = "Isikan alamat",
                            value = alamat,
                            onValueChange = { alamat = it }
                        )
                    }
                }
            }
        }

        FormulirBottomBar(
            onKembaliClicked = onKembaliClicked,
            onSubmitClicked = {
                val data = FormulirData(
                    namaLengkap = namaLengkap,
                    jenisKelamin = jenisKelamin,
                    statusPerkawinan = statusPerkawinan,
                    alamat = alamat
                )
                submittedData = data
                showDialog = true
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 65.dp)
        )
    }
    if (showDialog && submittedData != null) {
        DataBerhasilDisimpanDialog(
            data = submittedData!!,
            onDismiss = { dataDariDialog ->
                // Tutup dialog
                showDialog = false
                submittedData = null

                onSubmitClicked(dataDariDialog)
            }
        )
    }
}



@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun FormulirTextField(label: String, placeholder: String, value: String, onValueChange: (String) -> Unit) {
    Text(
        text = label,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        color = Color.Black,
        modifier = Modifier.padding(bottom = 8.dp)
    )
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Color.Gray) },
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PurplePrimary,
            unfocusedBorderColor = Color.LightGray,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
        )
    )
}

@Composable
fun JenisKelaminRadioButton(label: String, selected: Boolean, onSelect: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable(onClick = onSelect)
    ) {
        RadioButton(
            selected = selected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(selectedColor = PurplePrimary)
        )
        Text(
            text = label,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 4.dp)
        )
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun StatusPerkawinanDropdown(selectedStatus: String, onStatusSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val statusOptions = listOf( "Janda", "Single Mom", "Single Dad", "Tunangan")

    Text(
        text = "STATUS PERKAWINAN",
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        color = Color.Black,
        modifier = Modifier.padding(bottom = 8.dp)
    )

    // Exposed Dropdown Menu Box
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selectedStatus,
            onValueChange = {},
            readOnly = true,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PurplePrimary,
                unfocusedBorderColor = Color.LightGray,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
            )
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            statusOptions.forEach { selectionOption ->
                DropdownMenuItem(
                    text = { Text(selectionOption) },
                    onClick = {
                        onStatusSelected(selectionOption)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}


@Composable
fun FormulirBottomBar(
    onKembaliClicked: () -> Unit,
    onSubmitClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedButton (
            onClick = onKembaliClicked,
            modifier = Modifier
                .width(150.dp)
                .height(50.dp)
                .padding(end = 20.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Black
            ),
            border = BorderStroke(1.dp, Color.Gray),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Kembali", fontSize = 14.sp)
        }

        Button(
            onClick = onSubmitClicked,
            modifier = Modifier
                .width(150.dp)
                .height(60.dp)
                .padding(start = 20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary),
            shape = RoundedCornerShape(32.dp)
        ) {
            Text("Submit", color = Color.White, fontSize = 14.sp)
        }
    }
}

@Composable
fun DataBerhasilDisimpanDialog(data: FormulirData, onDismiss: (FormulirData) -> Unit) {
    AlertDialog(
        onDismissRequest = { },
        confirmButton = {
            TextButton(onClick = { onDismiss(data) }) {
                Text("OK", color = PurplePrimary)
            }
        },
        title = { Text("Data Berhasil Disimpan", fontWeight = FontWeight.Bold) },
        text = {
            Column {
                Text(text = "Nama: ${data.namaLengkap}")
                Spacer(Modifier.height(4.dp))
                Text(text = "Jenis Kelamin: ${data.jenisKelamin}")
                Spacer(Modifier.height(4.dp))
                Text(text = "Status: ${data.statusPerkawinan}")
                Spacer(Modifier.height(4.dp))
                Text(text = "Alamat: ${data.alamat}")
            }
        },
        shape = RoundedCornerShape(12.dp),
        containerColor = Color.White
    )
}