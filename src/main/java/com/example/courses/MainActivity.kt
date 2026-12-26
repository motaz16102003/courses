package com.example.courses

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.*
import androidx.compose.ui.text.input.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.common.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppTheme { App() } }
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AppPreview() = AppTheme { App() }

data class Course(val name: String, val count: Int, @DrawableRes val image: Int)

val courses = listOf(
    Course("Architecture", 58, R.drawable.image1),
    Course("Business", 78, R.drawable.image2),
    Course("Crafts", 121, R.drawable.image3),
    Course("Culinary", 118, R.drawable.image4),
    Course("Design", 423, R.drawable.image1),
    Course("Fashion", 92, R.drawable.image2),
    Course("Film", 165, R.drawable.image3),
    Course("Gaming", 164, R.drawable.image4),
    Course("Photography", 321, R.drawable.image1),
    Course("Tech", 118, R.drawable.image2)
)

@Composable
fun App() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize().safeDrawingPadding(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(courses) { CourseCard(it) }
    }
}

@Composable
fun CourseCard(course: Course) {
    Card {
        Row {
            Image(
                painterResource(course.image),
                contentDescription = course.name,
                modifier = Modifier.size(68.dp),
                contentScale = ContentScale.Crop
            )
            Column(Modifier.padding(start = 12.dp, top = 8.dp, end = 4.dp)) {
                Text(course.name, style = MaterialTheme.typography.bodyMedium, maxLines = 1)
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_lessons), null, Modifier.size(14.dp))
                    Text("${course.count}", Modifier.padding(start = 8.dp), style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
