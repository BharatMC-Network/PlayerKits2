/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.bstats.charts;

import com.jakub.jpremium.library.org.bstats.charts.CustomChart;
import com.jakub.jpremium.library.org.bstats.json.JsonObjectBuilder;
import java.util.concurrent.Callable;

public class SimplePie
extends CustomChart {
    private final Callable<String> callable;

    public SimplePie(String string, Callable<String> callable) {
        super(string);
        this.callable = callable;
    }

    @Override
    protected JsonObjectBuilder.JsonObject getChartData() {
        String string = this.callable.call();
        if (string == null || string.isEmpty()) {
            return null;
        }
        return new JsonObjectBuilder().appendField("value", string).build();
    }
}

