package com.anthropic.claude.chat.share;

import d89.bt;
import e19.cd;
import e52.cn;
import e86.d8;
import g51.r;
import h9.bf;
import h9.ct;
import h9.l;
import h9.m;
import k26.b4;
import m4.cg;
import m4.cm;
import p90.b8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {
    public static final void B(l08.j jVar, d8 d8Var, p69.j jVar2, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1168690037);
        int iGB = g51.d.GB(bfVar, jVar2, i, g51.d.V(bfVar, d8Var, i, g51.d.H4(bfVar, jVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            cg cgVar = (cg) bfVar.Q(cm.F);
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            b8 b8Var = (b8) objBV;
            b4.F(jVar, null, null, i9.k.G(-2138596864, new bt((Object) d8Var, (Object) jVar, r.C(bfVar, bfVar.N(b8Var) | bfVar.N(cgVar) | r.D(iGB, 32), new e80.g(b8Var, cgVar, d8Var, (byte) 12)), (Object) jVar2, (byte) 10), bfVar), bfVar, (iGB & 14) | 3072, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((Object) jVar, (Object) d8Var, (Object) jVar2, i, (byte) 27);
        }
    }

    public static final void C(l08.j jVar) {
        jVar.H(new e86.ct((byte) 19), new cd(new SharedChatModalBottomSheetDestination[]{SharedChatModalBottomSheetDestination.Closed.INSTANCE}, (byte) 10));
    }
}
