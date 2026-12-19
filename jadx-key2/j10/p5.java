package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class p5 extends g51.f implements p69.j {
    public final /* synthetic */ p7 CH;
    public final /* synthetic */ j19.h CJ;
    public final /* synthetic */ long CK;
    public final /* synthetic */ q14.b4 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(p7 p7Var, j19.h hVar, long j, q14.b4 b4Var) {
        super(2, null);
        this.CH = p7Var;
        this.CJ = hVar;
        this.CK = j;
        this.CL = b4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        return ((j11.j) this.CH.D).B(new i50.b8(new j11.bz(this.CJ), this.CK, this.CL, (byte) 3));
    }
}
