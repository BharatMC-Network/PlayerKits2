/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.bstats.charts;

import com.jakub.jpremium.library.org.bstats.charts.CustomChart;
import com.jakub.jpremium.library.org.bstats.json.JsonObjectBuilder;
import java.util.concurrent.Callable;

public class SingleLineChart
extends CustomChart {
    private final Callable<Integer> callable;

    public SingleLineChart(String string, Callable<Integer> callable) {
        super(string);
        this.callable = callable;
    }

    @Override
    protected JsonObjectBuilder.JsonObject getChartData() {
        int n2 = this.callable.call();
        if (n2 == 0) {
            return null;
        }
        return new JsonObjectBuilder().appendField("value", n2).build();
    }
}

