package com.example.pwallet.ui

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.pwallet.domain.model.User
import com.example.pwallet.ui.agenda.AgendaScreen
import com.example.pwallet.ui.client.CreateClientScreen
import com.example.pwallet.ui.client.CreateClientViewModel
import com.example.pwallet.ui.clients.ClientsScreen
import com.example.pwallet.ui.common.DemoCurrency
import com.example.pwallet.ui.common.Page
import com.example.pwallet.ui.home.HomeScreen
import com.example.pwallet.ui.menu.BottomMenu
import com.example.pwallet.ui.menu.MainTab
import kotlinx.coroutines.launch

private enum class Route(val title: String) {
    HOME("Inicio"), AGENDA("Agenda"), CLIENTS("Libreta"), CREATE("Nuevo cliente"),
    PAY("Registrar pago"), CLIENT("Ficha del cliente"),
    EXPORT("Exportar datos a Excel"), PASSWORD("Configuración de contraseña"),
    REPORTS("Reportes"), IMPORT("Cargar datos de otro dispositivo"),
}

@Composable
fun AppRoot(user: User, createClientViewModel: CreateClientViewModel, onLogout: () -> Unit) {
    var route by rememberSaveable { mutableStateOf(Route.HOME) }
    var clientName by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current
    val createState by createClientViewModel.state.collectAsState()
    val drawer = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val tabs = mapOf(Route.HOME to MainTab.HOME, Route.AGENDA to MainTab.AGENDA, Route.CLIENTS to MainTab.CLIENTS)

    BackHandler(enabled = route != Route.HOME) { route = Route.HOME }
    BackHandler(enabled = drawer.isOpen) { scope.launch { drawer.close() } }

    ModalNavigationDrawer(
        drawerState = drawer,
        gesturesEnabled = route == Route.HOME,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(16.dp))
                listOf(Route.EXPORT, Route.PASSWORD, Route.REPORTS, Route.IMPORT).forEach { item ->
                    NavigationDrawerItem(label = { Text(item.title) }, selected = false, onClick = {
                        route = item
                        scope.launch { drawer.close() }
                    })
                }
                NavigationDrawerItem(label = { Text("Cerrar sesión") }, selected = false, onClick = onLogout)
            }
        },
    ) {
        Box(Modifier.fillMaxSize()) {
            when (route) {
                Route.HOME -> HomeScreen(user, onMenu = { scope.launch { drawer.open() } }) {
                    clientName = it.name
                    route = Route.PAY
                }
                Route.AGENDA -> AgendaScreen()
                Route.CLIENTS -> ClientsScreen {
                    clientName = it.name
                    route = Route.CLIENT
                }
                Route.CREATE -> CreateClientScreen(
                    state = createState,
                    currency = DemoCurrency,
                    onChange = createClientViewModel::onChange,
                    onSave = {
                        createClientViewModel.save {
                            Toast.makeText(context, "Prototipo: no se guardó", Toast.LENGTH_SHORT).show()
                            route = Route.HOME
                        }
                    },
                    onBack = { route = Route.HOME },
                )
                else -> Page(route.title) {
                    if (route == Route.PAY || route == Route.CLIENT) Text(clientName)
                    Text("Pantalla de ejemplo, todavía sin función.")
                    OutlinedButton(onClick = { route = Route.HOME }) { Text("Volver al inicio") }
                }
            }

            tabs[route]?.let { tab ->
                BottomMenu(
                    selected = tab,
                    onSelect = { picked -> route = tabs.entries.first { it.value == picked }.key },
                    onAdd = { route = Route.CREATE },
                    modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(bottom = 16.dp),
                )
            }
        }
    }
}