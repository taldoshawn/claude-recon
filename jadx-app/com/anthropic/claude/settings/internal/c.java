package com.anthropic.claude.settings.internal;

import g45.t;
import g51.r;
import h9.bf;
import h9.ct;
import h9.l;
import h9.m;
import i36.bj;
import i9.k;
import j20.c8;
import j24.bb;
import j32.x;
import k26.b4;
import l08.j;
import p70.b8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final void B(p69.b bVar, m mVar, int i) {
        j35.d dVar = j35.d.B;
        bf bfVar = (bf) mVar;
        bfVar.CG(1630438734);
        int iH7 = g51.d.H7(bfVar, dVar, i, g51.d.G5(bfVar, bVar, i, i));
        byte b = 24;
        if (g51.d.J6(bfVar, iH7)) {
            p69.b bVar2 = (p69.b) r.C(bfVar, false, new bb((byte) 24));
            String strL = l01.b.L(b8.B(InternalSettingsAppScreen.class));
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = x.CF;
                bfVar.CQ(objBV);
            }
            j jVarBK = k28.b.BK(strL, true, (p69.b) objBV, null, null, bVar2, bfVar);
            bj.V(jVarBK, null, bfVar, 0, 3);
            int i24 = iH7 << 3;
            C(jVarBK, bVar, bfVar, (i24 & 896) | (i24 & 112) | 512);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new t(b, i, bVar);
        }
    }

    public static final void C(j jVar, p69.b bVar, m mVar, int i) {
        j35.d dVar = j35.d.B;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1001185926);
        int iHB = g51.d.HB(bfVar, dVar, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, jVar, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            int i24 = iHB & 14;
            b4.F(jVar, null, g06.x.B(jVar, bfVar, i24 | 384), k.G(-1009250174, new f38.d(jVar, bVar), bfVar), bfVar, i24 | 3072, 2);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c8(jVar, bVar, i);
        }
    }
}
