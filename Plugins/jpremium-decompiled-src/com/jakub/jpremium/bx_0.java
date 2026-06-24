/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.proxy.ProxyServer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.proxy.ProxyServer;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;
import javax.net.ssl.HttpsURLConnection;

/*
 * Renamed from com.jakub.jpremium.bX
 */
public class bx_0 {
    private static final String a = "%%__RESOURCE__%%";
    private static final String b = "%%__USER__%%";
    private static final String c = "%%__NONCE__%%";
    private static final String d = "https://raw.githubusercontent.com/Jakubson/Assets/main/license/jpremium/blocked_users.txt";
    private static final String e = "https://raw.githubusercontent.com/Jakubson/Assets/main/license/jpremium/blocked_nonce.txt";
    private final JPremiumVelocity f;
    private final Logger g;
    private final ProxyServer h;

    public bx_0(JPremiumVelocity jPremiumVelocity) {
        this.f = jPremiumVelocity;
        this.g = jPremiumVelocity.h();
        this.h = jPremiumVelocity.g();
    }

    public boolean a() {
        Set<String> set = this.a(d);
        Set<String> set2 = this.a(e);
        if (set.contains("422128") || set2.contains("1422713306")) {
            this.g.severe("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *");
            this.g.severe("Could not download required dependencies! JPremium will not work!");
            this.g.severe("Please contact with the JPremium author to solve it!");
            this.g.severe("* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *");
            this.h.shutdown();
            return false;
        }
        return true;
    }

    private Set<String> a(String string) {
        String string2;
        URL uRL = new URL(string);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection)uRL.openConnection();
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setUseCaches(false);
        httpsURLConnection.setConnectTimeout(5000);
        httpsURLConnection.setReadTimeout(5000);
        httpsURLConnection.setRequestProperty("User-Agent", "JPremium");
        int n2 = httpsURLConnection.getResponseCode();
        if (n2 != 200) {
            return new HashSet<String>();
        }
        HashSet<String> hashSet = new HashSet<String>();
        InputStream inputStream = httpsURLConnection.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        while ((string2 = bufferedReader.readLine()) != null) {
            hashSet.add(string2);
        }
        return hashSet;
    }
}

