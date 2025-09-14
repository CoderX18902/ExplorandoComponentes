package com.example.composecomponents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Text("CONTENEDORES", style = MaterialTheme.typography.headlineMedium) }
        item { LazyColumnExample() }
        item { LazyRowExample() }
        item { GridExample() }
        item { ScaffoldExample() }
        item { SurfaceExample() }
        item { ChipExample() }
        item { BackdropScaffoldExample() }
        item { FlowRowExample() }
        item { FlowColumnExample() }

        item { Spacer(modifier = Modifier.height(24.dp)) }
        item { Text("CONTROLES", style = MaterialTheme.typography.headlineMedium) }
        item { AlertDialogExample() }
        item { CardExample() }
        item { CheckboxExample() }
        item { FloatingActionButtonExample() }
        item { IconExample() }
        item { ImageExample() }
        item { ProgressBarExample() }
        item { RadioButtonExample() }
        item { SliderExample() }
        item { SpacerExample() }
        item { SwitchExample() }
        item { TopAppBarExample() }
        item { BottomNavigationExample() }
        item { DialogExample() }
        item { DividerExample() }
        item { DropDownMenuExample() }
        item { LazyVerticalGridExample() }
        item { NavigationRailExample() }
        item { OutlinedTextFieldExample() }
        item { PagerExample() }
        item { SnackbarExample() }
        item { TabRowExample() }
        item { TooltipExample() }
    }
}

// CONTENEDORES
@Composable
fun LazyColumnExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("LazyColumn", style = MaterialTheme.typography.titleMedium)
            Text("Lista vertical eficiente que solo renderiza elementos visibles")
            LazyColumn(
                modifier = Modifier.height(100.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(5) { index ->
                    Text("Item $index", modifier = Modifier.padding(8.dp))
                }
            }
        }
    }
}

@Composable
fun LazyRowExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("LazyRow", style = MaterialTheme.typography.titleMedium)
            Text("Lista horizontal eficiente")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(5) { index ->
                    Card {
                        Text("Item $index", modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun GridExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Grid (usando LazyVerticalGrid)", style = MaterialTheme.typography.titleMedium)
            Text("Disposición en cuadrícula")
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.height(100.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(6) { index ->
                    Card(modifier = Modifier.aspectRatio(1f)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("$index")
                        }
                    }
                }
            }
        }
    }
}



@Composable
fun ScaffoldExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Scaffold", style = MaterialTheme.typography.titleMedium)
            Text("Estructura básica de pantalla con TopBar, FAB, etc.")
            Box(modifier = Modifier.height(120.dp).fillMaxWidth().background(Color.LightGray)) {
                Text("Scaffold Layout Structure", modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}

@Composable
fun SurfaceExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Surface", style = MaterialTheme.typography.titleMedium)
            Text("Contenedor con elevación y colores del tema")
            Surface(
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shadowElevation = 4.dp,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("Surface Content")
                }
            }
        }
    }
}

@Composable
fun ChipExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Chip", style = MaterialTheme.typography.titleMedium)
            Text("Elemento compacto para mostrar información o acciones")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(onClick = {}, label = { Text("Assist Chip") })
                FilterChip(selected = true, onClick = {}, label = { Text("Filter") })
            }
        }
    }
}

@Composable
fun BackdropScaffoldExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("BackdropScaffold", style = MaterialTheme.typography.titleMedium)
            Text("Layout con capa frontal y trasera")
            Box(modifier = Modifier.height(80.dp).fillMaxWidth().background(Color.Blue.copy(alpha = 0.3f))) {
                Text("Backdrop Layout", modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}

@Composable
fun FlowRowExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("FlowRow", style = MaterialTheme.typography.titleMedium)
            Text("Fila que se envuelve automáticamente")
            // Simulación con Row y Column
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(3) { index ->
                        Card { Text("Item $index", modifier = Modifier.padding(8.dp)) }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(2) { index ->
                        Card { Text("Item ${index + 3}", modifier = Modifier.padding(8.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
fun FlowColumnExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("FlowColumn", style = MaterialTheme.typography.titleMedium)
            Text("Columna que se envuelve automáticamente")
            Row(modifier = Modifier.height(80.dp)) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    repeat(3) { index ->
                        Card { Text("A$index", modifier = Modifier.padding(4.dp)) }
                    }
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    repeat(2) { index ->
                        Card { Text("B$index", modifier = Modifier.padding(4.dp)) }
                    }
                }
            }
        }
    }
}

// CONTROLES
@Composable
fun AlertDialogExample() {
    var showDialog by remember { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("AlertDialog", style = MaterialTheme.typography.titleMedium)
            Text("Diálogo modal para alertas y confirmaciones")
            Button(onClick = { showDialog = true }) {
                Text("Show Alert Dialog")
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Alert") },
            text = { Text("This is an alert dialog") },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun CardExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Card", style = MaterialTheme.typography.titleMedium)
            Text("Contenedor con elevación para agrupar contenido relacionado")
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Text("Card Content", modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Checkbox", style = MaterialTheme.typography.titleMedium)
            Text("Control de selección múltiple")
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = checked, onCheckedChange = { checked = it })
                Text("Check me")
            }
        }
    }
}

@Composable
fun FloatingActionButtonExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("FloatingActionButton", style = MaterialTheme.typography.titleMedium)
            Text("Botón circular flotante para acción principal")
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    }
}

@Composable
fun IconExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Icon", style = MaterialTheme.typography.titleMedium)
            Text("Iconos vectoriales escalables")
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Icon(Icons.Default.Home, contentDescription = "Home")
                Icon(Icons.Default.Favorite, contentDescription = "Favorite")
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }
    }
}

@Composable
fun ImageExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Image", style = MaterialTheme.typography.titleMedium)
            Text("Componente para mostrar imágenes")
            Box(
                modifier = Modifier.size(80.dp).background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {
                Text("Image", color = Color.White)
            }
        }
    }
}

@Composable
fun ProgressBarExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("ProgressBar", style = MaterialTheme.typography.titleMedium)
            Text("Indicadores de progreso lineal y circular")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LinearProgressIndicator(progress = 0.7f)
                CircularProgressIndicator(modifier = Modifier.size(40.dp))
            }
        }
    }
}

@Composable
fun RadioButtonExample() {
    var selectedOption by remember { mutableStateOf(0) }
    val options = listOf("Option 1", "Option 2", "Option 3")

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("RadioButton", style = MaterialTheme.typography.titleMedium)
            Text("Selección única entre múltiples opciones")
            Column {
                options.forEachIndexed { index, text ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.selectable(
                            selected = selectedOption == index,
                            onClick = { selectedOption = index }
                        )
                    ) {
                        RadioButton(
                            selected = selectedOption == index,
                            onClick = { selectedOption = index }
                        )
                        Text(text)
                    }
                }
            }
        }
    }
}

@Composable
fun SliderExample() {
    var sliderValue by remember { mutableStateOf(0.5f) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Slider", style = MaterialTheme.typography.titleMedium)
            Text("Control para seleccionar valores en un rango")
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it }
            )
            Text("Value: ${(sliderValue * 100).toInt()}%")
        }
    }
}

@Composable
fun SpacerExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Spacer", style = MaterialTheme.typography.titleMedium)
            Text("Espacio en blanco entre elementos")
            Text("Before spacer")
            Spacer(modifier = Modifier.height(24.dp))
            Text("After spacer")
        }
    }
}

@Composable
fun SwitchExample() {
    var switchState by remember { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Switch", style = MaterialTheme.typography.titleMedium)
            Text("Interruptor para activar/desactivar opciones")
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Enable feature")
                Spacer(modifier = Modifier.width(16.dp))
                Switch(checked = switchState, onCheckedChange = { switchState = it })
            }
        }
    }
}

@Composable
fun TopAppBarExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("TopAppBar", style = MaterialTheme.typography.titleMedium)
            Text("Barra superior con título y acciones")
            Box(
                modifier = Modifier.fillMaxWidth().height(56.dp).background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    "TopAppBar",
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

// Resto de controles (continuación)...
@Composable
fun BottomNavigationExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("BottomNavigation", style = MaterialTheme.typography.titleMedium)
            Text("Navegación inferior entre pantallas principales")
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Search") }
                )
            }
        }
    }
}

@Composable
fun DialogExample() {
    var showDialog by remember { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Dialog", style = MaterialTheme.typography.titleMedium)
            Text("Ventana modal personalizable")
            Button(onClick = { showDialog = true }) {
                Text("Show Dialog")
            }
        }
    }
}

@Composable
fun DividerExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Divider", style = MaterialTheme.typography.titleMedium)
            Text("Línea divisoria entre elementos")
            Text("Content above")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Content below")
        }
    }
}

@Composable
fun DropDownMenuExample() {
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Select Option") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("DropDownMenu", style = MaterialTheme.typography.titleMedium)
            Text("Menú desplegable con opciones")
            Box {
                Button(onClick = { expanded = true }) {
                    Text(selectedText)
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Option 1") },
                        onClick = {
                            selectedText = "Option 1"
                            expanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Option 2") },
                        onClick = {
                            selectedText = "Option 2"
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LazyVerticalGridExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("LazyVerticalGrid", style = MaterialTheme.typography.titleMedium)
            Text("Cuadrícula vertical eficiente")
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = Modifier.height(80.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(8) { index ->
                    Card(modifier = Modifier.aspectRatio(1f)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("$index", fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationRailExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("NavigationRail", style = MaterialTheme.typography.titleMedium)
            Text("Navegación lateral vertical para tablets")
            Row(modifier = Modifier.height(120.dp)) {
                NavigationRail(modifier = Modifier.width(80.dp)) {
                    NavigationRailItem(
                        selected = true,
                        onClick = {},
                        icon = { Icon(Icons.Default.Home, contentDescription = null) }
                    )
                    NavigationRailItem(
                        selected = false,
                        onClick = {},
                        icon = { Icon(Icons.Default.Search, contentDescription = null) }
                    )
                }
                Box(
                    modifier = Modifier.fillMaxSize().background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Content Area")
                }
            }
        }
    }
}

@Composable
fun OutlinedTextFieldExample() {
    var text by remember { mutableStateOf("") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("OutlinedTextField", style = MaterialTheme.typography.titleMedium)
            Text("Campo de texto con borde")
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Enter text") },
                placeholder = { Text("Type here...") }
            )
        }
    }
}

@Composable
fun PagerExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Pager", style = MaterialTheme.typography.titleMedium)
            Text("Contenedor deslizable entre páginas")
            Box(
                modifier = Modifier.fillMaxWidth().height(80.dp).background(Color.Blue.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Text("Swipeable Pages")
            }
        }
    }
}

@Composable
fun SnackbarExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Snackbar", style = MaterialTheme.typography.titleMedium)
            Text("Mensaje temporal en la parte inferior")
            Snackbar(
                action = {
                    TextButton(onClick = {}) {
                        Text("ACTION")
                    }
                }
            ) {
                Text("This is a snackbar")
            }
        }
    }
}

@Composable
fun TabRowExample() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Tab 1", "Tab 2", "Tab 3")

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("TabRow", style = MaterialTheme.typography.titleMedium)
            Text("Navegación por pestañas")
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }
        }
    }
}

@Composable
fun TooltipExample() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Tooltip", style = MaterialTheme.typography.titleMedium)
            Text("Información contextual al hacer hover/long press")
            IconButton(onClick = {}) {
                Icon(Icons.Default.Info, contentDescription = "Info with tooltip")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MaterialTheme {
        MainScreen()
    }
}