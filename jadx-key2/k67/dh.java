package k67;

/* JADX INFO: loaded from: classes2.dex */
public final class dh {
    public final p51.h B;
    public final h9.c6 C;
    public final d3.g D = d3.h.B(0.01f);

    public dh(h9.c6 c6Var, p69.b bVar) {
        this.B = p51.j.C(3, bVar);
        this.C = c6Var;
    }

    public final Object B(k47.dj djVar) {
        p51.j.F(djVar.CG);
        if (!djVar.CH) {
            this.C.setValue(Boolean.TRUE);
            p51.h hVar = this.B;
            if (hVar.C() && ((Boolean) hVar.getValue()).booleanValue()) {
                Float f = new Float(1.0f);
                d3.d9 d9Var = dl.C;
                djVar.CH = true;
                Object objC = d3.g.C(this.D, f, d9Var, null, null, djVar, 12);
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public final boolean C() {
        return ((Boolean) this.C.getValue()).booleanValue() || !((Boolean) this.B.getValue()).booleanValue();
    }
}
