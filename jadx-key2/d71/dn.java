package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dn implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ byte CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dn(d69.fq fqVar, d69.g1 g1Var, d69.f0 f0Var, boolean z, boolean z8, boolean z10, nv nvVar, int i, int i24) {
        this.CF = (byte) 0;
        this.CM = fqVar;
        this.CN = g1Var;
        this.CP = f0Var;
        this.CG = z;
        this.CH = z8;
        this.CJ = z10;
        this.JX = nvVar;
        this.CK = i;
        this.CL = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        Object obj3 = this.JX;
        Object obj4 = this.CP;
        Object obj5 = this.CN;
        Object obj6 = this.CM;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                com.anthropic.claude.artifact.frame.ui.p.D((d69.fq) obj6, (d69.g1) obj5, (d69.f0) obj4, this.CG, this.CH, this.CJ, (nv) obj3, (h9.m) obj, iC2, this.CL);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                d95.g.B((d95.q) obj6, (d95.m) obj5, this.CG, this.CH, (j6.w) obj4, (k3.b1) obj3, this.CJ, (h9.m) obj, iC3, this.CL);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                d73.p.J((d98.bl) obj6, (p69.g) obj5, (p69.g) obj4, (j6.w) obj3, this.CG, this.CH, this.CJ, (h9.m) obj, iC4, this.CL);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                f36.jx.M((String) obj6, this.CG, this.CH, (p69.b) obj5, (p69.b) obj4, (f44.f3) obj3, this.CJ, (h9.m) obj, iC5, this.CL);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC6 = h9.j.C2(i | 1);
                g90.dv.H((p69.b) obj6, (p69.g) obj5, (q02.b1) obj4, (j6.w) obj3, this.CG, this.CH, this.CJ, (h9.m) obj, iC6, this.CL);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dn(d95.q qVar, d95.m mVar, boolean z, boolean z8, j6.w wVar, k3.b1 b1Var, boolean z10, int i, int i24) {
        this.CF = (byte) 1;
        this.CM = qVar;
        this.CN = mVar;
        this.CG = z;
        this.CH = z8;
        this.CP = wVar;
        this.JX = b1Var;
        this.CJ = z10;
        this.CK = i;
        this.CL = i24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dn(String str, boolean z, boolean z8, p69.b bVar, p69.b bVar2, f44.f3 f3Var, boolean z10, int i, int i24) {
        this.CF = (byte) 3;
        this.CM = str;
        this.CG = z;
        this.CH = z8;
        this.CN = bVar;
        this.CP = bVar2;
        this.JX = f3Var;
        this.CJ = z10;
        this.CK = i;
        this.CL = i24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dn(Object obj, p69.g gVar, Object obj2, j6.w wVar, boolean z, boolean z8, boolean z10, int i, int i24, byte b) {
        this.CF = b;
        this.CM = obj;
        this.CN = gVar;
        this.CP = obj2;
        this.JX = wVar;
        this.CG = z;
        this.CH = z8;
        this.CJ = z10;
        this.CK = i;
        this.CL = i24;
    }
}
