module Collision {
    requires Common;
    requires CommonAsteroids;
    requires CommonScore;

    exports dk.sdu.cbse.collision;

    uses dk.sdu.CommonAsteroids.SplitAsteroids;
    uses dk.sdu.CommonScore.ScoreService;

    provides dk.sdu.cbse.common.services.IPostEntityProcessingService
            with dk.sdu.cbse.collision.CollisionSystem;
}
