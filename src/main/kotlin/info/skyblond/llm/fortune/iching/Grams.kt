package info.skyblond.llm.fortune.iching

enum class Trigram(
    /**
     * Single char name for the trigram.
     * */
    val shortName: String,
    /**
     * Lines of the trigram, from bottom to top, 0 for yin, 1 for yang.
     * */
    val lines: String
) {
    TRIGRAM_0("坤", "000"),
    TRIGRAM_1("艮", "001"),
    TRIGRAM_2("坎", "010"),
    TRIGRAM_3("巽", "011"),
    TRIGRAM_4("震", "100"),
    TRIGRAM_5("离", "101"),
    TRIGRAM_6("兑", "110"),
    TRIGRAM_7("乾", "111"),
}

enum class Hexagram(
    val shortName: String,
    val longName: String,
    val char: String,
    val topTrigram: Trigram,
    val bottomTrigram: Trigram,
    /**
     * Explanation from I Ching.
     * */
    val iching: Array<Pair<String, String>>,
    /**
     * Explanation from later people.
     * */
    val explanation: String
) {
    HEXAGRAM_1(
        shortName = "乾", longName = "乾為天", char = "䷀",
        topTrigram = Trigram.TRIGRAM_7, bottomTrigram = Trigram.TRIGRAM_7,
        iching = arrayOf(
            Pair("乾", "元，亨，利，貞。"),
            Pair("初九", "潛龍，勿用。"),
            Pair("九二", "見龍再田，利見大人。"),
            Pair("九三", "君子終日乾乾，夕惕若，厲無咎。"),
            Pair("九四", "或幫在淵，無咎。"),
            Pair("九五", "飛龍在天，利見大人。"),
            Pair("上九", "亢龍有悔。"),
            Pair("用九", "見群龍無首，吉。"),
        ),
        explanation = """
            |凜凜皇者之象　自強不息之意
            |大象：天行剛健，自強不息
            |運勢：飛龍在天，名利雙收之象，宜把握機會，爭取成果。
            |愛情：雙方逞強，宜多加溝通遷就。
            |疾病：病情惡化，宜細心調養，注意頭、腦、骨髓等病變。
            |失物：可望尋回。
            |訴訟：宜據理力爭。
        """.trimMargin()
    );

    override fun toString(): String {
        return """
            |${shortName} $char
            |
            |${topTrigram.shortName}上${bottomTrigram.shortName}下 $longName
            |
            |${iching.joinToString("\n") { (k, v) -> "$k：$v" }}
            |
            |$explanation
        """.trimMargin()
    }
}
