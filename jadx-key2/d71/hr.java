package d71;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class hr extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 1;
    public boolean CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(boolean z, j11.cs csVar, boolean z8, boolean z10) {
        super(2, null);
        this.CJ = z;
        this.CM = csVar;
        this.CK = z8;
        this.CL = z10;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p59.b bVar = p59.b.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = this.CL;
        boolean z8 = this.CK;
        Object obj2 = this.CM;
        switch (b) {
            case 0:
                q4 q4Var = (q4) obj2;
                p51.j.F(obj);
                if (this.CJ) {
                    q4Var.C = false;
                    q4Var.B.setValue(Boolean.valueOf(z));
                } else if (z8) {
                    if (!z && q4Var.C) {
                        long j = hw.J;
                        this.CJ = true;
                        if (p90.b9.W(j, this) == bVar) {
                            return bVar;
                        }
                    }
                    q4Var.C = false;
                    q4Var.B.setValue(Boolean.valueOf(z));
                } else {
                    q4Var.C = true;
                }
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (!this.CJ && z8 && z) {
                    d5.dl dlVar = (d5.dl) obj2;
                    int iN = dlVar.H.N();
                    this.CJ = true;
                    if (dlVar.Z(iN, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 2:
                j11.cs csVar = (j11.cs) obj2;
                j11.cb cbVar = csVar.F;
                p51.j.F(obj);
                if (this.CJ) {
                    csVar.H.B.N("__Host-ant_trusted_device");
                }
                if (!z8 || !z) {
                    if (z8) {
                        j11.c2 c2Var = (j11.c2) cbVar;
                        try {
                            c2Var.R().deleteEntry(c2Var.L().C);
                            break;
                        } catch (Throwable unused) {
                        }
                    } else if (z) {
                        ((j11.c2) cbVar).C();
                    } else {
                        ((j11.c2) cbVar).B();
                    }
                }
                return b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = ((p90.bd) obj2).B(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                Map map = (Map) obj;
                if (map == null) {
                    return null;
                }
                j93.bv.C(map, z8, z);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(d5.dl dlVar, boolean z, boolean z8) {
        super(2, null);
        this.CK = z;
        this.CL = z8;
        this.CM = dlVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(p90.bd bdVar, j93.bv bvVar, boolean z, boolean z8) {
        super(2, null);
        this.CM = bdVar;
        this.CK = z;
        this.CL = z8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(boolean z, q4 q4Var, boolean z8) {
        super(2, null);
        this.CK = z;
        this.CM = q4Var;
        this.CL = z8;
    }
}
