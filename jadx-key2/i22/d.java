package i22;

import q13.cm;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements p69.g {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ k CG;
    public final /* synthetic */ n CH;
    public final /* synthetic */ g51.n CJ;

    public /* synthetic */ d(b6.bq bqVar, k kVar, n nVar, g51.n nVar2) {
        this.CG = kVar;
        this.CH = nVar;
        this.CJ = nVar2;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        g51.n nVar = this.CJ;
        n nVar2 = this.CH;
        k kVar = this.CG;
        bl blVar = (bl) obj;
        switch (b) {
            case 0:
                return new p51.k(kVar.B(nVar2, blVar, nVar), h05.b.BS(blVar));
            default:
                cm cmVar = k.J;
                return kVar.B(nVar2, blVar, nVar);
        }
    }

    public /* synthetic */ d(k kVar, n nVar, g51.n nVar2) {
        this.CG = kVar;
        this.CH = nVar;
        this.CJ = nVar2;
    }
}
