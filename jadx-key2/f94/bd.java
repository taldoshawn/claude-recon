package f94;

import c84.fj;
import com.anthropic.claude.chat.parse.sse.ServerSentEventError;
import f60.d9;
import f60.db;
import f60.fr;
import f60.fv;
import f60.fw;
import f60.h7;
import f60.hb;
import f60.hc;
import f60.hf;
import f88.d2;
import f88.f0;
import f88.f1;
import f88.k3;
import f88.k9;
import f88.kb;
import f88.l1;
import f88.l5;
import f88.l6;
import f88.m3;
import f88.m4;
import f88.m8;
import f88.m9;
import f88.n7;
import f88.pk;
import f88.v1;
import f88.vf;
import f88.vl;
import f88.vv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k32.d5;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bd {
    public static final List B;
    public static final long C;
    public static final long D;
    public static final long F;
    public static final long G;
    public static final long H;
    public static final long J;
    public static final long K;
    public static final List L;
    public static final g59.m M;
    public static final List N;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.MILLISECONDS;
        p80.j jVar = new p80.j(p80.l.W(1500, mVar));
        p80.m mVar2 = p80.m.SECONDS;
        B = p52.v.T(jVar, new p80.j(p80.l.W(3, mVar2)), new p80.j(p80.l.W(6, mVar2)));
        C = p80.l.W(1100, mVar);
        D = p80.l.W(5, mVar2);
        F = p80.l.W(5, p80.m.MINUTES);
        G = p80.l.W(240, mVar2);
        H = p80.j.B1(p80.l.W(240, mVar2), p80.l.W(10, mVar2));
        J = p80.l.W(3, mVar2);
        K = p80.l.W(30, mVar2);
        L = p52.v.T(new p80.j(p80.l.W(2, mVar2)), new p80.j(p80.l.W(3, mVar2)));
        M = new g59.m("predates_a_turn");
        N = p52.v.T(2000L, 4000L);
    }

    public static final com.anthropic.claude.api.errors.b B(Throwable th) {
        ServerSentEventError serverSentEventError = th instanceof ServerSentEventError ? (ServerSentEventError) th : null;
        if (serverSentEventError != null) {
            return serverSentEventError.CF;
        }
        return null;
    }

    public static final f1 F(fw fwVar) {
        boolean zH = p70.q.H(fwVar.D, Boolean.TRUE);
        String str = fwVar.G;
        m3 m3Var = fwVar.L;
        return new f1(zH, str, (String) null, (String) null, (String) null, (n7) null, (Long) null, (String) null, false, false, (String) null, (String) null, (c84.c8) null, (vl) null, (String) null, (String) null, (p80.n) null, false, (l6) l5.CH, (String) null, (Long) null, new m3((kb) null, (vv) null, (m9) null, 0, false, false, (v1) null, m3Var.K, false, m3Var.M, (fj) null, (p83.n) null, (d2) null, new f0(m3Var.R.B, 6), m3Var.T, (Boolean) null, (Boolean) null, (pk) null, (Boolean) null, (l1) null, (p83.f) null, (p83.f) null, (p83.f) null, 0, (vf) null, (m4) null, false, false, false, (p83.l) null, false, false, false, false, false, (m8) null, -83201, 63), 3932156);
    }

    public static final boolean K(Throwable th) {
        if (!(th instanceof ServerSentEventError)) {
            return false;
        }
        ServerSentEventError serverSentEventError = (ServerSentEventError) th;
        return !serverSentEventError.CG && c98.n.J(serverSentEventError.CF);
    }

    public static final boolean L(db dbVar) {
        fv fvVarCP = dbVar.CP();
        fr frVar = fvVarCP instanceof fr ? (fr) fvVarCP : null;
        return (frVar != null ? frVar.CF : null) != null || d9.F(dbVar);
    }

    public static final boolean M(g04.bf bfVar) {
        bfVar.B();
        cl clVar = (cl) bfVar.C;
        if (clVar.DK() == null) {
            return false;
        }
        bfVar.B();
        long j = bfVar.F.F;
        bfVar.B();
        return j - ((Number) clVar.R.getValue()).longValue() >= p80.j.P(H);
    }

    public static final f96.l N(fw fwVar, f60.x xVar) {
        k3 k3Var;
        List list = fwVar.B;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((k9) it.next()).B);
        }
        List list2 = fwVar.B;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            p52.b7.BB(arrayList2, ((k9) it2.next()).C);
        }
        k9 k9Var = (k9) p52.b2.CF(fwVar.B);
        String str = null;
        if (k9Var != null && (k3Var = k9Var.B) != null) {
            str = k3Var.B;
        }
        return new f96.l(arrayList, arrayList2, str, xVar);
    }

    public static final void P(g04.bf bfVar) {
        bfVar.B();
        cl clVar = (cl) bfVar.C;
        String strDK = clVar.DK();
        if (strDK == null) {
            return;
        }
        bfVar.D(new br(strDK));
        bfVar.B();
        clVar.Q.setValue(null);
    }

    public static final long Q() {
        return J;
    }

    public static final boolean R(Throwable th) {
        if (!(th instanceof ServerSentEventError)) {
            return false;
        }
        ServerSentEventError serverSentEventError = (ServerSentEventError) th;
        com.anthropic.claude.api.errors.b bVar = serverSentEventError.CF;
        return (!serverSentEventError.CG || c98.n.M(bVar) || c98.n.J(bVar)) ? false : true;
    }

    public static final String S(hf hfVar, hb hbVar) {
        h7 h7Var = hbVar instanceof h7 ? (h7) hbVar : null;
        if (h7Var == null) {
            return null;
        }
        d5 d5Var = new d5(h7Var.CF);
        if (!(hfVar instanceof hc) || !((hc) hfVar).KD) {
            d5Var = null;
        }
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    public static final m T(p pVar) {
        m mVar = pVar instanceof m ? (m) pVar : null;
        if (mVar != null) {
            if (mVar.CG) {
                mVar = null;
            }
            if (mVar != null) {
                return m.B(mVar, null, true, false, 13);
            }
        }
        return null;
    }
}
