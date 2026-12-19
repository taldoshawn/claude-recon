package com.anthropic.claude.settings.internal;

import android.content.Context;
import g37.j;
import g56.b9;
import h9.bf;
import h9.ct;
import h9.l;
import h9.m;
import i93.cc;
import i94.ch;
import j24.c8;
import j24.cm;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final b B = new b();

    public final void B(InternalSettingsAppScreen.PlatformPage platformPage, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(204516124);
        int iBB = g51.d.BB(bfVar, this, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, platformPage, i, i)));
        if (!g51.d.JF(bfVar, iBB)) {
            bfVar.C4();
        } else if (platformPage instanceof InternalSettingsAppScreen.EndpointSelectionScreen) {
            bfVar.CD(-1028494585);
            j jVar = (j) g17.b.C(j.class, bfVar);
            g37.b bVar2 = g37.b.H;
            bfVar.CD(-1764568037);
            Context applicationContext = ((Context) bfVar.Q(m4.bf.C)).getApplicationContext();
            b9 b9Var = (b9) g17.b.C(b9.class, bfVar);
            boolean zL = bfVar.L(applicationContext) | bfVar.L(b9Var);
            Object objBV = bfVar.BV();
            if (zL || objBV == l.B) {
                objBV = new cm(applicationContext, b9Var, (byte) 23);
                bfVar.CQ(objBV);
            }
            bfVar.Z(false);
            ch.N(jVar, bVar, (p69.b) objBV, null, null, null, null, bfVar, ((iBB << 3) & 896) | 48);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1028485207);
            cc.K(bVar, null, null, bfVar, (iBB >> 3) & 14);
            bfVar.Z(false);
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c8(this, platformPage, bVar, i, (byte) 9);
        }
    }
}
