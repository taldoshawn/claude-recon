package f94;

import f34.kp;

/* JADX INFO: loaded from: classes5.dex */
public final class bb extends g51.f implements p69.j {
    public byte CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ bc_ CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ long CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(boolean z, bc_ bc_Var, String str, long j) {
        super(2, null);
        this.CJ = z;
        this.CK = bc_Var;
        this.CL = str;
        this.CM = j;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CH != 0) {
            return obj;
        }
        String str = this.CL;
        p59.b bVar = p59.b.CF;
        boolean z = this.CJ;
        bc_ bc_Var = this.CK;
        if (z) {
            this.CH = (byte) 1;
            Object objD7 = bc_Var.D7(str, this);
            if (objD7 != bVar) {
                return objD7;
            }
        } else {
            c72.bb bbVar = bc_Var.CK;
            t tVar = new t(bc_Var, this.CM);
            kp kpVar = new kp(bc_Var, str, (byte) 21);
            this.CH = (byte) 2;
            Object objP = bbVar.P(c72.h.TURN_STOP, c72.bn.SSE, tVar, kpVar, this);
            if (objP != bVar) {
                return objP;
            }
        }
        return bVar;
    }
}
