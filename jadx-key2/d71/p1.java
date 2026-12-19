package d71;

/* JADX INFO: loaded from: classes6.dex */
public final class p1 extends m3.l {
    public final /* synthetic */ byte K5 = 1;
    public final e2.r K6;
    public Object K7;

    public p1(e2.r rVar) {
        this.K6 = rVar;
        j93.c3 c3Var = new j93.c3(rVar.C(), new e2.c(), (byte) 0);
        j93.bh.K().getClass();
        FP(h0.h4.B(false, 0.0f, 0L, null, false, false, 255).JH(new j93.c2(c3Var)));
    }

    @Override // j6.v
    public final void FB() {
        switch (this.K5) {
            case 0:
                p90.b9.BF(F5(), null, 0, new d69.fp((Object) this.K6, this.K7, (byte) 14), 3);
                break;
            default:
                p90.b9.BF(F5(), null, 0, new j84.q7(this, (byte) 24), 3);
                break;
        }
    }

    @Override // j6.v
    public void FC() {
        switch (this.K5) {
            case 1:
                j93.cz czVar = (j93.cz) this.K7;
                if (czVar != null) {
                    FQ(czVar);
                }
                this.K7 = null;
                break;
        }
    }

    public p1(e2.r rVar, p2 p2Var) {
        this.K6 = rVar;
        this.K7 = p2Var;
        FP(k56.cr.BW(false, 7).JH(rVar));
    }
}
