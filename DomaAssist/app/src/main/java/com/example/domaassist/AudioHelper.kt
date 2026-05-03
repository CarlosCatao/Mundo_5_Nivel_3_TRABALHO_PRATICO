package com.example.domaassist

import android.content.Context
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.content.pm.PackageManager

class AudioHelper(private val context: Context) {
    private val audioManager: AudioManager =
        context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    // função para verificar se um tipo específico de saída está disponível
    fun audioOutputAvailable(type: Int): Boolean {
        // Primeiro verifica se o sistema do relógio suporta saída de áudio em geral
        if (!context.packageManager.hasSystemFeature(PackageManager.FEATURE_AUDIO_OUTPUT)) {
            return false
        }

        // Obtém a lista de todos os dispositivos de saída ligados
        val devices = audioManager.getDevices(AudioManager.GET_DEVICES_OUTPUTS)

        // Verifica se algum deles corresponde a um tipo valido para o app
        return devices.any { it.type == type }
    }
}