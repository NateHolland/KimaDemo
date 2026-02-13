package coach.kima.kimademo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform