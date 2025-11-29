package net.thevpc.gaming.atom.examples.kombla.main.client.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIMainClientDAO implements MainClientDAO {

    private RMIServerService server;
    private int playerId; //

    @Override
    public void start(MainClientDAOListener listener, AppConfig properties) {
        // rien à faire ici pour le client
    }

    @Override
    public StartGameInfo connect() throws RemoteException, NotBoundException {
        Registry reg = LocateRegistry.getRegistry("localhost", 1234);
        server = (RMIServerService) reg.lookup("client");

        // ⭐ méthode serveur pour créer un joueur

        return null;
    }

    @Override
    public void sendMoveUp() throws RemoteException {
        server.moveUp(playerId);  // ⭐ playerId envoyé
    }

    @Override
    public void sendMoveDown() throws RemoteException {
        server.moveDown(playerId);
    }

    @Override
    public void sendMoveLeft() throws RemoteException {
        server.moveLeft(playerId);
    }

    @Override
    public void sendMoveRight() throws RemoteException {
        server.moveRight(playerId);
    }

    @Override
    public void sendFire() throws RemoteException {
        server.fire(playerId);
    }

    @Override
    public StartGameInfo connect(String playerName, MainClientDAOListener listener, AppConfig config) throws IOException {
        return null;
    }

    @Override
    public void sendModelChanged(DynamicGameModel dynamicGameModel) {

    }
}
