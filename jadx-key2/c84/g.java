package c84;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final g16.v B = new g16.v(new c78.p(21));

    public static final boolean B(m mVar) {
        dc dcVar = mVar.T;
        return (dcVar == null || dcVar.B39() == dd.CG) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    public static k26.b3 C(m mVar, boolean z, boolean z8, int i) {
        boolean z10;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z8 = false;
        }
        Boolean bool = mVar.P;
        Boolean bool2 = Boolean.TRUE;
        boolean zH = p70.q.H(bool, bool2);
        if (!z) {
            z10 = mVar.R == v.CF;
        }
        boolean zH2 = p70.q.H(mVar.S, bool2);
        boolean z11 = true;
        if (!z8) {
            dc dcVar = mVar.T;
            if ((dcVar != null ? dcVar.B38() : null) != dg.CH) {
                z11 = false;
            }
        }
        return k26.b4.BD(zH, z10, zH2, z11);
    }

    public static final m D(m mVar) {
        k kVar = mVar.H;
        return kVar.B == null ? mVar : m.B(mVar, null, null, null, null, k.B(kVar, null, null, null, null, null, 254), false, null, null, null, null, null, null, null, null, null, null, null, 1048543);
    }
}
