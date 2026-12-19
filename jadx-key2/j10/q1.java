package j10;

import j18.dc4;
import j18.dd8;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public final /* synthetic */ q2 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(q2 q2Var, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = q2Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        q2 q2Var = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                dd8 dd8Var = (dd8) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var;
                }
                p92.b0 b0Var = q2Var.B;
                this.CH = null;
                this.CK = true;
                return ((p92.z) b0Var).CK.N(dd8Var, this) == bVar ? bVar : b2Var;
            case 1:
                dd8 dd8Var2 = (dd8) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var;
                }
                p92.b0 b0Var2 = q2Var.B;
                this.CH = null;
                this.CK = true;
                return ((p92.z) b0Var2).CK.N(dd8Var2, this) == bVar ? bVar : b2Var;
            default:
                dc4 dc4Var = (dc4) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var;
                }
                p92.b0 b0Var3 = q2Var.B;
                this.CH = null;
                this.CK = true;
                return ((p92.z) b0Var3).CK.N(dc4Var, this) == bVar ? bVar : b2Var;
        }
    }
}
