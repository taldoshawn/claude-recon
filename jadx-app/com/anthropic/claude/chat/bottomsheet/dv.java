package com.anthropic.claude.chat.bottomsheet;

import d98.dh2;
import d98.gc;
import d98.mm;
import d98.qg;
import e92.jx;

/* JADX INFO: loaded from: classes3.dex */
public final class dv extends g51.f implements p69.g {
    public boolean CH;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.ViewAllOutputs CJ;
    public final /* synthetic */ mm CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(ChatScreenModalBottomSheetDestination.ViewAllOutputs viewAllOutputs, mm mmVar) {
        super(1, null);
        this.CJ = viewAllOutputs;
        this.CK = mmVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        p51.b2 b2Var = p51.b2.B;
        ChatScreenModalBottomSheetDestination.ViewAllOutputs viewAllOutputs = this.CJ;
        mm mmVar = this.CK;
        if (!z) {
            if (viewAllOutputs.C != null) {
                return b2Var;
            }
            p93.cg cgVarBX = h9.j.BX(new qg(mmVar, (byte) 27));
            dh2 dh2Var = new dh2((byte) 6, 2, null);
            this.CH = true;
            Object objB7 = p93.v.B7(cgVarBX, dh2Var, this);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        e64.w wVar = mmVar.R6;
        jx jxVar = mmVar.BB3;
        int size = wVar.L().size();
        int i = viewAllOutputs.B ? 4 : 2;
        int iOrdinal = ((gc) mmVar.VW.getValue()).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            jxVar.C(3, i, size);
            return b2Var;
        }
        jxVar.C(2, i, size);
        int iB = ((p52.b) ((p83.f) mmVar.B08.getValue())).B();
        int iB2 = ((p52.b) ((p83.f) mmVar.B09.getValue())).B();
        c68.b1 b1Var = jxVar.C;
        c09.b6 b6Var = jxVar.B;
        c68.m.H(b1Var, new c70.d0(iB, size, b6Var.M(), b6Var.R(), Boolean.valueOf(((e92.bk) b6Var.CH).B()), iB2));
        return b2Var;
    }
}
