package com.example.utptam_bloodconnect.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.utptam_bloodconnect.ui.theme.BloodRed
import com.example.utptam_bloodconnect.ui.theme.LightBloodRed
import kotlinx.coroutines.launch

// --- Splash Screen ---
@Composable
fun SplashScreen(onNext: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.offset(y = (-50).dp)) {
            Icon(
                imageVector = Icons.Default.Bloodtype,
                contentDescription = "Logo",
                tint = BloodRed,
                modifier = Modifier.size(120.dp)
            )
            Text(
                text = "BloodConnect",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = BloodRed
            )
            Text(
                text = "Connecting Blood Donors Nearby",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(250.dp)
                .background(
                    BloodRed,
                    shape = RoundedCornerShape(topStartPercent = 100, topEndPercent = 100)
                )
                .clickable { onNext() },
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 40.dp)) {
                CircularProgressIndicator(color = Color.White)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Tap to Start", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// --- Login Screen ---
@Composable
fun LoginScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("BloodConnect", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = BloodRed)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Welcome Back!", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
        Text("Login to continue", color = Color.Gray)

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email or Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color.Gray) },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = Color.Gray) },
            trailingIcon = { IconButton(onClick = {}) { Icon(Icons.Default.VisibilityOff, contentDescription = null) } },
            shape = RoundedCornerShape(12.dp)
        )

        Text(
            "Forgot Password?",
            modifier = Modifier
                .align(Alignment.End)
                .padding(vertical = 12.dp)
                .clickable { },
            color = BloodRed,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Button(
            onClick = onLogin,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BloodRed),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("LOGIN", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Text("Don't have an account? ", fontSize = 14.sp, color = Color.Gray)
            Text("REGISTER", fontWeight = FontWeight.Bold, color = BloodRed, fontSize = 14.sp, modifier = Modifier.clickable { onRegister() })
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text("or", color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { onLogin() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.GTranslate, contentDescription = null, tint = Color.Black, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Continue with Google", color = Color.Black)
            }
        }
    }
}

// --- Home Screen ---
@Composable
fun HomeScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    BloodRed,
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
                .padding(top = 48.dp, bottom = 32.dp, start = 24.dp, end = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Hello, Krisvelix 👋", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Thank you for being a hero!", color = Color.White.copy(alpha = 0.8f))
                }
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("O+", color = BloodRed, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                        Text("Blood Type", color = BloodRed, fontSize = 8.sp)
                    }
                }
            }
        }

        Card(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
                .clickable { navController.navigate("sos") },
            colors = CardDefaults.cardColors(containerColor = BloodRed),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("SOS REQUEST", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Butuh darah sekarang?", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                }
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Color.White)
            }
        }

        Text("Menu Utama", modifier = Modifier.padding(horizontal = 24.dp), fontWeight = FontWeight.Bold, fontSize = 18.sp)

        val menuItems = listOf(
            MenuItem("Cari Pendonor", Icons.Default.Bloodtype, "map"),
            MenuItem("Pendonor Terdekat", Icons.Default.LocationOn, "map"),
            MenuItem("Riwayat Donor", Icons.Default.History, "history"),
            MenuItem("Chat", Icons.Default.Chat, "chat"),
            MenuItem("Edukasi", Icons.Default.MenuBook, "home"),
            MenuItem("Profil Saya", Icons.Default.Person, "profile")
        )

        Column(modifier = Modifier.padding(24.dp)) {
            for (i in 0 until 2) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    for (j in 0 until 3) {
                        val index = i * 3 + j
                        MenuIcon(menuItems[index]) {
                            navController.navigate(menuItems[index].route)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

data class MenuItem(val title: String, val icon: ImageVector, val route: String)

@Composable
fun MenuIcon(item: MenuItem, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally, 
        modifier = Modifier.width(90.dp).clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(65.dp)
                .background(LightBloodRed, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(item.icon, contentDescription = null, tint = BloodRed, modifier = Modifier.size(28.dp))
        }
        Text(item.title, fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp), fontWeight = FontWeight.Medium)
    }
}

// --- Map Screen ---
@Composable
fun MapScreen(navController: NavController) {
    var showRoute by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxWidth().weight(1f).background(Color(0xFFF0F0F0))) {
            // Detailed Mock Map
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidth = 2f
                val color = Color.LightGray
                // Grid lines
                for (x in 0..size.width.toInt() step 100) {
                    drawLine(color, Offset(x.toFloat(), 0f), Offset(x.toFloat(), size.height), strokeWidth)
                }
                for (y in 0..size.height.toInt() step 100) {
                    drawLine(color, Offset(0f, y.toFloat()), Offset(size.width, y.toFloat()), strokeWidth)
                }

                // If route is shown, draw a blue path
                if (showRoute) {
                    val path = Path().apply {
                        moveTo(size.width / 2, size.height / 2)
                        lineTo(size.width / 2 + 100, size.height / 2 - 200)
                        lineTo(size.width / 2 + 250, size.height / 2 - 250)
                    }
                    drawPath(path, Color(0xFF2196F3), style = Stroke(width = 8f))
                }
            }

            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Golongan Darah O+") },
                    modifier = Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(24.dp)),
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    trailingIcon = { Icon(Icons.Default.FilterList, null) },
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = Color.Transparent)
                )
                
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    // User location (Blue Dot)
                    Box(modifier = Modifier.size(40.dp).background(Color(0xFF2196F3).copy(alpha = 0.2f), CircleShape), contentAlignment = Alignment.Center) {
                        Box(modifier = Modifier.size(12.dp).background(Color(0xFF2196F3), CircleShape).border(2.dp, Color.White, CircleShape))
                    }
                    
                    // Donor Markers
                    Icon(Icons.Default.LocationOn, "Donor", tint = BloodRed, modifier = Modifier.offset(x = 100.dp, y = (-120).dp).size(40.dp).clickable { navController.navigate("chat") })
                    Icon(Icons.Default.LocationOn, "Donor", tint = BloodRed, modifier = Modifier.offset(x = (-120).dp, y = 60.dp).size(40.dp).clickable { navController.navigate("chat") })
                }
            }
        }
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Donor Terdekat", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Lihat Semua", color = BloodRed, fontSize = 12.sp, modifier = Modifier.clickable { })
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                DonorItem("Andi Pratama", "RSUD Abdul Moeloek", "1.2 km", "O+") { navController.navigate("chat") }
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                DonorItem("Sinta Amelia", "RS Hermina Hati", "2.0 km", "O+") { navController.navigate("chat") }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = { showRoute = !showRoute }, 
                    modifier = Modifier.fillMaxWidth().height(50.dp), 
                    colors = ButtonDefaults.buttonColors(containerColor = BloodRed)
                ) {
                    Icon(Icons.Default.Navigation, null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (showRoute) "Hapus Rute" else "Tampilkan Rute")
                }
            }
        }
    }
}

@Composable
fun DonorItem(name: String, location: String, distance: String, type: String, onClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { onClick() }) {
        Box(modifier = Modifier.size(40.dp).background(Color.LightGray, CircleShape))
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(location, fontSize = 10.sp, color = Color.Gray)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(type, color = BloodRed, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text(distance, fontSize = 10.sp, color = Color.Gray)
        }
        Spacer(Modifier.width(16.dp))
        IconButton(onClick = {}) {
            Icon(Icons.Default.Phone, null, tint = Color.Blue, modifier = Modifier.size(20.dp))
        }
    }
}

// --- SOS Screen ---
@Composable
fun SOSScreen(onBack: () -> Unit) {
    var count by remember { mutableStateOf(2) }
    var showSentDialog by remember { mutableStateOf(false) }

    if (showSentDialog) {
        AlertDialog(
            onDismissRequest = { showSentDialog = false },
            confirmButton = { TextButton(onClick = { showSentDialog = false; onBack() }) { Text("OK") } },
            title = { Text("SOS Terkirim") },
            text = { Text("Permintaan bantuan darurat telah dikirim ke pendonor terdekat.") }
        )
    }

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .background(BloodRed)
            .padding(top = 40.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
                Text("SOS Emergency", color = Color.White, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.weight(1f), fontSize = 18.sp)
                Spacer(Modifier.width(48.dp))
            }
        }
        
        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.NotificationsActive, contentDescription = null, tint = BloodRed, modifier = Modifier.size(80.dp))
            Spacer(Modifier.height(8.dp))
            Text("Butuh Darah Darurat?", fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text("Kirim permintaan bantuan ke pendonor terdekat", color = Color.Gray, fontSize = 14.sp, textAlign = TextAlign.Center)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            OutlinedTextField(value = "O+", onValueChange = {}, label = { Text("Golongan Darah Dibutuhkan") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = "RSUD Abdul Moeloek", onValueChange = {}, label = { Text("Lokasi / Rumah Sakit") }, modifier = Modifier.fillMaxWidth(), trailingIcon = { Icon(Icons.Default.LocationOn, null) }, shape = RoundedCornerShape(12.dp))
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, RoundedCornerShape(12.dp)).padding(8.dp)) {
                Text("Jumlah Kantong Darah", modifier = Modifier.weight(1f).padding(start = 8.dp), color = Color.Gray)
                IconButton(onClick = { if (count > 1) count-- }) { Icon(Icons.Default.Remove, null) }
                Text(count.toString(), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                IconButton(onClick = { count++ }) { Icon(Icons.Default.Add, null) }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = "", 
                onValueChange = {}, 
                label = { Text("Catatan (Opsional)") }, 
                modifier = Modifier.fillMaxWidth().height(120.dp),
                placeholder = { Text("Masukkan catatan jika ada...") },
                shape = RoundedCornerShape(12.dp)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { showSentDialog = true }, 
                modifier = Modifier.fillMaxWidth().height(56.dp), 
                colors = ButtonDefaults.buttonColors(containerColor = BloodRed),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Send, null)
                Spacer(Modifier.width(12.dp))
                Text("KIRIM SOS ALERT", fontWeight = FontWeight.Bold)
            }
        }
    }
}

// --- History Screen ---
@Composable
fun HistoryScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Box(modifier = Modifier.fillMaxWidth().background(BloodRed).padding(top = 40.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
                Text("Riwayat Donor", color = Color.White, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.weight(1f), fontSize = 18.sp)
                Spacer(Modifier.width(48.dp))
            }
        }
        
        LazyColumn(modifier = Modifier.padding(24.dp)) {
            items(listOf(
                HistoryItem("12 JAN 2024", "RSUD Metro", "Completed"),
                HistoryItem("15 OCT 2023", "RS Hermina Lampung", "Completed"),
                HistoryItem("22 JUL 2023", "RSUD Jend. Ahmad Yani", "Completed")
            )) { item ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(60.dp)) {
                        Text(item.date.split(" ")[0], fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text(item.date.split(" ")[1], fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(item.date.split(" ")[2], fontSize = 10.sp, color = Color.Gray)
                    }
                    Spacer(Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.location, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text("Donor Darah", fontSize = 12.sp, color = Color.Gray)
                        Text("Status", fontSize = 10.sp, color = Color.Gray)
                    }
                    Text(
                        item.status, 
                        color = Color(0xFF4CAF50), 
                        fontSize = 10.sp, 
                        modifier = Modifier.background(Color(0xFFE8F5E9), RoundedCornerShape(4.dp)).padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
            }
            
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(), 
                    colors = CardDefaults.cardColors(containerColor = LightBloodRed),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BloodRed.copy(alpha = 0.2f))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CalendarToday, null, tint = BloodRed, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Donor Berikutnya", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Anda sudah dapat mendonor kembali pada:", fontSize = 12.sp, color = Color.Gray)
                        Text("20 April 2026", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = BloodRed)
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Favorite, null, tint = BloodRed, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Terima kasih! Setetes darah Anda sangat berarti bagi mereka.", fontSize = 11.sp, color = BloodRed, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

data class HistoryItem(val date: String, val location: String, val status: String)

// --- Chat Screen ---
@Composable
fun ChatScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Box(modifier = Modifier.fillMaxWidth().background(BloodRed).padding(top = 40.dp, bottom = 12.dp, start = 16.dp, end = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
                Box(modifier = Modifier.size(40.dp).background(Color.White, CircleShape))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Andi Pratama", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Online", color = Color.White.copy(alpha = 0.8f), fontSize = 10.sp)
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = {}) { Icon(Icons.Default.Phone, null, tint = Color.White) }
                IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, null, tint = Color.White) }
            }
        }
        
        LazyColumn(modifier = Modifier.weight(1f).padding(16.dp)) {
            item {
                ChatBubble("Andi Pratama", "Halo, saya siap membantu.", "10:30", false)
                ChatBubble("You", "Terima kasih banyak!", "10:31", true)
                ChatBubble("Andi Pratama", "Saya berada di dekat RSUD Abdul Moeloek.", "10:32", false)
                ChatBubble("You", "Oke, saya segera menuju lokasi. Sampai bertemu!", "10:33", true)
                ChatBubble("Andi Pratama", "Baik, hati-hati ya. 🙏", "10:33", false)
                
                Spacer(modifier = Modifier.height(16.dp))
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).clickable { }, shape = RoundedCornerShape(12.dp)) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = BloodRed)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Lokasi Saya", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("RSUD Abdul Moeloek", fontSize = 12.sp, color = Color.Gray)
                            Text("Lihat di Map", color = BloodRed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
        
        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.weight(1f).background(Color(0xFFF5F5F5), RoundedCornerShape(24.dp)).padding(horizontal = 16.dp, vertical = 12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = {}) { Icon(Icons.Default.AttachFile, null, tint = Color.Gray) }
                    Spacer(Modifier.width(8.dp))
                    Text("Ketik pesan...", color = Color.Gray)
                }
            }
            Spacer(Modifier.width(12.dp))
            IconButton(onClick = {}, modifier = Modifier.size(48.dp).background(BloodRed, CircleShape)) {
                Icon(Icons.Default.Send, null, tint = Color.White)
            }
        }
    }
}

@Composable
fun ChatBubble(sender: String, message: String, time: String, isMe: Boolean) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalAlignment = if (isMe) Alignment.End else Alignment.Start
    ) {
        Box(
            modifier = Modifier
                .background(
                    if (isMe) LightBloodRed else Color(0xFFF5F5F5),
                    shape = RoundedCornerShape(
                        topStart = 16.dp, 
                        topEnd = 16.dp, 
                        bottomStart = if (isMe) 16.dp else 0.dp, 
                        bottomEnd = if (isMe) 0.dp else 16.dp
                    )
                )
                .padding(12.dp)
        ) {
            Text(message, fontSize = 14.sp)
        }
        Text(time, fontSize = 10.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
    }
}

// --- Profile Screen ---
@Composable
fun ProfileScreen(navController: NavController, onLogout: () -> Unit) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(innerPadding)) {
            Box(modifier = Modifier.fillMaxWidth().height(180.dp).background(BloodRed))
            
            Column(modifier = Modifier.offset(y = (-60).dp).padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier.size(120.dp).background(Color.White, CircleShape).padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(modifier = Modifier.fillMaxSize().clip(CircleShape).background(Color(0xFFE0E0E0)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(80.dp), tint = Color.White)
                    }
                    Box(modifier = Modifier.align(Alignment.BottomEnd).size(30.dp).background(BloodRed, CircleShape).border(2.dp, Color.White, CircleShape).clickable { 
                        scope.launch { snackbarHostState.showSnackbar("Edit Profil diklik") }
                    }, contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Edit, null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                Text("Krisvelix William", fontWeight = FontWeight.Bold, fontSize = 24.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("O+", color = BloodRed, fontWeight = FontWeight.Bold)
                    Text(" • Golongan Darah", color = Color.Gray, fontSize = 14.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Icon(Icons.Default.LocationOn, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Metro, Lampung", color = Color.Gray, fontSize = 13.sp)
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Column(modifier = Modifier.fillMaxWidth()) {
                    ProfileMenuItem(Icons.Default.Person, "Edit Profil") { 
                        scope.launch { snackbarHostState.showSnackbar("Edit Profil diklik") }
                    }
                    ProfileMenuItem(Icons.Default.Settings, "Pengaturan") { 
                        scope.launch { snackbarHostState.showSnackbar("Pengaturan diklik") }
                    }
                    ProfileMenuItem(Icons.Default.Info, "Tentang Aplikasi") { 
                        scope.launch { snackbarHostState.showSnackbar("Tentang Aplikasi diklik") }
                    }
                    ProfileMenuItem(Icons.Default.Help, "Bantuan") { 
                        scope.launch { snackbarHostState.showSnackbar("Bantuan diklik") }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    StatCard("Total Donasi", "5 Kali", Icons.Default.Bloodtype, modifier = Modifier.weight(1f).clickable { 
                        navController.navigate("history")
                    })
                    StatCard("Nyawa Terselamatkan", "12", Icons.Default.Favorite, modifier = Modifier.weight(1f).clickable { 
                        scope.launch { snackbarHostState.showSnackbar("Anda adalah Pahlawan!") }
                    })
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                OutlinedButton(
                    onClick = onLogout, 
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray)
                ) {
                    Icon(Icons.Default.Logout, null, tint = BloodRed)
                    Spacer(Modifier.width(12.dp))
                    Text("Logout", color = BloodRed, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, title: String, onClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp).clickable { onClick() }, verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Color.Gray, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        Text(title, modifier = Modifier.weight(1f), fontSize = 16.sp)
        Icon(Icons.Default.ChevronRight, null, tint = Color.Gray)
    }
    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
}

@Composable
fun StatCard(label: String, value: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = BloodRed, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(label, fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }
    }
}
