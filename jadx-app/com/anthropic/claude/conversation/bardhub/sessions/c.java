package com.anthropic.claude.conversation.bardhub.sessions;

import c61.cr6;
import c61.cs0;
import c61.d78;
import c61.d80;
import c84.fg;
import com.anthropic.claude.bardhub.BardError;
import com.anthropic.claude.core.telemetry.SilentException;
import d27.g;
import d98.n9;
import f04.fs;
import f11.l;
import f60.b1;
import f60.hk;
import f60.hl;
import f60.hm;
import f60.hn;
import f60.hp;
import f60.hq;
import f62.c0;
import f78.bm;
import f88.jl;
import f88.jm;
import f88.mz;
import g59.b2;
import g59.m;
import g59.q;
import g59.z;
import i22.bh;
import i22.n;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import k32.f5;
import p51.j;
import p52.t;
import p52.v;
import p58.f;
import p58.k;
import p79.b5;
import p90.b4;
import p90.b9;
import q14.w;
import q41.p;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements hq {
    public static final Set J = t.D9(new String[]{"", "application/octet-stream"});
    public final l B;
    public final c0 C;
    public final c0 D;
    public final k F;
    public final q00.k G;
    public final q00.k H;

    public c(l lVar, c0 c0Var, c0 c0Var2, b4 b4Var) {
        this.B = lVar;
        this.C = c0Var;
        this.D = c0Var2;
        this.F = b4Var;
        int i = q00.l.B;
        this.G = new q00.k(4);
        this.H = new q00.k(2);
    }

    public static hp B(byte[] bArr, String str) {
        if (bArr[0] != 60 && !b5.C5(str, "image/svg", false)) {
            return new hn(bArr, str);
        }
        C(new m("not a bitmap"), null);
        return hl.CH;
    }

    public static void C(m mVar, i28.b bVar) {
        b2 b2VarBC = g04.b.BC("outcome", mVar);
        String str = bVar != null ? bVar.CF : null;
        b1.D("session image read", b2VarBC, g04.b.BC("code", str != null ? new m(str) : null));
    }

    public static void D(Exception exc, String str) {
        String strB4 = i3.b.B4(exc);
        g59.b1 b1Var = g59.b1.B;
        SilentException silentException = new SilentException("session image read failed: ".concat(strB4));
        Map mapSingletonMap = Collections.singletonMap("code", str);
        mapSingletonMap.getClass();
        g59.b1.M(b1Var, silentException, null, z.CG, mapSingletonMap, v.T("session-image-read-failed", str, strB4), 18);
    }

    public static Object F(f78.b2 b2Var, jm jmVar, n9 n9Var) {
        Object objZ = n9Var.CG;
        j.F(objZ);
        if (!n9Var.CH) {
            b9.X(n9Var.getContext());
            n9Var.CH = true;
            objZ = fs.Z(b2Var, jmVar, n9Var);
            Object obj = p59.b.CF;
            if (objZ == obj) {
                return obj;
            }
        }
        return Boolean.valueOf(objZ == bm.CF);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf A[PHI: r3 r4 r6 r12 r13 r14
      0x00cf: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v0 java.lang.Object) binds: [B:37:0x00cd, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r4v5 q00.k) = (r4v2 q00.k), (r4v13 q00.k) binds: [B:37:0x00cd, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r6v4 f78.b2) = (r6v3 f78.b2), (r6v8 f78.b2) binds: [B:37:0x00cd, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String) binds: [B:37:0x00cd, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r13v2 f88.mz) = (r13v1 f88.mz), (r13v9 f88.mz) binds: [B:37:0x00cd, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r14v2 boolean) = (r14v1 boolean), (r14v7 boolean) binds: [B:37:0x00cd, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103 A[DONT_INVERT, PHI: r5 r8 r12 r13 r14
      0x0103: PHI (r5v5 f60.hp) = (r5v3 f60.hp), (r5v6 f60.hp), (r5v6 f60.hp) binds: [B:42:0x00d9, B:46:0x0100, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r8v1 boolean) = (r8v0 boolean), (r8v0 boolean), (r8v2 boolean) binds: [B:42:0x00d9, B:46:0x0100, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v4 java.lang.String), (r12v4 java.lang.String) binds: [B:42:0x00d9, B:46:0x0100, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r13v3 f88.mz) = (r13v2 f88.mz), (r13v4 f88.mz), (r13v4 f88.mz) binds: [B:42:0x00d9, B:46:0x0100, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r14v3 boolean) = (r14v2 boolean), (r14v4 boolean), (r14v4 boolean) binds: [B:42:0x00d9, B:46:0x0100, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0105  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f8, code lost:
    
        if (r3 != r7) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0149, code lost:
    
        if (r3 == r7) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(java.lang.String r12, f88.mz r13, boolean r14, e37.b1 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.bardhub.sessions.c.G(java.lang.String, f88.mz, boolean, e37.b1):java.lang.Object");
    }

    public final Object H(String str, mz mzVar, boolean z, f fVar) {
        return G(str, mzVar, z, new e37.b1(this, fVar, (byte) 8));
    }

    public final Object J(String str, fg fgVar, f74.m mVar) {
        Object objS = mVar.CG;
        boolean z = mVar.CJ;
        hk hkVar = hk.CH;
        try {
            if (z) {
                j.F(objS);
            } else {
                j.F(objS);
                cr6 cr6Var = new cr6(j77.z.C1(str), new d80(fgVar.B, fgVar.C, fgVar.D, p.CJ), null, 65518);
                d85.d dVar = (d85.d) this.B.invoke(new f5(str));
                mVar.CJ = true;
                objS = dVar.S(cr6Var, mVar);
                p59.b bVar = p59.b.CF;
                if (objS == bVar) {
                    return bVar;
                }
            }
            d78 d78Var = ((cs0) objS).CM;
            if (d78Var != null) {
                p pVar = d78Var.CJ;
                if (pVar.L() != 0) {
                    return B(pVar.B2(), d78Var.CK);
                }
            }
            D(new HubSessionImageReader$NoPictureInAnswer(), "empty");
            return hkVar;
        } catch (BardError e) {
            w wVar = f70.v.B;
            i28.b bVarH = f70.v.H(e);
            jm jmVarBZ = fs.BZ(e, jl.CF);
            if (jmVarBZ != null) {
                hm hmVar = new hm(jmVarBZ);
                C(new m("refused"), bVarH);
                return hmVar;
            }
            if (q.J(e) || bVarH == i28.b.RESOURCE_EXHAUSTED || bVarH == i28.b.UNAVAILABLE || bVarH == i28.b.DEADLINE_EXCEEDED) {
                return hkVar;
            }
            boolean z8 = e instanceof BardError.Terminal;
            i28.b bVar2 = i28.b.NOT_FOUND;
            if (z8 && bVarH == bVar2 && p70.q.H(f70.v.BF(e), "cowork_session_not_enabled")) {
                C(new m("refused"), bVarH);
                return hkVar;
            }
            if (z8 && bVarH == bVar2) {
                C(new m("not found"), bVarH);
                return hl.CH;
            }
            if (z8 && (bVarH == i28.b.PERMISSION_DENIED || bVarH == i28.b.FAILED_PRECONDITION || f70.v.BM(e) != null)) {
                C(new m("refused"), bVarH);
                return hkVar;
            }
            D(e, bVarH != null ? bVarH.CF : "none");
            return hkVar;
        } catch (CancellationException e14) {
            throw e14;
        } catch (Exception e97) {
            D(e97, "none");
            return hkVar;
        }
    }

    public final Object K(String str, f74.m mVar) {
        Object objG = mVar.CG;
        boolean z = mVar.CJ;
        hk hkVar = hk.CH;
        try {
            if (z) {
                j.F(objG);
            } else {
                j.F(objG);
                i22.k kVar = (i22.k) this.C.invoke();
                i22.m mVar2 = new i22.m(bh.CF, "issued/session-picture");
                mVar2.D = str;
                mVar2.Q = true;
                mVar2.P = true;
                n nVarC = mVar2.C();
                b bVar = new b(1, this, null, "", "d7193697f432", 0);
                mVar.CJ = true;
                objG = kVar.G(nVarC, bVar, mVar);
                p59.b bVar2 = p59.b.CF;
                if (objG == bVar2) {
                    return bVar2;
                }
            }
            g gVar = (g) objG;
            if (gVar instanceof d27.f) {
                return (hp) ((d27.f) gVar).CG;
            }
            if ((gVar instanceof d27.b) && ((d27.b) gVar).CF == 404) {
                C(new m("not found"), null);
                return hl.CH;
            }
            if (gVar instanceof d27.d) {
                return hkVar;
            }
            o80.k.X();
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            D(e14, "link");
            return hkVar;
        }
    }
}
