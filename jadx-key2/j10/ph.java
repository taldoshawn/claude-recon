package j10;

import d71.rd;

/* JADX INFO: loaded from: classes6.dex */
public final class ph implements p93.p {
    public final /* synthetic */ p93.p CF;
    public final /* synthetic */ pk CG;
    public final /* synthetic */ p69.g CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ String CK;

    public ph(p93.p pVar, pk pkVar, p69.g gVar, String str, String str2) {
        this.CF = pVar;
        this.CG = pkVar;
        this.CH = gVar;
        this.CJ = str;
        this.CK = str2;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        return J(qVar, new l7(this, fVar, (byte) 2));
    }

    public final Object J(p93.q qVar, l7 l7Var) {
        p51.j.F(l7Var.CG);
        if (!l7Var.CH) {
            rd rdVar = new rd((Object) qVar, (Object) this.CG, (Object) this.CH, (Object) this.CJ, (Object) this.CK, (byte) 11);
            l7Var.CH = true;
            Object objB = this.CF.B(rdVar, l7Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
