package e32;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m1 {
    public final m3 B;
    public final String C;
    public final k26.s D;
    public final int F;
    public final lx G;
    public final boolean H;
    public boolean J;
    public Integer K;
    public final h9.cf L = new h9.cf(0);

    public m1(m3 m3Var, String str, k26.s sVar, int i, lx lxVar, boolean z) {
        this.B = m3Var;
        this.C = str;
        this.D = sVar;
        this.F = i;
        this.G = lxVar;
        this.H = z;
    }

    public final void B(m2 m2Var, boolean z, p69.b bVar, String str) {
        p51.k kVarB9 = d72.ns.B9(this.G.B);
        bVar.invoke();
        if (m2Var == null && d72.ns.B9(this.G.B).equals(kVarB9)) {
            return;
        }
        m3 m3Var = this.B;
        lz lzVar = new lz(this.C, this.D);
        lx lxVar = this.G;
        m0 m0Var = null;
        if (m2Var != null) {
            m0Var = new m0(m2Var, z ? this : null);
        }
        synchronized (m3Var.C) {
            try {
                if (m3Var.H.get(lzVar) != lxVar) {
                    return;
                }
                j4.b1 b1Var = m3Var.F;
                Integer num = (Integer) b1Var.get(lzVar);
                b1Var.put(lzVar, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                HashMap map = m3Var.G;
                if (m0Var != null) {
                    map.put(lzVar, m0Var);
                } else {
                    map.remove(lzVar);
                }
                lxVar.G = str;
                if (z) {
                    this.L.P(this.L.N() + 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean C() {
        boolean z;
        synchronized (this.B.C) {
            z = this.G.F > 1;
        }
        return z;
    }

    public final void D(String str) {
        synchronized (this.B.C) {
            String str2 = this.C;
            k26.s sVar = this.D;
            lz lzVar = new lz(str2, sVar);
            lz lzVar2 = new lz(str, sVar);
            if (this.J || this.G.C != 1 || this.B.H.get(lzVar) != this.G || this.B.H.containsKey(lzVar2)) {
                return;
            }
            this.J = true;
            m3 m3Var = this.B;
            m3Var.H.remove(lzVar);
            m3Var.F.remove(lzVar);
            m3Var.G.remove(lzVar);
            lx lxVar = this.G;
            lxVar.D--;
            this.B.H.put(lzVar2, lxVar);
            m3 m3Var2 = this.B;
            m3Var2.N.put(lzVar2, new m1(m3Var2, str, this.D, 4, this.G, false));
        }
    }

    public final void F() {
        synchronized (this.B.C) {
            if (this.J) {
                return;
            }
            this.J = true;
            this.B.C(new lz(this.C, this.D), this.F);
        }
    }
}
