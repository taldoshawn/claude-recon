package com.anthropic.claude.artifact.sheet;

import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.claude.networking.http.BodyOverLimit;
import d38.x;
import d55.lg;
import d72.px;
import d77.g;
import g25.b3;
import g25.m;
import g33.n;
import g59.b1;
import g59.b2;
import g59.z;
import h02.bn;
import i22.r;
import i22.s;
import i22.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import m00.d;
import p76.q;
import p80.h;
import p80.j;
import p80.l;
import q41.b7;
import q41.bf;
import q41.bj;
import q41.v;
import q41.w;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final b7 G = w.CF;
    public static final long H;
    public final m B;
    public final g62.c C;
    public final g73.b D;
    public final n F;

    static {
        h hVar = j.CG;
        H = l.W(24, p80.m.HOURS);
    }

    public c(m mVar, g62.c cVar, g73.b bVar, n nVar) {
        this.B = mVar;
        this.C = cVar;
        this.D = bVar;
        this.F = nVar;
    }

    public static boolean C(bf bfVar, bf bfVar2) throws Throwable {
        Boolean boolValueOf;
        Long l;
        Long l52;
        try {
            b7 b7Var = G;
            v vVarBM = b7Var.BM(bfVar);
            long jLongValue = 0;
            if (vVarBM != null && (l52 = vVarBM.F) != null) {
                jLongValue = l52.longValue();
            }
            v vVarBM2 = b7Var.BM(bfVar2);
            long jLongValue2 = 0;
            if (vVarBM2 != null && (l = vVarBM2.F) != null) {
                jLongValue2 = l.longValue();
            }
            if (jLongValue != jLongValue2) {
                return false;
            }
            bj bjVar = new bj(b7Var.BX(bfVar));
            try {
                bj bjVar2 = new bj(b7Var.BX(bfVar2));
                try {
                    Iterable iterableW = p76.v.W(p76.v.Z(jLongValue), 65536L);
                    boolean z = true;
                    if (!(iterableW instanceof Collection) || !((Collection) iterableW).isEmpty()) {
                        Iterator it = iterableW.iterator();
                        while (((q) it).hasNext()) {
                            long jMin = Math.min(jLongValue - ((q) it).nextLong(), 65536L);
                            if (!bjVar.DM(jMin).equals(bjVar2.DM(jMin))) {
                                z = false;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                    try {
                        bjVar2.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        bjVar2.close();
                    } catch (Throwable th3) {
                        l58.b.C(th, th3);
                    }
                    boolValueOf = null;
                }
                if (th != null) {
                    throw th;
                }
                boolValueOf.getClass();
                try {
                    bjVar.close();
                    th = null;
                } catch (Throwable th4) {
                    th = th4;
                }
                if (th == null) {
                    return boolValueOf.booleanValue();
                }
                throw th;
            } catch (Throwable th5) {
                th = th5;
                boolValueOf = null;
                try {
                    bjVar.close();
                } catch (Throwable th6) {
                    l58.b.C(th, th6);
                }
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    public static bf F(c cVar, String str, q41.n nVar, long j, g gVar, int i) {
        boolean z;
        boolean z8 = (i & 8) != 0;
        p69.b pxVar = gVar;
        if ((i & 16) != 0) {
            pxVar = new px((byte) 16);
        }
        n nVar2 = cVar.F;
        if (nVar2.D()) {
            d.J("This account's sign-out has begun");
            return null;
        }
        cVar.D();
        bf bfVarL = cVar.B.B("large_html").L(cVar.D.B().D());
        String strL = b3.L(str, false);
        if (strL == null) {
            strL = "file.html";
        } else {
            if (!p70.q.H(bfVarL.L(strL).J(), bfVarL) || !bfVarL.L(strL).D().equals(strL)) {
                strL = null;
            }
            if (strL == null) {
                strL = "file.html";
            }
        }
        bf bfVarL2 = bfVarL.L(strL.concat(".part"));
        bf bfVarL3 = bfVarL.L(strL);
        try {
            t tVarZ = bn.Z(nVar, new x((Object) bfVarL, z8, (Object) bfVarL2, (byte) 15), j, new lg(pxVar, (byte) 5));
            if (tVarZ instanceof s) {
                try {
                    G.F(bfVarL2, bfVarL3);
                    z = true;
                } catch (IOException | IllegalArgumentException unused) {
                    z = false;
                }
            } else {
                z = false;
            }
            if (nVar2.D()) {
                throw new CancellationException("This account's sign-out has begun");
            }
            boolean z10 = tVarZ instanceof r;
            z zVar = z.CG;
            if (z10 && !(((r) tVarZ).B38() instanceof BodyOverLimit) && !(((r) tVarZ).B38() instanceof LargeHtmlFileStore$NotText)) {
                SilentException.B(new SilentException("Could not save a large HTML file: ".concat(i3.b.B4(((r) tVarZ).B38()))), zVar, null, 6);
            }
            if ((tVarZ instanceof s) && !z) {
                b1 b1Var = b1.B;
                b1.K(zVar, "Could not rename a saved large HTML file", new b2[0], null, null, 56);
            }
            if (!z) {
                bfVarL3 = null;
            }
            if (!z) {
                g25.b2.M(bfVarL);
            }
            return bfVarL3;
        } catch (Throwable th) {
            g25.b2.M(bfVarL);
            throw th;
        }
    }

    public final void B(bf bfVar) {
        bf bfVarJ = bfVar.J();
        if (bfVarJ != null) {
            if (!p70.q.H(bfVarJ.J(), this.B.C("large_html"))) {
                bfVarJ = null;
            }
            if (bfVarJ != null) {
                g25.b2.M(bfVarJ);
            }
        }
    }

    public final void D() {
        Long l;
        long jD = this.C.D() - j.P(H);
        bf bfVarC = this.B.C("large_html");
        b7 b7Var = G;
        b7Var.getClass();
        ArrayList arrayListC3 = b7.C3(bfVarC, false);
        if (arrayListC3 != null) {
            ArrayList arrayList = new ArrayList();
            int size = arrayListC3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListC3.get(i);
                i++;
                bf bfVar = (bf) obj;
                if (p70.q.H(bfVar.J(), bfVarC)) {
                    v vVarBM = b7Var.BM(bfVar);
                    long jLongValue = 0;
                    if (vVarBM != null && (l = vVarBM.H) != null) {
                        jLongValue = l.longValue();
                    }
                    if (jLongValue < jD) {
                        arrayList.add(obj);
                    }
                }
            }
            int size2 = arrayList.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayList.get(i24);
                i24++;
                g25.b2.M((bf) obj2);
            }
        }
    }
}
