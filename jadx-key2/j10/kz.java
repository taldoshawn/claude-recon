package j10;

import j18.dd8;

/* JADX INFO: loaded from: classes5.dex */
public final class kz implements p93.q {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ p92.k CG;

    public kz(p92.k kVar) {
        this.CG = kVar;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        p92.k kVar = this.CG;
        switch (b) {
            case 0:
                Object objN = kVar.N((dd8) obj, fVar);
                return objN == bVar ? objN : b2Var;
            default:
                Object objN2 = kVar.N(obj, fVar);
                return objN2 == bVar ? objN2 : b2Var;
        }
    }

    public kz(p93.q qVar, p92.k kVar) {
        this.CG = kVar;
    }
}
