/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package p9_irremoto;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author rubco
 */
public interface IRemoto extends Remote{

    int incrementa(int cuanto, String quien) throws RemoteException;
    
}
