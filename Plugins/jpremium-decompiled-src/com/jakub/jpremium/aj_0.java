/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.al_0;
import com.jakub.jpremium.ao_0;
import com.jakub.jpremium.ap_0;
import com.jakub.jpremium.ar_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/*
 * Renamed from com.jakub.jpremium.aJ
 */
public class aj_0
implements ak_0 {
    private static final String a = "SELECT * FROM user_profiles WHERE uniqueId = ?";
    private static final String b = "SELECT * FROM user_profiles WHERE premiumId = ?";
    private static final String c = "SELECT * FROM user_profiles WHERE lastNickname = ?";
    private static final String d = "SELECT * FROM user_profiles WHERE lastAddress = ? OR firstAddress = ?";
    private static final String e = "DELETE FROM user_profiles WHERE uniqueId = ?";
    private static final String f = "INSERT INTO user_profiles (lastNickname, mailAddress, hashedPassword, verificationToken, lastServer, lastAddress, firstAddress, sessionExpire, lastSeen, firstSeen, premiumId, uniqueId) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String g = "UPDATE user_profiles SET lastNickname = ?, mailAddress = ?, hashedPassword = ?, verificationToken = ?, lastServer = ?, lastAddress = ?, firstAddress = ?, sessionExpire = ?, lastSeen = ?, firstSeen = ?, premiumId = ? WHERE uniqueId = ?";
    private static final Map<Class<?>, String> h = Map.of(ar_0.class, "CREATE TABLE IF NOT EXISTS user_profiles(uniqueId TEXT NOT NULL, premiumId TEXT, lastNickname TEXT COLLATE NOCASE, hashedPassword TEXT, verificationToken TEXT, mailAddress TEXT, sessionExpire DATETIME, lastServer TEXT, lastAddress TEXT, lastSeen DATETIME, firstAddress TEXT, firstSeen DATETIME, PRIMARY KEY (uniqueId), UNIQUE (premiumId), UNIQUE(lastNickname));", ap_0.class, "CREATE TABLE IF NOT EXISTS user_profiles(uniqueId VARCHAR(32) NOT NULL, premiumId VARCHAR(32), lastNickname VARCHAR(16), hashedPassword VARCHAR(256), verificationToken VARCHAR(32), mailAddress VARCHAR(128), sessionExpire TIMESTAMP NULL DEFAULT NULL, lastServer VARCHAR(32), lastAddress VARCHAR(40), lastSeen TIMESTAMP NULL DEFAULT NULL, firstAddress VARCHAR(40), firstSeen TIMESTAMP NULL DEFAULT NULL, PRIMARY KEY (uniqueId), UNIQUE (premiumId), UNIQUE(lastNickname))", ao_0.class, "CREATE TABLE IF NOT EXISTS user_profiles(uniqueId VARCHAR(32) NOT NULL, premiumId VARCHAR(32), lastNickname VARCHAR(16), hashedPassword VARCHAR(256), verificationToken VARCHAR(32), mailAddress VARCHAR(128), sessionExpire TIMESTAMP NULL DEFAULT NULL, lastServer VARCHAR(32), lastAddress VARCHAR(40), lastSeen TIMESTAMP NULL DEFAULT NULL, firstAddress VARCHAR(40), firstSeen TIMESTAMP NULL DEFAULT NULL, PRIMARY KEY (uniqueId), UNIQUE (premiumId), UNIQUE(lastNickname))");
    private final al_0 i;

    public aj_0(al_0 al_02) {
        this.i = Objects.requireNonNull(al_02, "connectionFactory");
    }

    @Override
    public Optional<at_0> a(UUID uUID) {
        return this.a(a, az.b(uUID));
    }

    @Override
    public Optional<at_0> b(UUID uUID) {
        return this.a(b, az.b(uUID));
    }

    @Override
    public Optional<at_0> a(String string) {
        return this.a(c, string);
    }

    /*
     * Exception decompiling
     */
    private Optional<at_0> a(String var1_1, String var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 5 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private at_0 a(ResultSet resultSet) {
        at_0 at_02 = new at_0();
        at_02.a(az.c(resultSet.getString("uniqueId")));
        at_02.b(az.c(resultSet.getString("premiumId")));
        at_02.a(resultSet.getString("lastNickname"));
        at_02.b(resultSet.getString("mailAddress"));
        at_02.c(resultSet.getString("hashedPassword"));
        at_02.d(resultSet.getString("verificationToken"));
        at_02.a(az.b(resultSet.getTimestamp("sessionExpire")));
        at_02.e(resultSet.getString("lastServer"));
        at_02.f(resultSet.getString("lastAddress"));
        at_02.b(az.b(resultSet.getTimestamp("lastSeen")));
        at_02.g(resultSet.getString("firstAddress"));
        at_02.c(az.b(resultSet.getTimestamp("firstSeen")));
        return at_02;
    }

    /*
     * Exception decompiling
     */
    @Override
    public Collection<at_0> b(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public void a(at_0 at_02) {
        this.a(f, at_02);
    }

    @Override
    public void b(at_0 at_02) {
        this.a(g, at_02);
    }

    private void a(String string, at_0 at_02) {
        try (Connection connection = this.i.c();
             PreparedStatement preparedStatement = connection.prepareStatement(string);){
            preparedStatement.setString(1, at_02.getLastNickname());
            preparedStatement.setString(2, at_02.getEmailAddress());
            preparedStatement.setString(3, at_02.getHashedPassword());
            preparedStatement.setString(4, at_02.getVerificationToken());
            preparedStatement.setString(5, at_02.getLastServer());
            preparedStatement.setString(6, at_02.getLastAddress());
            preparedStatement.setString(7, at_02.getFirstAddress());
            preparedStatement.setTimestamp(8, az.b(at_02.getSessionExpires()));
            preparedStatement.setTimestamp(9, az.b(at_02.getLastSeen()));
            preparedStatement.setTimestamp(10, az.b(at_02.getFirstSeen()));
            preparedStatement.setString(11, az.b(at_02.getPremiumId()));
            preparedStatement.setString(12, az.b(at_02.getUniqueId()));
            preparedStatement.executeUpdate();
        }
        catch (SQLException sQLException) {
            throw new RuntimeException(sQLException);
        }
    }

    @Override
    public void c(at_0 at_02) {
        try (Connection connection = this.i.c();
             PreparedStatement preparedStatement = connection.prepareStatement(e);){
            preparedStatement.setString(1, az.b(at_02.getUniqueId()));
            preparedStatement.executeUpdate();
        }
        catch (SQLException sQLException) {
            throw new RuntimeException(sQLException);
        }
    }

    @Override
    public void a() {
        try {
            this.i.a();
            try (Connection connection = this.i.c();
                 Statement statement = connection.createStatement();){
                statement.executeUpdate(h.get(this.i.getClass()));
            }
        }
        catch (SQLException sQLException) {
            throw new RuntimeException(sQLException);
        }
    }

    @Override
    public void b() {
        try {
            this.i.b();
        }
        catch (SQLException sQLException) {
            throw new RuntimeException(sQLException);
        }
    }
}

