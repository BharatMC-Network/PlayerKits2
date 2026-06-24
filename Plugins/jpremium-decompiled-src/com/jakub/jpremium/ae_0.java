/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ac_0;
import com.jakub.jpremium.ad_0;
import com.jakub.jpremium.af_0;
import com.jakub.jpremium.ag_0;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;

/*
 * Renamed from com.jakub.jpremium.aE
 */
public class ae_0 {
    private static final String a = "https://repo.maven.apache.org/maven2/";
    private final Logger b;
    private final Path c;
    private final Path d;
    private final af_0 e;
    private final MessageDigest f;
    private ad_0 g;
    private final Map<Set<ac_0>, ag_0> h = new ConcurrentHashMap<Set<ac_0>, ag_0>();

    public ae_0(Path path, Logger logger, af_0 af_02) {
        this.b = logger;
        this.c = path.resolve("libs");
        this.d = path.resolve("libs").resolve("relocated");
        this.e = af_02;
        this.f = MessageDigest.getInstance("SHA-256");
        Files.createDirectories(this.d, new FileAttribute[0]);
    }

    public void a() {
        this.g = new ad_0(this);
    }

    public ag_0 a(Set<ac_0> set) {
        ag_0 ag_02 = this.h.get(set);
        if (ag_02 != null) {
            return ag_02;
        }
        ArrayList<URL> arrayList = new ArrayList<URL>();
        for (ac_0 ac_02 : set) {
            arrayList.add(this.a(ac_02).toUri().toURL());
        }
        ag_02 = new ag_0((URL[])arrayList.toArray(URL[]::new));
        this.h.put(set, ag_02);
        return ag_02;
    }

    public void b(Set<ac_0> set) {
        for (ac_0 ac_02 : set) {
            Path path = this.a(ac_02);
            this.e.a(path);
        }
    }

    private Path a(ac_0 ac_02) {
        Path path = this.c.resolve(ac_02.a());
        if (Files.notExists(path, new LinkOption[0])) {
            this.b.info("Downloading: {}", (Object)ac_02.a());
            URL uRL = new URL(a + ac_02.b());
            URLConnection uRLConnection = uRL.openConnection();
            uRLConnection.setConnectTimeout(5000);
            uRLConnection.setReadTimeout(5000);
            try (InputStream inputStream = uRL.openStream();){
                byte[] byArray = inputStream.readAllBytes();
                byte[] byArray2 = this.f.digest(byArray);
                if (!Arrays.equals(byArray2, ac_02.d())) {
                    throw new IOException("Invalid checksum for " + ac_02.a() + " Expected: %s, Actual: %s".formatted(Base64.getEncoder().encodeToString(ac_02.d()), Base64.getEncoder().encodeToString(byArray2)));
                }
                Files.write(path, byArray, new OpenOption[0]);
            }
            this.b.info("Downloaded: {}", (Object)ac_02.a());
        }
        return this.b(ac_02);
    }

    private Path b(ac_0 ac_02) {
        Path path = this.c.resolve(ac_02.a());
        Path path2 = this.d.resolve(ac_02.a());
        if (ac_02.c().isEmpty()) {
            return path;
        }
        if (Files.notExists(path2, new LinkOption[0])) {
            this.b.info("Relocating: {}", (Object)ac_02.a());
            this.g.a(path, path2, ac_02.c());
            this.b.info("Relocated: {}", (Object)ac_02.a());
        }
        return path2;
    }

    public void b() {
        for (ag_0 ag_02 : this.h.values()) {
            try {
                ag_02.close();
            }
            catch (IOException iOException) {
                this.b.error("An error occurred during closing an isolated class loader!", (Throwable)iOException);
            }
        }
    }
}

