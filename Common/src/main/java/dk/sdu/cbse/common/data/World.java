package dk.sdu.cbse.common.data;

import dk.sdu.cbse.common.services.IEntityProcessingService;
import dk.sdu.cbse.common.services.IPostEntityProcessingService;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class World {

    private final Map<String, Entity> entitiesById = new ConcurrentHashMap<>();

    private final List<IEntityProcessingService>     entityProcessors     = new ArrayList<>();
    private final List<IPostEntityProcessingService> postEntityProcessors = new ArrayList<>();


    public String addEntity(Entity entity) {
        entitiesById.put(entity.getID(), entity);
        return entity.getID();
    }

    public void removeEntity(String entityID) {
        entitiesById.remove(entityID);
    }

    public void removeEntity(Entity entity) {
        entitiesById.remove(entity.getID());
    }

    public Entity getEntity(String id) {
        return entitiesById.get(id);
    }

    public Collection<Entity> getEntities() {
        return entitiesById.values();
    }

    @SafeVarargs
    public final <E extends Entity> List<E> getEntities(Class<E>... entityTypes) {
        List<E> matches = new ArrayList<>();
        for (Entity entity : entitiesById.values()) {
            for (Class<E> wanted : entityTypes) {
                if (wanted.equals(entity.getClass())) {
                    @SuppressWarnings("unchecked")
                    E cast = (E) entity;
                    matches.add(cast);
                }
            }
        }
        return matches;
    }


    public void addEntityProcessor(IEntityProcessingService processor) {
        entityProcessors.add(processor);
    }

    public void addPostEntityProcessor(IPostEntityProcessingService processor) {
        postEntityProcessors.add(processor);
    }

    public List<IEntityProcessingService> getEntityProcessors() {
        return entityProcessors;
    }

    public List<IPostEntityProcessingService> getPostEntityProcessors() {
        return postEntityProcessors;
    }
}
