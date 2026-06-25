package com.example.backhome.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.backhome.data.model.Pet

@Composable
fun PetItem(
    pet: Pet,
    isFavorite: Boolean,
    onPetClick: (Pet) -> Unit,
    onFavoriteClick: (Pet) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onPetClick(pet) }
            .padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth().padding(end = 40.dp)
                ) {
                    Text(
                        text = pet.name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )

                    // 🟢 الحفاظ على الـ isAvailable وعرضها بشكل شيك جداً
                    val availableStatus = if (pet.isAvailable) "Available" else "Adopted"
                    val statusColor = if (pet.isAvailable) Color(0xFF2E7D32) else Color.Gray

                    Text(
                        text = availableStatus,
                        color = Color.White,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .background(statusColor, shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            // 🔴 زرار القلب
            IconButton(
                onClick = { onFavoriteClick(pet) },
                modifier = Modifier.align(Alignment.TopEnd).padding(4.dp)
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite Button",
                    tint = if (isFavorite) Color.Red else Color.Gray,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}