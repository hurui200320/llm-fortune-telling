package info.skyblond.llm.fortune.iching

/**
 * I Ching (铜钱卦).
 * */
object IChing {

    /**
     * Do a sampling, return a list of hexagrams.
     *
     * If all lines are static, then only return one hexagram.
     * If some lines are dynamic, then return two hexagrams, the first is the initial hexagram,
     * the second is the one after change.
     * */
    fun sampling(random: IChingRandom): List<Hexagram> {
        val sample = IntArray(6) { random.nextThrow() }
        val initialLines = sample.map {
            // 7: static yang line
            // 9: yang line but will change
            it == 7 || it == 9
        }
        val changedLines = sample.map {
            // 7: static yang line
            // 6: yin line that change to yang line
            // 8: static yin line
            // 9: yang line that change to yin line
            it == 7 || it == 6
        }
        TODO()
    }
}