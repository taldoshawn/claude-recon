package j10;

import com.anthropic.claude.sessions.api.AnsweredAsViewer;
import f16.d30;
import f16.rj;
import j18.c69;
import j18.c71;
import j18.c72;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mk implements jv, mt, c9 {
    public final i22.k B;
    public final q14.c C;
    public final b64.q D;
    public final i22.bn F;
    public final f11.k G;

    public mk(i22.k kVar, q14.c cVar, b64.q qVar, i22.bn bnVar, f11.k kVar2) {
        this.B = kVar;
        this.C = cVar;
        this.D = qVar;
        this.F = bnVar;
        this.G = kVar2;
    }

    public static i22.n H(String str, String str2, String str3, int i, boolean z, fq fqVar, boolean z8) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}/events");
        mVar.P = true;
        mVar.N("sessionId", str);
        mVar.S("cursor", str2);
        mVar.S("sort_order", str3);
        mVar.P(Integer.valueOf(i), "limit");
        Iterator it = fqVar.C().iterator();
        while (it.hasNext()) {
            mVar.S("exclude_types", (String) it.next());
        }
        if (z8) {
            mVar.R = true;
            mVar.S = true;
        }
        List listC0 = p52.t.C0(new String[]{z ? "standing_notice_v1" : null, fqVar.D() ? "russet_dunlin_v1" : null});
        List list = ml.B;
        if (!z8) {
            list = null;
        }
        if (list == null) {
            list = p52.b9.CF;
        }
        ArrayList arrayListCZ = p52.b2.CZ(listC0, list);
        if (!arrayListCZ.isEmpty()) {
            mVar.H("anthropic-client-capabilities", p52.b2.C9(arrayListCZ, ",", null, null, null, 62));
        }
        return mVar.C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fp G(q41.n nVar, fq fqVar) {
        fm fmVar;
        long[] jArrCopyOf;
        b64.q qVar = this.D;
        i54.d4 d4Var = new i54.d4((Object) this, (byte) 21);
        synchronized (((o88.f) qVar.CJ)) {
            try {
                fm fmVar2 = (fm) qVar.CK;
                long jF = fmVar2 != null ? fmVar2.F() : ((i94.cs.BJ() - i94.cs.BH()) * 100) / i94.cs.BJ();
                fm fmVar3 = (fm) qVar.CK;
                long jB = fmVar3 != null ? fmVar3.B() : 0L;
                fm fmVar4 = (fm) qVar.CK;
                long jD = fmVar4 != null ? fmVar4.D() : 0L;
                fm fmVar5 = (fm) qVar.CK;
                if (fmVar5 != null) {
                    long[] jArrC = fmVar5.C();
                    jArrCopyOf = Arrays.copyOf(jArrC, jArrC.length);
                } else {
                    jArrCopyOf = new long[fj.K1.B()];
                }
                fmVar = new fm(jF, jB, jD, jArrCopyOf);
                qVar.CK = fmVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        byte b = 17;
        try {
            qVar.BR(fmVar, Boolean.TRUE);
            return (fp) d4Var.invoke(new q41.bj(new c29.c(nVar, new fl(fmVar, qVar))), fqVar.G(new i54.d4((Object) fmVar, (byte) 20)));
        } finally {
            p90.b9.BF((g12.z) qVar.CF, null, 0, new d27.w(b), 3).BM(new fl(qVar, fmVar));
            qVar.BR(fmVar, Boolean.FALSE);
        }
    }

    public final Object J(String str, boolean z, mj mjVar) {
        Object objC = mjVar.CG;
        p51.j.F(objC);
        if (!mjVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}");
            mVar.P = true;
            mVar.H("anthropic-client-capabilities", "foreground_v1");
            if (z) {
                mVar.H("anthropic-client-request-reason", "background_read");
            }
            mVar.N("sessionId", str);
            i22.n nVarC = mVar.C();
            c72 c72Var = c72.B;
            mjVar.CJ = true;
            objC = this.B.C(nVarC, c72Var, mjVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        c71 c71Var = (c71) fVar.CG;
        int iB1 = rj.B1(c71Var);
        if (iB1 != -1) {
            return iB1 != 0 ? new d27.c(new AnsweredAsViewer()) : new d27.f(fVar.CF, ((c69) c71Var).B());
        }
        o80.k.X();
        return null;
    }

    public final Object K(String str, String str2, String str3, Integer num, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}/events");
        mVar.P = true;
        mVar.N("sessionId", str);
        mVar.S("cursor", str2);
        mVar.S("sort_order", str3);
        mVar.P(num, "limit");
        return this.B.C(mVar.C(), i90.h.BL(), fVar);
    }

    public final Object L(String str, String str2, String str3, int i, long j, fq fqVar, boolean z, boolean z8, mj mjVar) {
        Object objG = mjVar.CG;
        p51.j.F(objG);
        if (!mjVar.CJ) {
            i22.n nVarH = H(str, str2, str3, i, z, fqVar, z8);
            d30 d30Var = new d30(z8, j, this, fqVar);
            mjVar.CJ = true;
            objG = this.B.G(nVarH, d30Var, mjVar);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objG;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        Object obj = ((p51.m) fVar.CG).CF;
        Throwable thB = p51.m.B(obj);
        if (thB != null) {
            return new d27.c(thB);
        }
        return new d27.f(fVar.CF, (gg) obj);
    }

    public final Object M(String str, Integer num, List list, Boolean bool, String str2, ArrayList arrayList, Boolean bool2, Boolean bool3, p58.f fVar) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions");
        mVar.S("cursor", str);
        mVar.P(num, "limit");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mVar.S("tags", (String) it.next());
            }
        }
        mVar.R("include_trigger_sessions", bool);
        mVar.S("trigger_id", str2 != null ? str2 : null);
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mVar.S("statuses", (String) obj);
            }
        }
        mVar.R("only_trigger_sessions", bool2);
        mVar.R("include_pinned_beyond_page", bool3);
        if (str2 != null) {
            mVar.H("anthropic-client-request-reason", "routine_history");
        }
        return this.B.C(mVar.C(), i93.p.C4(), fVar);
    }

    public final i22.n N(String str, Long l, boolean z) {
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}/events/stream");
        mVar.P = true;
        mVar.H("Accept", "text/event-stream");
        mVar.H("anthropic-client-capabilities", p52.b2.C9(p52.t.C0(new String[]{"foreground_v1", z ? "russet_dunlin_v1" : null}), ",", null, null, null, 62));
        mVar.N("sessionId", str);
        mVar.Q(l, "from_sequence_num");
        return mVar.C();
    }
}
