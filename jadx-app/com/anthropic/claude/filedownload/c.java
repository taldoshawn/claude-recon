package com.anthropic.claude.filedownload;

import c72.bv;
import com.anthropic.claude.core.telemetry.ClaudeRegionUnavailableException;
import f67.x;
import g21.p;
import h24.ch;
import h34.bn;
import h34.cp;
import h34.cr;
import h34.dh;
import h34.dj;
import h34.dk;
import h34.dl;
import h34.dm;
import h34.dn;
import h34.dp;
import h34.dq;
import h34.f9;
import h34.fc;
import h34.g1;
import h34.j1;
import i22.bh;
import i22.bl;
import i22.k;
import i22.r;
import java.io.IOException;
import k42.t;
import p70.b7;
import p70.n;
import p70.q;
import p79.v;
import p80.j;
import p80.l;
import p80.m;
import p90.b9;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final long B;
    public static final v C;
    public static final long D;

    static {
        p80.h hVar = j.CG;
        m mVar = m.MINUTES;
        B = l.W(10, mVar);
        C = new v("bytes (\\d+)-(\\d+)/(\\d+)");
        D = l.W(1, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object B(k kVar, cr crVar, cp cpVar, fc fcVar, dh dhVar, p69.j jVar, ch chVar, x xVar) {
        g29.j jVar2;
        b7 b7Var;
        p69.j jVar3;
        boolean z;
        t rVar;
        boolean z8;
        cp cpVarT = cpVar;
        p69.j jVar4 = jVar;
        Object objT = xVar.CG;
        p51.j.F(objT);
        boolean z10 = xVar.CH;
        bn bnVar = bn.K0;
        bv bvVar = null;
        int i = 14;
        if (z10) {
            b7Var = (b7) xVar.CM;
            jVar2 = (g29.j) xVar.CL;
            p69.j jVar5 = (p69.j) ((n) xVar.CK);
            cpVarT = (cp) xVar.CJ;
            jVar3 = jVar5;
        } else {
            String strF = d03.b7.F(crVar.B);
            if (strF == null) {
                strF = "issued/artifact-download";
            }
            if (J(strF, crVar.B) == null) {
                return new dp(bnVar, bvVar, i);
            }
            g21.k kVar2 = fcVar.B.B;
            g1.C.getClass();
            g21.m mVarP = p.P(kVar2, g1.K());
            boolean zC = mVarP != null ? mVarP.C.C() : true;
            Object objInvoke = dhVar.B.invoke();
            if (((g29.j) objInvoke).J4()) {
                objInvoke = null;
            }
            jVar2 = (g29.j) objInvoke;
            b7Var = new b7();
            b bVar = new b(kVar, strF, crVar, cpVarT, zC, b7Var, jVar2, dhVar, chVar, jVar4);
            xVar.CJ = cpVarT;
            xVar.CK = (n) jVar4;
            xVar.CL = jVar2;
            xVar.CM = b7Var;
            xVar.CH = true;
            objT = b9.T(bVar, xVar);
            p59.b bVar2 = p59.b.CF;
            jVar3 = jVar4;
            if (objT == bVar2) {
                return bVar2;
            }
        }
        d27.g gVar = (d27.g) objT;
        bv bvVar2 = (bv) b7Var.CF;
        if (jVar2 != null) {
            z = jVar2.J4();
        }
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            dn dnVar = (dn) ((d27.f) gVar).CG;
            if (q.H(dnVar, dm.CH)) {
                return new dp(bn.CP, bvVar, i);
            }
            if (q.H(dnVar, dl.CH) || q.H(dnVar, dk.CH)) {
                return new dp(bn.CH, bvVar, i);
            }
            if (!(dnVar instanceof dj)) {
                o80.k.X();
                return null;
            }
            i22.t tVar = ((dj) dnVar).B;
            if (tVar == null) {
                o80.k.X();
                return null;
            }
            if (tVar instanceof r) {
                IOException iOException = ((r) tVar).JX;
                jVar3.invoke("writing the file to app storage failed", iOException);
                return new dp(j1.B9(iOException), bvVar, i);
            }
            try {
                String str = ((dj) dnVar).C;
                if (str != null) {
                    cpVarT = cpVarT.T(str);
                }
                return new dq(cpVarT);
            } catch (IOException e) {
                jVar3.invoke("naming the file in app storage failed", e);
                return new dp(j1.B9(e), bvVar, i);
            }
        }
        if (gVar instanceof d27.b) {
            int i24 = ((d27.b) gVar).CF;
            bn bnVarG = j1.G(i24);
            Integer numValueOf = Integer.valueOf(i24);
            p76.n nVar = f9.B;
            int i39 = nVar.CF;
            if (i24 > nVar.CG || i39 > i24) {
                numValueOf = null;
            }
            return new dp(bnVarG, numValueOf != null ? f9.G(numValueOf.intValue()) : null, 12);
        }
        d27.c cVar = (d27.c) gVar;
        Throwable th = cVar.B;
        if (th instanceof NoAnswerException) {
            bnVar = bn.CL;
        } else {
            if (!g59.q.J(th)) {
                jVar3.invoke("fetch failed", cVar.B);
            }
            th = cVar.B;
            if (th instanceof IOException) {
                bnVar = bn.CK;
            }
        }
        p76.n nVar2 = f9.B;
        p51.p pVar = g59.q.B;
        bv bvVar3 = th instanceof ClaudeRegionUnavailableException ? new bv(th) : null;
        if (bvVar3 != null) {
            bvVar2 = bvVar3;
        } else if (cVar.B instanceof NoAnswerException) {
            bvVar2 = null;
        }
        if (d27.n.Q(cVar)) {
            rVar = k42.n.CH;
        } else {
            rVar = null;
            if (d27.n.J(cVar)) {
                if (!z) {
                    rVar = k42.k.CH;
                }
            } else if (g59.q.G(cVar.B)) {
                rVar = new k42.r(1, false, true);
            }
        }
        if (z && (gVar instanceof d27.c)) {
            d27.c cVar2 = (d27.c) gVar;
            if (g59.r.G(cVar2.B) && !g59.q.G(cVar2.B)) {
                z8 = cVar.B instanceof NoAnswerException ? false : true;
            }
        }
        return new dp(bnVar, bvVar2, rVar, z8);
    }

    public static final Object C(k kVar, cr crVar, cp cpVar, fc fcVar, dh dhVar, p69.j jVar, ch chVar, p58.f fVar) {
        return B(kVar, crVar, cpVar, fcVar, dhVar, jVar, chVar, new x(fVar, (byte) 7));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004e A[PHI: r0 r3 r14
      0x004e: PHI (r0v1 h34.fl) = (r0v3 h34.fl), (r0v5 h34.fl) binds: [B:10:0x004c, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x004e: PHI (r3v2 java.lang.Object) = (r3v4 java.lang.Object), (r3v0 java.lang.Object) binds: [B:10:0x004c, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x004e: PHI (r14v1 h34.jm) = (r14v2 h34.jm), (r14v4 h34.jm) binds: [B:10:0x004c, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0054  */
    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x007b  */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:9:0x0038 A[PHI: r0 r14
      0x0038: PHI (r0v3 h34.fl) = (r0v0 h34.fl), (r0v1 h34.fl), (r0v5 h34.fl) binds: [B:8:0x0021, B:29:0x00c2, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r14v2 h34.jm) = (r14v0 h34.jm), (r14v1 h34.jm), (r14v6 h34.jm) binds: [B:8:0x0021, B:29:0x00c2, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Path cross not found for [B:15:0x0066, B:17:0x006c], limit reached: 33 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c2 -> B:9:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static java.lang.Object F(i22.k r9, java.lang.String r10, java.lang.String r11, h34.gf r12, java.lang.String r13, h34.jm r14, g78.d r15, g06.b r16) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.filedownload.c.F(i22.k, java.lang.String, java.lang.String, h34.gf, java.lang.String, h34.jm, g78.d, g06.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static final boolean G(bl blVar) {
        boolean z;
        String strD = blVar.D("Content-Encoding");
        if (strD != null) {
            z = p79.x.D1(strD);
        }
        return !z;
    }

    public static final boolean H(d27.g gVar) {
        if ((gVar instanceof d27.b) && ((d27.b) gVar).CF == 416) {
            return true;
        }
        return (gVar instanceof d27.f) && q.H(((d27.f) gVar).CG, dl.CH);
    }

    public static final i22.n J(String str, String str2) {
        try {
            i22.m mVar = new i22.m(bh.CF, str);
            mVar.D = str2;
            mVar.Q = false;
            return mVar.C();
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
