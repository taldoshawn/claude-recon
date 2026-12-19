package d71;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g9 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;
    public final /* synthetic */ String CH;

    public /* synthetic */ g9(String str, h9.c6 c6Var) {
        this.CF = (byte) 1;
        this.CG = c6Var;
        this.CH = str;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        String str = this.CH;
        byte b44 = 12;
        switch (b) {
            case 0:
                c42.g gVar = (c42.g) obj;
                k40.b5.W(gVar, str);
                String str2 = (String) c6Var.getValue();
                if (str2 != null) {
                    gVar.L(str2);
                }
                return b2Var;
            case 1:
                c6Var.setValue(str != null ? new k32.d5(str) : null);
                return new d65.v(c6Var, (byte) 5);
            case 2:
                n1.b9 b9Var = (n1.b9) obj;
                n1.b6.B4(str, b9Var);
                n1.b6.N(b9Var, str, new h35.b9(c6Var, b44));
                return b2Var;
            case 3:
                if (((k1.b6) obj).B()) {
                    c6Var.setValue(str);
                } else if (p70.q.H((String) c6Var.getValue(), str)) {
                    c6Var.setValue(null);
                }
                return b2Var;
            case 4:
                n1.b9 b9Var2 = (n1.b9) obj;
                n1.b6.B4(str, b9Var2);
                n1.b6.BK(b9Var2, 0);
                n1.b6.BL(b9Var2, true);
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    n1.b6.BB(b9Var2, true);
                }
                return b2Var;
            case 5:
                if (((k1.b6) obj).D()) {
                    c6Var.setValue(str);
                } else if (p70.q.H((String) c6Var.getValue(), str)) {
                    c6Var.setValue(null);
                }
                return b2Var;
            case 6:
                p69.g gVar2 = (p69.g) c6Var.getValue();
                if (gVar2 != null) {
                    gVar2.invoke(str);
                }
                return new j49.hw(c6Var, (byte) 2);
            case 7:
                n1.b9 b9Var3 = (n1.b9) obj;
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    n1.b6.BG(str, b9Var3);
                }
                return b2Var;
            case 8:
                n1.b6.R((n1.b9) obj, str, new k51.fd(c6Var, (byte) 12));
                return b2Var;
            case 9:
                n1.b9 b9Var4 = (n1.b9) obj;
                n1.b6.B4(str, b9Var4);
                n1.b6.BB(b9Var4, ((Boolean) c6Var.getValue()).booleanValue());
                return b2Var;
            default:
                n1.b6.N((n1.b9) obj, str, new k87.bq(c6Var, (byte) 11));
                return b2Var;
        }
    }

    public /* synthetic */ g9(String str, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CH = str;
        this.CG = c6Var;
    }
}
