object Elevator {
    private var currentFloor: Int = 1

    fun moveToFloor(floor:Int) {
        println("Лифт движется с этажа $currentFloor на этаж $floor")
        currentFloor = floor
        println("Лифт прибыл на этаж $currentFloor")
    }
}

object Building {
    private val floors: MutableList<Floor> = mutableListOf()

    init {
        for (i in 1..5) {
            floors.add(Floor(i, listOf("Комната А", "Комната Б")))
        }
    }

    fun getFloors(): List<Floor> = floors
    fun getElevator(): Elevator = Elevator
}

data class Floor(
    val number: Int,
    val rooms: List<String>,
)

fun main() {
    val building = Building
    val elevator = building.getElevator()

    println("Здание содержит ${building.getFloors().size} этажей")
    println("На 2-м этаже комнаты: ${building.getFloors()[1].rooms}")

    print("На какой этаж вы хотите подняться?(от 1 до 5): ")
    elevator.moveToFloor(readln().toInt())
}