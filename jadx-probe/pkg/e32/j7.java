package e32;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j7 implements j77.v {
    public final /* synthetic */ k0 B;

    public j7(k0 k0Var) {
        this.B = k0Var;
    }

    @Override // j77.v
    public final boolean B() {
        return ((Boolean) this.B.PZ.getValue()).booleanValue();
    }

    @Override // j77.v
    public final boolean D() {
        k0 k0Var = this.B;
        return !k0Var.RR && ((Boolean) k0Var.P7.invoke()).booleanValue();
    }

    @Override // j77.v
    public final boolean D5() {
        return !this.B.KZ.T();
    }

    @Override // j77.v
    public final String F() {
        return this.B.BC6();
    }

    @Override // j77.v
    public final void G(j77.b1 b1Var) {
        this.B.P5.G(b1Var);
    }

    @Override // j77.v
    public final f44.b7 H(String str) {
        k0 k0Var = this.B;
        boolean zQ5 = k0Var.Q5();
        f44.b7 b7VarXC = k0Var.XC(str);
        if (zQ5) {
            String string = p79.x.FG(k0Var.BC6()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            k0Var.NX = string;
        }
        return b7VarXC;
    }

    @Override // j77.v
    public final void J() {
        this.B.B37();
    }

    @Override // j77.v
    public final void K(long j, String str) {
        String strVZ;
        k0 k0Var = this.B;
        boolean zQ5 = k0Var.Q5();
        g3.w wVar = k0Var.N3;
        String string = wVar.G().CH.toString();
        k0Var.P4.B(wVar, new j6(k0Var, j, str, (byte) 0));
        k0Var.Q0();
        if (p79.x.D1(string) || ((strVZ = k0Var.VZ()) != null && strVZ.contentEquals(string))) {
            k0Var.B85(wVar.G().CH.toString());
        }
        if (zQ5) {
            String string2 = p79.x.FG(k0Var.BC6()).toString();
            if (string2.length() <= 0) {
                string2 = null;
            }
            k0Var.NX = string2;
        }
    }

    @Override // j77.v
    public final void L(boolean z) {
        if (z) {
            return;
        }
        this.B.B01();
    }

    @Override // j77.v
    public final boolean M() {
        k0 k0Var = this.B;
        if (k0Var.S5().B0() != null || k0Var.TT() || k0Var.XJ()) {
            return false;
        }
        e59.h hVar = k0Var.KG.B;
        return !(hVar != null ? hVar.P() : true);
    }

    @Override // j77.v
    public final void P(List list, String str, boolean z) {
        this.B.PD.invoke(str != null ? k32.b9.B(str) : null, list, Boolean.valueOf(z));
    }

    @Override // j77.v
    public final CharSequence getText() {
        return this.B.N3.G().CH;
    }
}
