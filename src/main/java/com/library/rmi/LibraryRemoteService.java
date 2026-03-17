package com.library.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface LibraryRemoteService extends Remote {
    String getLibraryInfo() throws RemoteException;

    int getTotalBooks() throws RemoteException;
}
