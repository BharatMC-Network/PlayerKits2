/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Savepoint;
import java.sql.ShardingKey;
import java.sql.Statement;
import java.sql.Struct;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executor;

/*
 * Renamed from com.jakub.jpremium.aU
 */
public class au_0
implements Connection {
    private final Connection a;

    public au_0(Connection connection) {
        this.a = connection;
    }

    @Override
    public Statement createStatement() {
        return this.a.createStatement();
    }

    @Override
    public PreparedStatement prepareStatement(String string) {
        return this.a.prepareStatement(string);
    }

    @Override
    public CallableStatement prepareCall(String string) {
        return this.a.prepareCall(string);
    }

    @Override
    public String nativeSQL(String string) {
        return this.a.nativeSQL(string);
    }

    @Override
    public void setAutoCommit(boolean bl2) {
        this.a.setAutoCommit(bl2);
    }

    @Override
    public boolean getAutoCommit() {
        return this.a.getAutoCommit();
    }

    @Override
    public void commit() {
        this.a.commit();
    }

    @Override
    public void rollback() {
        this.a.rollback();
    }

    @Override
    public void close() {
    }

    @Override
    public boolean isClosed() {
        return this.a.isClosed();
    }

    @Override
    public DatabaseMetaData getMetaData() {
        return this.a.getMetaData();
    }

    @Override
    public void setReadOnly(boolean bl2) {
        this.a.setReadOnly(bl2);
    }

    @Override
    public boolean isReadOnly() {
        return this.a.isReadOnly();
    }

    @Override
    public void setCatalog(String string) {
        this.a.setCatalog(string);
    }

    @Override
    public String getCatalog() {
        return this.a.getCatalog();
    }

    @Override
    public void setTransactionIsolation(int n2) {
        this.a.setTransactionIsolation(n2);
    }

    @Override
    public int getTransactionIsolation() {
        return this.a.getTransactionIsolation();
    }

    @Override
    public SQLWarning getWarnings() {
        return this.a.getWarnings();
    }

    @Override
    public void clearWarnings() {
        this.a.clearWarnings();
    }

    @Override
    public Statement createStatement(int n2, int n3) {
        return this.a.createStatement(n2, n3);
    }

    @Override
    public PreparedStatement prepareStatement(String string, int n2, int n3) {
        return this.a.prepareStatement(string, n2, n3);
    }

    @Override
    public CallableStatement prepareCall(String string, int n2, int n3) {
        return this.a.prepareCall(string, n2, n3);
    }

    @Override
    public Map<String, Class<?>> getTypeMap() {
        return this.a.getTypeMap();
    }

    @Override
    public void setTypeMap(Map<String, Class<?>> map) {
        this.a.setTypeMap(map);
    }

    @Override
    public void setHoldability(int n2) {
        this.a.setHoldability(n2);
    }

    @Override
    public int getHoldability() {
        return this.a.getHoldability();
    }

    @Override
    public Savepoint setSavepoint() {
        return this.a.setSavepoint();
    }

    @Override
    public Savepoint setSavepoint(String string) {
        return this.a.setSavepoint(string);
    }

    @Override
    public void rollback(Savepoint savepoint) {
        this.a.rollback(savepoint);
    }

    @Override
    public void releaseSavepoint(Savepoint savepoint) {
        this.a.releaseSavepoint(savepoint);
    }

    @Override
    public Statement createStatement(int n2, int n3, int n4) {
        return this.a.createStatement(n2, n3, n4);
    }

    @Override
    public PreparedStatement prepareStatement(String string, int n2, int n3, int n4) {
        return this.a.prepareStatement(string, n2, n3, n4);
    }

    @Override
    public CallableStatement prepareCall(String string, int n2, int n3, int n4) {
        return this.a.prepareCall(string, n2, n3, n4);
    }

    @Override
    public PreparedStatement prepareStatement(String string, int n2) {
        return this.a.prepareStatement(string, n2);
    }

    @Override
    public PreparedStatement prepareStatement(String string, int[] nArray) {
        return this.a.prepareStatement(string, nArray);
    }

    @Override
    public PreparedStatement prepareStatement(String string, String[] stringArray) {
        return this.a.prepareStatement(string, stringArray);
    }

    @Override
    public Clob createClob() {
        return this.a.createClob();
    }

    @Override
    public Blob createBlob() {
        return this.a.createBlob();
    }

    @Override
    public NClob createNClob() {
        return this.a.createNClob();
    }

    @Override
    public SQLXML createSQLXML() {
        return this.a.createSQLXML();
    }

    @Override
    public boolean isValid(int n2) {
        return this.a.isValid(n2);
    }

    @Override
    public void setClientInfo(String string, String string2) {
        this.a.setClientInfo(string, string2);
    }

    @Override
    public void setClientInfo(Properties properties) {
        this.a.setClientInfo(properties);
    }

    @Override
    public String getClientInfo(String string) {
        return this.a.getClientInfo(string);
    }

    @Override
    public Properties getClientInfo() {
        return this.a.getClientInfo();
    }

    @Override
    public Array createArrayOf(String string, Object[] objectArray) {
        return this.a.createArrayOf(string, objectArray);
    }

    @Override
    public Struct createStruct(String string, Object[] objectArray) {
        return this.a.createStruct(string, objectArray);
    }

    @Override
    public void setSchema(String string) {
        this.a.setSchema(string);
    }

    @Override
    public String getSchema() {
        return this.a.getSchema();
    }

    @Override
    public void abort(Executor executor) {
        this.a.abort(executor);
    }

    @Override
    public void setNetworkTimeout(Executor executor, int n2) {
        this.a.setNetworkTimeout(executor, n2);
    }

    @Override
    public int getNetworkTimeout() {
        return this.a.getNetworkTimeout();
    }

    @Override
    public void beginRequest() {
        this.a.beginRequest();
    }

    @Override
    public void endRequest() {
        this.a.endRequest();
    }

    @Override
    public boolean setShardingKeyIfValid(ShardingKey shardingKey, ShardingKey shardingKey2, int n2) {
        return this.a.setShardingKeyIfValid(shardingKey, shardingKey2, n2);
    }

    @Override
    public boolean setShardingKeyIfValid(ShardingKey shardingKey, int n2) {
        return this.a.setShardingKeyIfValid(shardingKey, n2);
    }

    @Override
    public void setShardingKey(ShardingKey shardingKey, ShardingKey shardingKey2) {
        this.a.setShardingKey(shardingKey, shardingKey2);
    }

    @Override
    public void setShardingKey(ShardingKey shardingKey) {
        this.a.setShardingKey(shardingKey);
    }

    @Override
    public <T> T unwrap(Class<T> clazz) {
        return this.a.unwrap(clazz);
    }

    @Override
    public boolean isWrapperFor(Class<?> clazz) {
        return this.a.isWrapperFor(clazz);
    }

    public void a() {
        this.a.close();
    }
}

