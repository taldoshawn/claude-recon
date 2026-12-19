package j10;

import j18.cc0;

/* JADX INFO: loaded from: classes6.dex */
public final class kx extends g51.g implements p69.j {
    public p90.cx CJ;
    public boolean CK;
    public final /* synthetic */ long CL;
    public final /* synthetic */ p93.p CM;
    public final /* synthetic */ boolean CN;
    public final /* synthetic */ l6 CP;
    public final /* synthetic */ p90.z JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx(long j, p93.p pVar, boolean z, l6 l6Var, p90.z zVar) {
        super(2, null);
        this.CL = j;
        this.CM = pVar;
        this.CN = z;
        this.CP = l6Var;
        this.JX = zVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        p90.cx cxVarBF;
        p90.b8 b8Var = (p90.b8) this.CH;
        if (this.CK) {
            cxVarBF = this.CJ;
            try {
                p51.j.F(obj);
            } catch (Throwable th) {
                th = th;
                cxVarBF.J(null);
                throw th;
            }
        } else {
            p51.j.F(obj);
            p70.b6 b6Var = new p70.b6();
            b6Var.CF = this.CL;
            p70.b2 b2Var = new p70.b2();
            p90.b0 b0VarC = p90.b9.C();
            cxVarBF = p90.b9.BF(b8Var, null, 0, new d71.gp(this.CM, b6Var, this.CN, b2Var, this.CP, b0VarC), 3);
            try {
                p90.z zVar = this.JX;
                p58.k kVar = this.CG;
                kVar.getClass();
                p99.h hVar = new p99.h(kVar);
                hVar.J(((p90.b0) zVar).BL(), new kt(2, null));
                hVar.J(b0VarC.BL(), new kv(2, null));
                this.CH = null;
                this.CJ = cxVarBF;
                this.CK = true;
                obj = p99.h.F(hVar, this);
                p59.b bVar = p59.b.CF;
                if (obj == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                cxVarBF.J(null);
                throw th;
            }
        }
        cc0.b bVar2 = (cc0.b) obj;
        cxVarBF.J(null);
        return bVar2;
    }
}
