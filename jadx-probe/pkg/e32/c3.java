package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class c3 implements p69.g {
    public static final c3 CG = new c3(0);
    public static final c3 CH = new c3(1);
    public static final c3 CJ = new c3(2);
    public static final c3 CK = new c3(3);
    public static final c3 CL = new c3(4);
    public static final c3 CM = new c3(5);
    public final /* synthetic */ byte CF;

    public /* synthetic */ c3(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        hp hpVar = hp.CF;
        switch (b) {
            case 0:
                String str = ((g25.v) obj).B;
                return Boolean.FALSE;
            case 1:
                return p51.b2.B;
            case 2:
                String str2 = ((k32.d5) obj).B;
                return Boolean.TRUE;
            case 3:
                String str3 = ((k32.d5) obj).B;
                return hpVar;
            case 4:
                String str4 = ((k32.d5) obj).B;
                return Boolean.TRUE;
            default:
                String str5 = ((k32.d5) obj).B;
                return hpVar;
        }
    }
}
