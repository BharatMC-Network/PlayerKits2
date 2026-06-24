/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.auth;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.Base64;
import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.commons.logging.LogFactory;
import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.auth.AuthenticationException;
import com.jakub.jpremium.library.org.apache.http.auth.Credentials;
import com.jakub.jpremium.library.org.apache.http.auth.InvalidCredentialsException;
import com.jakub.jpremium.library.org.apache.http.auth.KerberosCredentials;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.impl.auth.AuthSchemeBase;
import com.jakub.jpremium.library.org.apache.http.message.BufferedHeader;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.ietf.jgss.GSSContext;
import org.ietf.jgss.GSSCredential;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.Oid;

public abstract class GGSSchemeBase
extends AuthSchemeBase {
    private final Log log = LogFactory.getLog(this.getClass());
    private final Base64 base64codec = new Base64(0);
    private final boolean stripPort;
    private final boolean useCanonicalHostname;
    private State state;
    private byte[] token;

    GGSSchemeBase(boolean bl2, boolean bl3) {
        this.stripPort = bl2;
        this.useCanonicalHostname = bl3;
        this.state = State.UNINITIATED;
    }

    GGSSchemeBase(boolean bl2) {
        this(bl2, true);
    }

    GGSSchemeBase() {
        this(true, true);
    }

    protected GSSManager getManager() {
        return GSSManager.getInstance();
    }

    protected byte[] generateGSSToken(byte[] byArray, Oid oid, String string) {
        return this.generateGSSToken(byArray, oid, string, null);
    }

    protected byte[] generateGSSToken(byte[] byArray, Oid oid, String string, Credentials credentials) {
        GSSManager gSSManager = this.getManager();
        GSSName gSSName = gSSManager.createName("HTTP@" + string, GSSName.NT_HOSTBASED_SERVICE);
        GSSCredential gSSCredential = credentials instanceof KerberosCredentials ? ((KerberosCredentials)credentials).getGSSCredential() : null;
        GSSContext gSSContext = this.createGSSContext(gSSManager, oid, gSSName, gSSCredential);
        return byArray != null ? gSSContext.initSecContext(byArray, 0, byArray.length) : gSSContext.initSecContext(new byte[0], 0, 0);
    }

    GSSContext createGSSContext(GSSManager gSSManager, Oid oid, GSSName gSSName, GSSCredential gSSCredential) {
        GSSContext gSSContext = gSSManager.createContext(gSSName.canonicalize(oid), oid, gSSCredential, 0);
        gSSContext.requestMutualAuth(true);
        return gSSContext;
    }

    @Deprecated
    protected byte[] generateToken(byte[] byArray, String string) {
        return null;
    }

    protected byte[] generateToken(byte[] byArray, String string, Credentials credentials) {
        return this.generateToken(byArray, string);
    }

    @Override
    public boolean isComplete() {
        return this.state == State.TOKEN_GENERATED || this.state == State.FAILED;
    }

    @Override
    @Deprecated
    public Header authenticate(Credentials credentials, HttpRequest httpRequest) {
        return this.authenticate(credentials, httpRequest, null);
    }

    @Override
    public Header authenticate(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) {
        Args.notNull(httpRequest, "HTTP request");
        switch (this.state) {
            case UNINITIATED: {
                throw new AuthenticationException(this.getSchemeName() + " authentication has not been initiated");
            }
            case FAILED: {
                throw new AuthenticationException(this.getSchemeName() + " authentication has failed");
            }
            case CHALLENGE_RECEIVED: {
                Serializable serializable;
                Object object;
                try {
                    object = (HttpRoute)httpContext.getAttribute("http.route");
                    if (object == null) {
                        throw new AuthenticationException("Connection route is not available");
                    }
                    if (this.isProxy()) {
                        serializable = ((HttpRoute)object).getProxyHost();
                        if (serializable == null) {
                            serializable = ((HttpRoute)object).getTargetHost();
                        }
                    } else {
                        serializable = ((HttpRoute)object).getTargetHost();
                    }
                    String string = ((HttpHost)serializable).getHostName();
                    if (this.useCanonicalHostname) {
                        try {
                            string = this.resolveCanonicalHostname(string);
                        }
                        catch (UnknownHostException unknownHostException) {
                            // empty catch block
                        }
                    }
                    String string2 = this.stripPort ? string : string + ":" + ((HttpHost)serializable).getPort();
                    if (this.log.isDebugEnabled()) {
                        this.log.debug("init " + string2);
                    }
                    this.token = this.generateToken(this.token, string2, credentials);
                    this.state = State.TOKEN_GENERATED;
                }
                catch (GSSException gSSException) {
                    this.state = State.FAILED;
                    if (gSSException.getMajor() == 9 || gSSException.getMajor() == 8) {
                        throw new InvalidCredentialsException(gSSException.getMessage(), gSSException);
                    }
                    if (gSSException.getMajor() == 13) {
                        throw new InvalidCredentialsException(gSSException.getMessage(), gSSException);
                    }
                    if (gSSException.getMajor() == 10 || gSSException.getMajor() == 19 || gSSException.getMajor() == 20) {
                        throw new AuthenticationException(gSSException.getMessage(), gSSException);
                    }
                    throw new AuthenticationException(gSSException.getMessage());
                }
            }
            case TOKEN_GENERATED: {
                Object object = new String(this.base64codec.encode(this.token));
                if (this.log.isDebugEnabled()) {
                    this.log.debug("Sending response '" + (String)object + "' back to the auth server");
                }
                Serializable serializable = new CharArrayBuffer(32);
                if (this.isProxy()) {
                    ((CharArrayBuffer)serializable).append("Proxy-Authorization");
                } else {
                    ((CharArrayBuffer)serializable).append("Authorization");
                }
                ((CharArrayBuffer)serializable).append(": Negotiate ");
                ((CharArrayBuffer)serializable).append((String)object);
                return new BufferedHeader((CharArrayBuffer)serializable);
            }
        }
        throw new IllegalStateException("Illegal state: " + (Object)((Object)this.state));
    }

    @Override
    protected void parseChallenge(CharArrayBuffer charArrayBuffer, int n2, int n3) {
        String string = charArrayBuffer.substringTrimmed(n2, n3);
        if (this.log.isDebugEnabled()) {
            this.log.debug("Received challenge '" + string + "' from the auth server");
        }
        if (this.state == State.UNINITIATED) {
            this.token = Base64.decodeBase64(string.getBytes());
            this.state = State.CHALLENGE_RECEIVED;
        } else {
            this.log.debug("Authentication already attempted");
            this.state = State.FAILED;
        }
    }

    private String resolveCanonicalHostname(String string) {
        InetAddress inetAddress = InetAddress.getByName(string);
        String string2 = inetAddress.getCanonicalHostName();
        if (inetAddress.getHostAddress().contentEquals(string2)) {
            return string;
        }
        return string2;
    }

    static enum State {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        TOKEN_GENERATED,
        FAILED;

    }
}

