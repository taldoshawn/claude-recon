package e32;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r3 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ long CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ byte CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r3(Object obj, long j, int i, int i24, byte b) {
        this.CF = b;
        this.CK = obj;
        this.CG = j;
        this.CH = i;
        this.CJ = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        Object obj3 = this.CK;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                d72.rz.B5((String) obj3, this.CG, (h9.m) obj, iC2, this.CJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                f44.n9.K((g98.d) obj3, this.CG, (h9.m) obj, iC3, this.CJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                i50.g3.B((p80.n) obj3, this.CG, (h9.m) obj, iC4, this.CJ);
                break;
        }
        return b2Var;
    }
}
