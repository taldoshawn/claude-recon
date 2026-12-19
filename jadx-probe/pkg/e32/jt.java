package e32;

/* JADX INFO: loaded from: classes.dex */
public final class jt implements p93.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k58.bd CG;
    public final /* synthetic */ k0 CH;

    public /* synthetic */ jt(k58.bd bdVar, k0 k0Var, byte b) {
        this.CF = b;
        this.CG = bdVar;
        this.CH = k0Var;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        switch (this.CF) {
            case 0:
                return J(qVar, new js(this, fVar, (byte) 0));
            default:
                return K(qVar, new js(this, fVar, (byte) 23));
        }
    }

    public Object J(p93.q qVar, js jsVar) {
        p51.j.F(jsVar.CG);
        if (!jsVar.CH) {
            f8 f8Var = new f8(qVar, this.CH, (byte) 2);
            jsVar.CH = true;
            Object objB = this.CG.B(f8Var, jsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public Object K(p93.q qVar, js jsVar) {
        p51.j.F(jsVar.CG);
        if (!jsVar.CH) {
            f8 f8Var = new f8(qVar, this.CH, (byte) 4);
            jsVar.CH = true;
            Object objB = this.CG.B(f8Var, jsVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
