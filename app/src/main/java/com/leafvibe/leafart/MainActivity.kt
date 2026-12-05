package com.leafvibe.leafart
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Home() } } }
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun Home() {
 val topics=listOf("Dessin et peinture","Histoire de l'art","Musique","Photographie","Architecture","Sculpture","Cinéma","Arts numériques","Design et mode")
 var query by remember { mutableStateOf("") }; var selected by remember { mutableStateOf<String?>(null) }; var tab by remember { mutableStateOf("Explorer") }
 val filtered=topics.filter{it.contains(query,true)}
 MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFFE56B78))) {
 Scaffold(topBar={TopAppBar(title={Text("LeafArt • Culture et création")})}) { p ->
 LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
 item { Text("Découvrir les arts, apprendre les techniques et créer",style=MaterialTheme.typography.titleLarge); Text("Une bibliothèque artistique avec fiches, mouvements, artistes, œuvres et ateliers pratiques.") }
 item { Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { listOf("Explorer","Techniques","Quiz","Carnet").forEach { t -> FilterChip(selected=tab==t,onClick={tab=t},label={Text(t)}) } } }
 item { OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),label={Text("Rechercher un art, une œuvre ou une technique")},singleLine=true) }
 if(tab=="Quiz") item { Text("Quiz culture artistique : les séries de questions seront ajoutées avec les premiers parcours.") }
 else if(tab=="Carnet") item { Text("Carnet créatif : espace prévu pour conserver idées, projets et références.") }
 else items(filtered) { topic -> ElevatedCard(onClick={selected=topic},modifier=Modifier.fillMaxWidth()) { Column(Modifier.padding(14.dp)) { Text(topic,style=MaterialTheme.typography.titleMedium); Text("Explorer les fiches et les ateliers →") } } }
 selected?.let { topic -> item { ElevatedCard { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) { Text(topic,style=MaterialTheme.typography.titleLarge); Text("Parcours : repères historiques, vocabulaire, artistes et œuvres de référence, techniques, atelier guidé et sources."); OutlinedButton(onClick={selected=null}) { Text("Retour") } } } } }
 }
 }
 }
}
