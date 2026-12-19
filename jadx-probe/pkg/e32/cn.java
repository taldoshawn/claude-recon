package e32;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cn implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ byte CL;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cn(p69.b bVar, boolean z, boolean z8, int i, int i24) {
        this.CJ = bVar;
        this.CG = z;
        this.CH = z8;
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
                g4.R(h9.j.C2(i | 1), this.CL, (h9.m) obj, this.CJ, this.CG, this.CH);
                break;
            default:
                ((Integer) obj2).getClass();
                h04.d.R(h9.j.C2(i | 1), this.CL, (h9.m) obj, this.CJ, this.CG, this.CH);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cn(boolean z, boolean z8, p69.b bVar, int i, int i24) {
        this.CG = z;
        this.CH = z8;
        this.CJ = bVar;
        this.CK = i;
        this.CL = i24;
    }
}
