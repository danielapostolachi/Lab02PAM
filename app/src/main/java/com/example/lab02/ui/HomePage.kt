package com.example.lab02.ui.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab02.R

// ---------- Design tokens (copy the exact hex values from Figma Dev Mode) ----------
private val Green = Color(0xFF22C55E)
private val Ink = Color(0xFF111111)
private val Gray = Color(0xFF8A8A8E)
private val ChipBorder = Color(0xFFE2E2E5)

// ---------- Fake data ----------
private data class Plan(
    val title: String,
    val weeks: Int,
    val perWeek: Int,
    @DrawableRes val image: Int
)

private data class Program(
    val title: String,
    val kcal: Int,
    val minutes: Int,
    @DrawableRes val image: Int,
    val isPro: Boolean = false
)

private val plan = Plan("Massive Upper Body", 5, 4, R.drawable.man)

private val programs = listOf(
    Program("Yoga", 210, 120, R.drawable.plank),
    Program("Arm Strengthening", 210, 120, R.drawable.machine, isPro = true),
)

private val filters = listOf("All Type", "Pilates", "Cardio", "Boxing", "Yoga")

// ---------- Screen ----------
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onItemClick: () -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf(filters.first()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        HomeHeader(date = "Friday, 20 May", greeting = "Good Morning")

        ChallengeCard(title = "Running", done = 15, goal = 20)

        SectionHeader("Featured Plan")
        FeaturedPlanCard(plan, onClick = onItemClick)

        SectionHeader("Workout Programs")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(filters) { label ->
                FilterPill(
                    label = label,
                    selected = label == selectedFilter,
                    onClick = { selectedFilter = label }
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            programs.forEach { WorkoutProgramCard(it, Modifier.weight(1f), onClick = onItemClick) }
        }
    }
}

// ---------- Components ----------
@Composable
private fun HomeHeader(date: String, greeting: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(date, fontSize = 12.sp, color = Gray)
            Text(greeting, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Ink)
        }
        Box(
            modifier = Modifier
                .size(44.dp)
                .border(1.dp, ChipBorder, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Notifications, contentDescription = "Notifications", tint = Ink)
        }
    }
}

@Composable
private fun ChallengeCard(title: String, done: Int, goal: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Ink)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text("Today's Challenge", fontSize = 11.sp, color = Gray)
            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
        ProgressRing(progress = done / goal.toFloat(), label = "$done/$goal")
    }
}

@Composable
private fun ProgressRing(progress: Float, label: String, size: Int = 44) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(size.dp)) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = 4.dp.toPx()
            val inset = stroke / 2
            val arcSize = Size(this.size.width - stroke, this.size.height - stroke)
            drawArc(
                color = Color.White.copy(alpha = 0.15f),
                startAngle = 0f, sweepAngle = 360f, useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize, style = Stroke(stroke)
            )
            drawArc(
                color = Green,
                startAngle = -90f, sweepAngle = 360f * progress, useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize, style = Stroke(stroke, cap = StrokeCap.Round)
            )
        }
        Text(label, fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun SectionHeader(title: String, action: String = "See All") {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title, modifier = Modifier.weight(1f),
            fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Ink
        )
        Text(action, fontSize = 12.sp, color = Green, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun FeaturedPlanCard(plan: Plan, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        Image(
            painter = painterResource(plan.image),
            contentDescription = plan.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )
        // dark fade on the left so the white text stays readable
        Box(
            Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(listOf(Color.Black.copy(alpha = 0.75f), Color.Transparent))
                )
        )
        Column(
            modifier = Modifier.padding(16.dp).fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(plan.title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(
                    "${plan.weeks} week  •  ${plan.perWeek}x/week",
                    color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp
                )
            }
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = Green),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
                modifier = Modifier.height(28.dp)
            ) {
                Text("Start Now", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun FilterPill(label: String, selected: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(50)
    Box(
        modifier = Modifier
            .clip(shape)
            .background(if (selected) Green else Color.White)
            .border(1.dp, if (selected) Green else ChipBorder, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(
            label, fontSize = 12.sp,
            color = if (selected) Color.White else Gray,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
private fun WorkoutProgramCard(
    program: Program,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(170.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Image(
            painter = painterResource(program.image),
            contentDescription = program.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )
        // dark fade at the bottom so the text stays readable
        Box(
            Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f)))
                )
        )
        if (program.isPro) {
            Text(
                "Pro",
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color.White)
                    .padding(horizontal = 6.dp, vertical = 2.dp),
                fontSize = 10.sp, color = Green, fontWeight = FontWeight.Bold
            )
        }
        Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(12.dp)
        ) {
            Text(program.title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(2.dp))
            Text(
                "${program.kcal} kcal   ${program.minutes} min",
                color = Color.White.copy(alpha = 0.7f), fontSize = 10.sp
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    MaterialTheme { HomeScreen() }
}