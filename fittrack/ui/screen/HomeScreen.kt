package com.example.fittrack.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.fittrack.components.DashboardCard
import com.example.fittrack.navigation.Screen
import com.example.fittrack.ui.theme.*

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header Section with Status Bar Padding
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(GreenPrimary, GreenPrimary.copy(alpha = 0.8f))
                    )
                )
                .statusBarsPadding()
                .padding(horizontal = 24.dp, vertical = 24.dp)
        ) {
            Column {
                Text(
                    text = "Hello, Fitness Enthusiast!",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Welcome to FitTrack",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "💪", fontSize = 28.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Grid Section
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                DashboardCard(
                    title = "BMI",
                    icon = Icons.Default.Favorite,
                    containerColor = CardBmi,
                    contentColor = IconBmi
                ) {
                    navController.navigate(Screen.BMI.route)
                }
            }

            item {
                DashboardCard(
                    title = "Workouts",
                    icon = Icons.Default.FitnessCenter,
                    containerColor = CardWorkouts,
                    contentColor = IconWorkouts
                ) {
                    navController.navigate(Screen.Workout.route)
                }
            }

            item {
                DashboardCard(
                    title = "Water",
                    icon = Icons.Default.WaterDrop,
                    containerColor = CardWater,
                    contentColor = IconWater
                ) {
                    navController.navigate(Screen.Water.route)
                }
            }

            item {
                DashboardCard(
                    title = "Progress",
                    icon = Icons.Default.ShowChart,
                    containerColor = CardProgress,
                    contentColor = IconProgress
                ) {
                    navController.navigate(Screen.Progress.route)
                }
            }
        }
    }
}
