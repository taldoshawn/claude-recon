package i13;

import d37.db;
import g82.fr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bs {
    public static final g16.v C;
    public static final g16.v G;
    public static final g16.v H;
    public static final g16.v K;
    public static final g16.v B = new g16.v(new g(6));
    public static final g16.v D = new g16.v(new g(12));
    public static final g16.v F = new g16.v(new g(13));
    public static final g16.v J = new g16.v(new c3(9));

    static {
        byte b = 11;
        C = new g16.v(new g(b));
        byte b44 = 10;
        G = new g16.v(new cx(b44));
        H = new g16.v(new cx(b));
        K = new g16.v(new c3(b44));
    }

    public static final g37.j B(g16.b2 b2Var) {
        g16.v vVar = c8.B;
        return (g37.j) b2Var.G(g37.j.class, null);
    }

    public static final l C(g16.b2 b2Var, p69.b bVar) {
        String strB = B(b2Var).B();
        q20.bd bdVar = new q20.bd();
        bdVar.H(null, strB);
        return new l(bdVar.C(), new bn((w) b2Var.G(w.class, null), (g30.h) b2Var.G(g30.h.class, null)), (g73.b) b2Var.G(g73.b.class, null), (c98.m) b2Var.G(c98.m.class, null), b2Var.H(i22.bg.class), (cj) b2Var.J(cj.class, null), (bc_) b2Var.J(bc_.class, null), bVar);
    }

    public static final boolean D(q20.bf bfVar, q20.bf bfVar2) {
        return p70.q.H(bfVar.B, bfVar2.B) && p70.q.H(bfVar.F, bfVar2.F) && bfVar.G == bfVar2.G;
    }

    public static final i22.bf F(g16.b2 b2Var, OkHttpClient okHttpClient, boolean z) {
        cj cjVar = (cj) b2Var.J(cj.class, null);
        q20.bn bnVarC = okHttpClient.C();
        ArrayList arrayList = bnVarC.D;
        byte b = 1;
        p52.b7.BG(arrayList, new g((byte) 20), true);
        arrayList.replaceAll(new bw());
        i22.bf c0Var = new c0(new OkHttpClient(bnVarC), new db((byte) 26));
        if (cjVar != null) {
            List list = okHttpClient.C;
            cj cjVar2 = null;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((q20.bh) it.next()) instanceof p) {
                        cjVar2 = cjVar;
                        break;
                    }
                }
            }
            if (cjVar2 != null) {
                bx bxVar = bx.CF;
                c0Var = new cm(c0Var, cjVar2, "okhttp", 8);
            }
        }
        return z ? new cl(c0Var, b) : c0Var;
    }

    public static final q20.bx G(q27.j jVar, i14.f fVar, q20.br brVar) {
        q20.bx bxVarC = jVar.C(brVar);
        d27.b bVarL = i22.b9.L(brVar.D.B("X-Expected-Account") != null, bxVarC.CJ, new d54.j(1, bxVarC, "2e36c0b7014b", 0, (byte) 6));
        if (bVarL != null) {
            fVar.D(bVarL, null);
        }
        return bxVarC;
    }

    public static final c9 H(g16.b2 b2Var) {
        i17.z zVar = (i17.z) b2Var.J(i17.z.class, null);
        if (zVar == null) {
            return null;
        }
        i17.c cVar = (i17.c) b2Var.G(i17.c.class, null);
        String strB = B(b2Var).B();
        q20.bd bdVar = new q20.bd();
        bdVar.H(null, strB);
        return new c9(zVar, bdVar.C(), new fr(cVar, (byte) 29));
    }

    public static OkHttpClient J(g16.b2 b2Var, p69.g gVar) {
        q20.bn bnVarC = ((OkHttpClient) b2Var.G(OkHttpClient.class, g16.b1.C)).C();
        int i = bv.C;
        p80.h hVar = p80.j.CG;
        g21.t tVar = (g21.t) b2Var.J(g21.t.class, null);
        long j = 300;
        if (tVar != null) {
            bt.C.getClass();
            i15.b bVar = (i15.b) g21.p.J(tVar, bt.R(), g51.p.B(i15.b.class), g59.z.CH);
            if (bVar != null) {
                j = bVar.B;
            }
        }
        bnVarC.G(p80.l.X(j, p80.m.SECONDS));
        gVar.invoke(bnVarC);
        return new OkHttpClient(bnVarC);
    }

    public static x K(i22.bf bfVar, c98.m mVar, g73.b bVar, g65.c cVar, String str, List list, boolean z, int i) {
        p69.g c3Var = c7.CF;
        if ((i & 32) != 0) {
            z = true;
        }
        if ((i & 64) != 0) {
            c3Var = new c3((byte) 8);
        }
        return new x(new bq(new bb(bfVar, mVar, z), list, str, c3Var), bVar, cVar);
    }
}
