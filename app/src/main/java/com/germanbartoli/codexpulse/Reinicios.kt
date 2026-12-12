package com.germanbartoli.codexpulse

import org.json.JSONObject
import java.time.Instant
import java.time.format.DateTimeParseException

// Del detalle de créditos solo se guardan los vencimientos de reinicios totales de Codex.
internal fun vencimientosDisponibles(detalle: JSONObject): List<Long>? {
    if (detalle.optInt("available_count", -1) == 0) return emptyList()
    val creditos = detalle.optJSONArray("credits") ?: return null
    val fechas = buildList {
        for (indice in 0 until creditos.length()) {
            val credito = creditos.optJSONObject(indice) ?: continue
            if (credito.optString("status") != "available" || credito.optString("reset_type") != "codex_rate_limits" ||
                !credito.optBoolean("is_supported_by_plan", true)) continue
            val fecha = try { Instant.parse(credito.optString("expires_at")).epochSecond }
                catch (_: DateTimeParseException) { continue }
            if (fecha > 0) add(fecha)
        }
    }
    return fechas.ifEmpty { null }
}

internal fun Consumo.textoReinicio(ahora: Long = System.currentTimeMillis() / 1000, breve: Boolean = false): String {
    val fechas = vencimientos ?: return "Vencimiento no informado"
    if (fechas.isEmpty()) return "Sin reinicios totales disponibles"
    val segundos = (fechas.filter { it > ahora }.minOrNull() ?: return "Actualizá para ver los reinicios") - ahora
    val horas = segundos / 3600
    val minutos = segundos / 60 % 60
    if (breve) {
        // Los espacios estrechos mantienen las cantidades y sus unidades en el mismo renglón.
        val plazo = when {
            horas > 0 -> "$horas\u202Fh\u202F$minutos\u202Fmin"
            minutos > 0 -> "$minutos\u202Fmin"
            else -> "menos de 1\u202Fmin"
        }
        return "Vence reinicio total en $plazo"
    }
    return "${tiempoRestante(segundos)} para que venza un reinicio total"
}

internal fun Consumo.tiempoSemanal(ahora: Long = System.currentTimeMillis() / 1000): String? {
    val fecha = limites.firstOrNull { it.segundos == 604800L }?.reinicio ?: return null
    if (fecha <= ahora) return null
    val restantes = fecha - ahora
    val dias = restantes / 86400
    val horas = restantes / 3600 % 24
    if (dias == 0L) return tiempoRestante(restantes)
    val plazo = if (dias == 1L) "Falta 1 día" else "Faltan $dias días"
    return plazo + when (horas) {
        0L -> ""
        1L -> " con 1 hora"
        else -> " con $horas horas"
    }
}

private fun tiempoRestante(segundos: Long): String {
    val horas = segundos / 3600
    val minutos = segundos / 60 % 60
    return when {
        horas == 0L && minutos == 0L -> "Falta menos de 1 minuto"
        horas == 0L -> if (minutos == 1L) "Falta 1 minuto" else "Faltan $minutos minutos"
        else -> {
            val h = if (horas == 1L) "Falta 1 hora" else "Faltan $horas horas"
            h + when (minutos) {
                0L -> ""
                1L -> " con 1 minuto"
                else -> " con $minutos minutos"
            }
        }
    }
}
