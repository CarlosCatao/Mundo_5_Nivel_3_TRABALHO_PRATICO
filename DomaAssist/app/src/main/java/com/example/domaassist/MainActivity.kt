package com.example.domaassist

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.media.AudioDeviceCallback
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Bundle
import android.provider.Settings
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var audioHelper: AudioHelper
    private lateinit var txtStatus: TextView
    private lateinit var imgStatus: ImageView
    private lateinit var audioManager: AudioManager
    private lateinit var tts: TextToSpeech
    private var ttsPronto: Boolean = false
    private var ultimoStatusConectado: Boolean? = null

    // CALLBACK DINÂMICO
    private val audioDeviceCallback = object : AudioDeviceCallback() {
        override fun onAudioDevicesAdded(addedDevices: Array<out AudioDeviceInfo>?) {
            updateAudioStatus() // Atualiza na hora se conectar algo
        }

        override fun onAudioDevicesRemoved(removedDevices: Array<out AudioDeviceInfo>?) {
            updateAudioStatus() // Atualiza na hora se desconectar algo
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialização de componentes
        audioHelper = AudioHelper(this)
        audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager

        txtStatus = findViewById(R.id.txtStatus)
        imgStatus = findViewById(R.id.imgAudioStatus)
        val btnConnect = findViewById<Button>(R.id.btnConnectBluetooth)

        // Inicialização do motor de Voz (TTS)
        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = tts.setLanguage(Locale("pt", "BR"))
                if (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED) {
                    ttsPronto = true
                    falar("Doma Assist inicializado.")
                }
            }
        }

        // Clique do Botão
        btnConnect.setOnClickListener {
            val intent = Intent(Settings.ACTION_BLUETOOTH_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                putExtra("EXTRA_CONNECTION_ONLY", true)
                putExtra("EXTRA_CLOSE_ON_CONNECT", true)
                // Opcional: Filtra para mostrar apenas dispositivos de áudio
                putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1)
            }
            startActivity(intent)
            // Feedback de voz para o usuário saber o que aconteceu
            falar("Abrindo configurações de Bluetooth. Conecte seu fone e volte para o aplicativo.")
        }

        // REGISTRANDO O CALLBACK
        audioManager.registerAudioDeviceCallback(audioDeviceCallback, null)
        updateAudioStatus()
    }

    private fun updateAudioStatus() {
        // Verifica o Bluetooth
        val isBluetooth = audioHelper.audioOutputAvailable(AudioDeviceInfo.TYPE_BLUETOOTH_A2DP)

        // Verifica Fone com fio (P2 ou USB)
        val isWired = audioHelper.audioOutputAvailable(AudioDeviceInfo.TYPE_WIRED_HEADSET) ||
                audioHelper.audioOutputAvailable(AudioDeviceInfo.TYPE_WIRED_HEADPHONES)

        val estaConectado = isBluetooth || isWired

        if (estaConectado) {
            txtStatus.text = "FONE CONECTADO"
            imgStatus.setColorFilter(android.graphics.Color.GREEN)

            // Só fala se o status mudou
            if (ultimoStatusConectado != true) {
                falar("Fone de ouvido conectado. Audio habilitado.")
                ultimoStatusConectado = true
            }
        } else {
            // Apenas avisamos, sem bloquear a interface
            txtStatus.text = "MODO ALTO-FALANTE"
            imgStatus.setColorFilter(Color.YELLOW) // Amarelo indica "atenção" ou "aviso"

            if (ultimoStatusConectado == true) {
                falar("Atenção. o audio agora está saindo pelo alto-falante do celular.")
                ultimoStatusConectado = false
            }
        }
    }

    // Função para executar a voz
    private fun falar(texto: String) {
        if (ttsPronto) {
            // usaremos o canal de música/mídia
            val params = Bundle()
            params.putInt(TextToSpeech.Engine.KEY_PARAM_STREAM, AudioManager.STREAM_MUSIC)

            // QUEUE_FLUSH interrompe qualquer fala anterior para dar a nova instrução
            tts.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "ID_DOMA")
        }
    }

    override fun onDestroy() {
        // Limpeza de recursos
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        audioManager.unregisterAudioDeviceCallback(audioDeviceCallback)
        super.onDestroy()
    }
}