package com.example.pokedex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.pokedex.data.PokemonEntity
import com.example.pokedex.ui.PokemonViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val dark = isSystemInDarkTheme()
            val scheme = if (dark) darkColorScheme() else lightColorScheme(
                primary = androidx.compose.ui.graphics.Color(0xFFCE293D),
                secondary = androidx.compose.ui.graphics.Color(0xFF3867A8),
                background = androidx.compose.ui.graphics.Color(0xFFFFF9F7)
            )
            MaterialTheme(colorScheme = scheme) {
                Surface(Modifier.fillMaxSize()) { PokedexApp() }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokedexApp(vm: PokemonViewModel = viewModel()) {
    val pokemon by vm.pokemon.collectAsState()
    val types by vm.types.collectAsState()
    val loading by vm.loading.collectAsState()
    val message by vm.message.collectAsState()
    val detail by vm.selectedPokemon.collectAsState()

    var query by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf("Todos") }
    var expanded by remember { mutableStateOf(false) }
    val favorites = remember { mutableStateListOf<Int>() }

    val filtered = pokemon.filter { p ->
        val matchQuery = p.name.contains(query, true) || p.id.toString() == query
        val matchType = selectedType == "Todos" || p.types.split(",").contains(selectedType)
        matchQuery && matchType
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("POKÉDEX", fontWeight = FontWeight.ExtraBold, fontSize = 23.sp)
                        Text("Explora y descubre Pokémon", style = MaterialTheme.typography.labelSmall)
                    }
                },
                actions = {
                    IconButton(onClick = { vm.refresh() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Actualizar")
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("Buscar por nombre o número") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = RoundedCornerShape(18.dp)
            )
            Spacer(Modifier.height(12.dp))
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    value = selectedType,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Filtrar por tipo") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    types.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type.replaceFirstChar { it.uppercase() }) },
                            onClick = { selectedType = type; expanded = false }
                        )
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Pokémon", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Text("${filtered.size} resultados", style = MaterialTheme.typography.labelMedium)
            }
            if (loading && pokemon.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (filtered.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(if (pokemon.isEmpty()) "No hay datos guardados. Conéctate a internet." else "No se encontraron Pokémon.")
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filtered, key = { it.id }) { item ->
                        PokemonCard(
                            item = item,
                            favorite = favorites.contains(item.id),
                            onClick = { vm.openPokemon(item.id) },
                            onFavorite = {
                                if (favorites.contains(item.id)) favorites.remove(item.id)
                                else favorites.add(item.id)
                            }
                        )
                    }
                }
            }
        }
    }

    if (message != null) {
        AlertDialog(
            onDismissRequest = { vm.dismissMessage() },
            confirmButton = { TextButton(onClick = { vm.dismissMessage() }) { Text("Aceptar") } },
            text = { Text(message.orEmpty()) }
        )
    }

    detail?.let { PokemonDetail(it, favorites.contains(it.id), { vm.closeDetail() }) }
}

@Composable
fun PokemonCard(item: PokemonEntity, favorite: Boolean, onClick: () -> Unit, onFavorite: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
    ) {
        Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                TextButton(onClick = onFavorite) { Text(if (favorite) "♥" else "♡", color = MaterialTheme.colorScheme.primary, fontSize = 21.sp) }
            }
            AsyncImage(model = item.imageUrl, contentDescription = item.name, modifier = Modifier.size(105.dp))
            Text("#%03d".format(item.id), color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.labelSmall)
            Text(item.name, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text(item.types.split(",").joinToString(" · "), style = MaterialTheme.typography.labelMedium)
        }
    }
}

@Composable
fun PokemonDetail(item: PokemonEntity, favorite: Boolean, onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        confirmButton = { TextButton(onClick = onClose) { Text("Cerrar") } },
        title = { Text("${item.name}  #${item.id}") },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AsyncImage(model = item.imageUrl, contentDescription = item.name, modifier = Modifier.size(150.dp))
                Text("Tipo: ${item.types}")
                Text("Altura: ${item.height / 10.0} m")
                Text("Peso: ${item.weight / 10.0} kg")
                Spacer(Modifier.height(8.dp))
                Text("Estadísticas", fontWeight = FontWeight.Bold)
                item.stats.split(",").forEach { stat ->
                    val parts = stat.split(":")
                    if (parts.size == 2) Text("${parts[0]}: ${parts[1]}")
                }
                Spacer(Modifier.height(8.dp))
                Text("Habilidades: ${item.abilities.replace(",", ", ")}")
                Text(if (favorite) "En favoritos" else "")
            }
        }
    )
}
