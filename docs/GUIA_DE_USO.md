# Guía de uso

Pulso de Germán permite consultar la cuota disponible de Codex y mostrarla en widgets de Android. Es una app comunitaria en desarrollo, no oficial ni afiliada a OpenAI.

## Instalar y actualizar

1. Usá un teléfono con Android 12 o posterior; Android 16 está incluido.
2. Abrí [Releases](https://github.com/GermanBartoli/CodexPulse/releases) y elegí una versión que incluya un archivo `.apk`. Las publicaciones de documentación no incluyen instalador.
3. Descargá y abrí la APK. Si Android lo solicita, autorizá la instalación desde la aplicación que abrió el archivo. No hace falta desactivar Play Protect.
4. Para actualizar, instalá la nueva APK sobre la anterior, sin desinstalar. Cada publicación con instalador incluye `SHA256SUMS.txt` para comprobar la descarga.

## Probar o conectar tu cuenta

Elegí **Explorar la demostración** para conocer la interfaz con datos de ejemplo. No requiere cuenta y sus porcentajes no representan tu consumo.

Para consultar tus datos, tocá **Conectar con ChatGPT**, elegí un navegador y seguí el flujo de código de dispositivo en la página oficial que se abre. Ingresá tus credenciales solamente en la página oficial. No compartas el código. La app no recibe tu contraseña.

Si la conexión falla, revisá el mensaje que muestra la app. El acceso por código de dispositivo puede requerir habilitación en la configuración de tu cuenta. No publiques códigos ni archivos de sesión para pedir ayuda.

## Agregar y configurar widgets

Deslizá hacia los lados para cambiar entre Inicio, Historial y Ajustes. En **Ajustes**, deslizá sobre la vista previa para elegir el diseño y tocá **Agregar este widget**. Confirmá la incorporación cuando lo solicite el lanzador del teléfono.

| Widget | Qué muestra |
| --- | --- |
| Indicador 1×1 | Un porcentaje; permite elegir menor disponibilidad, cinco horas o semanal. |
| Semanal 2×2 | La cuota semanal, si el servicio la informa. |
| Dos límites 2×2 | Una vista compacta de los límites recibidos. |
| Cuota y reinicio total 2×2 | La tarjeta compacta con el tiempo hasta la renovación semanal y el vencimiento del próximo reinicio total. |
| Horizontal 4×2 | Porcentajes, barras y próximas renovaciones. |
| Historial 4×3 | Cuotas y evolución local de la cuota primaria. |

Los tamaños y las opciones de colocación dependen del lanzador. Las cuotas que el servicio no informa no se reemplazan por datos inventados.

Para conservar el compacto y agregar la nueva tarjeta, en **Ajustes** deslizá una vez desde **Dos límites** hacia **Cuota y reinicio total**. Tocá **Agregar este widget**. Si hay una fecha semanal vigente, la línea **Faltan** indica cuánto queda hasta renovar la cuota. Debajo aparece el vencimiento del próximo reinicio total. El widget solo consulta los créditos y nunca los consume.

El tiempo restante se calcula al actualizar el widget. Tocá **↻** para consultar de nuevo. Si no hay créditos disponibles o no se conoce su fecha, la tarjeta lo indica sin inventar un plazo.

En **Inicio → Tus widgets agregados**, revisá las instancias instaladas y tocá **Configurar** para personalizar una. También podés encontrarlas en Ajustes. Tocá un widget y elegí **Cómo quitar este widget** para abrir el inicio del teléfono y retirarlo con una pulsación larga. Guardar modifica esa instancia; Cancelar conserva su estilo anterior. Los widgets sin configuración propia usan el estilo por defecto.

## Actualizaciones, historial y alertas

Con la cuenta conectada, deslizá hacia abajo desde la parte superior de Inicio para actualizar. El círculo indica que la consulta está en curso. También podés actualizar manualmente o elegir consultas automáticas cada 15, 30 o 60 minutos. Android puede demorar las consultas en segundo plano por sus reglas de ahorro de batería. Revisá siempre la hora del último dato.

El historial guarda las últimas 96 consultas locales y permite filtrar por 24 horas, 7 días o todas las guardadas. No recupera el consumo anterior a la instalación ni convierte porcentajes en tokens exactos.

En **Historial**, mantené presionado el gráfico y mové el dedo para ver la hora y las cuotas de cada consulta. Podés darle un nombre a cada widget desde su configuración y tocar **Guardar widget**.

En **Ajustes**, elegí los umbrales para cinco horas y semanal, y un horario de silencio. Se conservan los avisos del 20% y 10% hasta que los cambies. Si agotás la cuota, Inicio ofrece **Avisame cuando vuelva a tener cuota**. El aviso se desactiva al entregarse tras una consulta que confirma disponibilidad.

En **Centro de control**, elegí qué cuota mostrar y agregá el acceso. Tocarlo solicita una actualización. En **Pantalla de bloqueo**, podés activar la notificación fija y guardar tu título y texto con {semanal}, {5h}, {hora} y {plan}. El sistema del teléfono controla la visibilidad en la pantalla bloqueada.

## Borrar los datos del teléfono

La opción de borrar datos elimina la sesión y el historial locales y cancela las actualizaciones. No cierra otras sesiones de ChatGPT. Consultá las [preguntas frecuentes](PREGUNTAS_FRECUENTES.md) y la [política de seguridad](../SECURITY.md) para más información.
