package com.anthropic.claude.project.knowledge;

import d54.sp;
import f19.jz;
import h14.dq;
import h14.h3;
import h9.bf;
import h9.c6;
import h9.ct;
import i79.bt;
import k51.c8;
import k61.b8;
import k61.b9;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public static final void B(bt btVar, h3 h3Var, boolean z, boolean z8, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1381185099);
        int iGT = g51.d.GT(bfVar, bVar4, i, g51.d.GQ(bfVar, bVar3, i, g51.d.GM(bfVar, bVar2, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z8, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, h3Var, i, g51.d.F(bfVar, btVar, i, i))))))));
        if (g51.d.JB(bfVar, iGT)) {
            b8 b8VarB = b9.B(bfVar);
            boolean zM = bfVar.M(h3Var.Q());
            Object objBV = bfVar.BV();
            if (zM || objBV == h9.l.B) {
                objBV = h9.j.BH(new c8());
                bfVar.CQ(objBV);
            }
            dq.G(h3Var, null, null, false, false, 0.0f, null, btVar.CJ, null, null, false, new jz(h3Var, btVar, z, z8, bVar, (c6) objBV, bVar2, bVar3, bVar4, b8VarB), bfVar, (iGT >> 3) & 14, 0, 1918);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new sp(btVar, h3Var, z, z8, bVar, bVar2, bVar3, bVar4, i);
        }
    }
}
