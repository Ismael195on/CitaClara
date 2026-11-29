package com.example.citaclaraapp.ui.helpers

import android.util.Log

class tipoLogs {

    val VerboseLog = "v"
    val DebugLog = "d"
    val InfoLog = "i"
    val WarnigLog = "W"
    val ErrorLog = "E"

    public fun verboseLogEscribir(tag: String, text: String){
        Log.v(tag,text)
    }
    public fun debugLogEscribir(tag: String, text: String){
        Log.d(tag,text)
    }

    public fun infoLogEscribir(tag: String, text: String){
        Log.i(tag,text)
    }

    public fun warnigLogEscribir(tag: String, text: String){
        Log.w(tag,text)
    }

    public fun errorLogEscribir(tag: String, text: String){
        Log.e(tag,text)
    }

}