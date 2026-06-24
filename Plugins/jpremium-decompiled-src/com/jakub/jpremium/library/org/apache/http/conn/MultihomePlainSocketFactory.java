/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectTimeoutException;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactory;
import com.jakub.jpremium.library.org.apache.http.params.HttpConnectionParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.Asserts;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public final class MultihomePlainSocketFactory
implements SocketFactory {
    private static final MultihomePlainSocketFactory DEFAULT_FACTORY = new MultihomePlainSocketFactory();

    public static MultihomePlainSocketFactory getSocketFactory() {
        return DEFAULT_FACTORY;
    }

    private MultihomePlainSocketFactory() {
    }

    @Override
    public Socket createSocket() {
        return new Socket();
    }

    @Override
    public Socket connectSocket(Socket socket, String string, int n2, InetAddress inetAddress, int n3, HttpParams httpParams) {
        Args.notNull(string, "Target host");
        Args.notNull(httpParams, "HTTP parameters");
        Socket socket2 = socket;
        if (socket2 == null) {
            socket2 = this.createSocket();
        }
        if (inetAddress != null || n3 > 0) {
            InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddress, n3 > 0 ? n3 : 0);
            socket2.bind(inetSocketAddress);
        }
        int n4 = HttpConnectionParams.getConnectionTimeout(httpParams);
        InetAddress[] inetAddressArray = InetAddress.getAllByName(string);
        ArrayList<InetAddress> arrayList = new ArrayList<InetAddress>(inetAddressArray.length);
        arrayList.addAll(Arrays.asList(inetAddressArray));
        Collections.shuffle(arrayList);
        IOException iOException = null;
        for (InetAddress inetAddress2 : arrayList) {
            try {
                socket2.connect(new InetSocketAddress(inetAddress2, n2), n4);
                break;
            }
            catch (SocketTimeoutException socketTimeoutException) {
                throw new ConnectTimeoutException("Connect to " + inetAddress2 + " timed out");
            }
            catch (IOException iOException2) {
                socket2 = new Socket();
                iOException = iOException2;
            }
        }
        if (iOException != null) {
            throw iOException;
        }
        return socket2;
    }

    @Override
    public final boolean isSecure(Socket socket) {
        Args.notNull(socket, "Socket");
        Asserts.check(!socket.isClosed(), "Socket is closed");
        return false;
    }
}

