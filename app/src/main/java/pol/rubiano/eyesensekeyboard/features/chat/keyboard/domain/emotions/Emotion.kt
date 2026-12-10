package pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.emotions

enum class Emotion(
    val tag: String,
    override val pictogram: String
) : Option {
    HAPPY("happy", "😊"),
    ANGRY("angry", "😠"),
    SAD("sad", "😢"),
}
