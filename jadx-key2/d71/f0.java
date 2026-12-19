package d71;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f0 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ h9.c6 CH;

    public /* synthetic */ f0(h9.c6 c6Var, boolean z) {
        this.CF = (byte) 12;
        this.CH = c6Var;
        this.CG = z;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = this.CG;
        h9.c6 c6Var = this.CH;
        boolean z8 = false;
        switch (b) {
            case 0:
                if (!z) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.C("artifact invitation accept: a touch under another app's window was dropped", new g59.b2[0], "Log");
                    g59.b1.V("artifact_invitation.covered_tap_dropped", p52.bb.CF);
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 1:
                ViewGroup viewGroup = (ViewGroup) obj;
                fn fnVar = (fn) c6Var.getValue();
                if (fnVar != null) {
                    k84.k kVar = fnVar instanceof fm ? ((fm) fnVar).CF : null;
                    if (kVar != null) {
                        kVar.B(viewGroup, z);
                    }
                }
                return b2Var;
            case 2:
                int i = (Integer) obj;
                p69.g gVar = (p69.g) c6Var.getValue();
                if (z) {
                    i = 0;
                }
                gVar.invoke(i);
                return b2Var;
            case 3:
                ((p69.g) c6Var.getValue()).invoke(Boolean.valueOf(z));
                return new d65.v(c6Var, (byte) 8);
            case 4:
                c6Var.setValue(Boolean.valueOf(z));
                return new d65.v(c6Var, (byte) 12);
            case 5:
                c27.j jVar = (c27.j) obj;
                if (z) {
                    c6Var.setValue(jVar.C.D);
                }
                return b2Var;
            case 6:
                if (z) {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 7:
                if (z) {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 8:
                n4.bn bnVar = (n4.bn) obj;
                n4.w wVar = bnVar.C;
                int i24 = wVar.H - 1;
                c6Var.setValue(new o6.m((((long) ((int) wVar.H(i24))) & 4294967295L) | (((long) ((int) (z ? bnVar.L(i24) : ((int) (bnVar.D >> 32)) - bnVar.K(i24)))) << 32)));
                return b2Var;
            case 9:
                if (z) {
                    e4.bq bqVar = g90.c4.B;
                    ((p69.b) c6Var.getValue()).invoke();
                }
                return b2Var;
            case 10:
                if (!z) {
                    float f = h03.cl.C;
                    ((p69.b) c6Var.getValue()).invoke();
                }
                return b2Var;
            case 11:
                c6Var.setValue(Boolean.valueOf(z));
                return new d65.v(c6Var, (byte) 25);
            default:
                if (((Boolean) obj).booleanValue() && !z) {
                    z8 = true;
                }
                c6Var.setValue(Boolean.valueOf(z8));
                return b2Var;
        }
    }

    public /* synthetic */ f0(boolean z, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = c6Var;
    }
}
