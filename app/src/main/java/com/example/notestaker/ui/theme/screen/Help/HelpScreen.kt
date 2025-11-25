package com.example.notestaker.ui.theme.screen.Help

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.BuildConfig


data class FaqItem(val question: String, val answer: String)

val faqlist = listOf(
    FaqItem("How do I create a new note?", "To create a new note, simply tap the floating '+' button on the home screen."),
    FaqItem("Can I edit a note?", "Yes, you can edit any note by tapping on it from the main list. This will open the editor screen."),
    FaqItem("How do I delete a note?", "To delete a note, you can swipe it left or right on the home screen, or find the delete option inside the note editor."),
    FaqItem("Is my data synced across devices?", "Yes, as long as you are logged in with the same account, your notes are automatically synced to the cloud.")
)

@Composable
fun HelpScreen() {
    val context = LocalContext.current
    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        item {
            Text(
                text = "Help & Support",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        item {
            Text(
                text = "FAQ",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        items(faqlist){ faq ->
            FaqEntry(faq)
        }

        item{
            Spacer(modifier = Modifier.height(32.dp))
        }

        item{
            Text(
                text = "Contact Us",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            ContactCard()
        }

        item{
            Spacer(modifier = Modifier.height(32.dp))
        }

        item{
            AppVersionFooter()
        }

    }
}


@Composable
fun FaqEntry(faq: FaqItem){
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ){
        Text(
            text = faq.question,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = faq.answer,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider()
    }
}

@Composable
fun ContactCard(){
    Card (
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ){
        SupportActionItem(
            icon = Icons.Default.Email,
            text = "Email Support",
            onClick = {

            }
        )
        HorizontalDivider()
        SupportActionItem(
            icon = Icons.Default.Phone,
            text = "Call Support",
            onClick = {

            }
        )
    }
}


@Composable
fun SupportActionItem(icon: ImageVector,text: String,onClick: () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = onClick)
            .padding(16.dp)
    ){
        Icon(
            imageVector = icon,
            contentDescription = text,
            tint = MaterialTheme.colorScheme.primary
        )
        Text(
            text = text,
            modifier = Modifier.padding(start = 16.dp),
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            imageVector = Icons.Default.KeyboardArrowUp,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun AppVersionFooter(){
    val versionName = BuildConfig.VERSION_NAME
    val versionCode = BuildConfig.VERSION_NAME
    Box (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "App Version  : $versionName ( $versionCode )",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}