package net.thevpc.gaming.atom.examples.kombla.main.client.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.model.DynamicGameModel;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import net.thevpc.gaming.atom.examples.kombla.main.shared.engine.AppConfig;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

/**
 * Created by vpc on 10/7/16.
 */
public interface MainClientDAO {
    /**
     * !!non blocking!! start method.
     * called once by Engine when game starts
     * @param listener dal listener
     * @param properties config properties
     */
    public void start(MainClientDAOListener listener, AppConfig properties);

    /**
     * !!blocking!! method to connect to server and retrieve game info
     * @return StartGameInfo
     */
    public StartGameInfo connect() throws RemoteException, NotBoundException;

    public void sendMoveLeft() throws RemoteException;

    public void sendMoveRight() throws RemoteException;

    public void sendMoveUp() throws RemoteException;

    public void sendMoveDown() throws RemoteException;

    public void sendFire() throws RemoteException;

    StartGameInfo connect(String playerName, MainClientDAOListener listener, AppConfig config) throws IOException;

    void sendModelChanged(DynamicGameModel dynamicGameModel);
}
