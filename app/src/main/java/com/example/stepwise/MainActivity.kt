package com.example.stepwise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.stepwise.ui.theme.StepwiseTheme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.unit.dp // Necessary for .dp



data class Step(val id: Int, val title: String, val isCompleted: Boolean)

data class Project(val id: Int, val title: String, val steps: List<Step>)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StepwiseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreenRoot(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainScreenRoot(modifier: Modifier=Modifier){
    val fakeProjects: List<Project> = listOf(
        Project(1,"KOTLINAPP",
            listOf(
                Step(1,"learn basics",false),
                Step(2,"learn 6875",false),
                Step(3,"learn eeeeee",false),
                Step(4,"learn adsf",false),
                Step(5,"learn aaaaaahhhh",false)
            )
        ),
        Project(2,"ml model",
        listOf(
            Step(1,"learn basics",true),
            Step(2,"learn 6875",true),
            Step(3,"learn eeeeee",false),
            Step(4,"learn adsf",false),
            Step(5,"learn aaaaaahhhh",false)
        )
        )
    )
    LazyColumn(
        modifier= Modifier.padding(16.dp)
    ){
        items(fakeProjects) { project ->
            ProjectCard(
                project = project, modifier = Modifier.padding(14.dp)
            )
        }
    }
}
@Composable
fun ProjectCard(project: Project, modifier: Modifier=Modifier){
    Card(
        elevation= CardDefaults.cardElevation(defaultElevation= 10.dp)
    ){
        Column(modifier= Modifier.height(200.dp)){
            Text("Title: ${project.title}")
                for (step in project.steps){
                    Text(step.title)
                }
        }
    }
}
@Preview(showBackground=true)
@Composable
fun defaultPreview(){
    MainScreenRoot()
}
