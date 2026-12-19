package d37;

/* JADX INFO: loaded from: classes.dex */
public final class d1 implements d38.v {
    public final i20.t CF;
    public final i13.b4 CG;
    public final i58.q CH;
    public final i13.b6 CJ;

    public d1(i20.t tVar, i13.b4 b4Var, j07.c5 c5Var, i58.q qVar, i13.b6 b6Var) {
        this.CF = tVar;
        this.CG = b4Var;
        this.CH = qVar;
        this.CJ = b6Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0084 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:10:0x0066, B:12:0x0079, B:18:0x0088, B:17:0x0084), top: B:61:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x011d  */
    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    @Override // d38.v
    public final void C(g21.k kVar) {
        boolean zC;
        boolean z;
        boolean z8;
        boolean zJ = kVar.J();
        if (zJ || ((i20.bm) this.CF).K == null) {
            i13.bt.C.getClass();
            boolean zC2 = g21.p.C(kVar, i13.bt.L());
            i36.z.B.L("cronet_holdout", String.valueOf(zC2));
            g59.b1 b1Var = g59.b1.B;
            g59.b1.C("Setting Cronet holdout state", new g59.b2[]{new g59.b2("in_holdout", Boolean.valueOf(zC2))}, "Log");
            i20.bm bmVar = (i20.bm) this.CF;
            bmVar.K = Boolean.valueOf(zC2);
            q.C.getClass();
            bmVar.P = g21.p.N(kVar, q.B0());
            bmVar.Q = g21.p.N(kVar, q.BX());
        }
        if (zJ) {
            i13.b4 b4Var = this.CG;
            synchronized (b4Var) {
                try {
                    i13.bt.C.getClass();
                    g21.n nVarK = i13.bt.K();
                    if (p70.q.H(b4Var.B, Boolean.FALSE)) {
                        zC = false;
                        if (!g21.p.N(kVar, nVarK)) {
                            zC = g21.p.C(kVar, nVarK);
                        }
                    } else {
                        zC = g21.p.C(kVar, nVarK);
                    }
                    b4Var.B = Boolean.valueOf(zC);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g59.b1 b1Var2 = g59.b1.B;
            g59.b1.C("Cronet-direct engine flag in force for this account", new g59.b2[]{new g59.b2("on", Boolean.valueOf(zC))}, "Log");
            q.C.getClass();
            String str = (String) g21.p.J(kVar, q.V(), q13.c5.B, g59.z.CH);
            if (str == null || str.length() == 0) {
                str = null;
            }
            i58.q qVar = this.CH;
            if (!p70.q.H(str, qVar.B.getString("cronet_least_version", null))) {
                i58.p pVarB = qVar.B();
                pVarB.H("cronet_least_version", str);
                pVarB.B();
            }
            i20.bm bmVar2 = (i20.bm) this.CF;
            bmVar2.M = new i01.g(bmVar2, str != null ? new i20.s(str) : null, (byte) 8);
            bmVar2.M.invoke();
            if (str != null && !p70.q.H(((i20.bm) this.CF).K, Boolean.TRUE)) {
                new f62.h2(kVar);
                f62.m.C.getClass();
                z = g21.p.N(kVar, f62.m.BB());
            }
            i13.b6 b6Var = this.CJ;
            if (z) {
                z8 = g21.p.C(kVar, q.X());
            }
            if (!z8) {
                b6Var.C = false;
            }
            String str2 = z8 ? "hub" : null;
            i58.q qVar2 = this.CH;
            if (!p70.q.H(str2, qVar2.B.getString("direct_calls_next_launch", null))) {
                i58.p pVarB2 = qVar2.B();
                pVarB2.H("direct_calls_next_launch", str2);
                pVarB2.B();
            }
        }
        Boolean bool = this.CG.B;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            g59.b1 b1Var3 = g59.b1.B;
            g59.b1.S(d2.B, zBooleanValue ? "on" : "off");
        }
    }
}
