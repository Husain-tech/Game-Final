package dk.sdu.CommonScore;

public interface ScoreService {
    void add(int amount);
    int getScore();
    void reset();
}
