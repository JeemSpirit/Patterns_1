interface AudioTrack {
    fun play()
}

interface Subtitle {
    fun show()
}

class EnglishAudio: AudioTrack {
    override fun play() = println("Playing movie with English audio")
}

class EnglishSubtitle: Subtitle {
    override fun show() = println("Showing English subtitles")

}

class RussianAudio: AudioTrack {
    override fun play() = println("Воспроизведение фильма с русской озвучкой")
}

class RussianSubtitle: Subtitle {
    override fun show() = println("Показ русских субтитров")
}

interface MovieFactory {
    fun createAudio(): AudioTrack
    fun createSubtitle(): Subtitle
}

class EnglishMovieFactory: MovieFactory {
    override fun createAudio(): AudioTrack = EnglishAudio()
    override fun createSubtitle(): Subtitle = EnglishSubtitle()
}

class RussianMovieFactory: MovieFactory {
    override fun createAudio(): AudioTrack = RussianAudio()
    override fun createSubtitle(): Subtitle = RussianSubtitle()
}

class Movie(private val factory: MovieFactory) {
    private val audio: AudioTrack = factory.createAudio()
    private val subtitle: Subtitle = factory.createSubtitle()

    fun playMovie() {
        audio.play()
        subtitle.show()
    }

}

fun main() {
    // Пользователь выбирает английский язык
    val englishMovie = Movie(EnglishMovieFactory())
    englishMovie.playMovie()

    println()

    // Пользователь выбирает русский язык
    val russianMovie = Movie(RussianMovieFactory())
    russianMovie.playMovie()
}