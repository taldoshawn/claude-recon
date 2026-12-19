package com.anthropic.claude.filedownload;

import b05.dh;
import c67.bh;
import com.anthropic.claude.networking.http.BodyOverLimit;
import e98.bk;
import f45.m;
import g21.k;
import g25.n;
import g59.b1;
import g59.z;
import g82.fh;
import g92.r;
import g92.s;
import g92.w;
import h14.bp;
import h34.bn;
import h34.cn;
import h34.cp;
import h34.cq;
import h34.d2;
import h34.d3;
import h34.d4;
import h34.d5;
import h34.d6;
import h34.d7;
import h34.d8;
import h34.d9;
import h34.dc;
import h34.fq;
import h34.g1;
import h34.h6;
import h34.j1;
import h34.km;
import h34.lq;
import h34.lr;
import h34.ls;
import h34.lt;
import h34.lv;
import h34.m4;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import org.chromium.net.R;
import p51.b2;
import p51.q;
import p52.bb;
import p69.j;
import p90.b9;
import p90.c7;
import p90.cx;
import p92.p;
import q41.b7;
import q41.bf;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements w {
    public final h6 B;
    public final /* synthetic */ m4 B0;
    public final p C;
    public final r D;
    public final p69.g F;
    public final AtomicBoolean G;
    public final boolean H;
    public final long J;
    public final int K;
    public final d3 L;
    public final long M;
    public volatile s N;
    public volatile bk P;
    public volatile boolean Q;
    public volatile cp R;
    public volatile cx S;
    public volatile boolean T;
    public volatile dh V;
    public volatile Long W;
    public volatile q X;
    public boolean Z;

    public f(m4 m4Var, h6 h6Var, p pVar, r rVar, p69.g gVar, AtomicBoolean atomicBoolean) {
        this.B0 = m4Var;
        this.B = h6Var;
        this.C = pVar;
        this.D = rVar;
        this.F = gVar;
        this.G = atomicBoolean;
        boolean z = false;
        if (!P()) {
            k kVar = m4Var.N.B;
            g1.C.getClass();
            if (g21.p.C(kVar, g1.M())) {
                z = true;
            }
        }
        this.H = z;
        this.J = m4Var.Q.B();
        this.K = R.string._0_resource_name_obfuscated_res_0x7f1411ae;
        this.L = new d3(8);
        this.M = m4Var.J.B();
    }

    @Override // g92.w
    public final void B() {
        try {
            V(null);
        } finally {
            L();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014 A[PHI: r2
      0x0014: PHI (r2v1 g92.s) = (r2v0 g92.s), (r2v3 g92.s) binds: [B:3:0x0003, B:9:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    @Override // g92.w
    public final s C() {
        s sVar = this.N;
        if (sVar == null) {
            bk bkVar = this.P;
            if (bkVar != null) {
                sVar = (s) bkVar.CF;
                if (this.V != null) {
                    sVar = null;
                }
            } else {
                sVar = null;
            }
            if (sVar != null) {
                if (!this.T) {
                    if (T()) {
                        return sVar;
                    }
                    G(d5.CH, null);
                    L();
                    return null;
                }
            }
        } else if (!this.T) {
            if (T()) {
                return sVar;
            }
            G(d5.CH, null);
            L();
            return null;
        }
        return null;
    }

    @Override // g92.w
    public final void F() {
        this.Q = true;
        q qVar = this.X;
        if (qVar != null) {
            AtomicReference atomicReference = this.B0.V;
            loop0: while (true) {
                Object obj = atomicReference.get();
                Map mapBF = p52.bk.BF((Map) obj, qVar);
                do {
                    if (atomicReference.compareAndSet(obj, mapBF)) {
                        break loop0;
                    }
                } while (atomicReference.get() == obj);
            }
        }
        long jB = this.B0.J.B();
        cx cxVar = this.S;
        if (cxVar != null) {
            if (this.N != null) {
                cxVar = null;
            }
            if (cxVar != null) {
                m4 m4Var = this.B0;
                b9.BF(m4Var.G, m4Var.H.B(), 0, new c86.r((Object) cxVar, (Object) this, jB, (byte) 11), 2);
                return;
            }
        }
        V(Long.valueOf(jB));
    }

    public final void G(d8 d8Var, g35.h hVar) {
        this.V = new dh((Object) d8Var, this.B0.J.B(), (byte) 13);
    }

    public final void H(p69.b bVar) {
        R(new bh(new bp(bVar, (byte) 12), this, this.B0));
    }

    public final boolean J() {
        return this.H;
    }

    public final boolean K() {
        cx cxVar = this.S;
        if (cxVar == null || !cxVar.F()) {
            Long l = this.W;
            if (l == null) {
                return false;
            }
            m4 m4Var = this.B0;
            if (m4Var.J.B() - l.longValue() >= 300000) {
                return false;
            }
        }
        return true;
    }

    public final void L() {
        this.T = true;
        cx cxVar = this.S;
        if (cxVar == null) {
            return;
        }
        cxVar.J(null);
        m4 m4Var = this.B0;
        b9.BF(m4Var.G, m4Var.H.C(), 0, new fh(cxVar, this, this.B0, (byte) 17), 2);
    }

    public final g35.h M(lv lvVar, p69.g gVar) {
        if (lvVar instanceof lt) {
            if (!((lt) lvVar).CF) {
                return N(gVar);
            }
            g35.h hVarN = N(new m(gVar, (byte) 28));
            if (hVarN == null) {
                b1 b1Var = b1.B;
                b1.V("drag_out.document_text_readied_as_txt", bb.CF);
            }
            return hVarN;
        }
        if (lvVar instanceof lq) {
            lq lqVar = (lq) lvVar;
            d8 d8Var = lqVar.CG;
            g35.h hVar = new g35.h(lqVar.CF);
            G(d8Var, hVar);
            return hVar;
        }
        if (!p70.q.H(lvVar, lr.CH)) {
            if (p70.q.H(lvVar, ls.CH)) {
                return null;
            }
            o80.k.X();
            return null;
        }
        d5 d5Var = d5.CH;
        g35.h hVar2 = new g35.h(this.K);
        if (!this.Q) {
            hVar2 = null;
        }
        G(d5Var, hVar2);
        return hVar2;
    }

    public final g35.h N(p69.g gVar) {
        cp cpVar = this.R;
        if (cpVar == null) {
            d3 d3Var = this.L;
            g35.h hVar = new g35.h(this.K);
            G(d3Var, hVar);
            return hVar;
        }
        if (T()) {
            d5 d5Var = d5.CH;
            g35.h hVar2 = new g35.h(this.K);
            G(d5Var, hVar2);
            return hVar2;
        }
        s sVarJ = null;
        if (this.P != null) {
            m4 m4Var = this.B0;
            sVarJ = m4Var.J(cpVar, ((n) m4Var.C).B(cpVar.H), gVar);
            if (sVarJ == null) {
                d3 d3Var2 = this.L;
                g35.h hVar3 = new g35.h(this.K);
                G(d3Var2, hVar3);
                return hVar3;
            }
        }
        try {
            String strN = cpVar.N();
            if (sVarJ != null || (sVarJ = this.B0.J(cpVar, strN, gVar)) != null) {
                this.N = sVarJ;
                this.W = Long.valueOf(this.B0.J.B());
                return null;
            }
            d3 d3Var3 = this.L;
            g35.h hVar4 = new g35.h(this.K);
            G(d3Var3, hVar4);
            return hVar4;
        } catch (IOException e) {
            this.B0.getClass();
            b1 b1Var = b1.B;
            b1.L(e, "Drag-out copy failed", z.CG, 8);
            bn bnVarB9 = j1.B9(e);
            d3 d3Var4 = new d3(j1.J(bnVarB9));
            g35.h hVar5 = new g35.h(j1.R(bnVarB9, this.K));
            G(d3Var4, hVar5);
            return hVar5;
        }
    }

    public final boolean P() {
        return this.D == null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r2.C6(r7) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        if (p90.b9.BX(r3, r4, r7) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v7, types: [p70.b2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(d39.b2 r6, h34.jl r7) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r0 = r7.CG
            p59.b r1 = p59.b.CF
            byte r2 = r7.CH
            r3 = 1
            if (r2 == 0) goto L1d
            java.lang.Object r6 = r7.CK
            p70.b2 r6 = (p70.b2) r6
            if (r2 == r3) goto L15
            p51.j.F(r0)     // Catch: java.lang.Throwable -> L13
            goto L53
        L13:
            r7 = move-exception
            goto L61
        L15:
            java.lang.Object r2 = r7.CJ
            d39.b2 r2 = (d39.b2) r2
            p51.j.F(r0)     // Catch: java.lang.Throwable -> L13
            goto L37
        L1d:
            p70.b2 r0 = d98.fq.S(r0)
            p90.cx r2 = r5.S     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L35
            r7.CJ = r6     // Catch: java.lang.Throwable -> L32
            r7.CK = r0     // Catch: java.lang.Throwable -> L32
            r7.CH = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r2.C6(r7)     // Catch: java.lang.Throwable -> L32
            if (r2 != r1) goto L35
            goto L52
        L32:
            r7 = move-exception
            r6 = r0
            goto L61
        L35:
            r2 = r6
            r6 = r0
        L37:
            g92.s r0 = r5.C()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L53
            p90.cr r3 = p90.cr.CG     // Catch: java.lang.Throwable -> L13
            h34.l8 r4 = new h34.l8     // Catch: java.lang.Throwable -> L13
            r4.<init>(r6, r2, r0)     // Catch: java.lang.Throwable -> L13
            r0 = 0
            r7.CJ = r0     // Catch: java.lang.Throwable -> L13
            r7.CK = r6     // Catch: java.lang.Throwable -> L13
            r0 = 2
            r7.CH = r0     // Catch: java.lang.Throwable -> L13
            java.lang.Object r7 = p90.b9.BX(r3, r4, r7)     // Catch: java.lang.Throwable -> L13
            if (r7 != r1) goto L53
        L52:
            return r1
        L53:
            boolean r7 = r6.CF     // Catch: java.lang.Throwable -> L13
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Throwable -> L13
            boolean r6 = r6.CF
            if (r6 != 0) goto L60
            r5.L()
        L60:
            return r7
        L61:
            boolean r6 = r6.CF
            if (r6 != 0) goto L68
            r5.L()
        L68:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.filedownload.f.Q(d39.b2, h34.jl):java.lang.Object");
    }

    public final void R(j jVar) {
        if (this.B0.L.D()) {
            return;
        }
        m4 m4Var = this.B0;
        cx cxVarBF = b9.BF(m4Var.G, m4Var.H.C(), 0, new km((Object) this, (Object) jVar, (Object) this.B0, (byte) 1), 2);
        cxVarBF.BM(new h14.h6((Object) this, (byte) 19));
        this.S = cxVarBF;
    }

    public final void S(String str, p69.g gVar, Object obj) {
        m4 m4Var = this.B0;
        if (!this.H) {
            m4Var.getClass();
            return;
        }
        if (((Set) m4Var.T.get()).contains(str)) {
            return;
        }
        dc dcVar = this.B0.B;
        cp cpVarW = W(str);
        bk bkVar = null;
        if (cpVarW != null) {
            m4 m4Var2 = this.B0;
            dc dcVar2 = m4Var2.B;
            h02.w wVar = new h02.w(this, str, obj, (byte) 21);
            s sVarB = ((h34.k) dcVar2).B(((n) m4Var2.C).B(cpVarW.H), gVar);
            if (sVarB != null) {
                bkVar = new bk(sVarB, new fq(sVarB.B, wVar));
            }
        }
        this.P = bkVar;
    }

    public final boolean T() {
        m4 m4Var = this.B0;
        try {
            return m4Var.L.D() || m4Var.M.M() || !this.B.B();
        } catch (Exception e) {
            m4Var.getClass();
            b1 b1Var = b1.B;
            b1.L(e, "Drag-out copy failed", z.CG, 8);
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    public final void V(Long l) {
        d8 d8Var;
        if (this.D == null || this.Z || this.B0.L.D()) {
            return;
        }
        this.Z = true;
        long jB = this.B0.J.B();
        dh dhVar = this.V;
        if (l != null && dhVar == null) {
            d8Var = d6.CH;
        } else if (T()) {
            d8Var = d5.CH;
        } else if (dhVar != null) {
            d8Var = (d8) dhVar.CH;
        } else {
            d8Var = this.N != null ? d4.CH : d2.CH;
        }
        if (dhVar != null) {
            if (!(d8Var instanceof d3) && !p70.q.H(d8Var, d7.CH)) {
                dhVar = null;
            }
            if (dhVar != null) {
                jB = dhVar.CG;
            } else if (l != null) {
                jB = l.longValue();
            }
        } else if (l != null) {
            jB = l.longValue();
        }
        try {
            this.F.invoke(new d9(d8Var, this.D, jB - this.M));
        } catch (Exception e) {
            b1 b1Var = b1.B;
            b1.L(e, "Drag-out report failed", null, 12);
        }
    }

    public final cp W(String str) {
        m4 m4Var = this.B0;
        if (!m4Var.G(m4Var.F.C("dragout"))) {
            return null;
        }
        cq cqVar = m4Var.P;
        cqVar.getClass();
        long j = this.J;
        cp cpVarM = cqVar.M(String.valueOf(j), str, new h34.bp(j), cqVar.H());
        if (m4Var.H(cpVarM.H, "dragout")) {
            return cpVarM;
        }
        return null;
    }

    public final void X(int i) {
        if (P() || this.T) {
            return;
        }
        if ((this.Q || !T()) && !this.G.getAndSet(true)) {
            this.C.G(new k42.g(new g35.h(i), null, null, null, 0, 30));
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    public final lv Z(String str, int i, final c7 c7Var, q41.n nVar, boolean z, boolean z8) {
        lv ltVar;
        boolean z10;
        dc dcVar = this.B0.B;
        cp cpVarW = W(str);
        if (cpVarW == null) {
            return new lq(this.K, this.L);
        }
        try {
            b7 b7Var = q41.w.CF;
            bf bfVarJ = cpVarW.H.J();
            if (bfVarJ == null) {
                throw new IllegalStateException("Required value was null.");
            }
            b7Var.W(bfVarJ, true);
            m4 m4Var = this.B0;
            synchronized (m4Var.S) {
                m4Var.R.add(cpVarW);
            }
            this.R = cpVarW;
            try {
                if (z8) {
                    try {
                        dc dcVar2 = this.B0.B;
                    } catch (SharedDragOutStore$PressLetGo unused) {
                        ls lsVar = ls.CH;
                        this.B0.D(cpVarW);
                        return lsVar;
                    }
                }
                Object objZ = h02.bn.Z(nVar, new cn((Object) cpVarW, (byte) 0), 31457280L, new p69.g() { // from class: com.anthropic.claude.filedownload.d
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        ((Long) obj).getClass();
                        if (c7Var.F()) {
                            return b2.B;
                        }
                        throw new SharedDragOutStore$PressLetGo();
                    }
                });
                g51.c cVar = (g51.c) objZ;
                byte b = 0;
                if (!(cVar instanceof i22.s)) {
                    b = -2;
                    if (cVar instanceof i22.r) {
                        b = 1;
                    }
                }
                if (b == -1) {
                    throw new NoWhenBranchMatchedException();
                }
                if (b != 0) {
                    if (((i22.r) objZ).JX instanceof BodyOverLimit) {
                        ltVar = new lq(i, d7.CH);
                    } else {
                        bn bnVarB9 = j1.B9(((i22.r) objZ).JX);
                        ltVar = new lq(j1.R(bnVarB9, this.K), new d3(j1.J(bnVarB9)));
                    }
                } else {
                    if (c7Var.F()) {
                        if (T()) {
                            ltVar = lr.CH;
                        } else {
                            ltVar = new lt(z);
                            z10 = true;
                        }
                        if (!z10) {
                            this.B0.D(cpVarW);
                        }
                        return ltVar;
                    }
                    ltVar = ls.CH;
                }
                z10 = false;
                if (!z10) {
                    this.B0.D(cpVarW);
                }
                return ltVar;
            } catch (Throwable th) {
                this.B0.D(cpVarW);
                throw th;
            }
        } catch (IOException unused2) {
            return new lq(this.K, this.L);
        }
    }

    public /* synthetic */ f(m4 m4Var, h6 h6Var, p pVar, r rVar, p69.g gVar) {
        this(m4Var, h6Var, pVar, rVar, gVar, new AtomicBoolean(false));
    }
}
