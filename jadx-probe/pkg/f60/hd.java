package f60;

import f88.k7;

/* JADX INFO: loaded from: classes3.dex */
public final class hd extends g51.c implements hf {
    public final jm B;
    public final String C;
    public final h2 D;
    public final k7 F;

    public hd(jm jmVar, String str, h2 h2Var, k7 k7Var) {
        this.B = jmVar;
        this.C = str;
        this.D = h2Var;
        this.F = k7Var;
    }

    public final String B38() {
        return this.D.NP();
    }

    public final h2 B39() {
        return this.D;
    }

    public final jm B40() {
        return this.B;
    }

    @Override // f60.hf
    public final jn CG() {
        return this.B;
    }

    @Override // f60.hf
    public final String FJ() {
        return this.D.FJ();
    }

    @Override // f60.hf
    public final String PV() {
        return this.C;
    }

    @Override // f60.hf
    public final k7 getIntent() {
        return this.F;
    }
}
