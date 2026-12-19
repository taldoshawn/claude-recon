package j82;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class cc extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 1;
    public boolean CJ;
    public final /* synthetic */ c9 CK;
    public final /* synthetic */ cj CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(c9 c9Var, cj cjVar) {
        super(2, null);
        this.CK = c9Var;
        this.CL = cjVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d A[PHI: r7
      0x001d: PHI (r7v1 java.lang.Object) = (r7v0 java.lang.Object), (r7v3 java.lang.Object) binds: [B:5:0x0013, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        cj cjVar = this.CL;
        Object obj2 = p59.b.CF;
        c9 c9Var = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                Set set = cj.B3;
                return cjVar.T(c9Var, new j08.r(cjVar, this, (byte) 11)) == obj2 ? obj2 : b2Var;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    obj2 = b2Var;
                    if (((Boolean) obj).booleanValue()) {
                        i81.d dVar = new i81.d(c9Var, (byte) 27);
                        Set set2 = cj.B3;
                        cjVar.D(dVar);
                    }
                } else {
                    this.CJ = true;
                    obj = c9Var.L(this);
                    if (obj != obj2) {
                        obj2 = b2Var;
                        if (((Boolean) obj).booleanValue()) {
                            i81.d dVar2 = new i81.d(c9Var, (byte) 27);
                            Set set3 = cj.B3;
                            cjVar.D(dVar2);
                        }
                    }
                }
                return obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(cj cjVar, c9 c9Var) {
        super(2, null);
        this.CL = cjVar;
        this.CK = c9Var;
    }
}
