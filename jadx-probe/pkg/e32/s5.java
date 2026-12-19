package e32;

/* JADX INFO: loaded from: classes.dex */
public final class s5 implements m4.d6 {
    public final /* synthetic */ boolean B;

    public s5(boolean z) {
        this.B = z;
    }

    @Override // m4.d6
    public final void B(m4.d7 d7Var, m4.dd ddVar, p58.f fVar) {
        C(d7Var, ddVar, new js(this, (b00.f) fVar, (byte) 25));
    }

    public final void C(m4.d7 d7Var, m4.dd ddVar, js jsVar) {
        p51.j.F(jsVar.CG);
        if (jsVar.CH) {
            o80.k.N();
            return;
        }
        if (this.B) {
            d7Var = d74.bm.D0(d7Var);
        }
        jsVar.CH = true;
        ddVar.BS(d7Var, jsVar);
    }
}
