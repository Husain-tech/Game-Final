module Core {
    requires Common;
    requires CommonScore;

    requires javafx.controls;
    requires javafx.graphics;

    exports dk.sdu.cbse.core;

    uses dk.sdu.cbse.common.services.IGamePluginService;
    uses dk.sdu.cbse.common.services.IEntityProcessingService;
    uses dk.sdu.cbse.common.services.IPostEntityProcessingService;
    uses dk.sdu.cbse.common.bullet.BulletSPI;
    uses dk.sdu.CommonScore.ScoreService;
}
