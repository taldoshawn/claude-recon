package d71;

import f16.cc1;
import f36.xq;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jr implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ h9.c6 CH;

    public /* synthetic */ jr(h9.c6 c6Var, p69.b bVar, byte b) {
        this.CF = b;
        this.CH = c6Var;
        this.CG = bVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CH;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                ((q) c6Var.getValue()).B1.invoke(Boolean.TRUE);
                return new b61.x(bVar, c6Var, (byte) 26);
            case 1:
                if (((l09.cf) obj) == ((l09.cf) c6Var.getValue())) {
                    bVar.invoke();
                }
                return b2Var;
            case 2:
                if (((l09.cf) obj) == ((l09.cf) c6Var.getValue())) {
                    bVar.invoke();
                }
                return b2Var;
            case 3:
                return new d54.dk((p69.b) ((p69.g) c6Var.getValue()).invoke(bVar), (byte) 5);
            case 4:
                n1.b9 b9Var = (n1.b9) obj;
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    n1.b6.C(b9Var, new e00.hr(bVar, (byte) 17));
                } else {
                    n1.b6.H(b9Var, new e00.hr(bVar, (byte) 18));
                }
                return b2Var;
            case 5:
                bVar.invoke();
                c6Var.setValue((cc1) obj);
                return b2Var;
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                c6Var.setValue(null);
                if (zBooleanValue) {
                    bVar.invoke();
                }
                return b2Var;
            case 7:
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    c6Var.setValue(Boolean.FALSE);
                    bVar.invoke();
                }
                return new f19.gw();
            case 8:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (((Boolean) bVar.invoke()).booleanValue()) {
                    c6Var.setValue(bool);
                }
                return b2Var;
            case 9:
                if (((Boolean) obj).booleanValue()) {
                    bVar.invoke();
                } else {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 10:
                n1.b9 b9Var2 = (n1.b9) obj;
                n1.b6.L(b9Var2);
                if (((Boolean) c6Var.getValue()).booleanValue()) {
                    n1.b6.C(b9Var2, new xq(c6Var, (byte) 4));
                } else {
                    n1.b6.H(b9Var2, new f31.cc(bVar, c6Var, (byte) 6));
                }
                return b2Var;
            case 11:
                if (((Boolean) obj).booleanValue()) {
                    bVar.invoke();
                } else {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 12:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                c6Var.setValue(Boolean.FALSE);
                if (zBooleanValue2) {
                    bVar.invoke();
                }
                return b2Var;
            case 13:
                ((k1.t) obj).M(new jr(bVar, c6Var, (byte) 14));
                return b2Var;
            default:
                k1.b bVar2 = (k1.b) obj;
                k1.b2 b2Var2 = (k1.b2) ((p69.b) c6Var.getValue()).invoke();
                if (b2Var2 != null && k51.d.B.contains(new k1.g(bVar2.B)) && ((Boolean) bVar.invoke()).booleanValue()) {
                    k1.b2 b2Var3 = k1.b2.C;
                    b2Var2.B(7);
                }
                return b2Var;
        }
    }

    public /* synthetic */ jr(p69.b bVar, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = bVar;
        this.CH = c6Var;
    }
}
