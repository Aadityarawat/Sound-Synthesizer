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
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.soundsynthesizerapp.R
import com.example.soundsynthesizerapp.Wavetable
import com.example.soundsynthesizerapp.WavetableSynthesizerViewModel

@Composable
fun WaveTableSythesizerApp(
    modifier: Modifier,
    synthesizerViewModel: WavetableSynthesizerViewModel
){
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        WavetabelSelectionPanel(synthesizerViewModel)
        ControlsPanel(synthesizerViewModel)
    }
}


@Composable
fun WavetabelSelectionPanel(
    synthesizerViewModel: WavetableSynthesizerViewModel
){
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
            WavetableSelectionButtons(synthesizerViewModel)
        }
    }
}

@Composable
fun WavetableSelectionButtons(
    synthesizerViewModel: WavetableSynthesizerViewModel
){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
        for(wave in Wavetable.entries){
            WavetableButton(
                modifier = Modifier,
                onClick = {
                    synthesizerViewModel.setWavetable(wave)
                },
                label = stringResource(wave.toResourceString())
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
    synthesizerViewModel : WavetableSynthesizerViewModel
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
            PlayControl(synthesizerViewModel)
            PitchControl(synthesizerViewModel)
        }

        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            VolumeControl(synthesizerViewModel)
        }
    }
}

@Composable
fun PlayControl(
    synthesizerViewModel: WavetableSynthesizerViewModel
){
    val playButtonLabel = synthesizerViewModel.playButtonLabel.observeAsState()
   Button(
       modifier = Modifier,
       onClick = {
           synthesizerViewModel.playClick()
       }
   ) {
       Text(stringResource(playButtonLabel.value!!))
   }
}

@Composable
fun PitchControl(
    synthesizerViewModel: WavetableSynthesizerViewModel
){
    val frequency = synthesizerViewModel.frequency.observeAsState()

    PitchControlContent(
        pitchControlLabel = "Frequency",
        value = synthesizerViewModel.sliderPositionFromFrequencyInHz(frequency.value!!),
        onValueChange = {
            synthesizerViewModel.setFrequencySliderPosition(it)
        },
        valueRange = 0f..1f,
        frequencyValueLabel = stringResource(R.string.frequency, frequency.value!!)
    )
}

@Composable
fun PitchControlContent(
    pitchControlLabel: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    frequencyValueLabel: String
){
    Text(pitchControlLabel)
    Slider(modifier = Modifier, value = value, onValueChange = onValueChange, valueRange = valueRange)
    Text(frequencyValueLabel)
}

@Composable
fun VolumeControl(
    synthesizerViewModel: WavetableSynthesizerViewModel
){
    val volume = synthesizerViewModel.volume.observeAsState()
    VolumeControlContent(
        value = volume.value!!,
        onValueChange = {
            synthesizerViewModel.setVolume(it)
        },
        valueRange = synthesizerViewModel.volumeRange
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