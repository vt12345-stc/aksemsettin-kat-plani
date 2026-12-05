package com.example.aksemsettinkatplani

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF1E3A8A),
                    secondary = Color(0xFF0D9488),
                    background = Color(0xFFF1F5F9),
                    surface = Color.White
                )
            ) {
                SchoolMapApp()
            }
        }
    }
}

enum class RoomType { CLASSROOM, ADMIN, GUIDANCE, SPECIAL }

data class Room(
    val name: String,
    val type: RoomType = RoomType.CLASSROOM
)

data class FloorSection(
    val id: String,
    val title: String,
    val floor: String,
    val block: String,
    val totalClassrooms: String,
    val topRow: List<List<Room>>,
    val bottomRow: List<List<Room>>
)

fun getSchoolData(): List<FloorSection> = listOf(
    FloorSection(
        id = "zemin_a",
        title = "ZEMİN KAT - A BLOK",
        floor = "Zemin Kat",
        block = "A Blok",
        totalClassrooms = "13 Derslik",
        topRow = listOf(
            listOf(Room("6-H")),
            listOf(Room("6-L")),
            listOf(Room("6-N"), Room("6-R")),
            listOf(Room("6-T")),
            listOf(Room("6-V")),
            listOf(Room("6-Y"))
        ),
        bottomRow = listOf(
            listOf(Room("6-G")),
            listOf(Room("6-K")),
            listOf(Room("6-P"), Room("6-M")),
            listOf(Room("6-S")),
            listOf(Room("6-U")),
            listOf(Room("MÜDÜR YARDIMCISI", RoomType.ADMIN))
        )
    ),
    FloorSection(
        id = "zemin_c",
        title = "ZEMİN KAT - C BLOK",
        floor = "Zemin Kat",
        block = "C Blok",
        totalClassrooms = "13 Derslik",
        topRow = listOf(
            listOf(Room("5-A"), Room("5-B")),
            listOf(Room("6-C"), Room("5-Z")),
            listOf(Room("6-A"), Room("6-E"), Room("6-B"), Room("6-F")),
            listOf(Room("5-C"), Room("5-D")),
            listOf(Room("5-E"), Room("5-F")),
            listOf(Room("SPOR ODASI", RoomType.SPECIAL), Room("5-G"))
        ),
        bottomRow = emptyList()
    ),
    FloorSection(
        id = "kat1_a",
        title = "1. KAT - A BLOK",
        floor = "1. Kat",
        block = "A Blok",
        totalClassrooms = "12 Derslik",
        topRow = listOf(
            listOf(Room("8-A")),
            listOf(Room("8-B")),
            listOf(Room("8-D"), Room("8-C")),
            listOf(Room("8-E")),
            listOf(Room("8-F")),
            listOf(Room("7-F"))
        ),
        bottomRow = listOf(
            listOf(Room("MÜDÜR YARDIMCISI", RoomType.ADMIN)),
            listOf(Room("7-A")),
            listOf(Room("7-B"), Room("7-C")),
            listOf(Room("7-D")),
            listOf(Room("7-E")),
            listOf(Room("MESUDE EŞGİ\n(REHBERLİK)", RoomType.GUIDANCE))
        )
    ),
    FloorSection(
        id = "kat1_c",
        title = "1. KAT - C BLOK",
        floor = "1. Kat",
        block = "C Blok",
        totalClassrooms = "13 Derslik",
        topRow = listOf(
            listOf(Room("5-H")),
            listOf(Room("5-L")),
            listOf(Room("5-R"), Room("5-N")),
            listOf(Room("5-T")),
            listOf(Room("5-V")),
            listOf(Room("NESLİHAN IŞIK\n(REHBERLİK)", RoomType.GUIDANCE))
        ),
        bottomRow = listOf(
            listOf(Room("5-K")),
            listOf(Room("5-M")),
            listOf(Room("5-S"), Room("5-P")),
            listOf(Room("5-U")),
            listOf(Room("5-Y")),
            listOf(Room("6-Z"))
        )
    ),
    FloorSection(
        id = "kat2_a",
        title = "2. KAT - A BLOK",
        floor = "2. Kat",
        block = "A Blok",
        totalClassrooms = "13 Derslik",
        topRow = listOf(
            listOf(Room("7-G"), Room("7-L")),
            listOf(Room("7-K"), Room("7-H")),
            listOf(Room("7-M"), Room("7-P"), Room("7-V"), Room("7-N")),
            listOf(Room("7-S"), Room("7-R")),
            listOf(Room("7-U"), Room("7-T")),
            listOf(Room("6-D"), Room("ŞADİYE AKKURT\n(REHBERLİK)", RoomType.GUIDANCE))
        ),
        bottomRow = emptyList()
    ),
    FloorSection(
        id = "kat2_c",
        title = "2. KAT - C BLOK",
        floor = "2. Kat",
        block = "C Blok",
        totalClassrooms = "13 Derslik",
        topRow = listOf(
            listOf(Room("8-H"), Room("8-G")),
            listOf(Room("8-K"), Room("8-L")),
            listOf(Room("8-R"), Room("8-M"), Room("8-P"), Room("8-N")),
            listOf(Room("8-S"), Room("8-T")),
            listOf(Room("8-V"), Room("8-U")),
            listOf(Room("AYŞE YILDIZ VARLIK\n(REHBERLİK)", RoomType.GUIDANCE), Room("8-Y"))
        ),
        bottomRow = emptyList()
    ),
    FloorSection(
        id = "kat2_b",
        title = "2. KAT - B BLOK",
        floor = "2. Kat",
        block = "B Blok",
        totalClassrooms = "3 Derslik",
        topRow = listOf(
            listOf(Room("BİLİŞİM TEKNOLOJİLERİ SINIFI", RoomType.SPECIAL)),
            listOf(Room("ÖZEL EĞİTİM SINIFI", RoomType.SPECIAL)),
            listOf(Room("ÖZEL EĞİTİM SINIFI", RoomType.SPECIAL), Room("MESCİD", RoomType.SPECIAL)),
            listOf(Room("KÜTÜPHANE", RoomType.SPECIAL))
        ),
        bottomRow = emptyList()
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchoolMapApp() {
    val allSections = remember { getSchoolData() }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFloor by remember { mutableStateOf("Tümü") }
    var selectedBlock by remember { mutableStateOf("Tümü") }

    val floors = listOf("Tümü", "Zemin Kat", "1. Kat", "2. Kat")
    val blocks = listOf("Tümü", "A Blok", "B Blok", "C Blok")

    val filteredSections = remember(searchQuery, selectedFloor, selectedBlock) {
        allSections.filter { section ->
            val matchesFloor = selectedFloor == "Tümü" || section.floor == selectedFloor
            val matchesBlock = selectedBlock == "Tümü" || section.block == selectedBlock
            val matchesQuery = if (searchQuery.isBlank()) {
                true
            } else {
                val q = searchQuery.trim().lowercase()
                val inTop = section.topRow.flatten().any { it.name.lowercase().contains(q) }
                val inBottom = section.bottomRow.flatten().any { it.name.lowercase().contains(q) }
                inTop || inBottom
            }
            matchesFloor && matchesBlock && matchesQuery
        }
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(16.dp)
            ) {
                Text(
                    text = "İBB AKŞEMSETTİN ORTAOKULU",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "2026-2027 Sınıf Yerleşim Kat Planı",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 13.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Sınıf (ör: 7-A), Rehberlik veya Birim ara...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Ara") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Temizle")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(floors) { floor ->
                    FilterChip(
                        selected = selectedFloor == floor,
                        onClick = { selectedFloor = floor },
                        label = { Text(floor) }
                    )
                }
            }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(blocks) { block ->
                    FilterChip(
                        selected = selectedBlock == block,
                        onClick = { selectedBlock = block },
                        label = { Text(block) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (filteredSections.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Aramanızla eşleşen sınıf bulunamadı.",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(filteredSections) { section ->
                        FloorPlanCard(section = section, searchQuery = searchQuery)
                    }
                    item {
                        Text(
                            text = "Okul Müdürü: MEHMET KIZILAY",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            textAlign = TextAlign.Center,
                            color = Color.Gray,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FloorPlanCard(section: FloorSection, searchQuery: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = section.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Surface(
                    color = Color(0xFFE0F2FE),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = section.totalClassrooms,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF0369A1)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    section.topRow.forEach { columnRooms ->
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            columnRooms.forEach { room ->
                                RoomBox(room = room, searchQuery = searchQuery)
                            }
                        }
                    }
                }

                if (section.bottomRow.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                            .width(720.dp)
                            .height(22.dp)
                            .background(Color(0xFFF1F5F9), RoundedCornerShape(4.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "KORİDOR",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF94A3B8),
                            letterSpacing = 4.sp
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        section.bottomRow.forEach { columnRooms ->
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                columnRooms.forEach { room ->
                                    RoomBox(room = room, searchQuery = searchQuery)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RoomBox(room: Room, searchQuery: String) {
    val isHighlighted = searchQuery.isNotBlank() &&
            room.name.lowercase().contains(searchQuery.trim().lowercase())

    val backgroundColor = when {
        isHighlighted -> Color(0xFFFEF08A)
        room.type == RoomType.ADMIN -> Color(0xFFFEE2E2)
        room.type == RoomType.GUIDANCE -> Color(0xFFDCFCE7)
        room.type == RoomType.SPECIAL -> Color(0xFFF3E8FF)
        else -> Color(0xFFF8FAFC)
    }

    val borderColor = when {
        isHighlighted -> Color(0xFFEAB308)
        room.type == RoomType.ADMIN -> Color(0xFFFCA5A5)
        room.type == RoomType.GUIDANCE -> Color(0xFF86EFAC)
        room.type == RoomType.SPECIAL -> Color(0xFFD8B4FE)
        else -> Color(0xFFCBD5E1)
    }

    Box(
        modifier = Modifier
            .width(115.dp)
            .defaultMinSize(minHeight = 52.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .border(if (isHighlighted) 2.dp else 1.dp, borderColor, RoundedCornerShape(8.dp))
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = room.name,
            fontSize = 12.sp,
            fontWeight = if (isHighlighted || room.type != RoomType.CLASSROOM) FontWeight.Bold else FontWeight.SemiBold,
            color = Color(0xFF1E293B),
            textAlign = TextAlign.Center,
            lineHeight = 14.sp
        )
    }
}
