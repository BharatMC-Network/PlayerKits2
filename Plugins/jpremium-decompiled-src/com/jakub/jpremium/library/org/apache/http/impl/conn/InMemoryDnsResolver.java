/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn;

import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.commons.logging.LogFactory;
import com.jakub.jpremium.library.org.apache.http.conn.DnsResolver;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDnsResolver
implements DnsResolver {
    private final Log log = LogFactory.getLog(InMemoryDnsResolver.class);
    private final Map<String, InetAddress[]> dnsMap = new ConcurrentHashMap<String, InetAddress[]>();

    public void add(String string, InetAddress ... inetAddressArray) {
        Args.notNull(string, "Host name");
        Args.notNull(inetAddressArray, "Array of IP addresses");
        this.dnsMap.put(string, inetAddressArray);
    }

    @Override
    public InetAddress[] resolve(String string) {
        Object[] objectArray = this.dnsMap.get(string);
        if (this.log.isInfoEnabled()) {
            this.log.info("Resolving " + string + " to " + Arrays.deepToString(objectArray));
        }
        if (objectArray == null) {
            throw new UnknownHostException(string + " cannot be resolved");
        }
        return objectArray;
    }
}

