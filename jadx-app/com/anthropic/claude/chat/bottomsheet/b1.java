package com.anthropic.claude.chat.bottomsheet;

import d98.bg6;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 implements p69.b {
    public final /* synthetic */ ChatScreenArtifactSheetDestination.ViewArtifact CF;
    public final /* synthetic */ bg6 CG;

    public b1(ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact, bg6 bg6Var) {
        this.CF = viewArtifact;
        this.CG = bg6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        String str;
        String strB38;
        d77.m mVar = this.CF.B;
        d77.m.b bVar = mVar instanceof d77.m.b ? (d77.m.b) mVar : null;
        String str2 = null;
        if (bVar != null && (str = bVar.J) != null) {
            d73.h hVarF = bVar.F();
            d73.b4 b4Var = hVarF instanceof d73.b4 ? (d73.b4) hVarF : null;
            if (b4Var != null) {
                strB38 = b4Var.B();
            } else {
                d77.d2 d2VarD = bVar.D();
                strB38 = null;
                if (d2VarD != null) {
                    strB38 = d2VarD.B38();
                }
            }
            String str3 = null;
            if (strB38 != null) {
                k32.cp cpVar = new k32.cp(strB38);
                String str4 = cpVar.B;
                String strC7 = this.CG.D.LC.C7(str);
                if (strC7 != null ? p70.q.H(str4, strC7) : false) {
                    cpVar = null;
                }
                if (cpVar != null) {
                    str3 = cpVar.B;
                }
            }
            k32.cp cpVar2 = str3 != null ? new k32.cp(str3) : null;
            if (cpVar2 != null) {
                str2 = cpVar2.B;
            }
        }
        if (str2 != null) {
            return new k32.cp(str2);
        }
        return null;
    }
}
