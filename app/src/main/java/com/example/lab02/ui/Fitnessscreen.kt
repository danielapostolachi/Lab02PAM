package com.example.lab02.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab02.R

// ---------- Design tokens (replace with exact values from Figma Dev Mode) ----------
private val FitGreen = Color(0xFF22C55E)
private val FitInk = Color(0xFF111111)
private val FitGray = Color(0xFF8A8A8E)
private val FitTile = Color(0xFFF2F2F4)
private val FitDivider = Color(0xFFE2E2E5)
private val FitStar = Color(0xFFFFB800)

private val amenities = listOf("Showers", "Lockers", "Sauna", "Parking")

private const val DESCRIPTION =
    "Lorem ipsum dolor sit amet consectetur. Blandit vitae aliquet eros " +
            "scelerisque et amet tellus. Duis non eu habitasse id velit euismod " +
            "ornare sed porttitor amet tellus. Quis non eu habitasse id velit."

// ---------- Screen ----------
@Composable
fun FitnessScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onReserve: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        containerColor = Color.White,
        bottomBar = { ReserveBar(total = "$69.00", unit = "/week", onReserve = onReserve) }
    ) { innerPadding ->
        // Only apply the bottom inset so the hero image can go under the status bar
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
                .verticalScroll(rememberScrollState())
        ) {
            Box(Modifier.fillMaxWidth()) {
                HeroImage(onBack = onBack, modifier = Modifier.fillMaxWidth().height(340.dp))

                // White sheet that overlaps the bottom of the hero image
                Surface(
                    modifier = Modifier.fillMaxWidth().padding(top = 316.dp),
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                ) {
                    DetailsContent()
                }
            }
        }
    }
}

// ---------- Components ----------
@Composable
private fun HeroImage(onBack: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        Image(
            painter = painterResource(R.drawable.squats),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            RoundIconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
            }
            RoundIconButton(onClick = { /* TODO: menu */ }) {
                Icon(Icons.Filled.MoreVert, "More", tint = Color.White)
            }
        }
    }
}

@Composable
private fun RoundIconButton(onClick: () -> Unit, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .background(Color.White.copy(alpha = 0.2f), CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) { content() }
}

@Composable
private fun DetailsContent() {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Rating
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Star, null, tint = FitStar, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(4.dp))
            Text("4.5", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = FitInk)
            Spacer(Modifier.width(4.dp))
            Text("(1,232 reviews)", fontSize = 12.sp, color = FitGray)
        }

        // Title + location
        Text("Mid City Gym Training", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = FitInk)
        Text("California, New York", fontSize = 12.sp, color = FitGray)
        HorizontalDivider(color = FitDivider)

        // Description with Read more
        Column {
            Text(
                DESCRIPTION,
                fontSize = 12.sp, lineHeight = 18.sp, color = FitGray,
                maxLines = if (expanded) Int.MAX_VALUE else 3,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                if (expanded) "Show less" else "Read more",
                fontSize = 12.sp, fontWeight = FontWeight.Medium, color = FitGreen,
                modifier = Modifier.clickable { expanded = !expanded }.padding(top = 2.dp)
            )
        }

        Spacer(Modifier.height(4.dp))
        Text("Amenities", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = FitInk)

        amenities.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { AmenityTile(it, Modifier.weight(1f)) }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun AmenityTile(label: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .background(FitTile, RoundedCornerShape(10.dp))
            .border(1.dp, FitDivider, RoundedCornerShape(10.dp))
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Swap for your exported SVG icons (New > Vector Asset)
        Icon(Icons.Filled.Check, null, tint = FitGray, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Text(label, fontSize = 12.sp, color = FitGray)
    }
}

@Composable
private fun ReserveBar(total: String, unit: String, onReserve: () -> Unit) {
    Surface(
        modifier = Modifier.shadow(12.dp, RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
        color = Color.White,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text("Total", fontSize = 11.sp, color = FitGray)
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(total, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = FitInk)
                    Text(unit, fontSize = 12.sp, color = FitGray, modifier = Modifier.padding(start = 2.dp, bottom = 3.dp))
                }
            }
            Button(
                onClick = onReserve,
                colors = ButtonDefaults.buttonColors(containerColor = FitGreen),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(48.dp).widthIn(min = 160.dp)
            ) {
                Text("Reserve", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun FitnessScreenPreview() {
    MaterialTheme { FitnessScreen() }
}