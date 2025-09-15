package com.example.laboratorio03



import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import com.example.laboratorio03.ui.theme.Laboratorio03Theme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==================== CONTENEDORES ====================

@Composable
fun ExampleLazyColumn() {
    val items = listOf("Elemento 1", "Elemento 2", "Elemento 3", "Elemento 4", "Elemento 5")

    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items) { item ->
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = item,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun ExampleLazyRow() {
    val colors = listOf(Color.Red, Color.Green, Color.Blue, Color.Yellow, Color.Magenta)

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(colors) { color ->
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color, CircleShape)
            )
        }
    }
}

@Composable
fun ExampleGrid() {
    val items = (1..20).map { "Item $it" }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items.size) { index ->
            Card(
                modifier = Modifier.aspectRatio(1f)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(items[index])
                }
            }
        }
    }
}

@Composable
fun ExampleConstraintLayout() {
    // Nota: ConstraintLayout requiere dependencia adicional
    // implementation "androidx.constraintlayout:constraintlayout-compose:1.0.1"
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color.LightGray)
    ) {
        Text(
            text = "Centrado",
            modifier = Modifier.align(Alignment.Center)
        )
        Text(
            text = "Esquina superior derecha",
            modifier = Modifier.align(Alignment.TopEnd)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleScaffold() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi App") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Acción */ }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text("Contenido principal de la app")
        }
    }
}

@Composable
fun ExampleSurface() {
    Surface(
        modifier = Modifier.size(200.dp),
        color = MaterialTheme.colorScheme.primary,
        shadowElevation = 8.dp,
        shape = MaterialTheme.shapes.medium
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Surface",
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
fun ExampleChip() {
    AssistChip(
        onClick = { /* Acción */ },
        label = { Text("Chip Example") },
        leadingIcon = {
            Icon(
                Icons.Default.Star,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    )
}

@Composable
fun ExampleBackdropScaffold() {
    // BackdropScaffold no está disponible en Material3
    // Alternativa con Surface
    Column {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            color = MaterialTheme.colorScheme.primary
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Header",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 20.sp
                )
            }
        }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Contenido principal")
            }
        }
    }
}

@Composable
fun ExampleFlowRow() {
    // FlowRow requiere androidx.compose.foundation:foundation-layout
    Column {
        repeat(3) { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(3) { col ->
                    Card(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Item ${row * 3 + col + 1}",
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun ExampleFlowColumn() {
    Row {
        repeat(2) { col ->
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(4) { row ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Col ${col + 1}, Item ${row + 1}",
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
            if (col == 0) Spacer(modifier = Modifier.width(8.dp))
        }
    }
}

// ==================== CONTROLES ====================

@Composable
fun ExampleAlertDialog() {
    var showDialog by remember { mutableStateOf(false) }

    Column {
        Button(onClick = { showDialog = true }) {
            Text("Mostrar Dialog")
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("Título del Dialog") },
                text = { Text("Este es el contenido del dialog") },
                confirmButton = {
                    TextButton(
                        onClick = { showDialog = false }
                    ) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showDialog = false }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun ExampleCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Título de la Card",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Contenido de la card con información detallada")
        }
    }
}

@Composable
fun ExampleCheckbox() {
    var checked by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { checked = it }
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text("Opción seleccionable")
    }
}

@Composable
fun ExampleFloatingActionButton() {
    FloatingActionButton(
        onClick = { /* Acción */ },
        containerColor = MaterialTheme.colorScheme.primary
    ) {
        Icon(
            Icons.Default.Add,
            contentDescription = "Agregar"
        )
    }
}

@Composable
fun ExampleIcon() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            Icons.Default.Favorite,
            contentDescription = "Favorito",
            tint = Color.Red
        )
        Icon(
            Icons.Default.Star,
            contentDescription = "Estrella",
            tint = Color.Yellow
        )
        Icon(
            Icons.Default.Person,
            contentDescription = "Persona",
            tint = Color.Blue
        )
    }
}

@Composable
fun ExampleImage() {
    // Requiere una imagen en res/drawable
    Image(
        painter = painterResource(id = android.R.drawable.ic_menu_gallery),
        contentDescription = "Imagen de ejemplo",
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
    )
}

@Composable
fun ExampleProgressBar() {
    var progress by remember { mutableStateOf(0.0f) }

    Column {
        // Progress circular
        CircularProgressIndicator(
            progress = progress,
            modifier = Modifier.size(50.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Progress lineal
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                progress = if (progress >= 1.0f) 0.0f else progress + 0.1f
            }
        ) {
            Text("Actualizar Progress")
        }
    }
}

@Composable
fun ExampleRadioButton() {
    val options = listOf("Opción 1", "Opción 2", "Opción 3")
    var selectedOption by remember { mutableStateOf(options[0]) }

    Column {
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedOption == option,
                    onClick = { selectedOption = option }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(option)
            }
        }
    }
}

@Composable
fun ExampleSlider() {
    var sliderValue by remember { mutableStateOf(0.5f) }

    Column {
        Text("Valor: ${(sliderValue * 100).toInt()}%")
        Slider(
            value = sliderValue,
            onValueChange = { sliderValue = it },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ExampleSpacer() {
    Column {
        Text("Primer elemento")
        Spacer(modifier = Modifier.height(32.dp))
        Text("Segundo elemento con espacio")
        Spacer(modifier = Modifier.height(16.dp))
        Text("Tercer elemento")
    }
}

@Composable
fun ExampleSwitch() {
    var switched by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Activar función: ")
        Spacer(modifier = Modifier.width(8.dp))
        Switch(
            checked = switched,
            onCheckedChange = { switched = it }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleTopAppBar() {
    TopAppBar(
        title = { Text("Mi Aplicación") },
        navigationIcon = {
            IconButton(onClick = { /* Acción del menú */ }) {
                Icon(Icons.Default.Menu, contentDescription = "Menú")
            }
        },
        actions = {
            IconButton(onClick = { /* Acción de búsqueda */ }) {
                Icon(Icons.Default.Search, contentDescription = "Buscar")
            }
            IconButton(onClick = { /* Acción de más opciones */ }) {
                Icon(Icons.Default.MoreVert, contentDescription = "Más")
            }
        }
    )
}

// ==================== CONTROLES ADICIONALES ====================

@Composable
fun ExampleBottomNavigation() {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Inicio", "Búscar", "Perfil")
    val icons = listOf(Icons.Default.Home, Icons.Default.Search, Icons.Default.Person)

    NavigationBar {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                icon = { Icon(icons[index], contentDescription = null) },
                label = { Text(item) },
                selected = selectedItem == index,
                onClick = { selectedItem = index }
            )
        }
    }
}

@Composable
fun ExampleDialog() {
    var showDialog by remember { mutableStateOf(false) }

    Column {
        Button(onClick = { showDialog = true }) {
            Text("Mostrar Dialog Personalizado")
        }

        if (showDialog) {
            Dialog(
                onDismissRequest = { showDialog = false }
            ) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Dialog Personalizado",
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Este es un dialog personalizado")
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(onClick = { showDialog = false }) {
                                Text("Cerrar")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExampleDivider() {
    Column {
        Text("Elemento 1")
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp)
        )
        Text("Elemento 2")
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            thickness = 2.dp,
            color = Color.Red
        )
        Text("Elemento 3")
    }
}

@Composable
fun ExampleDropDownMenu() {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf("Selecciona una opción") }
    val options = listOf("Opción 1", "Opción 2", "Opción 3", "Opción 4")

    Column {
        Button(onClick = { expanded = true }) {
            Text(selectedOption)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        selectedOption = option
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun ExampleLazyVerticalGrid() {
    val items = (1..50).map { "Item $it" }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 100.dp),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items.size) { index ->
            Card(
                modifier = Modifier.aspectRatio(1f)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(items[index])
                }
            }
        }
    }
}

@Composable
fun ExampleNavigationRail() {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Inicio", "Explorar", "Biblioteca")
    val icons = listOf(Icons.Default.Home, Icons.Default.Search, Icons.Default.List)

    NavigationRail {
        items.forEachIndexed { index, item ->
            NavigationRailItem(
                icon = { Icon(icons[index], contentDescription = null) },
                label = { Text(item) },
                selected = selectedItem == index,
                onClick = { selectedItem = index }
            )
        }
    }
}

@Composable
fun ExampleOutlinedTextField() {
    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Ingresa tu texto") },
        placeholder = { Text("Escribe aquí...") },
        leadingIcon = {
            Icon(Icons.Default.Person, contentDescription = null)
        },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ExamplePager() {
    // Requiere accompanist-pager o implementación manual
    val pages = listOf("Página 1", "Página 2", "Página 3")
    var currentPage by remember { mutableStateOf(0) }

    Column {
        // Simulación de un pager simple
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = pages[currentPage],
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    if (currentPage > 0) currentPage--
                },
                enabled = currentPage > 0
            ) {
                Text("Anterior")
            }

            Text("${currentPage + 1} / ${pages.size}")

            Button(
                onClick = {
                    if (currentPage < pages.size - 1) currentPage++
                },
                enabled = currentPage < pages.size - 1
            ) {
                Text("Siguiente")
            }
        }
    }
}

@Composable
fun ExampleSnackbar() {
    val snackbarHostState = remember { SnackbarHostState() }

    Column {
        Button(
            onClick = {
                // Necesitas usar LaunchedEffect en un contexto real
                // snackbarHostState.showSnackbar("Mensaje del Snackbar")
            }
        ) {
            Text("Mostrar Snackbar")
        }

        SnackbarHost(hostState = snackbarHostState)
    }
}

@Composable
fun ExampleTabRow() {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Tab 1", "Tab 2", "Tab 3")

    Column {
        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = { Text(title) }
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Contenido del ${tabs[selectedTabIndex]}")
        }
    }
}

@Composable
fun ExampleTooltip() {
    // Tooltip no está disponible directamente en Material3
    // Alternativa con Card y estado
    var showTooltip by remember { mutableStateOf(false) }

    Box {
        IconButton(
            onClick = { showTooltip = !showTooltip }
        ) {
            Icon(Icons.Default.Info, contentDescription = "Información")
        }

        if (showTooltip) {
            Card(
                modifier = Modifier
                    .padding(top = 48.dp)
                    .wrapContentSize(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Text(
                    text = "Esta es información adicional",
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewContenedores() {
    Laboratorio03Theme {
       // ExampleLazyColumn()
        // ExampleLazyRow()
        // ExampleGrid()
        // ExampleConstraintLayout()
        // ExampleScaffold()
        // ExampleSurface()
        // ExampleChip()
        // ExampleBackdropScaffold()
        // ExampleFlowRow()
        // ExampleFlowColumn()
    }
}

// ==================== PREVIEW CONTROLES BÁSICOS ====================

@Preview(showBackground = true)
@Composable
fun PreviewControlesBasicos() {
    Laboratorio03Theme {
      //  ExampleAlertDialog()
        // ExampleCard()
        // ExampleCheckbox()
        // ExampleFloatingActionButton()
        // ExampleIcon()
        // ExampleImage()
        // ExampleProgressBar()
        // ExampleRadioButton()
        // ExampleSlider()
        // ExampleSpacer()
        // ExampleSwitch()
        // ExampleTopAppBar()
    }
}

// ==================== PREVIEW CONTROLES NAVEGACIÓN ====================

@Preview(showBackground = true)
@Composable
fun PreviewControlesNavegacion() {
    Laboratorio03Theme {
      //  ExampleBottomNavigation()
        // ExampleDialog()
        // ExampleDivider()
        // ExampleDropDownMenu()
        // ExampleLazyVerticalGrid()
        // ExampleNavigationRail()
        // ExampleOutlinedTextField()
        // ExamplePager()
        // ExampleSnackbar()
        // ExampleTabRow()
        // ExampleTooltip()
    }
}