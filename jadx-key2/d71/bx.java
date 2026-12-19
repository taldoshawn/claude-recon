package d71;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class bx extends g51.c implements d0 {
    public static final String a = "comment_summon\nuuid\nseeded\nid\nrung\nsource\nconfirmed\ncommentId\nviewerSend\nthread\nresume\ncomment\nanchor\nc@Î:T:Tn?#0n?#1k3?#2n?ìn?#4n?#4n?#4n?#5n?Àn?À";
    public final String B;
    public final String C;
    public final Long D;
    public final cr F;
    public final cv G;
    public final Boolean H;
    public final String J;
    public final String K;
    public final String L;
    public final b M;
    public final q14.n N;
    public final q14.n P;

    public static final class b extends g51.c {
        public static final String a = "com.anthropic.claude.artifact.frame.ui.ArtifactChromeState.WireEcho.CommentSummon.Resume\nkind\nid\ncn?#0n?T";
        public final bw B;
        public final String C;

        public static Object a(int i, Object obj) {
            return b6.F;
        }

        public final String B38() {
            String str = this.C;
            if (str == null) {
                return null;
            }
            if (this.B != bw.CF) {
                str = null;
            }
            if (str == null) {
                return null;
            }
            k32.cm cmVar = k32.cm.B;
            String strF = k32.cm.F(str, (String[]) Arrays.copyOf(k32.f5.D, 2));
            if (strF == null) {
                strF = null;
            }
            k32.f5 f5Var = strF != null ? new k32.f5(strF) : null;
            String str2 = f5Var != null ? f5Var.B : null;
            if (str2 != null) {
                return j77.z.C0(str2);
            }
            return null;
        }
    }

    public static final String B38(bx bxVar, String str) {
        q14.n nVar = bxVar.P;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        return B39(b4Var != null ? (q14.n) b4Var.get(str) : null);
    }

    public static String B39(q14.n nVar) {
        String strB;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var == null || (strB = b9Var.B()) == null || p79.x.D1(strB)) {
            return null;
        }
        return strB;
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return bl.B;
        }
        if (i == 1) {
            return bg.G;
        }
        if (i == 2) {
            return bh.F;
        }
        if (i != 3) {
            return i != 4 ? bd.F : bf.F;
        }
        return cv.CF;
    }

    public final boolean B40() {
        q14.n nVar = this.P;
        if (nVar == null || nVar.equals(q14.b1.INSTANCE)) {
            return false;
        }
        if (!(nVar instanceof q14.b4)) {
            return true;
        }
        Set setKeySet = ((q14.b4) this.P).CF.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!d1.G.containsKey((String) it.next())) {
                    return true;
                }
            }
        }
        Map map = d1.G;
        if (map.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            p69.g gVar = (p69.g) entry.getValue();
            q14.n nVar2 = (q14.n) ((q14.b4) this.P).get(str);
            if (nVar2 != null && !nVar2.equals(q14.b1.INSTANCE)) {
                if (!(nVar2 instanceof q14.b9)) {
                    return true;
                }
                q14.b9 b9Var = (q14.b9) nVar2;
                if (!b9Var.D()) {
                    return true;
                }
                if (b9Var.B().length() != 0 && !((Boolean) gVar.invoke(b9Var.B())).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final d68.q B41() {
        cv cvVar;
        d68.q qVar = new d68.q(this.C, null);
        if (this.F == cr.CG || (!((cvVar = this.G) == cv.CF || (cvVar == cv.CG && p70.q.H(this.H, Boolean.TRUE))) || p79.x.D1(this.C))) {
            return null;
        }
        return qVar;
    }

    public final d68.f7 B42() {
        String strB39 = B39(this.N);
        if (strB39 != null) {
            return new d68.f7(strB39, B38(this, "label"), B38(this, "detail"), B38(this, "quote"));
        }
        return null;
    }

    public final d69.z B43() {
        if (this.G == cv.CH) {
            return d69.t.CH;
        }
        if (this.F != cr.CG) {
            String str = (String) p78.t.BT(p78.t.BQ(new f88.dw(new p52.b0(this.C, (byte) 5), new d68.dn((byte) 23), (byte) 1), 1));
            if (str != null && p79.b5.C5(str, "I moved this comment to a different part of the artifact after I sent it to you", false)) {
                return d69.s.CH;
            }
            String str2 = this.J;
            if (str2 != null && !p79.x.D1(str2)) {
                cv cvVar = this.G;
                if (cvVar == cv.CF) {
                    return d69.w.CH;
                }
                if (cvVar == cv.CG && p70.q.H(this.H, Boolean.TRUE)) {
                    return d69.v.CH;
                }
            }
        }
        return d69.x.CH;
    }
}
