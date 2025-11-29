package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RMIMainServerDAO implements MainServerDAO {

    private Registry registry;
    private final Map<String, RMIServerService> sessions = new ConcurrentHashMap<>();

    public void start() throws Exception {
        registry = LocateRegistry.createRegistry(1234);
        registry.bind("server", new RMIServerServiceImpl((MainServerDAOListener) this));
    }

    public void bindClient(String clientId, RMIServerService service) {
        sessions.put(clientId, service);
    }

    public void sendModelChanged(Object model) {
        // broadcast du model aux clients
        sessions.values().forEach(s -> {
            try { s.modelChanged(model); } catch (Exception ignored) {}
        });


        for (RMIServerService s : sessions.values()) {
            try { s.modelChanged(model); } catch (Exception ignored) {}
        }
    }

    @Override
    public void start(MainServerDAOListener listener, AppConfig properties) {

    }

    @Override
    public void sendModelChanged(DynamicGameModel dynamicGameModel) {

    }
}
