package f4;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cr {
    public boolean D;
    public Object G;
    public Object H;
    public Object J;
    public Object K;
    public Object L;
    public Object M;
    public Object N;
    public Object P;
    public int C = Integer.MAX_VALUE;
    public boolean B = true;
    public boolean F = true;

    public cr(List list, n4.l lVar, n4.bs bsVar, n8.n nVar, o1.c cVar, o6.d dVar, boolean z) {
        this.G = lVar;
        this.H = bsVar;
        this.D = z;
        this.J = dVar;
        this.K = nVar;
        this.L = cVar;
        this.M = list;
    }

    public void B(o6.r rVar) {
        b64.q qVar = (b64.q) this.N;
        if (qVar == null || rVar != ((o6.r) this.P) || qVar.C()) {
            this.P = rVar;
            n4.l lVar = (n4.l) this.G;
            n4.bs bsVarN = n4.bg.N((n4.bs) this.H, rVar);
            o6.d dVar = (o6.d) this.J;
            qVar = new b64.q((List) this.M, lVar, bsVarN, (n8.n) this.K, (o1.c) this.L, dVar, this.D);
        }
        this.N = qVar;
    }
}
