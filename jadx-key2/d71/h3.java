package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h3 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ p69.b CK;
    public final /* synthetic */ j6.w CL;
    public final /* synthetic */ int CM;

    public /* synthetic */ h3(String str, String str2, String str3, p69.b bVar, j6.w wVar, int i, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = str2;
        this.CJ = str3;
        this.CK = bVar;
        this.CL = wVar;
        this.CM = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CM;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                hb.G(this.CG, this.CH, this.CJ, this.CK, this.CL, (h9.m) obj, iC2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                i93.c4.Q(this.CG, this.CH, this.CJ, this.CK, this.CL, (h9.m) obj, iC3);
                break;
        }
        return b2Var;
    }
}
