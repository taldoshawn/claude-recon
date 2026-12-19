package d71;

import j84.rx;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qm implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ qm(String str, p69.b bVar, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = bVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.b bVar = this.CH;
        String str = this.CG;
        switch (b) {
            case 0:
                n1.b9 b9Var = (n1.b9) obj;
                if (!((Boolean) bVar.invoke()).booleanValue()) {
                    n1.b6.BQ(str, b9Var);
                }
                break;
            case 1:
                ((Boolean) obj).booleanValue();
                if (str == null && bVar != null) {
                    bVar.invoke();
                }
                break;
            case 2:
                n1.b6.B6((n1.b9) obj, p52.v.S(new n1.k(str, new e00.hr(bVar, (byte) 16))));
                break;
            case 3:
                n1.b6.B6((n1.b9) obj, p52.v.S(new n1.k(str, new e00.hr(bVar, (byte) 29))));
                break;
            case 4:
                n1.b6.B6((n1.b9) obj, p52.v.S(new n1.k(str, new e96.b4(bVar, (byte) 18))));
                break;
            case 5:
                n1.b9 b9Var2 = (n1.b9) obj;
                if (bVar != null) {
                    n1.b6.N(b9Var2, str, new f36.d7(bVar, (byte) 9));
                }
                break;
            case 6:
                n1.b9 b9Var3 = (n1.b9) obj;
                if (bVar != null) {
                    n1.b6.N(b9Var3, str, new f39.b6(bVar, (byte) 5));
                }
                break;
            case 7:
                n1.b6.B6((n1.b9) obj, p52.v.S(new n1.k(str, new f39.b6(bVar, (byte) 28))));
                break;
            case 8:
                n1.b6.B6((n1.b9) obj, p52.v.S(new n1.k(str, new h14.bp(bVar, (byte) 11))));
                break;
            case 9:
                bVar.invoke();
                j10.bw.B.C(new k32.f2(str));
                break;
            case 10:
                n1.b6.B6((n1.b9) obj, p52.v.S(new n1.k(str, new h94.bh(bVar, (byte) 23))));
                break;
            case 11:
                n1.b6.R((n1.b9) obj, str, new rx(bVar, (byte) 29));
                break;
            default:
                n1.b6.N((n1.b9) obj, str, new k56.cj(bVar, (byte) 5));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ qm(p69.b bVar, String str, byte b) {
        this.CF = b;
        this.CH = bVar;
        this.CG = str;
    }
}
