/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import java.nio.charset.CharacterCodingException;

public class MessageConstraintException
extends CharacterCodingException {
    private static final long serialVersionUID = 6077207720446368695L;
    private final String message;

    public MessageConstraintException(String string) {
        this.message = string;
    }

    @Override
    public String getMessage() {
        return this.message;
    }
}

