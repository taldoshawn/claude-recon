package h29;

import d00.dl;

/* JADX INFO: loaded from: classes5.dex */
public final class c4 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ c5 CK;
    public final /* synthetic */ d00.b5 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c4(c5 c5Var, d00.b5 b5Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = c5Var;
        this.CL = b5Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        d00.b5 b5Var = this.CL;
        c5 c5Var = this.CK;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (!this.CJ) {
                    b7 b7Var = c5Var.B;
                    String str = b5Var.B;
                    dl dlVarD = c6.D(b5Var);
                    d00.c6 c6VarD = dlVarD != null ? c5Var.D(dlVarD) : null;
                    this.CJ = true;
                    if (b7.C3(b7Var, str, false, c6VarD, this, 2) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    b7 b7Var2 = c5Var.B;
                    String str2 = b5Var.B;
                    this.CJ = true;
                    Object objBD = b7.BD(b7Var2, b7Var2.BC, str2, bp.CH, null, this, 24);
                    if (objBD != bVar) {
                        objBD = b2Var;
                    }
                    if (objBD == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
        }
    }
}
