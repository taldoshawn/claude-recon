package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class dq implements p69.j {
    public static final dq CG = new dq(0);
    public static final dq CH = new dq(1);
    public static final dq CJ = new dq(2);
    public final /* synthetic */ byte CF;

    public /* synthetic */ dq(byte b) {
        this.CF = b;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                ((f62.n) obj).H8(((k32.c7) obj2).B);
                break;
            case 1:
                ((f62.n) obj).LX(((k32.c7) obj2).B);
                break;
            default:
                ((f62.n) obj).FX(((k32.c7) obj2).B);
                break;
        }
        return b2Var;
    }
}
