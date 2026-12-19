package j10;

import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class p7 {
    public static final p79.v H = new p79.v("[A-Za-z0-9+/]{8}");
    public static final long J;
    public static final long K;
    public static final long L;
    public final i22.k B;
    public final j11.c C;
    public final j11.p D;
    public final g62.c F;
    public final g12.j G;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        J = p80.l.W(10, mVar);
        K = p80.l.W(10, mVar);
        L = p80.l.W(3, mVar);
    }

    public p7(i22.k kVar, j11.b0 b0Var, j11.p pVar, g62.c cVar, g12.j jVar) {
        this.B = kVar;
        this.C = b0Var;
        this.D = pVar;
        this.F = cVar;
        this.G = jVar;
    }

    public static void B(i22.m mVar, j19.h hVar, long j) {
        String str;
        String id;
        if (hVar == null) {
            o80.k.X();
            return;
        }
        if (hVar instanceof j19.g) {
            str = "channel_id";
        } else {
            str = hVar instanceof j19.f ? "session_id" : "chat_id";
        }
        if (hVar instanceof j19.d) {
            id = ((j19.d) hVar).C.toLowerCase(Locale.ROOT);
            id.getClass();
        } else {
            id = hVar.getId();
        }
        mVar.N(str, id);
        mVar.P = true;
        mVar.R = true;
        mVar.G(j);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x002f A[RETURN] */
    public static Object C(j19.h hVar, long j, p69.g gVar, p2 p2Var) {
        d27.g gVar2;
        Object objInvoke;
        p59.b bVar;
        Object obj = p2Var.CG;
        p51.j.F(obj);
        byte b = p2Var.CH;
        if (b == 0) {
            gVar2 = null;
            if ((hVar instanceof j19.g ? (j19.g) hVar : null) != null) {
            }
            p2Var.CF = j;
            p2Var.CH = (byte) 2;
            objInvoke = gVar.invoke(p2Var);
            bVar = p59.b.CF;
            if (objInvoke == bVar) {
                return bVar;
            }
            return objInvoke;
        }
        if (b != 1) {
            return obj;
        }
        j = p2Var.CF;
        gVar2 = (d27.g) obj;
        gVar = null;
        if (gVar2 != null) {
            return gVar2;
        }
        p2Var.CF = j;
        p2Var.CH = (byte) 2;
        objInvoke = gVar.invoke(p2Var);
        bVar = p59.b.CF;
        if (objInvoke == bVar) {
            return bVar;
        }
        return objInvoke;
    }

    public static String F(j19.h hVar) {
        if (hVar == null) {
            o80.k.X();
            return null;
        }
        if (hVar instanceof j19.g) {
            return "v1/code/channels/{channel_id}/voice-calls";
        }
        return hVar instanceof j19.f ? "v1/code/sessions/{session_id}/voice-calls" : "v1/code/chats/{chat_id}/voice-calls";
    }

    public static d27.b G(String str) {
        return new d27.b(400, new ClaudeApiError$OtherApiError(null, str, 400, null, null, null, null, null, null, null, null, 8184), (p80.j) null, 12);
    }

    public static f33.nb M(q14.n nVar, q14.n nVar2) {
        String strB;
        Long lBJ;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D() || !H.H(b9Var.B())) {
            b9Var = null;
        }
        if (b9Var == null || (strB = b9Var.B()) == null) {
            return null;
        }
        q14.b9 b9Var2 = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
        if (b9Var2 == null || (lBJ = j78.k.BJ(b9Var2)) == null) {
            return null;
        }
        if (lBJ.longValue() < 0) {
            lBJ = null;
        }
        if (lBJ == null) {
            return null;
        }
        long jLongValue = lBJ.longValue();
        p80.h hVar = p80.j.CG;
        return new f33.nb(strB, p80.l.X(jLongValue, p80.m.MILLISECONDS));
    }

    public final Object D(j19.h hVar, String str, p3 p3Var) {
        p51.j.F(p3Var.CG);
        if (!p3Var.CJ) {
            p4 p4Var = new p4(this, hVar, str, (byte) 0);
            p3Var.CJ = true;
            Object objC = C(hVar, L, p4Var, new p2(this, p3Var));
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final Object H(j19.h hVar, String str, p3 p3Var) {
        p0 p0Var;
        Object objC = p3Var.CG;
        p51.j.F(objC);
        if (!p3Var.CJ) {
            p4 p4Var = new p4(this, hVar, str, (byte) 1);
            p3Var.CJ = true;
            objC = C(hVar, K, p4Var, new p2(this, p3Var));
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        d27.f fVar = gVar instanceof d27.f ? (d27.f) gVar : null;
        if (fVar == null || (p0Var = (p0) fVar.CG) == null) {
            return null;
        }
        String str2 = p0Var.B;
        long j = p0Var.C;
        long j30 = p0Var.D;
        f33.nb nbVarM = M(p0Var.F, p0Var.G);
        if (!H.H(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        p80.h hVar2 = p80.j.CG;
        return new j19.t(str2, j, p80.l.X(j30, p80.m.MILLISECONDS), nbVarM);
    }

    public final Object J(j19.h hVar, String str, p58.f fVar) {
        return H(hVar, str, new p3(this, fVar, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0072, code lost:
    
        if (r9 != r2) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0076, code lost:
    
        if (r9 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008c, code lost:
    
        if (r9 == r2) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(j19.h r14, java.lang.String r15, i79.bm r16, j10.bg r17) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.p7.K(j19.h, java.lang.String, i79.bm, j10.bg):java.lang.Object");
    }

    public final Object L(j19.h hVar, String str, i79.bm bmVar, p58.f fVar) {
        return K(hVar, str, bmVar, new bg(this, fVar, (byte) 1));
    }
}
