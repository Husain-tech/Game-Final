module Score {
    requires Common;
    requires CommonScore;

    exports dk.sdu.cbse.score;

    provides dk.sdu.CommonScore.ScoreService
            with dk.sdu.cbse.score.ScoreKeeper;
}
