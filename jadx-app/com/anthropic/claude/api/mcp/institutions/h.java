package com.anthropic.claude.api.mcp.institutions;

import c86.v;
import d09.xc;
import java.util.List;
import p52.b2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h extends d09.b {
    public final String H;
    public final p69.g J;

    public h(String str, p69.g gVar) {
        super(str, xc.B);
        this.H = str;
        this.J = gVar;
    }

    @Override // d09.b, c92.n
    public final void C(Exception exc, String str) {
        c92.h hVar = c92.k.B;
        c92.j jVar = c92.j.CJ;
        String str2 = this.H;
        UnreadableTextEntry unreadableTextEntry = exc instanceof UnreadableTextEntry ? (UnreadableTextEntry) exc : null;
        c92.k.B(jVar, str2, "UnreadableTextEntry(" + (unreadableTextEntry != null ? unreadableTextEntry.CF : "json_type") + ")");
    }

    @Override // d09.b, c92.n, q09.c
    public final Object deserialize(q12.f fVar) {
        List list;
        String str = this.H;
        try {
            list = (List) super.deserialize(fVar);
        } catch (StackOverflowError unused) {
            C(new UnreadableTextEntry("depth"), str);
            list = null;
        }
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            return null;
        }
        if (list.size() > 1000) {
            C(new UnreadableTextEntry("entries"), str);
            return null;
        }
        if (((Boolean) this.J.invoke(b2.C9(list, "", null, null, new v((byte) 26), 30))).booleanValue()) {
            return list;
        }
        C(new UnreadableTextEntry("words"), str);
        return null;
    }
}
