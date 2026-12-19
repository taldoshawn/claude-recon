package com.anthropic.claude.code.remote.bottomsheet;

import c70.fl;
import c70.j5;
import c70.k7;
import c70.kb;
import f16.p6;
import f33.tf;
import f33.z2;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends g51.f implements p69.g {
    public final /* synthetic */ p6 CH;
    public final /* synthetic */ g32.j CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p6 p6Var, g32.j jVar) {
        super(1, null);
        this.CH = p6Var;
        this.CJ = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        j5 j5Var = ((CodeRemoteBottomSheetDestination.ModelSelection) this.CJ).JX;
        p6 p6Var = this.CH;
        c68.b1 b1Var = p6Var.L0;
        tf tfVar = p6Var.Z7;
        p6Var.B07.B1();
        if (p6Var.B88()) {
            boolean zB33 = p6Var.B33();
            kb kbVarS6 = p6Var.S6();
            k7 k7VarS5 = p6Var.S5();
            String strX4 = p6Var.X4();
            if (strX4 == null) {
                strX4 = null;
            }
            Boolean boolValueOf = null;
            if (zB33) {
                boolValueOf = Boolean.valueOf(tfVar.B3() != null);
            }
            c68.m.H(b1Var, new fl(kbVarS6, true, k7VarS5, strX4, boolValueOf, j5Var));
            if (zB33) {
                tfVar.B9();
            }
        } else {
            kb kbVarRH = p6Var.RH();
            boolean z = !(p6Var.BM8() instanceof z2);
            k7 k7VarS6 = p6Var.S5();
            String strX5 = p6Var.X4();
            if (strX5 == null) {
                strX5 = null;
            }
            c68.m.H(b1Var, new fl(kbVarRH, z, k7VarS6, strX5, Boolean.valueOf(tfVar.B3() != null), j5Var));
            tfVar.B9();
        }
        return p51.b2.B;
    }
}
