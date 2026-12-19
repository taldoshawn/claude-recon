package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qh implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ j6.w CH;
    public final /* synthetic */ p69.k CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ byte CL;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qh(String str, j6.w wVar, p69.k kVar, int i, int i24, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = wVar;
        this.CJ = kVar;
        this.CK = i;
        this.CL = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                qk.B(this.CG, this.CH, this.CJ, (h9.m) obj, iC2, this.CL);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                f04.fh.F(this.CG, this.CH, this.CJ, (h9.m) obj, iC3, this.CL);
                break;
        }
        return b2Var;
    }
}
