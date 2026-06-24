/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.bstats.charts;

import com.jakub.jpremium.library.org.bstats.charts.CustomChart;
import com.jakub.jpremium.library.org.bstats.json.JsonObjectBuilder;
import java.util.Map;
import java.util.concurrent.Callable;

public class MultiLineChart
extends CustomChart {
    private final Callable<Map<String, Integer>> callable;

    public MultiLineChart(String string, Callable<Map<String, Integer>> callable) {
        super(string);
        this.callable = callable;
    }

    @Override
    protected JsonObjectBuilder.JsonObject getChartData() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        Map<String, Integer> map = this.callable.call();
        if (map == null || map.isEmpty()) {
            return null;
        }
        boolean bl2 = true;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 0) continue;
            bl2 = false;
            jsonObjectBuilder.appendField(entry.getKey(), entry.getValue());
        }
        if (bl2) {
            return null;
        }
        return new JsonObjectBuilder().appendField("values", jsonObjectBuilder.build()).build();
    }
}

