package f94;

import f34.m9;
import f44.q2;

/* JADX INFO: loaded from: classes5.dex */
public final class b7 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ bc_ CK;
    public final /* synthetic */ c7 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b7(bc_ bc_Var, c7 c7Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = bc_Var;
        this.CL = c7Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        c7 c7Var = this.CL;
        p59.b bVar = p59.b.CF;
        bc_ bc_Var = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return bc_Var.CP((cd) c7Var, new m9(bc_Var, this, (byte) 26)) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (!this.CJ) {
                    b04.f fVar = bc_Var.KP;
                    this.CJ = true;
                    if (((m06.d) fVar.CF).B0(this) == bVar) {
                        return bVar;
                    }
                }
                bg bgVar = ((bh) c7Var).B;
                bc_Var.KN.C(new q2(true, (Object) bgVar, (Object) bgVar.B, (byte) 4));
                return b2Var;
        }
    }
}
