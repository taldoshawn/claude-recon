package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class h8 {
    public boolean D;
    public boolean F;
    public boolean G;
    public final h43.bv J;
    public final /* synthetic */ hk K;
    public final String B = i93.h.B5();
    public final h9.cj C = h9.j.BH(p52.b9.CF);
    public final h9.cj H = h9.j.BH(null);

    /* JADX WARN: Multi-variable type inference failed */
    public h8(hk hkVar) {
        this.K = hkVar;
        g12.z zVar = hkVar.C;
        int i = 1;
        Class cls = null;
        byte b = 1;
        c38.q qVar = new c38.q(i, hkVar, cls, "", "7ece2a570e5a", 0, b);
        b72.h hVar = new b72.h(this, (byte) 15);
        d2.fs fsVar = new d2.fs(this, 0 == true ? 1 : 0, b);
        Object[] objArr = 0 == true ? 1 : 0;
        b70.b4 b4Var = new b70.b4(objArr, this, null, "", "7a768a5500ca", 0, (byte) 5);
        h43.bv bvVar = new h43.bv();
        bvVar.CF = zVar;
        bvVar.CG = qVar;
        bvVar.CH = hVar;
        bvVar.CJ = fsVar;
        bvVar.CK = b4Var;
        this.J = bvVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean B(String str, p69.j jVar) {
        Object lVar;
        String strM = g65.m.M(str);
        hk hkVar = this.K;
        String strDF = strM != null ? p79.x.DF(strM, hkVar.L + "/exit/") : null;
        byte b = 0;
        if (!p70.q.H(strDF, "actions") && !p70.q.H(strDF, "ground") && !p70.q.H(strDF, "notify") && !p70.q.H(strDF, "notify-settings")) {
            return false;
        }
        String strB5 = g65.m.B5(str, "state");
        if (strB5 == null) {
            strB5 = "";
        }
        if (j77.f6.B8(this.B, strB5)) {
            String strB6 = g65.m.B5(str, "items");
            String str2 = strB6 != null ? strB6 : "";
            switch (strDF.hashCode()) {
                case -1237460601:
                    if (strDF.equals("ground")) {
                        try {
                            q14.w wVar = hkVar.M;
                            b64.q qVar = wVar.C;
                            lVar = (h5) wVar.B(g51.p.B(h5.class), str2);
                        } catch (Throwable th) {
                            lVar = new p51.l(th);
                        }
                        if (lVar instanceof p51.l) {
                            lVar = null;
                        }
                        h5 h5Var = (h5) lVar;
                        if (h5Var == null || k67.fq.BQ(h5Var.B) == null) {
                            h5Var = null;
                        }
                        h9.cj cjVar = this.H;
                        cjVar.setValue(h5Var);
                        this.G = this.D;
                        h5 h5Var2 = (h5) cjVar.getValue();
                        if (h5Var2 != null) {
                            p90.b9.BF(hkVar.C, null, 0, new h7(hkVar, h5Var2, hkVar.G(this.G), b), 3);
                        }
                    }
                    break;
                case -1161803523:
                    if (strDF.equals("actions")) {
                        this.C.setValue(com.anthropic.claude.app.w.G(str2));
                        return true;
                    }
                    break;
                case -1039689911:
                    if (strDF.equals("notify")) {
                        if (jVar != null) {
                            jVar.invoke(strDF, str2);
                            return true;
                        }
                    }
                    break;
                case -166868441:
                    if (strDF.equals("notify-settings")) {
                        if (jVar != null) {
                            jVar.invoke(strDF, str2);
                            return true;
                        }
                    }
                    break;
            }
        }
        return true;
    }

    public final h43.bv C() {
        return this.J;
    }

    public final boolean D() {
        return this.F;
    }

    public final boolean F() {
        return this.D;
    }
}
