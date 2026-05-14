package com.example.aplikasipemupuksayur.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.window.Dialog
// Definisi tema aplikasi

@Composable
fun PemupukTanamanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        // Tema gelap
        lightColors(
            primary = Color(0xFF8ECDFF),
            primaryVariant = Color(0xFF60A5E0),
            secondary = Color(0xFF5ED5C8),
            background = Color(0xFF121212),
            surface = Color(0xFF1E1E1E),
            onPrimary = Color(0xFF102C45),
            onSecondary = Color(0xFF003A35),
            onBackground = Color(0xFFF6F6F6),
            onSurface = Color(0xFFE0E0E0)
        )
    } else {
        // Tema terang
        lightColors(
            primary = Color(0xFF102C45),
            primaryVariant = Color(0xFF054A91),
            secondary = Color(0xFF5ED5C8),
            background = Color(0xFFF6F6F6),
            surface = Color(0xFFFFFFFF),
            onPrimary = Color.White,
            onSecondary = Color.White,
            onBackground = Color(0xFF121212),
            onSurface = Color(0xFF121212)
        )
    }

    MaterialTheme(
        colors = colors,
        content = content
    )
}
// Definisi tema aplikasi
@Composable
fun PemupukTanamanApp(
    navController: NavController,
    modifier: Modifier = Modifier,
    isDarkMode: Boolean = isSystemInDarkTheme()
) {
    val pinkColor = if (isDarkMode) Color(0xFFFF9DC5) else Color(0xFFFF7EB0)
    val tealColor = if (isDarkMode) Color(0xFF7EEEE3) else Color(0xFF5ED5C8)
    // State untuk dialog setting waktu
    var showDialog by remember { mutableStateOf(false) }
    // State untuk menyimpan waktu yang dipilih
    var selectedTime by remember { mutableStateOf("16.00 WIB") }
    // State untuk menyimpan durasi yang dipilih
    var selectedDuration by remember { mutableStateOf("15") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colors.background)
    ) {
        // Menggunakan Scaffold untuk layout yang lebih baik
        Scaffold(
            backgroundColor = MaterialTheme.colors.background,
            topBar = {
                // Top Bar with Title and Theme Toggle
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Pemupuk Tanaman",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = MaterialTheme.colors.onBackground
                    )

                    // Simulate toggle button
                    var localDarkMode by remember { mutableStateOf(isDarkMode) }
                    IconButton(
                        onClick = { /* Theme toggle would be handled here */ }
                    ) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = "Toggle Theme",
                            tint = MaterialTheme.colors.onBackground,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        ) { paddingValues ->
            // Menggunakan rememberScrollState dan verticalScroll untuk membuat konten dapat di-scroll
            val scrollState = rememberScrollState()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(scrollState) // Menambahkan verticalScroll di sini
            ) {
                // Profile section with welcome message and notification bell
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    elevation = 4.dp,
                    backgroundColor = MaterialTheme.colors.surface,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Profile image with gradient background
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colors.primaryVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Person,
                                contentDescription = "Profile",
                                tint = MaterialTheme.colors.onPrimary,
                                modifier = Modifier.size(36.dp)
                            )
                        }

                        // Welcome text
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 12.dp)
                        ) {
                            Text(
                                text = "Selamat Datang",
                                fontSize = 14.sp,
                                color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                text = "Bangun Triadmojo",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MaterialTheme.colors.onSurface
                            )
                        }

                        // Notification bell in a circle
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colors.background)
                                .clickable { /* Handle notification */ },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Notifications,
                                contentDescription = "Notifications",
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }

                // Card for fertilizer usage statistics
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = 4.dp,
                    backgroundColor = MaterialTheme.colors.surface,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        // Title and date selector
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Pupuk Terpakai",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MaterialTheme.colors.onSurface
                            )

                            // Date selector with improved style
                            Card(
                                modifier = Modifier.clickable { /* Handle date selection */ },
                                elevation = 0.dp,
                                backgroundColor = MaterialTheme.colors.background,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.DateRange,
                                        contentDescription = "Select Date",
                                        tint = MaterialTheme.colors.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "16 May, 2025",
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colors.onSurface,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    )
                                    Icon(
                                        imageVector = Icons.Filled.KeyboardArrowDown,
                                        contentDescription = "Show Date Picker",
                                        tint = MaterialTheme.colors.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Usage statistics with improved styling
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Yesterday's usage with card background
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 8.dp),
                                elevation = 0.dp,
                                backgroundColor = tealColor.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(56.dp)
                                            .clip(CircleShape)
                                            .background(tealColor.copy(alpha = 0.2f))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Water,
                                            contentDescription = "Yesterday's Usage",
                                            tint = tealColor,
                                            modifier = Modifier.size(28.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "Kemarin",
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                                    )

                                    Text(
                                        text = "28.4 Liter",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = MaterialTheme.colors.onSurface
                                    )
                                }
                            }

                            // This month's usage with card background
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 8.dp),
                                elevation = 0.dp,
                                backgroundColor = pinkColor.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(56.dp)
                                            .clip(CircleShape)
                                            .background(pinkColor.copy(alpha = 0.2f))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Water,
                                            contentDescription = "This Month's Usage",
                                            tint = pinkColor,
                                            modifier = Modifier.size(28.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "Bulan Ini",
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                                    )

                                    Text(
                                        text = "345.6 Liter",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = MaterialTheme.colors.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // Plant section header with icon
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Eco,
                        contentDescription = "Plant",
                        tint = MaterialTheme.colors.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "Tanaman Cabai",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colors.onBackground,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                // Fertilizer control cards with improved design
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Manual fertilizing control
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 200.dp, max = 220.dp),
                        elevation = 4.dp,
                        backgroundColor = MaterialTheme.colors.surface,
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Water icon in a circle
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colors.primary.copy(alpha = 0.1f))
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Bathtub,
                                    contentDescription = "Manual Fertilizing",
                                    tint = MaterialTheme.colors.primary,
                                    modifier = Modifier.size(36.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Pemupukan",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colors.onSurface
                            )

                            Text(
                                text = "Manual",
                                fontSize = 14.sp,
                                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Modern toggle switch
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(36.dp)  // Match the height of the automatic button
                                    .clip(RoundedCornerShape(24.dp))
                                    .background(MaterialTheme.colors.background)
                                    .padding(4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                var isManualOn by remember { mutableStateOf(false) }

                                Text(
                                    text = if (isManualOn) "Aktif" else "Nonaktif",
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colors.onSurface,
                                    modifier = Modifier.padding(start = 8.dp)
                                )

                                Switch(
                                    checked = isManualOn,
                                    onCheckedChange = { isManualOn = it },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.White,
                                        checkedTrackColor = MaterialTheme.colors.primary,
                                        uncheckedThumbColor = Color.White,
                                        uncheckedTrackColor = Color.Gray.copy(alpha = 0.5f)
                                    )
                                )
                            }
                        }
                    }

                    // Automatic fertilizing control
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 200.dp, max = 220.dp),
                        elevation = 4.dp,
                        backgroundColor = MaterialTheme.colors.surface,
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Water icon in a circle
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colors.secondary.copy(alpha = 0.1f))
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Bathtub,
                                    contentDescription = "Automatic Fertilizing",
                                    tint = MaterialTheme.colors.secondary,
                                    modifier = Modifier.size(36.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Pemupukan",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colors.onSurface
                            )

                            Text(
                                text = "Otomatis",
                                fontSize = 14.sp,
                                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Modern time selector button
                            Button(
                                onClick = { showDialog = true },  // Tampilkan dialog saat diklik
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = MaterialTheme.colors.background,
                                    contentColor = MaterialTheme.colors.onSurface
                                ),
                                shape = RoundedCornerShape(24.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(36.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Schedule,
                                    contentDescription = "Time",
                                    tint = MaterialTheme.colors.primary,
                                    modifier = Modifier.size(20.dp)
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Text(
                                    text = selectedTime,  // Menampilkan waktu yang dipilih
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colors.onSurface,
                                    modifier = Modifier.weight(1f)
                                )

                                Icon(
                                    imageVector = Icons.Filled.KeyboardArrowDown,
                                    contentDescription = "Dropdown",
                                    tint = MaterialTheme.colors.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Volume Pupuk card with circular progress
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .padding(bottom = 16.dp), // Tambahan padding bottom untuk memberikan ruang scroll
                    elevation = 4.dp,
                    backgroundColor = MaterialTheme.colors.surface,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        // Title with icon
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.WaterDrop,
                                contentDescription = "Volume",
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = "Volume Pupuk",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MaterialTheme.colors.onSurface,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(vertical = 8.dp)
                        ) {
                            // Improved circular progress bar with additional text
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    // Circular progress
                                    ImprovedCircularProgress(
                                        percentage = 60,
                                        radius = 70.dp,
                                        primaryColor = MaterialTheme.colors.primary
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    // Additional text below progress
                                    Text(
                                        text = "12 L tersisa",
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                                    )
                                }
                            }

                            // Description and button
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .padding(start = 16.dp),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "Perkiraan cukup untuk 2 hari lagi",
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
                                    lineHeight = 20.sp
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                // Modern button with icon
                                Button(
                                    onClick = { /* Handle refill */ },
                                    colors = ButtonDefaults.buttonColors(
                                        backgroundColor = MaterialTheme.colors.primary,
                                        contentColor = MaterialTheme.colors.onPrimary
                                    ),
                                    shape = RoundedCornerShape(24.dp),
                                    modifier = Modifier
                                        .fillMaxWidth(0.9f)
                                        .height(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Add,
                                        contentDescription = "Refill",
                                        modifier = Modifier.size(20.dp)
                                    )

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Text(
                                        text = "Isi Ulang",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // Tambahan spasi di bagian bawah untuk memastikan konten terakhir bisa di-scroll penuh
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        // Dialog untuk setting waktu dan durasi penyemprotan
        if (showDialog) {
            Dialog(
                onDismissRequest = { showDialog = false }
            ) {
                Card(
                    backgroundColor = MaterialTheme.colors.surface,
                    shape = RoundedCornerShape(16.dp),
                    elevation = 8.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        // Dialog Title
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Schedule,
                                contentDescription = "Setting Waktu",
                                tint = MaterialTheme.colors.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Text(
                                text = "Setting Waktu Penyemprotan",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MaterialTheme.colors.onSurface,
                                modifier = Modifier.padding(start = 12.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Time Setting
                        Text(
                            text = "Waktu Penyemprotan",
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            color = MaterialTheme.colors.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Time Options in Row
                        val timeOptions = listOf("06.00 WIB", "09.00 WIB", "12.00 WIB", "16.00 WIB", "19.00 WIB")
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(timeOptions) { time ->
                                val isSelected = time == selectedTime
                                Card(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { selectedTime = time },
                                    backgroundColor = if (isSelected)
                                        MaterialTheme.colors.primary
                                    else
                                        MaterialTheme.colors.surface.copy(alpha = 0.6f),
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = if (isSelected)
                                            MaterialTheme.colors.primary
                                        else
                                            MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                                    )
                                ) {
                                    Text(
                                        text = time,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (isSelected)
                                            MaterialTheme.colors.onPrimary
                                        else
                                            MaterialTheme.colors.onSurface,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Duration Setting
                        Text(
                            text = "Durasi Penyemprotan (menit)",
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            color = MaterialTheme.colors.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Duration Options in Row
                        val durationOptions = listOf("5", "10", "15", "20", "30")
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(durationOptions) { duration ->
                                val isSelected = duration == selectedDuration
                                Card(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { selectedDuration = duration },
                                    backgroundColor = if (isSelected)
                                        MaterialTheme.colors.secondary
                                    else
                                        MaterialTheme.colors.surface.copy(alpha = 0.6f),
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = if (isSelected)
                                            MaterialTheme.colors.secondary
                                        else
                                            MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
                                    )
                                ) {
                                    Text(
                                        text = "$duration menit",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (isSelected)
                                            MaterialTheme.colors.onSecondary
                                        else
                                            MaterialTheme.colors.onSurface,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        // Action Buttons
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            // Cancel Button
                            TextButton(
                                onClick = { showDialog = false },
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colors.onSurface.copy(alpha = 0.8f)
                                )
                            ) {
                                Text(
                                    text = "Batal",
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 16.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            // Save Button
                            Button(
                                onClick = {
                                    // Save settings and close dialog
                                    showDialog = false
                                },
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = MaterialTheme.colors.primary,
                                    contentColor = MaterialTheme.colors.onPrimary
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = "Simpan",
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Adding missing icons


@Composable
fun ImprovedCircularProgress(
    percentage: Int,
    radius: Dp,
    primaryColor: Color
) {
    val strokeWidth = 14.dp
    val progress = percentage / 100f
    val backgroundColor = MaterialTheme.colors.onSurface.copy(alpha = 0.1f)

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(radius * 2)
    ) {
        // Background circle
        Canvas(modifier = Modifier.matchParentSize()) {
            val circleRadius = (size.minDimension / 2) - (strokeWidth.toPx() / 2)

            drawCircle(
                color = backgroundColor,
                radius = circleRadius,
                style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            )
        }

        // Progress circle
        Canvas(modifier = Modifier.matchParentSize()) {
            val circleRadius = (size.minDimension / 2) - (strokeWidth.toPx() / 2)

            val size = Size(circleRadius * 2, circleRadius * 2)
            val topLeft = Offset(
                (this.size.width - size.width) / 2,
                (this.size.height - size.height) / 2
            )

            drawArc(
                color = primaryColor,
                startAngle = -90f,
                sweepAngle = 360 * progress,
                useCenter = false,
                topLeft = topLeft,
                size = size,
                style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            )
        }

        // Percentage text with shadow effect
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "$percentage%",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = primaryColor
            )

            Text(
                text = "Terisi",
                fontSize = 14.sp,
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
fun PemupukTanamanAppLightPreview() {
    PemupukTanamanTheme(darkTheme = false) {
        PemupukTanamanApp(navController = rememberNavController(), isDarkMode = false)
    }
}

@Preview(showBackground = true, name = "Dark Mode")
@Composable
fun PemupukTanamanAppDarkPreview() {
    PemupukTanamanTheme(darkTheme = true) {
        PemupukTanamanApp(navController = rememberNavController(), isDarkMode = true)
    }
}