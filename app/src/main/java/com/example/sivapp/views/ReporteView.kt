package com.example.sivapp.views

import android.content.Context
import android.icu.util.Calendar
import android.os.Environment
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.Paragraph
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sivapp.utils.ColorAleatorio
import com.example.sivapp.viewmodels.ReporteViewModel
import com.github.tehras.charts.bar.BarChart
import com.github.tehras.charts.bar.BarChartData
import com.github.tehras.charts.bar.renderer.label.SimpleValueDrawer
import com.itextpdf.text.BaseColor
import com.itextpdf.text.Document
import com.itextpdf.text.DocumentException
import com.itextpdf.text.Font
import com.itextpdf.text.FontFactory
import com.itextpdf.text.pdf.PdfPTable
import com.itextpdf.text.pdf.PdfWriter
import java.io.File
import java.io.FileNotFoundException
import java.io.FileOutputStream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReporteView(
    navController: NavController,
    viewModel: ReporteViewModel
){
    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "REPORTES")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.navigateUp()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "regresar"
                        )
                    }
                }
            )
        }
    ){
        ReportesScreen(
            paddingValues = it,
            viewModel = viewModel
        )
    }
}

@Composable
fun ReportesScreen(
    paddingValues: PaddingValues,
    viewModel: ReporteViewModel
){
    val context = LocalContext.current

    val fechaInicio = remember { mutableStateOf("") }
    val fechaFinal = remember { mutableStateOf("") }
    val seleccionButton = remember { mutableStateOf("") }
    val showCalendario = remember { mutableStateOf(false) }

    if (showCalendario.value){
        if (seleccionButton.value == "inicio"){
            mostrarCalendario(
                fechaInicio
            )
        }else if (seleccionButton.value == "final"){
            mostrarCalendario(
                fechaFinal
            )
        }
        seleccionButton.value = ""
    }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ){
        OutlinedTextField(
            modifier = Modifier
                .fillMaxSize()
                .padding(40.dp, 4.dp)
                .align(Alignment.CenterHorizontally),
            value = fechaInicio.value,
            onValueChange = {
                fechaInicio.value=it
            },
            readOnly = true,
            label = {
                Text(text = "Selecciona fecha Inicial ")
            },
            trailingIcon = {
                Icon(
                    modifier = Modifier
                        .padding(4.dp)
                        .clickable{
                            seleccionButton.value = "inicio"
                            showCalendario.value = true
                        },
                    imageVector = Icons.Filled.DateRange,
                    contentDescription = "fecha"
                )
            }
        )

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(40.dp, 4.dp)
                .align(Alignment.CenterHorizontally),
            value = fechaFinal.value,
            onValueChange = {
                fechaFinal.value = it
            },
            readOnly = true,
            label = {
                Text(text = "selecciona fecha final")
            },
            trailingIcon = {
                Icon(
                    modifier = Modifier
                        .padding(4.dp)
                        .clickable{
                            seleccionButton.value="final"
                            showCalendario.value=true
                        },
                    imageVector = Icons.Filled.DateRange,
                    contentDescription = "fecha"
                )
            }
        )
        if (
            fechaInicio.value.isEmpty()&&
            fechaFinal.value.isEmpty()
        ){
            viewModel.obtenerPeriodoVentas(
                fechaInicio.value,
                fechaFinal.value
            )

            Row (
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ){
                Button(
                    modifier = Modifier
                        .wrapContentSize()
                        .padding(4.dp),
                    onClick = {
                        fechaInicio.value = ""
                        fechaFinal.value = ""
                    }
                ) {
                    Text(text = "Limpiar campos")
                }

            }

            mostrarGrafica(
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun mostrarGrafica(
    viewModel: ReporteViewModel
) {
    val datos by viewModel.datosGraficar.collectAsState()

    var barras = ArrayList<BarChartData.Bar>()

    datos.mapIndexed { index, datosGrafica ->
        barras.add(
            BarChartData.Bar(
                label = datosGrafica.etiqueta.split("t")[0],
                value = datosGrafica.valor,
                color = ColorAleatorio().colorAleatorio()
            )
        )
    }

    BarChart(
        modifier = Modifier
            .padding(30.dp, 80.dp)
            .height(300.dp),
        labelDrawer = SimpleValueDrawer(
            drawLocation = SimpleValueDrawer. DrawLocation.XAxis
        ),
        barChartData = BarChartData(
            bars = barras
        )
    )
}

@Composable
fun mostrarCalendario(
    fecha: MutableState<String>
){
    val anio: Int
    val mes: Int
    val dia: Int
    val mCalendar = Calendar.getInstance()
    anio = mCalendar.get(Calendar.YEAR)
    mes = mCalendar.get(Calendar.MONTH)
    dia = mCalendar.get(Calendar.DAY_OF_MONTH)

    val mDatePickerDialog = android.app.DatePickerDialog(
        LocalContext.current,
        {
        _, anio: Int, mes: Int, dia: Int ->
            var diaAux = dia.toString()
            var mesAux = mes.toString()

            if ((mes + 1) < 10) {
                mesAux = "0$dia"
            }

            fecha.value = "$anio-${mesAux}-$diaAux"
        }, anio, mes, dia
    )
    mDatePickerDialog.show()
}

