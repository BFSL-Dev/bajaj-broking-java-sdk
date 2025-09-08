package com.bajajbroking.sdk.utils;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Enumeration;
/**
 * Utility class for getting MAC Address or Local IP Address
 */
public class Utility {
    /**
     * Retrieves MAC address of system
     *
     * @return macaddress
     * @throws SocketException is thrown when there is Socket Error.
     */
    public static String getMacAddress() throws SocketException {
        String macAddress = null;
        try {
            // MAC Address
            // get all network interfaces of the current system
            Enumeration<NetworkInterface> networkInterface = NetworkInterface.getNetworkInterfaces();
            // iterate over all interfaces
            while (networkInterface.hasMoreElements()) {
                    // get an interface
                    NetworkInterface network = networkInterface.nextElement();
                    // get its hardware or mac address
                    byte[] macAddressBytes = network.getHardwareAddress();
                    if (macAddressBytes != null) {
                    // initialize a string builder to hold mac address
                    StringBuilder macAddressStr = new StringBuilder();
                    // iterate over the bytes of mac address
                    for (int i = 0; i < macAddressBytes.length; i++) {
                    // convert byte to string in hexadecimal form
                        macAddressStr.append(String.format("%02X%s", macAddressBytes[i],
                                (i < macAddressBytes.length - 1) ? "-" : ""));
                    }

                    macAddress = macAddressStr.toString();
                    if (macAddress != null) {
                        break;
                    }
                }
            }
        } catch (Exception ex) {
            System.err.println("Unable to get Mac Address !");
        }
        return macAddress;
    }

    /**
     * Retrieves Local IP Address
     *
     * @return local ip address
     * @throws SocketException is thrown when there is Socket Error.
     */
    public static String getLocalIP() throws UnknownHostException {
        String clientLocalIP = "127.0.0.1";
        // Local IP Address
        InetAddress localHost = InetAddress.getLocalHost();
        clientLocalIP = localHost.getHostAddress();
        return clientLocalIP;
    }
}
