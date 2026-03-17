package com.library.rmi;

import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

@Service
public class LibraryRemoteServiceImpl extends UnicastRemoteObject implements LibraryRemoteService {

    private final BookRepository bookRepository;

    public LibraryRemoteServiceImpl(BookRepository bookRepository) throws RemoteException {
        super();
        this.bookRepository = bookRepository;
    }

    @Override
    public String getLibraryInfo() throws RemoteException {
        return "Welcome to the Library Management System via standard Java RMI.";
    }

    @Override
    public int getTotalBooks() throws RemoteException {
        return bookRepository.findAll().size();
    }
}
