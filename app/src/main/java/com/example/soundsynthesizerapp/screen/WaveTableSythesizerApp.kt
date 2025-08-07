package com.example.soundsynthesizerapp.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.KeyboardArrowDown
import androidx.compose.material.icons.sharp.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.soundsynthesizerapp.R

@Composable
fun WaveTableSythesizerApp(
    modifier: Modifier
){
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        WavetabelSelectionPanel()
        ControlsPanel()
    }
}


@Composable
fun WavetabelSelectionPanel(){
    Row(modifier = Modifier
        .fillMaxWidth()
        .fillMaxHeight(0.5f),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(stringResource(R.string.wave_table))
            WavetableSelectionButtons()
        }
    }
}

@Composable
fun WavetableSelectionButtons(){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
        for(wave in arrayOf("Sine", "Triangle", "Square", "Saw")){
            WavetableButton(
            modifier = Modifier,
            onClick = {},
            label = wave
            )
        }
    }
}

@Composable
fun WavetableButton(
    modifier: Modifier,
    onClick: () -> Unit,
    label: String
){
    Button(
        modifier = modifier,
        onClick = onClick
    ) {
        Text(label)
    }
}

@Composable
fun ControlsPanel(
){
    Row(
        modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.7f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PlayControl()
            PitchControl()
        }

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            VolumeControl()
        }
    }
}

@Composable
fun PlayControl(){
    val frequency = rememberSaveable { mutableFloatStateOf(300F) }
    Text("Frequency")
    Slider(modifier = Modifier.padding(10.dp), value = frequency.floatValue, onValueChange = {
        frequency.floatValue = it
    }, valueRange = 40F..3000F)
    Text(stringResource(R.string.frequency, frequency.floatValue))
}

@Composable
fun PitchControl(){
    Button(onClick = {}) {
        Text("Play")
    }
}

@Composable
fun VolumeControl(){
    val volume = rememberSaveable { mutableFloatStateOf(-10F) }
    VolumeControlContent(
        value = volume.value,
        onValueChange = {
            volume.value = it
        },
        valueRange = -60F..0F
    )
}

@Composable
fun VolumeControlContent(
    value: Float,
    onValueChange:(Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>
){
    val screenHeight = LocalConfiguration.current.screenHeightDp
    val sliderHeight = screenHeight / 4

    Icon(imageVector = Icons.Sharp.KeyboardArrowUp, contentDescription = null)
    Slider(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.width(sliderHeight.dp).rotate(270f),
        valueRange = valueRange
    )
    Icon(imageVector = Icons.Sharp.KeyboardArrowDown, contentDescription = null)
}