/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clientepcd;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import p9_irremoto.IRemoto;

/**
 *
 * @author rubco
 */
public class ClientePCD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws NotBoundException, MalformedURLException, RemoteException {
        // TODO code application logic here
        IRemoto contadorremoto = (IRemoto) Naming.lookup("rmi://localhost:2025/rrem");

        int v = contadorremoto.incrementa(6, "Ruben");
        System.out.println("Contador: " + v);

    }

}
