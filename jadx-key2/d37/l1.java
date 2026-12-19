package d37;

/* JADX INFO: loaded from: classes5.dex */
public final class l1 implements m4.dt {
    public final /* synthetic */ m4.dt B;
    public final /* synthetic */ h9.c6 C;
    public final /* synthetic */ o6.d D;

    public l1(m4.dt dtVar, h9.c6 c6Var, o6.d dVar) {
        this.C = c6Var;
        this.D = dVar;
        this.B = dtVar;
    }

    @Override // m4.dt
    public final long B() {
        return ((o6.q) this.C.getValue()).B;
    }

    @Override // m4.dt
    public final boolean C() {
        return this.B.C();
    }

    @Override // m4.dt
    public final long D() {
        return this.D.S(o6.p.B4(((o6.q) this.C.getValue()).B));
    }

    @Override // m4.dt
    public final int F() {
        return this.B.F();
    }
}
