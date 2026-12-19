package f60;

/* JADX INFO: loaded from: classes.dex */
public final class ff implements b9 {
    public final /* synthetic */ fj CF;
    public final /* synthetic */ b9 CG;

    public ff(fj fjVar, b9 b9Var) {
        this.CF = fjVar;
        this.CG = b9Var;
    }

    public final Object B(String str, String str2, f52.c1 c1Var) {
        Object objS = c1Var.CG;
        p51.j.F(objS);
        boolean z = c1Var.CH;
        fj fjVar = this.CF;
        if (!z) {
            fjVar.B2("intent invokeBlockAction", new g59.b2[0]);
            c1Var.CH = true;
            objS = this.CG.S(str, str2, c1Var);
            p59.b bVar = p59.b.CF;
            if (objS == bVar) {
                return bVar;
            }
        }
        if (((String) objS) == null) {
            fjVar.B2("block action not queued", new g59.b2[0]);
        }
        return objS;
    }

    @Override // f60.b9
    public final Object S(String str, String str2, p58.f fVar) {
        return B(str, str2, new f52.c1(this, fVar, (byte) 11));
    }
}
