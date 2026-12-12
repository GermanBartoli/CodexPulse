package com.germanbartoli.codexpulse

import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test

class ReiniciosTest {
    private val consumo = Consumo(listOf(Limite(7.0, 600000, 604800)), "Prueba", fecha = 0)

    @Test fun filtraCreditosYConservaSoloFechas() {
        val fechas = vencimientosDisponibles(JSONObject("""{"available_count":2,"credits":[
            {"status":"available","reset_type":"codex_rate_limits","expires_at":"1970-01-01T06:34:00.198315Z","id":"privado"},
            {"status":"redeemed","reset_type":"codex_rate_limits","expires_at":"1970-01-01T01:00:00Z"},
            {"status":"available","reset_type":"otro","expires_at":"1970-01-01T01:00:00Z"},
            {"status":"available","reset_type":"codex_rate_limits","is_supported_by_plan":false,"expires_at":"1970-01-01T01:00:00Z"},
            {"status":"available","reset_type":"codex_rate_limits","expires_at":null},
            {"status":"available","reset_type":"codex_rate_limits","expires_at":"1970-01-01T01:00:00Z"}
        ]}"""))
        assertEquals(listOf(23640L, 3600L), fechas)
        val guardado = consumo.copy(vencimientos = fechas).json()
        assertFalse(guardado.contains("privado"))
        val lectura = Consumo.leer(guardado)
        assertEquals("Falta 1 hora para que venza un reinicio total", lectura.textoReinicio(0))
        assertEquals("Faltan 5 horas con 34 minutos para que venza un reinicio total", lectura.textoReinicio(3600))
        assertEquals("Actualizá para ver los reinicios", lectura.textoReinicio(23640))
    }

    @Test fun muestraHorasSinConfundirRenovacionYVencimiento() {
        val datos = consumo.copy(vencimientos = listOf(23640))
        assertEquals("Faltan 6 horas con 34 minutos para que venza un reinicio total", datos.textoReinicio(0))
        assertEquals("Vence un reinicio total\nen 6 h 34 min", datos.textoReinicio(0, breve = true))
        assertEquals("Falta 1 minuto para que venza un reinicio total", datos.textoReinicio(23580))
        assertEquals("Falta menos de 1 minuto para que venza un reinicio total", datos.textoReinicio(23639))
    }

    @Test fun distingueCeroDeInformacionAusenteYAdmiteHistorialAnterior() {
        assertNull(vencimientosDisponibles(JSONObject("""{"credits":[{}]}""")))
        assertEquals("Vencimiento no informado", Consumo.leer(consumo.json()).textoReinicio(0))
        val fechas = vencimientosDisponibles(JSONObject("""{"available_count":0}"""))
        val sinReinicios = consumo.copy(vencimientos = fechas)
        assertEquals("Sin reinicios totales disponibles", Consumo.leer(sinReinicios.json()).textoReinicio(0))
    }
}
