package f4;

import m4.dl;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final /* synthetic */ dl B;
    public final /* synthetic */ p90.b8 C;

    public t(dl dlVar, p90.b8 b8Var) {
        this.B = dlVar;
        this.C = b8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object B(g5.b7 b7Var, k2.f fVar, p58.f fVar2) {
        p pVar;
        dl dlVar;
        p90.b8 b8Var;
        if (fVar2 instanceof p) {
            pVar = (p) fVar2;
            int i = pVar.CM;
            if ((i & Integer.MIN_VALUE) != 0) {
                pVar.CM = i - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, fVar2);
            }
        } else {
            pVar = new p(this, fVar2);
        }
        Object obj = pVar.CK;
        int i24 = pVar.CM;
        p51.b2 b2Var = p51.b2.B;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b = 1;
        if (i24 == 0) {
            p51.j.F(obj);
            pVar.CF = fVar;
            dlVar = this.B;
            pVar.CG = dlVar;
            b8Var = this.C;
            pVar.CH = b8Var;
            pVar.CJ = b7Var;
            pVar.CM = 1;
            b7Var.BG();
            p59.b bVar = p59.b.CF;
            if (b2Var == bVar) {
                return bVar;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b7Var = pVar.CJ;
            b8Var = pVar.CH;
            dlVar = pVar.CG;
            fVar = pVar.CF;
            p51.j.F(obj);
        }
        dlVar.C(fVar, b7Var.D() ? new r(b7Var, b8Var, b7Var, objArr2 == true ? 1 : 0) : null, b7Var.G() ? new r(b7Var, b8Var, b7Var, b) : null, b7Var.F() ? new r(b7Var, b8Var, b7Var, (byte) 2) : null, b7Var.H() ? new s(b7Var, b7Var, objArr == true ? 1 : 0) : null, b7Var.C() ? new s(b7Var, b7Var, b) : null);
        return b2Var;
    }
}
