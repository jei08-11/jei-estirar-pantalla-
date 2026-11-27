package com.jei.stretch

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import rikka.shizuku.Shizuku

class MainActivity : Activity() {
    private lateinit var status: TextView
    private val requestCode = 7103

    private val permissionListener =
        Shizuku.OnRequestPermissionResultListener { code, grantResult ->
            if (code == requestCode) {
                status.text = if (grantResult == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    "SHIZUKU: permiso concedido"
                } else {
                    "SHIZUKU: permiso no concedido"
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Shizuku.addRequestPermissionResultListener(permissionListener)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(Color.rgb(13, 14, 18))
        }

        val title = TextView(this).apply {
            text = "JEI STRETCH"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        page.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "BLOOD STRIKE EDITION"
            textSize = 13f
            setTextColor(Color.rgb(255, 85, 85))
            gravity = Gravity.CENTER
        }
        page.addView(subtitle, matchWrap())

        status = TextView(this).apply {
            text = "SHIZUKU: sin comprobar"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(8, 30, 8, 20)
        }
        page.addView(status, matchWrap())

        page.addView(makeButton("COMPROBAR SHIZUKU") {
            checkShizuku()
        }, matchWrap())

        page.addView(makeButton("SOLICITAR PERMISO") {
            requestShizukuPermission()
        }, matchWrap())

        page.addView(makeButton("RESTAURAR / AYUDA") {
            status.text = "JEI STRETCH no ha cambiado la resolución ni la densidad. No hay cambios que restaurar."
        }, matchWrap())

        val note = TextView(this).apply {
            text = "\nIMPORTANTE\nAndroid no permite que una app normal estire exclusivamente Blood Strike usando Shizuku. Cambiar la resolución con comandos del sistema afectaría todo el teléfono, por eso esta versión no hace ese cambio.\n\nBusca en Ajustes del teléfono si existe una opción de pantalla completa o proporción por aplicación para Blood Strike."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(4, 24, 4, 12)
        }
        page.addView(note, matchWrap())

        val scroll = ScrollView(this)
        scroll.addView(page)
        setContentView(scroll)
        checkShizuku()
    }

    private fun checkShizuku() {
        status.text = when {
            !Shizuku.pingBinder() -> "SHIZUKU: no está iniciado. Abre Shizuku y actívalo."
            Shizuku.checkSelfPermission() == android.content.pm.PackageManager.PERMISSION_GRANTED ->
                "SHIZUKU: conectado y autorizado"
            else -> "SHIZUKU: conectado, falta autorizar JEI STRETCH"
        }
    }

    private fun requestShizukuPermission() {
        if (!Shizuku.pingBinder()) {
            status.text = "Primero inicia Shizuku."
            return
        }
        if (Shizuku.isPreV11()) {
            status.text = "Actualiza Shizuku a una versión compatible."
            return
        }
        if (Shizuku.checkSelfPermission() == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            status.text = "JEI STRETCH ya tiene permiso."
        } else {
            Shizuku.requestPermission(requestCode)
        }
    }

    private fun makeButton(label: String, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { action() }
        }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { bottomMargin = 10 }

    override fun onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permissionListener)
        super.onDestroy()
    }
}
