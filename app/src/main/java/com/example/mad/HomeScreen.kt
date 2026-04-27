package com.example.mad

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mad.ui.theme.MadTheme

private val BPrimary   = Color(0xFF1A56DB)
private val BDark      = Color(0xFF1140A8)
private val BLight     = Color(0xFFEEF4FF)
private val TxtPrimary = Color(0xFF111827)
private val TxtSecond  = Color(0xFF6B7280)
private val Wht        = Color(0xFFFFFFFF)
private val GreenAccent = Color(0xFF22C55E)
private val AmberStar  = Color(0xFFF59E0B)

data class ServiceItem(val name: String, val icon: ImageVector)
data class Provider(val name: String, val specialty: String, val rating: Float, val price: String)
data class TaskItem(val workerName: String, val service: String, val price: String, val date: String)

val services = listOf(
    ServiceItem("Electrician",  Icons.Default.Bolt),
    ServiceItem("Carpentry",    Icons.Default.Handyman),
    ServiceItem("Plumber",      Icons.Default.WaterDrop),
    ServiceItem("TV Repair",    Icons.Default.Tv),
    ServiceItem("Bulb Fixing",  Icons.Default.LightbulbCircle),
    ServiceItem("Fan Repair",   Icons.Default.Air),
    ServiceItem("Cleaning",     Icons.Default.CleaningServices),
    ServiceItem("Bricklayer",   Icons.Default.Construction),
    ServiceItem("Gas Line Fix", Icons.Default.LocalFireDepartment),
    ServiceItem("Door Fix",     Icons.Default.DoorFront),
    ServiceItem("Window Fix",   Icons.Default.Window),
    ServiceItem("Nailing",      Icons.Default.Build),
    ServiceItem("Mechanic",     Icons.Default.CarRepair),
    ServiceItem("Florist",      Icons.Default.LocalFlorist),
)

val providers = listOf(
    Provider("José M",   "Electrical Help", 4.8f, "€25/h"),
    Provider("María G",  "General Plumbing", 4.6f, "€20/h"),
    Provider("Carlos R", "Carpentry", 4.9f, "€30/h"),
    Provider("Ana L",    "Premium Cleaning", 4.7f, "€18/h"),
)

val recentTasks = listOf(
    TaskItem("José M",  "Electrical Help", "€25/h", "28-02-2025 Friday"),
    TaskItem("José M",  "Electrical Help", "€25/h", "28-02-2025 Friday"),
    TaskItem("María G", "Plumbing", "€20/h", "23-02-2025 Sunday"),
)

@Composable
fun HomeScreen(onLogout: () -> Unit = {}) {
    var selectedTab  by remember { mutableIntStateOf(0) }
    var searchQuery  by remember { mutableStateOf("") }

    Scaffold(
        bottomBar = { HomeBottomNav(selectedTab) { selectedTab = it } },
        containerColor = Color(0xFFF4F7FE)
    ) { padding ->
        when (selectedTab) {
            0 -> ServicesTab(searchQuery, { searchQuery = it }, padding)
            1 -> TasksTab(padding)
            2 -> ProfileTab(onLogout, padding)
        }
    }
}

@Composable
fun ServicesTab(searchQuery: String, onSearch: (String) -> Unit, padding: PaddingValues) {
    val filtered = services.filter {
        it.name.contains(searchQuery, ignoreCase = true) || searchQuery.isBlank()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item { HomeTopBar() }
        item { Spacer(Modifier.height(4.dp)) }
        item { HeroBanner() }
        item { Spacer(Modifier.height(20.dp)) }
        item { SearchBar(searchQuery, onSearch) }
        item { Spacer(Modifier.height(20.dp)) }
        item { SectionHeader("What do you need fixed?", "") }
        item { Spacer(Modifier.height(12.dp)) }
        item { ServiceGrid(filtered) }
        item { Spacer(Modifier.height(20.dp)) }
        item { SectionHeader("Nearby Providers", "View all") }
        item { Spacer(Modifier.height(12.dp)) }
        items(providers) { ProviderCard(it) }
    }
}

@Composable
fun ServiceGrid(servicesList: List<ServiceItem>) {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        servicesList.chunked(4).forEach { rowItems ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                rowItems.forEach { item ->
                    ServiceIcon(item)
                }
                if (rowItems.size < 4) {
                    repeat(4 - rowItems.size) { Spacer(Modifier.width(70.dp)) }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
fun ServiceIcon(item: ServiceItem) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(70.dp)) {
        Box(
            modifier = Modifier.size(50.dp).clip(CircleShape).background(BLight),
            contentAlignment = Alignment.Center
        ) {
            Icon(item.icon, null, tint = BPrimary, modifier = Modifier.size(24.dp))
        }
        Text(item.name, fontSize = 11.sp, textAlign = TextAlign.Center, lineHeight = 13.sp, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
fun HomeTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Wht)
            .statusBarsPadding()
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = BPrimary)
                Spacer(Modifier.width(4.dp))
                Text("Location", fontWeight = FontWeight.Bold)
            }
            Text("Where are you?")
        }
        Icon(Icons.Default.Notifications, null)
    }
}

@Composable
fun HeroBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(140.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.horizontalGradient(listOf(BDark, BPrimary)))
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "Your trusted maintenance solution!",
                color = Wht,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(200.dp)
            )
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Wht),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 0.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Text("BOOK", color = BPrimary, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun SearchBar(value: String, onValueChange: (String) -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(12.dp),
        color = Wht,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, null, tint = TxtSecond)
            Spacer(Modifier.width(8.dp))
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.weight(1f),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text("Search service here", color = TxtSecond)
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Composable
fun SectionHeader(title: String, actionLabel: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TxtPrimary)
        if (actionLabel.isNotEmpty()) {
            Text(actionLabel, color = BPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}

@Composable
fun ProviderCard(p: Provider) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Wht),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(p.name, fontWeight = FontWeight.Bold, color = TxtPrimary)
                Text(p.specialty, color = TxtSecond, fontSize = 14.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, null, tint = AmberStar, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(p.rating.toString(), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(p.price, fontWeight = FontWeight.Bold, color = GreenAccent)
                Button(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BPrimary),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    Text("Book", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun TasksTab(padding: PaddingValues) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
        item {
            Text(
                "New Tasks",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(20.dp)
            )
        }
        items(recentTasks) { task ->
            TaskCard(task)
        }
        item {
            Text(
                "View completed",
                color = BPrimary,
                modifier = Modifier.padding(20.dp).fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TaskCard(task: TaskItem) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Wht),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(task.service, fontWeight = FontWeight.Bold, color = TxtPrimary)
                Text(task.price, color = BPrimary, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(4.dp))
            Text(task.workerName, color = TxtSecond, fontSize = 14.sp)
            Text(task.date, color = TxtSecond, fontSize = 12.sp)
        }
    }
}

@Composable
fun ProfileTab(onLogout: () -> Unit, padding: PaddingValues) {
    Column(modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp)) {
        ProfileItem(Icons.Default.Book, "My Bookings")
        ProfileItem(Icons.Default.Favorite, "Favorites")
        ProfileItem(Icons.Default.Payments, "Finance")
        ProfileItem(Icons.Default.Notifications, "Notifications")
        ProfileItem(Icons.AutoMirrored.Filled.Help, "Help")
        ProfileItem(Icons.Default.Settings, "Settings")
        Spacer(Modifier.weight(1f))
        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Log Out", color = Wht, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ProfileItem(icon: ImageVector, label: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = BPrimary, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        Text(label, modifier = Modifier.weight(1f), fontSize = 16.sp)
        Icon(Icons.Default.ChevronRight, null, tint = TxtSecond)
    }
}

@Composable
fun HomeBottomNav(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Surface(
        shadowElevation = 8.dp,
        color = Wht,
        modifier = Modifier.navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            BottomNavItem(Icons.Default.Home, "Home", selectedTab == 0) { onTabSelected(0) }
            BottomNavItem(Icons.Default.CalendarToday, "Tasks", selectedTab == 1) { onTabSelected(1) }
            BottomNavItem(Icons.Default.Person, "Profile", selectedTab == 2) { onTabSelected(2) }
        }
    }
}

@Composable
fun RowScope.BottomNavItem(icon: ImageVector, label: String, selected: Boolean, onClick: () -> Unit) {
    val color = if (selected) BPrimary else TxtSecond
    Column(
        modifier = Modifier
            .weight(1f)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = label, tint = color)
        Text(label, color = color, fontSize = 12.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MadTheme {
        HomeScreen()
    }
}