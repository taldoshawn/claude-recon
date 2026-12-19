package com.anthropic.claude.app.onboarding;

import b70.b5;
import c67.bn;
import c67.p;
import c68.b1;
import c68.bs;
import c70.gp;
import c72.bb;
import c72.bv;
import c72.c7;
import c78.cf;
import c78.df;
import c78.fs;
import c78.fv;
import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import d27.w;
import d37.fh;
import d37.km;
import d38.gr;
import d51.b4;
import d51.bc_;
import d51.bf;
import d51.bh;
import d51.bk;
import d51.bl;
import d51.cz;
import d51.d2;
import d51.z;
import d56.bm;
import d56.bp;
import d56.s;
import d57.b3;
import f75.q;
import g06.t;
import g66.b2;
import g66.bg;
import g67.v;
import h52.x;
import h9.cj;
import h9.dl;
import i33.bw;
import i33.bx;
import i60.b7;
import i70.b6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k32.dg;
import p52.b9;
import p90.b8;
import p90.cx;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends t {
    public static final long M7;
    public static final long M8;
    public static final long M9;
    public static final long MB;
    public static final /* synthetic */ int MC = 0;
    public final bk CG;
    public final g67.h CH;
    public final c78.l CJ;
    public final g68.k CK;
    public final b1 CL;
    public final g21.k CM;
    public final v CN;
    public final bg CP;
    public final s JX;
    public final i10.d JZ;
    public final bb K0;
    public final bs K1;
    public final bx K2;
    public final k64.n K3;
    public final bc_ K4;
    public final bf K5;
    public final g69.f K6;
    public final b3 K7;
    public final h68.b K8;
    public final bl K9;
    public final p92.k KB;
    public final p92.k KC;
    public final d53.g KD;
    public cx KF;
    public final h9.b3 KG;
    public final cj KH;
    public boolean KJ;
    public boolean KK;
    public String KL;
    public b7 KM;
    public boolean KN;
    public final d53.d KP;
    public boolean KQ;
    public final q00.d KR;
    public boolean KS;
    public boolean KT;
    public b5 KV;
    public b KW;
    public Set KX;
    public final cj KZ;
    public final cj L0;
    public final cj L1;
    public final cj L2;
    public final cj L3;
    public final cj L4;
    public final p92.k L5;
    public boolean L6;
    public Map L7;
    public d51.b1 L8;
    public final cj L9;
    public final cj LB;
    public l58.n LC;
    public final cj LD;
    public final cj LF;
    public final cj LG;
    public final g62.d LH;
    public p51.k LJ;
    public p51.k LK;
    public final cj LL;
    public final cj LM;
    public final cj LN;
    public boolean LP;
    public d51.h LQ;
    public b6 LR;
    public boolean LS;
    public cz LT;
    public d2 LV;
    public cx LW;
    public boolean LX;
    public boolean LZ;
    public boolean M0;
    public final cj M1;
    public final cj M2;
    public final cj M3;
    public final cj M4;
    public boolean M5;
    public final cj M6;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        M7 = p80.l.W(5, mVar);
        M8 = p80.l.W(3, mVar);
        M9 = p80.l.W(10, mVar);
        MB = p80.l.W(2, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    public f(p pVar, bk bkVar, b2 b2Var, g67.h hVar, c78.l lVar, g68.k kVar, b1 b1Var, g21.k kVar2, v vVar, bg bgVar, s sVar, i10.d dVar, bb bbVar, g12.j jVar, bs bsVar, g62.c cVar, bx bxVar, k64.n nVar, bc_ bc_Var, bf bfVar, c97.k kVar3, x xVar, g73.b bVar, g69.f fVar, b3 b3Var, h68.b bVar2) {
        boolean z;
        super(jVar);
        this.CG = bkVar;
        this.CH = hVar;
        this.CJ = lVar;
        this.CK = kVar;
        this.CL = b1Var;
        this.CM = kVar2;
        this.CN = vVar;
        this.CP = bgVar;
        this.JX = sVar;
        this.JZ = dVar;
        this.K0 = bbVar;
        this.K1 = bsVar;
        this.K2 = bxVar;
        this.K3 = nVar;
        this.K4 = bc_Var;
        this.K5 = bfVar;
        this.K6 = fVar;
        this.K7 = b3Var;
        this.K8 = bVar2;
        if (hVar.Q()) {
            List list = hVar.G().J;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        g21.k kVar4 = this.CG.B;
                        bh.C.getClass();
                        if (g21.p.C(kVar4, bh.K())) {
                        }
                    } else if (cf.N(((df) it.next()).B)) {
                    }
                }
            } else {
                g21.k kVar5 = this.CG.B;
                bh.C.getClass();
                z = g21.p.C(kVar5, bh.K());
            }
        }
        bl blVar = new bl(bkVar, b2Var, bgVar, pVar, z);
        this.K9 = blVar;
        this.KB = i3.b.J();
        this.KC = i3.b.J();
        this.KD = new d53.g(this.CF, true, new z(this, (byte) 0));
        h9.bs bsVar2 = h9.bs.CL;
        d51.s sVar2 = new d51.s(this, (byte) 7);
        q qVar = dl.B;
        this.KG = new h9.b3(bsVar2, sVar2);
        this.KH = h9.j.BH(Boolean.TRUE);
        this.KL = "";
        this.KM = new b7("", 0L, "");
        this.KP = new d53.d(this.CF, this.CP.D, kVar3, xVar, bVar, cVar, new z(this, (byte) 1), this.K5, new z(this, (byte) 2));
        this.KR = new q00.d();
        Boolean bool = Boolean.FALSE;
        this.KZ = h9.j.BH(bool);
        this.L0 = h9.j.BH(bool);
        this.L1 = h9.j.BH(bool);
        this.L2 = h9.j.BH(blVar.F ? bool : null);
        g21.k kVar6 = this.CG.B;
        bh.C.getClass();
        fs fsVar = (fs) g21.p.J(kVar6, bh.X(), j82.g.BJ(), g59.z.CH);
        List list2 = fsVar != null ? fsVar.B : null;
        this.L3 = h9.j.BH(bp.G(list2 == null ? b9.CF : list2));
        this.L4 = h9.j.BH(this.CG.F());
        this.L5 = i3.b.J();
        this.L9 = h9.j.BH("");
        this.LB = h9.j.BH(null);
        this.LD = h9.j.BH(bool);
        this.LF = h9.j.BH(bool);
        this.LG = h9.j.BH(bool);
        this.LH = g62.f.B(cVar);
        this.LL = h9.j.BH(null);
        this.LM = h9.j.BH(null);
        this.LN = h9.j.BH(bool);
        this.M1 = h9.j.BH(bool);
        this.M2 = h9.j.BH(bool);
        this.M3 = h9.j.BH(bool);
        this.M4 = h9.j.BH(bool);
        this.M5 = true;
        this.M6 = h9.j.BH(bool);
    }

    public static d27.b P3(String str, String str2) {
        return new d27.b(0, new ClaudeApiError$OtherApiError(str2, null, null, str, null, null, null, null, null, null, null, 8176), (p80.j) null, 12);
    }

    public final boolean M8() {
        return ((Boolean) this.LD.getValue()).booleanValue();
    }

    public final void NZ() {
        cx cxVar = this.KF;
        p58.f fVar = null;
        if (cxVar != null) {
            cxVar.J(null);
        }
        d53.g gVar = this.KD;
        if (gVar.B() == null) {
            return;
        }
        gVar.F.setValue(null);
        gVar.G = p90.b9.BF(gVar.B, null, 0, new w((byte) 3, 2, fVar), 3);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r3 r4
      0x003a: PHI (r3v2 d51.cz) = (r3v1 d51.cz), (r3v4 d51.cz) binds: [B:17:0x0038, B:6:0x0013] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r4v2 java.lang.Object) = (r4v1 java.lang.Object), (r4v0 java.lang.Object) binds: [B:17:0x0038, B:6:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (h45.b7.F(r6, r7) == r5) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P0(c72.c7 r7) {
        /*
            r6 = this;
            java.lang.Object r4 = r7.CG
            p51.j.F(r4)
            byte r0 = r7.CH
            p59.b r5 = p59.b.CF
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L16
            java.lang.Object r3 = r7.CJ
            d51.cz r3 = (d51.cz) r3
            if (r0 == r2) goto L28
            if (r0 == r1) goto L3a
            goto L5c
        L16:
            d51.cz r3 = r6.LT
            if (r3 == 0) goto L5c
            p90.cx r0 = r6.LW
            if (r0 == 0) goto L28
            r7.CJ = r3
            r7.CH = r2
            java.lang.Object r0 = r0.C6(r7)
            if (r0 == r5) goto L5b
        L28:
            java.lang.String r0 = r3.read()
            if (r0 == 0) goto L5c
            r7.CJ = r3
            r7.CH = r1
            d51.bf r0 = r6.K5
            java.lang.Object r4 = r0.invoke(r7)
            if (r4 == r5) goto L5b
        L3a:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            if (r0 != 0) goto L5c
            r1 = 0
            r3.C(r1)
            boolean r0 = r6.LS
            if (r0 == 0) goto L5c
            boolean r0 = r6.M0
            if (r0 != 0) goto L5c
            d51.h r6 = r6.LQ
            r7.CJ = r1
            r0 = 3
            r7.CH = r0
            java.lang.Object r0 = h45.b7.F(r6, r7)
            if (r0 != r5) goto L5c
        L5b:
            return r5
        L5c:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.onboarding.f.P0(c72.c7):java.lang.Object");
    }

    public final void P1() {
        d51.j jVarP8;
        if (!P6() || (jVarP8 = P8()) == null) {
            return;
        }
        this.LL.setValue(null);
        this.LF.setValue(Boolean.TRUE);
        NZ();
        c68.m.H(this.CL, new gp(jVarP8.B.F6(), jVarP8.C, (byte) 3));
        p90.b9.BF(this.CF, null, 0, new bn(jVarP8, this, (byte) 21), 3);
    }

    public final void P2() {
        if (!P9() || PJ()) {
            return;
        }
        bx bxVar = this.K2;
        if (bxVar.F()) {
            return;
        }
        cx cxVar = bxVar.G;
        if (cxVar == null || !cxVar.F()) {
            bxVar.T.setValue(Boolean.FALSE);
            bxVar.G = p90.b9.BF(bxVar.F, null, 0, new bw(bxVar, (byte) 0), 3);
        }
    }

    public final boolean P4() {
        return ((Boolean) this.LN.getValue()).booleanValue();
    }

    public final boolean P5() {
        if (!((Boolean) this.L0.getValue()).booleanValue()) {
            return false;
        }
        if (PD() && !((Boolean) this.L1.getValue()).booleanValue()) {
            return false;
        }
        List<bm> listP7 = P7();
        if (listP7 != null && listP7.isEmpty()) {
            return true;
        }
        for (bm bmVar : listP7) {
            if (bmVar.B.C && !bmVar.C) {
                return false;
            }
        }
        return true;
    }

    public final boolean P6() {
        if (PJ() || M8()) {
            return false;
        }
        dg dgVar = (dg) this.KP.N.getValue();
        return (dgVar != null ? dgVar.B : null) == null && !((Boolean) this.M1.getValue()).booleanValue();
    }

    public final List P7() {
        return (List) this.L3.getValue();
    }

    public final d51.j P8() {
        return (d51.j) this.LL.getValue();
    }

    public final boolean P9() {
        return P4() && PG() && p70.q.H(this.CH.G().Q, Boolean.TRUE) && !this.K9.M && !M8();
    }

    public final boolean PB() {
        if (PH()) {
            return this.KJ && P4();
        }
        return true;
    }

    public final fv PC() {
        return (fv) this.L4.getValue();
    }

    public final boolean PD() {
        return this.K9.D && !bp.D(P7());
    }

    public final void PF() {
        this.M2.setValue(Boolean.TRUE);
        cz czVar = this.LT;
        if (czVar != null) {
            czVar.C(null);
        }
    }

    public final boolean PG() {
        d51.b1 b1Var = this.L8;
        if (b1Var == null) {
            b1Var = new d51.b1(((Boolean) this.L0.getValue()).booleanValue(), ((Boolean) this.L1.getValue()).booleanValue(), (Boolean) this.L2.getValue(), this.L6, P7());
        }
        boolean z = false;
        if (b1Var.F) {
            bh.C.getClass();
            if (!g21.p.C(this.CM, bh.P())) {
                z = true;
            }
        }
        return ((q02.s) this.LB.getValue()) != null || this.K9.G || z;
    }

    public final boolean PH() {
        return ((Boolean) this.KH.getValue()).booleanValue();
    }

    public final boolean PJ() {
        return ((Boolean) this.LF.getValue()).booleanValue();
    }

    public final void PK(b bVar) {
        this.KV = new b5(2, bVar, null, "", "26e7980bece2", 0, (byte) 10);
        List listB = bVar.B();
        OnboardingPage.JoinTeam joinTeam = OnboardingPage.JoinTeam.INSTANCE;
        this.KS = listB.contains(joinTeam);
        this.KT = p70.q.H(p52.b2.C3(listB), joinTeam);
    }

    public final Object PL(c7 c7Var) {
        c78.j jVar;
        Object objC2 = c7Var.CG;
        p51.j.F(objC2);
        byte b = c7Var.CH;
        p59.b bVar = p59.b.CF;
        byte b44 = 1;
        if (b == 0) {
            b4 b4Var = new b4(this, b44);
            c7Var.CH = (byte) 1;
            objC2 = p90.b9.C2(M8, b4Var, c7Var);
            if (objC2 != bVar) {
            }
        }
        if (b != 1) {
            return (c78.j) c7Var.CJ;
        }
        d27.g gVar = (d27.g) objC2;
        byte b56 = 0;
        if (gVar == null || (jVar = (c78.j) d27.n.Z(gVar)) == null) {
            return null;
        }
        d51.v vVar = new d51.v(this.CH.R(), jVar, b56);
        c7Var.CJ = jVar;
        c7Var.CH = (byte) 2;
        return this.CN.C(vVar, c7Var) == bVar ? bVar : jVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0055, code lost:
    
        if (r4 == r5) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object PM(p92.k r9, c67.bp r10) {
        /*
            r8 = this;
            java.lang.Object r4 = r10.CG
            p51.j.F(r4)
            byte r0 = r10.CJ
            p59.b r5 = p59.b.CF
            r6 = 2
            r7 = 1
            if (r0 == 0) goto L1d
            if (r0 == r7) goto L18
            java.lang.Object r3 = r10.CL
            d27.g r3 = (d27.g) r3
            java.lang.Object r9 = r10.CK
            p92.p r9 = (p92.p) r9
            goto L58
        L18:
            java.lang.Object r9 = r10.CK
            p92.p r9 = (p92.p) r9
            goto L33
        L1d:
            g59.m r3 = new g59.m
            java.lang.String r0 = "onboarding account GET"
            r3.<init>(r0)
            d51.b2 r0 = new d51.b2
            r0.<init>(r8, r6)
            r10.CK = r9
            r10.CJ = r7
            java.lang.Object r4 = i45.c.BH(r3, r0, r10)
            if (r4 == r5) goto L57
        L33:
            r3 = r4
            d27.g r3 = (d27.g) r3
            g67.h r0 = r8.CH
            d98.c73 r0 = r0.R()
            java.lang.Object r1 = d27.n.Z(r3)
            c78.j r1 = (c78.j) r1
            if (r1 == 0) goto L5a
            d51.v r2 = new d51.v
            r2.<init>(r0, r1, r7)
            r10.CK = r9
            r10.CL = r3
            r10.CJ = r6
            g67.v r8 = r8.CN
            java.lang.Object r4 = r8.C(r2, r10)
            if (r4 != r5) goto L58
        L57:
            return r5
        L58:
            c78.j r4 = (c78.j) r4
        L5a:
            boolean r0 = r3 instanceof d27.d
            if (r0 == 0) goto L61
            com.anthropic.claude.ui.components.snackbar.b.B(r3, r9)
        L61:
            boolean r0 = r3 instanceof d27.f
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.onboarding.f.PM(p92.k, c67.bp):java.lang.Object");
    }

    public final Object PN(p92.k kVar, c72.b9 b9Var) {
        d51.b1 b1Var;
        Object objP = b9Var.CH;
        p51.j.F(objP);
        boolean z = b9Var.CJ;
        cj cjVar = this.L2;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            b1Var = (d51.b1) b9Var.CK;
            kVar = (p92.k) b9Var.CG;
        } else {
            if (P4()) {
                return new d27.f(200, b2Var);
            }
            b1Var = this.L8;
            if (b1Var == null) {
                b1Var = new d51.b1(((Boolean) this.L0.getValue()).booleanValue(), ((Boolean) this.L1.getValue()).booleanValue(), (Boolean) cjVar.getValue(), this.L6, P7());
            }
            boolean z8 = b1Var.B;
            boolean z10 = false;
            if (b1Var.C && !bp.D(b1Var.G)) {
                z10 = true;
            }
            boolean z11 = b1Var.B;
            Map map = this.L7;
            if (map == null) {
                map = (Map) this.JZ.F.getValue();
            }
            this.JX.getClass();
            ArrayList arrayListB = s.B(z8, z10, z11, map);
            if (arrayListB.isEmpty()) {
                return new d27.f(200, b2Var);
            }
            d48.g gVar = new d48.g((byte) 10);
            km kmVar = new km(this, arrayListB, b1Var, (byte) 3);
            b9Var.CG = kVar;
            b9Var.CK = b1Var;
            b9Var.CJ = true;
            objP = this.K0.P(c72.h.SIGNUP_SAVE, c72.bn.TERMS, gVar, kmVar, b9Var);
            p59.b bVar = p59.b.CF;
            if (objP == bVar) {
                return bVar;
            }
        }
        d27.p pVar = (d27.p) objP;
        List list = (List) pVar.C;
        cj cjVar2 = this.L3;
        if (list != null) {
            cjVar2.setValue(bp.G(list));
            this.L5.G(b2Var);
        }
        d27.g gVar2 = pVar.B;
        if (pVar.C != null) {
            kVar = this.KB;
        }
        com.anthropic.claude.ui.components.snackbar.b.B(gVar2, kVar);
        if (gVar2 instanceof d27.f) {
            cjVar.setValue(b1Var.D);
            cjVar2.setValue(b1Var.G);
            this.LN.setValue(Boolean.TRUE);
        }
        return gVar2;
    }

    public final Object PP(d44.bk bkVar) {
        p51.j.F(bkVar.CG);
        if (!bkVar.CH && !this.K9.M) {
            b4 b4Var = new b4(this, (byte) 3);
            bkVar.CH = true;
            Object objC2 = p90.b9.C2(M8, b4Var, bkVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final void PQ(p69.b bVar, p69.b bVar2) {
        d51.j jVarP8 = P8();
        g21.k kVar = this.CG.B;
        bh.C.getClass();
        if (!g21.p.N(kVar, bh.B2())) {
            bVar.invoke();
        } else if (jVarP8 != null) {
            jVarP8.F.add(bVar2);
        } else {
            if (PJ()) {
                return;
            }
            bVar.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a A[PHI: r3
      0x007a: PHI (r3v7 java.lang.Object) = (r3v5 java.lang.Object), (r3v0 java.lang.Object) binds: [B:30:0x0078, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r3 != r5) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0096, code lost:
    
        if (r3 == r5) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object PR(c67.bp r10) {
        /*
            r9 = this;
            java.lang.Object r3 = r10.CG
            p51.j.F(r3)
            byte r0 = r10.CJ
            p59.b r5 = p59.b.CF
            r1 = 3
            r2 = 1
            r6 = 4
            r7 = 0
            r8 = 2
            if (r0 == 0) goto L20
            if (r0 == r2) goto L1b
            if (r0 == r8) goto L53
            if (r0 == r1) goto L7a
            java.lang.Object r4 = r10.CL
            d27.g r4 = (d27.g) r4
            goto L99
        L1b:
            java.lang.Object r4 = r10.CK
            p92.k r4 = (p92.k) r4
            goto L33
        L20:
            p92.k r4 = i3.b.J()
            r10.CK = r4
            r10.CJ = r2
            c72.b9 r0 = new c72.b9
            r0.<init>(r9, r10, r6)
            java.lang.Object r3 = r9.PN(r4, r0)
            if (r3 == r5) goto L98
        L33:
            boolean r0 = r3 instanceof d27.d
            if (r0 == 0) goto L3a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L3a:
            boolean r0 = r9.PH()
            if (r0 != 0) goto L5a
            boolean r0 = r9.KK
            if (r0 != 0) goto L5a
            r10.CK = r7
            r10.CJ = r8
            d38.gr r0 = new d38.gr
            r0.<init>(r9, r10, r2)
            java.lang.Object r3 = r9.PS(r4, r0)
            if (r3 == r5) goto L98
        L53:
            boolean r0 = r3 instanceof d27.d
            if (r0 == 0) goto L5a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L5a:
            boolean r0 = r9.PG()
            if (r0 != 0) goto L63
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L63:
            g59.m r3 = new g59.m
            java.lang.String r0 = "onboarding account PUT"
            r3.<init>(r0)
            d51.b2 r0 = new d51.b2
            r2 = 6
            r0.<init>(r9, r2)
            r10.CK = r7
            r10.CJ = r1
            java.lang.Object r3 = i45.c.BH(r3, r0, r10)
            if (r3 == r5) goto L98
        L7a:
            r4 = r3
            d27.g r4 = (d27.g) r4
            java.lang.Object r0 = d27.n.Z(r4)
            c78.j r0 = (c78.j) r0
            if (r0 == 0) goto L9b
            d51.x r1 = new d51.x
            r1.<init>(r0, r7)
            r10.CK = r7
            r10.CL = r4
            r10.CJ = r6
            g67.v r9 = r9.CN
            java.lang.Object r3 = r9.C(r1, r10)
            if (r3 != r5) goto L99
        L98:
            return r5
        L99:
            c78.j r3 = (c78.j) r3
        L9b:
            boolean r0 = r4 instanceof d27.f
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.onboarding.f.PR(c67.bp):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ce  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
    
        if (r9 != r8) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010d, code lost:
    
        if (r9 == r8) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object PS(p92.p r14, d38.gr r15) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.onboarding.f.PS(p92.p, d38.gr):java.lang.Object");
    }

    public final Object PT(p92.p pVar, b8 b8Var, c67.bl blVar) {
        c72.bf bfVarK;
        Object objPS = blVar.CG;
        p51.j.F(objPS);
        if (blVar.CJ) {
            bfVarK = (c72.bf) blVar.CH;
        } else {
            bfVarK = bb.K(this.K0, c72.h.ONBOARDING_COMPLETE, b8Var, null, null, null, null, null, 508);
            blVar.CH = bfVarK;
            blVar.CJ = true;
            objPS = PS(pVar, new gr(this, blVar, (byte) 1));
            p59.b bVar = p59.b.CF;
            if (objPS == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objPS;
        if (gVar instanceof d27.d) {
            bfVarK.C(new bv((d27.d) gVar));
        } else {
            bfVarK.F();
        }
        return Boolean.valueOf(gVar instanceof d27.f);
    }

    public final void PV(boolean z) {
        this.M1.setValue(Boolean.valueOf(z));
    }

    public final void PW(boolean z) {
        this.LD.setValue(Boolean.valueOf(z));
    }

    public final void PX(OnboardingPage onboardingPage, k42.t tVar) {
        OnboardingPage onboardingPage2;
        OnboardingPage onboardingPage3;
        if (PJ()) {
            return;
        }
        String id = onboardingPage != null ? onboardingPage.getId() : null;
        p51.k kVar = this.LJ;
        String id2 = null;
        if (kVar != null && (onboardingPage3 = (OnboardingPage) kVar.CF) != null) {
            id2 = onboardingPage3.getId();
        }
        if (p70.q.H(id, id2)) {
            NZ();
        }
        if (onboardingPage != null && !(onboardingPage instanceof OnboardingPage.Subscription)) {
            String id3 = onboardingPage.getId();
            p51.k kVar2 = this.LJ;
            String id4 = null;
            if (kVar2 != null && (onboardingPage2 = (OnboardingPage) kVar2.CF) != null) {
                id4 = onboardingPage2.getId();
            }
            if (id3.equals(id4) && tVar.CR() == null) {
                this.KF = p90.b9.BF(this.CF, null, 0, new fh((Object) this, (Object) onboardingPage, (Object) tVar, (byte) 15), 3);
                return;
            }
        }
        this.KB.G(tVar);
    }

    public final void PZ(OnboardingPage onboardingPage, p69.b bVar) {
        if (M8() || PJ() || ((Boolean) this.KZ.getValue()).booleanValue()) {
            return;
        }
        NZ();
        this.M6.setValue(Boolean.FALSE);
        p90.b9.BF(this.CF, null, 0, new d51.b9((Object) this, (Object) onboardingPage, (Object) bVar, (byte) 0), 3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00b8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[LOOP:2: B:45:0x00f9->B:117:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x006b A[PHI: r3
      0x006b: PHI (r3v4 java.lang.Object) = (r3v0 java.lang.Object), (r3v9 java.lang.Object) binds: [B:3:0x0012, B:13:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a2 A[PHI: r3 r4 r5 r7
      0x00a2: PHI (r3v10 java.util.Set) = (r3v5 java.util.Set), (r3v15 java.util.Set) binds: [B:23:0x00a0, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r4v2 com.anthropic.claude.app.onboarding.b) = (r4v0 com.anthropic.claude.app.onboarding.b), (r4v4 com.anthropic.claude.app.onboarding.b) binds: [B:23:0x00a0, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r5v2 d51.d) = (r5v1 d51.d), (r5v4 d51.d) binds: [B:23:0x00a0, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r7v2 p90.bf) = (r7v1 p90.bf), (r7v5 p90.bf) binds: [B:23:0x00a0, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0167  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:81:0x018a  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c3 A[DONT_INVERT, PHI: r3
      0x01c3: PHI (r3v3 java.lang.Object) = (r3v0 java.lang.Object), (r3v8 java.lang.Object) binds: [B:3:0x0012, B:88:0x01c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01de A[PHI: r3
      0x01de: PHI (r3v1 java.lang.Object) = (r3v0 java.lang.Object), (r3v7 java.lang.Object) binds: [B:3:0x0012, B:94:0x01dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x01e2  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011f, code lost:
    
        if (r3 != r6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a4, code lost:
    
        if (r3.B(com.anthropic.claude.app.onboarding.f.M7, new d44.bk(r3, r14, 9)) != r6) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01f0, code lost:
    
        if (h45.b7.F(r0, r14) == r6) goto L99;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q0(d51.bb r14) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.onboarding.f.Q0(d51.bb):java.lang.Object");
    }
}
