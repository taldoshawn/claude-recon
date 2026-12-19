package com.anthropic.claude.project.details;

import h9.bf;
import h9.ct;
import h9.m;
import i50.cb;
import i75.c1;
import i9.k;
import k26.b4;
import l08.j;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final void B(c1 c1Var, String str, j jVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1713716375);
        int iHB = g51.d.HB(bfVar, jVar, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, c1Var, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            b4.F(jVar, null, null, k.G(919677776, new cb(jVar, c1Var, str, (byte) 6), bfVar), bfVar, ((iHB >> 6) & 14) | 3072, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i63.c(c1Var, str, jVar, i, (byte) 8);
        }
    }
}
