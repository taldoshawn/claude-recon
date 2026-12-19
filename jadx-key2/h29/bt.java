package h29;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class bt extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ bv CK;
    public final /* synthetic */ d00.b5 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt(bv bvVar, d00.b5 b5Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = bvVar;
        this.CL = b5Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object objBC;
        b0 b0VarBZ;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        d00.b5 b5Var = this.CL;
        bv bvVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b7 b7Var = bvVar.B;
                String str = b5Var.B;
                this.CJ = true;
                Set set = b7.C5;
                if (b7Var.C0(str) || (b0VarBZ = b7Var.BZ(str)) == null || (objBC = b7Var.BC(b0VarBZ, str, bp.CH, null, true, this)) != bVar) {
                    objBC = b2Var;
                }
                return objBC == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                b7 b7Var2 = bvVar.B;
                String str2 = b5Var.B;
                this.CJ = true;
                return b7.C3(b7Var2, str2, false, null, this, 6) == bVar ? bVar : b2Var;
        }
    }
}
