package com.anthropic.claude.mcpapps;

import e8.l;
import p52.v;
import p53.d;

/* JADX INFO: loaded from: classes5.dex */
public final class McpAppException extends RuntimeException {
    public final String CF;
    public final Integer CG;

    public McpAppException(Integer num, String str, Throwable th) {
        super(str.concat(num != null ? l.P(num.intValue(), " (", ")") : ""), th);
        this.CF = str;
        this.CG = num;
    }

    public final d B() {
        d dVarP = v.P();
        dVarP.add("{{ default }}");
        dVarP.add(this.CF);
        Integer num = this.CG;
        if (num != null) {
            dVarP.add(String.valueOf(num.intValue()));
        }
        return v.J(dVarP);
    }

    public /* synthetic */ McpAppException(Integer num, String str) {
        this(num, str, null);
    }
}
