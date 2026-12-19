package com.anthropic.claude.api.result;

import d27.d;
import d27.x;
import p58.f;
import p69.g;
import p80.h;
import p80.j;
import p80.l;
import p80.m;
import p90.b9;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final long B;

    static {
        h hVar = j.CG;
        B = l.W(30, m.SECONDS);
    }

    public static final boolean B(d dVar) {
        return (dVar instanceof d27.c) && (((d27.c) dVar).B instanceof DeleteUnansweredException);
    }

    public static final Object C(g gVar, g gVar2, f fVar) {
        return b9.T(new x(gVar2, gVar, (byte) 0), fVar);
    }
}
