package com.anthropic.claude.chat.bottomsheet;

import d54.ss;
import d98.b26;
import d98.dq8;
import d98.mm;
import e00.g6;
import k32.fm;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 implements p69.l {
    public final /* synthetic */ p70.b7 CF;
    public final /* synthetic */ mm CG;
    public final /* synthetic */ fc CH;

    public d1(p70.b7 b7Var, mm mmVar, fc fcVar) {
        this.CF = b7Var;
        this.CG = mmVar;
        this.CH = fcVar;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = ((fm) obj).B;
        j6.w wVar = (j6.w) obj2;
        h9.m mVar = (h9.m) obj3;
        int iIntValue = ((Number) obj4).intValue();
        int iV = g51.d.V(mVar, wVar, iIntValue, g51.d.F(mVar, str, iIntValue, iIntValue));
        boolean zJF = g51.d.JF(mVar, iV);
        p51.b2 b2Var = p51.b2.B;
        if (!zJF) {
            ((h9.bf) mVar).C4();
            return b2Var;
        }
        k61.h hVarBJ = k26.h.BJ(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = ss.R(bfVar);
        }
        k61.cp cpVar = (k61.cp) objBV;
        p70.b7 b7Var = this.CF;
        h9.j.L(bfVar, b2Var, new b26(b7Var, str, hVarBJ, cpVar, (byte) 8));
        boolean zD = g51.r.D(iV, 4);
        Object objBV2 = bfVar.BV();
        if (zD || objBV2 == bsVar) {
            e0.cv cvVar = new e0.cv(this.CH, b7Var, str, (byte) 12);
            objBV2 = this.CG.B47(new g6(cvVar, (byte) 1), new dq8(cvVar, (byte) 12), true);
            bfVar.CQ(objBV2);
        }
        p69.l lVar = (p69.l) objBV2;
        if (lVar == null) {
            bfVar.CD(-592845591);
            bfVar.Z(false);
            return b2Var;
        }
        bfVar.CD(-711860712);
        lVar.invoke(new fm(str), k61.cn.B(wVar, cpVar), bfVar, Integer.valueOf(iV & 14));
        bfVar.Z(false);
        return b2Var;
    }
}
