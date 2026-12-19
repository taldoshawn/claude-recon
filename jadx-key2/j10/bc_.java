package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class bc_ extends p60.d {
    public String CF;
    public j18.l5 CG;
    public boolean CH;
    public boolean CJ;
    public boolean CK;
    public boolean CL;
    public int CM;
    public /* synthetic */ Object CN;
    public final /* synthetic */ bj CP;
    public byte JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc_(bj bjVar, p58.f fVar) {
        super(fVar);
        this.CP = bjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CN = obj;
        return this.CP.P(null, null, null, null, false, false, false, false, null, this);
    }
}
