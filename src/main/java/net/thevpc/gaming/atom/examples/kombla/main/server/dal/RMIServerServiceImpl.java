package net.thevpc.gaming.atom.examples.kombla.main.server.dal;

import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIClientService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.dal.RMIServerService;
import net.thevpc.gaming.atom.examples.kombla.main.shared.model.StartGameInfo;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class RMIServerServiceImpl extends UnicastRemoteObject implements RMIServerService {

    private MainServerDAOListener listener;

    protected RMIServerServiceImpl(MainServerDAOListener listener) throws RemoteException {
        this.listener = listener;
    }

    @Override
    public StartGameInfo connect(String PlayerName, RMIClientService client) throws RemoteException {
        return listener.onReceivePlayerJoined(PlayerName);
    }

    @Override
    public void moveLeft(Integer PlayerId) throws RemoteException {
        listener.onReceiveMoveLeft(PlayerId);
    }



    @Override
    public StartGameInfo moveRight(Integer PlayerId) throws RemoteException {
        listener.onReceiveMoveRight(PlayerId);
        return null;
    }

    @Override
    public void moveUp(Integer PlayerId) throws RemoteException {
        listener.onReceiveMoveUp(PlayerId);
    }

    @Override
    public StartGameInfo moveDown(Integer PlayerId) throws RemoteException {
        listener.onReceiveMoveDown(PlayerId);
        return null;
    }

    @Override
    public StartGameInfo fire(Integer PlayerId) throws RemoteException {
        listener.onReceiveReleaseBomb(PlayerId);
        return null;
    }

    @Override
    public void modelChanged(Object model) {

    }

}
