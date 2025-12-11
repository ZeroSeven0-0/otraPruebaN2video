package com.example.prueban2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.prueban2.ui.theme.PruebaN2Theme
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PruebaN2Theme {
                MenuPrincipal(
                    onCrearRepuesto = {
                        Log.d("TAG_", "Crear Repuesto presionado")
                        startActivity(Intent(this, CrearRepuestoActivity::class.java))
                    },
                    onCrearSucursal = {
                        Log.d("TAG_", "Crear Sucursal presionado")
                        startActivity(Intent(this, CrearSucursalActivity::class.java))
                    },
                    onIngresarProducto = {
                        Log.d("TAG_", "Ingresar Producto presionado")
                        startActivity(Intent(this, IngresarProductoActivity::class.java))
                    },
                    onBuscarStock = {
                        Log.d("TAG_", "Buscar Stock presionado")
                        startActivity(Intent(this, BuscarStockActivity::class.java))
                    }
                )
            }

        }
    }
}

@Composable
fun MenuPrincipal(
    onCrearRepuesto: () -> Unit,
    onCrearSucursal: () -> Unit,
    onIngresarProducto: () -> Unit,
    onBuscarStock: () -> Unit,
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = onCrearRepuesto) {
            Text(text = stringResource(id = R.string.btn_crear_repuesto))
        }

        Button(onClick = onCrearSucursal) {
            Text(text = stringResource(id = R.string.btn_crear_sucursal))
        }

        Button(onClick = onIngresarProducto) {
            Text(text = stringResource(id = R.string.btn_ingresar_producto))
        }

        Button(onClick = onBuscarStock) {
            Text(text = stringResource(id = R.string.btn_buscar_stock))
        }
    }
}
