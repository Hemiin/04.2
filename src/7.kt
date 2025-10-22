fun main(){
    println("Введите слово: ")
    val slov: String = readLine().toString()
    val listik = slov.chunked(1)
    println(listik)
}

fun pro(listik: List<String>): String{
    var a = StringBuilder()
    var z = mutableMapOf<Int, String>()
    a.append("")
    for(i in 1 until (listik.count() + 1)) {
        if( a != listik[i]){

        }
    }
}