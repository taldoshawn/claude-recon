package com.anthropic.claude.api.mcp.institutions;

import d09.x1;
import p79.v;
import q02.b8;
import q02.b9;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final v B = new v("[0-9]{4}-[0-9]{2}");
    public static final v C = new v("y?(MMMM|MMM)?(EEEE|EEE)?d?");
    public static final c86.v D = new c86.v((byte) 24);
    public static final x1 F = x1.CF;
    public static final c86.v G = new c86.v((byte) 25);

    public static final b9 B(String str, String str2) {
        if (str != null) {
            if (!B.H(str)) {
                str = null;
            }
            if (str != null) {
                try {
                    return b8.B(b9.Companion, str);
                } catch (IllegalArgumentException unused) {
                    C(str2);
                    throw null;
                }
            }
        }
        return null;
    }

    public static final void C(String str) {
        throw new UnreadableTextEntry(str);
    }
}
