package d37;

/* JADX INFO: loaded from: classes2.dex */
public final class dc extends fq {
    public final i58.q CK;
    public final p69.j CL;
    public boolean CM;

    public dc(i58.q qVar, p69.j jVar) {
        super(qVar, "compiled_art_next_launch", new db((byte) 0), new db((byte) 1));
        this.CK = qVar;
        this.CL = jVar;
    }

    @Override // d37.fq, d38.v
    public final void C(g21.k kVar) {
        if (kVar.J()) {
            gm.G = true;
        }
        super.C(kVar);
        if (!kVar.J() || this.CK.B.getBoolean("compiled_art_answered", false)) {
            return;
        }
        b5.B0(this.CK, "compiled_art_answered", true);
    }

    @Override // d37.fq, androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(z9.b4 b4Var) {
        gm.G = false;
        super.onStart(b4Var);
        b5.B0(this.CK, "compiled_art_answered", false);
    }
}
