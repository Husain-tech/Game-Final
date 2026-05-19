package dk.sdu.cbse.score;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScoreKeeperTest {

    private ScoreKeeper score;

    @BeforeEach
    void freshScoreboardEachTime() {
        score = new ScoreKeeper();
        score.reset();
    }

    @Test
    void newScoreboardStartsAtZero() {
        assertEquals(0, score.getScore());
    }

    @Test
    void addAccumulatesPoints() {
        score.add(100);
        score.add(200);
        assertEquals(300, score.getScore());
    }

    @Test
    void resetReturnsToZero() {
        score.add(500);
        score.reset();
        assertEquals(0, score.getScore());
    }

    @Test
    void staticStateMeansAllInstancesShareTheCounter() {
        score.add(50);
        ScoreKeeper otherInstance = new ScoreKeeper();
        assertEquals(50, otherInstance.getScore(),
                "ScoreKeeper.points is static so every instance returned by ServiceLoader sees the same score");
    }
}
