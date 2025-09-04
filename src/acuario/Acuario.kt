package acuario
import kotlin.math.PI
//class Acuario(largo: Int = 100, ancho: Int = 20, alto: Int = 40) {
//    var largo: Int = largo
//    var ancho: Int = ancho
//    var alto: Int = alto
//}
open class Acuario(var largo: Int = 100, var ancho: Int = 20, open var alto: Int = 40){

    open val forma = "rectángulo"
    open var agua: Double = 0.0
        get() = volumen * 0.9

    open var volumen: Int
        get() = ancho * alto * largo / 1000  // 1000 cm^3 = 1 l
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }
    init {
        println("inicializando acuario")
    }
    fun imprimirTamano() {
        println(
            "Ancho: $ancho cm "+
                    "Largo: $largo cm "+
                    "Alto: $alto cm "
        )
        println("Volumen: $volumen l Agua: $agua l (${agua/volumen*100.0}% lleno)")
    }
    constructor(numeroDePeces: Int) : this() {
        // 2,000 cm^3 por pez + espacio extra para que no se derrame

        val tanque = numeroDePeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }
}
class TanqueTorre (override var alto: Int, var diametro: Int): Acuario(alto = alto, ancho = diametro, largo = diametro) {
    override var volumen: Int
        get() = (ancho/2 * largo/2 * alto / 1000 * PI).toInt()
        set(valor) {
            alto = ((valor * 1000 / PI) / (ancho/2 * largo/2)).toInt()
        }

    override var agua = volumen * 0.8
    override val forma = "cilindro"
}




