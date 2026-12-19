package com.anthropic.claude.code.remote.stores;

import c48.m;
import c68.b1;
import c68.c4;
import c68.p;
import c70.b6;
import d27.d;
import d27.f;
import d37.b5;
import d37.hj;
import d38.g1;
import d54.bp4;
import d54.ss;
import d71.l;
import e90.bg;
import e92.d2;
import e98.bn;
import f16.b11;
import f16.cw;
import f16.fz;
import f16.js;
import f19.l6;
import f20.bl;
import f20.dn;
import f31.kb;
import f33.cj0;
import f33.qc;
import f34.b3;
import f34.cs;
import f34.dd;
import f34.g2;
import f34.g7;
import f34.gf;
import f34.gg;
import f34.gh;
import f34.gj;
import f34.gk;
import f34.gl;
import f34.gn;
import f34.gp;
import f34.gq;
import f34.gr;
import f34.gs;
import f34.gx;
import f34.h;
import f34.h0;
import f34.h1;
import f34.jc;
import f34.jd;
import f34.jf;
import f34.jp;
import f34.kf;
import f34.nm;
import f34.nn;
import f34.nr;
import f34.ns;
import f34.r5;
import f34.r6;
import f34.rb;
import f34.rc;
import f34.rd;
import f34.rf;
import f34.rj;
import f34.st;
import f34.sv;
import f34.tp;
import f34.tq;
import f34.w;
import g12.j;
import g12.z;
import g21.k;
import g36.r;
import g36.s;
import g62.c;
import h9.bs;
import h9.cf;
import h9.cj;
import h9.dl;
import i58.q;
import j10.fc;
import j10.fh;
import j10.nl;
import j18.c92;
import j18.cj9;
import j18.d35;
import j18.d59;
import j18.dg2;
import j18.t5;
import j18.tc;
import j18.th;
import j18.tj;
import j18.tl;
import j18.tm;
import j18.tn;
import j18.zh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import k32.f5;
import kotlin.NoWhenBranchMatchedException;
import p52.b2;
import p52.b9;
import p52.bb;
import p52.bc_;
import p52.bk;
import p52.v;
import p69.g;
import p70.n;
import p90.b4;
import p90.bf;
import p90.cx;

/* JADX INFO: loaded from: classes.dex */
public final class b implements b3 {
    public final fh B;
    public final cj B0;
    public final cj B1;
    public final cj B2;
    public final cj B3;
    public final cj B4;
    public final cj B5;
    public final cj B6;
    public final cj B7;
    public final h9.b3 B8;
    public final cj B9;
    public int BB;
    public int BC;
    public Map BD;
    public final cj BF;
    public Map BG;
    public final cf BH;
    public final cj BJ;
    public cx BK;
    public final h9.b3 BL;
    public final cj BM;
    public final cj BN;
    public final LinkedHashSet BP;
    public final cj BQ;
    public bn BR;
    public final LinkedHashSet BS;
    public bf BT;
    public int BV;
    public final cf BW;
    public String BX;
    public String BZ;
    public final nl C;
    public bf C0;
    public final cj C1;
    public bf C2;
    public boolean C3;
    public bf C4;
    public boolean C5;
    public boolean C6;
    public boolean C7;
    public final cj C8;
    public boolean C9;
    public final rf CB;
    public int CC;
    public int CD;
    public int CF;
    public final cf CG;
    public bf CH;
    public final cj CJ;
    public final cj CK;
    public final LinkedHashSet CL;
    public final dd D;
    public final j F;
    public final b1 G;
    public final b11 H;
    public final r J;
    public final z K;
    public final fz L;
    public final c M;
    public final b11 N;
    public final cj P;
    public final cj Q;
    public final cj R;
    public final cj S;
    public final cj T;
    public final cj V;
    public final cj W;
    public final cj X;
    public final cj Z;

    public b(fh fhVar, nl nlVar, dd ddVar, j jVar, b1 b1Var, b11 b11Var, r rVar, z zVar, fz fzVar, c cVar, b11 b11Var2) {
        q qVar = ddVar.B;
        this.B = fhVar;
        this.C = nlVar;
        this.D = ddVar;
        this.F = jVar;
        this.G = b1Var;
        this.H = b11Var;
        this.J = rVar;
        this.K = zVar;
        this.L = fzVar;
        this.M = cVar;
        this.N = b11Var2;
        b9 b9Var = b9.CF;
        this.P = h9.j.BH(b9Var);
        this.Q = h9.j.BH(b9Var);
        this.R = h9.j.BH(null);
        this.S = h9.j.BH(b9Var);
        Boolean bool = Boolean.FALSE;
        this.T = h9.j.BH(bool);
        this.V = h9.j.BH(bool);
        this.W = h9.j.BH(bool);
        this.X = h9.j.BH(bool);
        this.Z = h9.j.BH(bool);
        this.B0 = h9.j.BH(bool);
        this.B1 = h9.j.BH(null);
        this.B2 = h9.j.BH(Boolean.TRUE);
        this.B3 = h9.j.BH(ddVar.L());
        this.B4 = h9.j.BH(B2() != null ? null : qVar.B.getString("default_session_target_id", null));
        bc_ bc_Var = bc_.CF;
        this.B5 = h9.j.BH(bc_Var);
        bb bbVar = bb.CF;
        this.B6 = h9.j.BH(bbVar);
        this.B7 = h9.j.BH(bbVar);
        bs bsVar = bs.CL;
        dn dnVar = new dn(this, (byte) 3);
        f75.q qVar2 = dl.B;
        this.B8 = new h9.b3(bsVar, dnVar);
        this.B9 = h9.j.BH(null);
        this.BD = bbVar;
        this.BF = h9.j.BH(bc_Var);
        this.BG = bbVar;
        this.BH = new cf(qVar.B.getInt("default_session_target_changes", 0));
        this.BJ = h9.j.BH(bbVar);
        this.BL = dl.C(new dn(this, (byte) 4));
        this.BM = ss.D(qVar.B, "auto_environment_chosen", false);
        this.BN = h9.j.BH(bbVar);
        this.BP = new LinkedHashSet();
        this.BQ = h9.j.BH(bbVar);
        this.BS = new LinkedHashSet();
        this.BW = new cf(0);
        this.C1 = h9.j.BH(null);
        this.C8 = h9.j.BH(bool);
        this.CB = new rf((byte) 0);
        this.CG = new cf(0);
        this.CJ = h9.j.BH(bbVar);
        this.CK = h9.j.BH(bc_Var);
        this.CL = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object D8(g gVar, g gVar2, cj0 cj0Var) {
        g gVar3;
        Object objC2 = cj0Var.CG;
        p51.j.F(objC2);
        if (cj0Var.CH) {
            gVar3 = (g) ((n) cj0Var.CJ);
        } else {
            long jL = h1.L();
            l6 l6Var = new l6(gVar2, (byte) 7);
            cj0Var.CJ = (n) gVar;
            cj0Var.CH = true;
            objC2 = p90.b9.C2(jL, l6Var, cj0Var);
            p59.b bVar = p59.b.CF;
            gVar3 = gVar;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        if (objC2 != null) {
            return objC2;
        }
        gVar3.invoke(new LoadTimeoutException(h1.L()));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x0157 A[PHI: r3 r4
      0x0157: PHI (r3v1 int) = (r3v2 int), (r3v3 int) binds: [B:21:0x007f, B:17:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r4v0 int) = (r4v1 int), (r4v2 int) binds: [B:21:0x007f, B:17:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x015b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0170 A[PHI: r3 r4
      0x0170: PHI (r3v7 int) = (r3v1 int), (r3v1 int), (r3v12 int) binds: [B:64:0x0159, B:66:0x016e, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r4v5 int) = (r4v0 int), (r4v0 int), (r4v9 int) binds: [B:64:0x0159, B:66:0x016e, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x0189 A[PHI: r3 r4
      0x0189: PHI (r3v9 int) = (r3v7 int), (r3v7 int), (r3v12 int) binds: [B:68:0x0172, B:70:0x0187, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0189: PHI (r4v6 int) = (r4v5 int), (r4v5 int), (r4v9 int) binds: [B:68:0x0172, B:70:0x0187, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        if (r6 != r11) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b7, code lost:
    
        if (r6 != r11) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bb, code lost:
    
        if (C0(true, r20) == r11) goto L73;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0081 -> B:23:0x0086). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b7 -> B:27:0x00b9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(f34.gm r20) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.B(f34.gm):java.lang.Object");
    }

    public final tl B0() {
        Object next;
        gl glVar = (gl) this.R.getValue();
        if (glVar == null) {
            return tn.B(B6());
        }
        Iterator it = B6().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((tl) next).RW(), glVar.B39()));
        return (tl) next;
    }

    public final boolean B1() {
        return Z() && !((Boolean) this.H.invoke()).booleanValue();
    }

    public final sv B2() {
        return (sv) this.B3.getValue();
    }

    public final boolean B3() {
        return BC() && BS() && p70.q.H((Boolean) this.C1.getValue(), Boolean.valueOf(this.L.BC()));
    }

    public final Map B4() {
        return (Map) this.B7.getValue();
    }

    public final Object B5(String str, boolean z, l lVar) {
        g31.j jVar = g31.j.CG;
        Object objBX = lVar.CH;
        p59.b bVar = p59.b.CF;
        try {
            if (lVar.CJ) {
                z = lVar.CG;
                str = (String) lVar.CK;
                p51.j.F(objBX);
            } else {
                p51.j.F(objBX);
                b4 b4VarC = this.F.C();
                gp gpVar = new gp(this, str, (byte) 5);
                lVar.CK = str;
                lVar.CG = z;
                lVar.CJ = true;
                objBX = p90.b9.BX(b4VarC, gpVar, lVar);
                if (objBX == bVar) {
                    return bVar;
                }
            }
            d27.g gVar = (d27.g) objBX;
            int iB2 = p.B2(gVar);
            if (iB2 == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iB2 == 0) {
                Object obj = ((f) gVar).CG;
                tl tlVar = (tl) obj;
                if (!z && tlVar.B42() == tm.CG) {
                    obj = null;
                }
                return (tl) obj;
            }
            m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", "getEnvironment(" + str + ") failed: " + c4.C((d) gVar));
                return null;
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            m mVar2 = g31.l.B;
            if (mVar2 != null && mVar2.H(jVar)) {
                mVar2.J(jVar, "Claude", j7.b.V("Failed to fetch environment: ", str, ": ", f07.bb.BN(e14)));
            }
        }
    }

    public final List B6() {
        return (List) this.Q.getValue();
    }

    public final Throwable B7() {
        return (Throwable) this.B1.getValue();
    }

    public final st B8() {
        cj9 cj9Var = (cj9) b2.C3(BK());
        if (cj9Var == null) {
            return null;
        }
        if (this.BW.N() <= 0 || !BS()) {
            cj9Var = null;
            break;
        }
        List listB6 = B6();
        if (listB6 == null || !listB6.isEmpty()) {
            Iterator it = listB6.iterator();
            while (it.hasNext()) {
                if (!tn.M((tl) it.next())) {
                    cj9Var = null;
                    break;
                }
            }
        }
        if (cj9Var != null) {
            return new st(cj9Var);
        }
        return null;
    }

    public final boolean B9() {
        return ((Boolean) this.W.getValue()).booleanValue();
    }

    public final boolean BB() {
        return ((Boolean) this.Z.getValue()).booleanValue();
    }

    public final boolean BC() {
        return ((Boolean) this.B0.getValue()).booleanValue();
    }

    public final boolean BD() {
        if (BV() || BP()) {
            return false;
        }
        rd rdVarBL = BL();
        if (rdVarBL.equals(r5.CH) || rdVarBL.equals(r6.CH) || rdVarBL.equals(rc.CH) || (rdVarBL instanceof rb)) {
            return true;
        }
        sv svVarM = rdVarBL.M();
        return (svVarM instanceof f34.ss) && !tn.H(((f34.ss) svVarM).B38());
    }

    public final int BF() {
        return this.BW.N();
    }

    public final List BG() {
        return (List) this.P.getValue();
    }

    public final boolean BH() {
        if (((Boolean) this.H.invoke()).booleanValue()) {
            return false;
        }
        gl glVar = (gl) this.R.getValue();
        return glVar == null || glVar.B38();
    }

    public final sv BJ() {
        String strRW;
        Object obj;
        if (BD()) {
            return null;
        }
        sv svVarM = BL().M();
        if (BP() || BV()) {
            svVarM = null;
        }
        if (svVarM instanceof st) {
            return svVarM;
        }
        if (svVarM == null) {
            svVarM = B2();
        }
        tl tlVarG = rj.G(svVarM);
        if (tlVarG == null || (strRW = tlVarG.RW()) == null) {
            tl tlVarB0 = B0();
            if (B2() != null) {
                tlVarB0 = null;
            }
            strRW = null;
            if (tlVarB0 != null) {
                strRW = tlVarB0.RW();
            }
        }
        List listB6 = B6();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listB6) {
            if (tn.H((tl) obj2)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!p70.q.H(((tl) obj).RW(), strRW));
        tl tlVar = (tl) obj;
        if (tlVar == null) {
            tlVar = (tl) b2.C3(arrayList);
        }
        if (tlVar != null) {
            return new f34.ss(tlVar);
        }
        return null;
    }

    public final List BK() {
        return (List) this.S.getValue();
    }

    public final rd BL() {
        return this.CB.L(B6(), new dn(this, (byte) 1), new dn(this, (byte) 2));
    }

    public final ArrayList BM() {
        List listBG = BG();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBG) {
            if (!((tl) obj).B40()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean BN(tl tlVar) {
        k kVar = this.L.B;
        cw.C.getClass();
        int iIntValue = 0;
        if (g21.p.N(kVar, cw.CC()) && ((Set) this.BF.getValue()).contains(tlVar.RW())) {
            Collection collection = (List) B4().get(tlVar.RW());
            if (collection == null) {
                collection = b9.CF;
            }
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (bl.C4((d59) it.next()) && (iIntValue = iIntValue + 1) < 0) {
                        v.B2();
                        throw null;
                    }
                }
            }
        } else {
            Integer num = (Integer) ((Map) this.B6.getValue()).get(tlVar.RW());
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        return iIntValue >= tn.G(tlVar);
    }

    public final boolean BP() {
        if (!((Boolean) this.BM.getValue()).booleanValue()) {
            return false;
        }
        if (!BC() || !BS()) {
            return true;
        }
        List listB6 = B6();
        if (listB6 != null && listB6.isEmpty()) {
            return false;
        }
        Iterator it = listB6.iterator();
        while (it.hasNext()) {
            if (tn.H((tl) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean BQ() {
        cj9 cj9VarB38;
        sv svVarB2 = B2();
        st stVar = svVarB2 instanceof st ? (st) svVarB2 : null;
        if (stVar == null || (cj9VarB38 = stVar.B38()) == null || this.CG.N() <= 0) {
            return false;
        }
        List listBK = BK();
        if (listBK != null && listBK.isEmpty()) {
            return true;
        }
        Iterator it = listBK.iterator();
        while (it.hasNext()) {
            if (p70.q.H(((cj9) it.next()).B38(), cj9VarB38.B38())) {
                return false;
            }
        }
        return true;
    }

    public final boolean BR() {
        boolean zBC = this.L.BC();
        return p70.q.H((Boolean) this.C1.getValue(), Boolean.valueOf(zBC)) && this.CB.D(F(zBC)) && !BL().equals(r6.CH);
    }

    public final boolean BS() {
        return ((Boolean) this.B2.getValue()).booleanValue();
    }

    public final boolean BT() {
        return ((Boolean) this.T.getValue()).booleanValue();
    }

    public final boolean BV() {
        sv svVarB2 = B2();
        return (svVarB2 instanceof f34.ss) && tn.H(((f34.ss) svVarB2).B38());
    }

    public final void BW(tl tlVar) {
        List listBG = BG();
        if (listBG == null || !listBG.isEmpty()) {
            Iterator it = listBG.iterator();
            while (it.hasNext()) {
                if (p70.q.H(((tl) it.next()).RW(), tlVar.RW())) {
                    return;
                }
            }
        }
        D4(b2.D0(BG(), tlVar));
    }

    public final sv BX(String str) {
        Object next;
        Object next2;
        Iterator it = B6().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((tl) next).RW(), str));
        tl tlVar = (tl) next;
        if (tlVar != null) {
            return new f34.ss(tlVar);
        }
        Iterator it2 = BK().iterator();
        do {
            next2 = null;
            if (!it2.hasNext()) {
                break;
            }
            next2 = it2.next();
        } while (!p70.q.H(((cj9) next2).B38(), str));
        cj9 cj9Var = (cj9) next2;
        if (cj9Var != null) {
            return new st(cj9Var);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (r3.V(r7) == r4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BZ(boolean r6, d37.hj r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r7.CH
            p51.j.F(r0)
            byte r0 = r7.CJ
            p59.b r4 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L11
            boolean r6 = r7.CG
            if (r0 == r1) goto L25
            goto L5e
        L11:
            if (r6 == 0) goto L25
            boolean r0 = r5.C3
            if (r0 == 0) goto L25
            p90.bf r0 = r5.C2
            if (r0 == 0) goto L25
            r7.CG = r6
            r7.CJ = r1
            java.lang.Object r0 = r0.V(r7)
            if (r0 == r4) goto L5d
        L25:
            p90.bf r3 = r5.C2
            if (r3 != 0) goto L52
            r5.D5(r1)
            if (r6 != 0) goto L36
            boolean r0 = r5.C6
            if (r0 != 0) goto L37
            p90.bf r0 = r5.C4
            if (r0 != 0) goto L37
        L36:
            r1 = 0
        L37:
            r5.C3 = r1
            d37.j0 r0 = new d37.j0
            r1 = 12
            r0.<init>(r5, r6, r1)
            g12.z r1 = r5.K
            r2 = 0
            r3 = 3
            p90.bf r3 = p90.b9.M(r1, r2, r2, r0, r3)
            r5.C2 = r3
            f34.gf r0 = new f34.gf
            r0.<init>(r5, r3, r2)
            r3.BM(r0)
        L52:
            r7.CG = r6
            r0 = 2
            r7.CJ = r0
            java.lang.Object r0 = r3.V(r7)
            if (r0 != r4) goto L5e
        L5d:
            return r4
        L5e:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.BZ(boolean, d37.hj):java.lang.Object");
    }

    public final Object C(String str, gn gnVar) {
        Object next;
        tl tlVarB38;
        Object objBX = gnVar.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(objBX);
        byte b = 0;
        if (gnVar.CK) {
            str = gnVar.CG;
        } else {
            b4 b4VarC = this.F.C();
            gp gpVar = new gp(this, str, b);
            gnVar.CG = str;
            gnVar.CK = true;
            objBX = p90.b9.BX(b4VarC, gpVar, gnVar);
            if (objBX == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objBX;
        int iB2 = p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            g31.j jVar = g31.j.CG;
            m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", j7.b.V("archiveCloudEnvironment(", str, ") failed: ", c4.C((d) gVar)));
            }
            return new f34.j(w.F((d) gVar));
        }
        this.CK.setValue(p52.bs.B9((Set) this.CK.getValue(), str));
        Iterator it = BG().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((tl) next).RW(), str));
        tl tlVar = (tl) next;
        if (tlVar != null) {
            this.CJ.setValue(b5.T(str, tlVar.getName(), (Map) this.CJ.getValue()));
        }
        List listBG = BG();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listBG) {
            if (!p70.q.H(((tl) obj).RW(), str)) {
                arrayList.add(obj);
            }
        }
        D4(arrayList);
        sv svVarB2 = B2();
        f34.ss ssVar = svVarB2 instanceof f34.ss ? (f34.ss) svVarB2 : null;
        String strRW = null;
        if (ssVar != null && (tlVarB38 = ssVar.B38()) != null) {
            strRW = tlVarB38.RW();
        }
        if (p70.q.H(strRW, str)) {
            DF(null);
        }
        return h.CH;
    }

    public final Object C0(boolean z, p58.f fVar) {
        return BZ(z, new hj(this, fVar, (byte) 6));
    }

    public final Object C1(String str, gn gnVar) {
        jf jfVar = jf.CH;
        Object objBX = gnVar.CH;
        p59.b bVar = p59.b.CF;
        try {
            if (gnVar.CK) {
                str = gnVar.CG;
                p51.j.F(objBX);
            } else {
                p51.j.F(objBX);
                b4 b4VarC = this.F.C();
                gp gpVar = new gp(this, str, (byte) 6);
                gnVar.CG = str;
                gnVar.CK = true;
                objBX = p90.b9.BX(b4VarC, gpVar, gnVar);
                if (objBX == bVar) {
                    return bVar;
                }
            }
            d27.g gVar = (d27.g) objBX;
            int iB2 = p.B2(gVar);
            if (iB2 == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iB2 != 0) {
                g31.j jVar = g31.j.CG;
                m mVar = g31.l.B;
                if (mVar != null && mVar.H(jVar)) {
                    mVar.J(jVar, "Claude", "loadCloudEnvironmentForEdit(" + str + ") failed: " + c4.C((d) gVar));
                }
                if (!d27.n.S((d) gVar)) {
                    return new jc(w.F((d) gVar));
                }
            } else {
                tl tlVar = (tl) ((f) gVar).CG;
                t5 t5VarB41 = tlVar.B41();
                t5.b bVar2 = t5VarB41 instanceof t5.b ? (t5.b) t5VarB41 : null;
                if (bVar2 != null && tlVar.DK() && tlVar.B42() != tm.CG) {
                    return new jd(new g2(tlVar.RW(), tlVar.getName(), bVar2, tlVar.B43(), true ^ tlVar.B39()));
                }
            }
            return jfVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.L(e14, "loadCloudEnvironmentForEdit threw", null, 12);
            return new jc(f34.b1.CH);
        }
    }

    public final Object C2(Set set, bp4 bp4Var) {
        int i;
        Object objBX = bp4Var.CH;
        p59.b bVar = p59.b.CF;
        boolean z = false;
        try {
            if (bp4Var.CJ) {
                i = bp4Var.CG;
                set = (Set) bp4Var.CK;
                p51.j.F(objBX);
            } else {
                p51.j.F(objBX);
                i = this.BB + 1;
                this.BB = i;
                b4 b4VarC = this.F.C();
                js jsVar = new js(this, (byte) 7);
                bp4Var.CK = set;
                bp4Var.CG = i;
                bp4Var.CJ = true;
                objBX = p90.b9.BX(b4VarC, jsVar, bp4Var);
                if (objBX == bVar) {
                    return bVar;
                }
            }
            d27.g gVar = (d27.g) objBX;
            if (gVar instanceof f) {
                List listB38 = ((dg2) ((f) gVar).CG).B38();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB38) {
                    Integer num = (Integer) this.BD.get(new f5(((d59) obj).M4()));
                    if ((num != null ? num.intValue() : 0) < i) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj2 = arrayList.get(i24);
                    i24++;
                    String strRW = ((d59) obj2).RW();
                    Object arrayList2 = linkedHashMap.get(strRW);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strRW, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                if (this.BW.N() > 0 && i > this.BC) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    int size2 = arrayList.size();
                    int i39 = 0;
                    while (i39 < size2) {
                        Object obj3 = arrayList.get(i39);
                        i39++;
                        String strK = h1.K((d59) obj3);
                        Object arrayList3 = linkedHashMap2.get(strK);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            linkedHashMap2.put(strK, arrayList3);
                        }
                        ((List) arrayList3).add(obj3);
                    }
                    this.B9.setValue(linkedHashMap2);
                    this.BC = i;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (set.contains((String) entry.getKey())) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : set) {
                    Integer num2 = (Integer) this.BG.get((String) obj4);
                    if ((num2 != null ? num2.intValue() : 0) < i) {
                        arrayList4.add(obj4);
                    }
                }
                Map mapB4 = B4();
                int iB7 = p52.bl.B7(p52.b3.B5(arrayList4, 10));
                if (iB7 < 16) {
                    iB7 = 16;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iB7);
                int size3 = arrayList4.size();
                int i100 = 0;
                while (i100 < size3) {
                    Object obj5 = arrayList4.get(i100);
                    i100++;
                    Collection collection = (List) linkedHashMap3.get((String) obj5);
                    if (collection == null) {
                        collection = b9.CF;
                    }
                    linkedHashMap4.put(obj5, collection);
                }
                this.B7.setValue(bk.BJ(mapB4, linkedHashMap4));
                Map map = (Map) this.B6.getValue();
                int iB8 = p52.bl.B7(p52.b3.B5(arrayList4, 10));
                if (iB8 < 16) {
                    iB8 = 16;
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(iB8);
                int size4 = arrayList4.size();
                int i101 = 0;
                while (i101 < size4) {
                    Object obj6 = arrayList4.get(i101);
                    i101++;
                    List list = (List) linkedHashMap3.get((String) obj6);
                    int size5 = 0;
                    if (list != null) {
                        size5 = list.size();
                    }
                    linkedHashMap5.put(obj6, new Integer(size5));
                }
                this.B6.setValue(bk.BJ(map, linkedHashMap5));
                Map map2 = this.BG;
                int iB9 = p52.bl.B7(p52.b3.B5(arrayList4, 10));
                if (iB9 < 16) {
                    iB9 = 16;
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(iB9);
                int size6 = arrayList4.size();
                int i102 = 0;
                while (i102 < size6) {
                    Object obj7 = arrayList4.get(i102);
                    i102++;
                    linkedHashMap6.put(obj7, new Integer(i));
                }
                this.BG = bk.BJ(map2, linkedHashMap6);
                CZ(true);
                this.C9 = true;
                Set setB6 = p52.bs.B6((Set) this.BF.getValue(), b2.DZ(arrayList4));
                ArrayList arrayList5 = new ArrayList();
                int size7 = arrayList4.size();
                int i103 = 0;
                while (i103 < size7) {
                    Object obj8 = arrayList4.get(i103);
                    i103++;
                    String str = (String) obj8;
                    List<tl> listB6 = B6();
                    if (listB6 == null || !listB6.isEmpty()) {
                        for (tl tlVar : listB6) {
                            if (p70.q.H(tlVar.RW(), str) && tn.L(tlVar)) {
                                arrayList5.add(obj8);
                                break;
                            }
                        }
                    }
                }
                this.BF.setValue(p52.bs.B8(setB6, arrayList5));
                z = true;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            g31.j jVar = g31.j.CG;
            m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", "Failed to check paired environment session counts: ".concat(f07.bb.BN(e14)));
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r0.V(r6) != r4) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (CR(r6) != r4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r3 == r4) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (((java.lang.Boolean) r3).booleanValue() != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (BC() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        return java.lang.Boolean.valueOf(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        if (r0 != 2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C3(f34.gq r6) {
        /*
            r5 = this;
            java.lang.Object r3 = r6.CG
            p51.j.F(r3)
            byte r0 = r6.CJ
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L10
            if (r0 == r2) goto L1e
            if (r0 == r1) goto L35
            goto L66
        L10:
            p90.bf r0 = r5.C2
            p59.b r4 = p59.b.CF
            if (r0 == 0) goto L27
            r6.CJ = r2
            java.lang.Object r6 = r0.V(r6)
            if (r6 == r4) goto L65
        L1e:
            boolean r5 = r5.BC()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        L27:
            boolean r0 = r5.BR()
            if (r0 == 0) goto L38
            r6.CJ = r1
            java.lang.Object r5 = r5.CR(r6)
            if (r5 == r4) goto L65
        L35:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L38:
            p90.bf r3 = r5.C4
            r2 = 3
            if (r3 != 0) goto L5d
            h9.cj r0 = r5.V
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            f16.js r0 = new f16.js
            r1 = 8
            r0.<init>(r5, r1)
            g12.z r1 = r5.K
            r3 = 0
            p90.bf r3 = p90.b9.M(r1, r3, r3, r0, r2)
            r5.C4 = r3
            f34.gf r0 = new f34.gf
            r1 = 4
            r0.<init>(r5, r3, r1)
            r3.BM(r0)
        L5d:
            r6.CJ = r2
            java.lang.Object r3 = r3.V(r6)
            if (r3 != r4) goto L66
        L65:
            return r4
        L66:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 != 0) goto L75
            boolean r5 = r5.BC()
            r0 = 0
            if (r5 == 0) goto L76
        L75:
            r0 = 1
        L76:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.C3(f34.gq):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final Object C4(gr grVar) {
        Object objC2 = grVar.CG;
        p51.j.F(objC2);
        if (!grVar.CJ) {
            boolean zBC = this.L.BC();
            P(zBC);
            if (!zBC) {
                return Boolean.TRUE;
            }
            bf bfVarM = this.CH;
            if (bfVarM == null) {
                bfVarM = p90.b9.M(this.K, null, 0, new js(this, (byte) 10), 3);
                this.CH = bfVarM;
            } else {
                if (!bfVarM.F()) {
                    bfVarM = null;
                }
                if (bfVarM == null) {
                    bfVarM = p90.b9.M(this.K, null, 0, new js(this, (byte) 10), 3);
                    this.CH = bfVarM;
                }
            }
            long J = h1.J();
            d2 d2Var = new d2(bfVarM, this, (byte) 21);
            grVar.CJ = true;
            objC2 = p90.b9.C2(J, d2Var, grVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(p70.q.H(objC2, Boolean.TRUE));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    public final Object C5(cj0 cj0Var) {
        boolean z;
        d38.bl blVar;
        Object objCC = cj0Var.CG;
        boolean z8 = cj0Var.CH;
        p51.b2 b2Var = p51.b2.B;
        rf rfVar = this.CB;
        if (!z8) {
            p51.j.F(objCC);
            rd rdVarBL = BL();
            if (!rdVarBL.equals(r5.CH)) {
                z = rdVarBL.equals(r6.CH);
            }
            if (B2() == null && !BP() && z && this.C2 == null) {
                rfVar.G(true);
                blVar = new d38.bl((Object) this, this.CC, (byte) 19);
                try {
                    cj0Var.CJ = blVar;
                    cj0Var.CH = true;
                    objCC = CC(new gr(this, cj0Var, (byte) 4));
                    p59.b bVar = p59.b.CF;
                    if (objCC == bVar) {
                        return bVar;
                    }
                } catch (CancellationException e) {
                    e = e;
                    if (((Boolean) blVar.invoke()).booleanValue()) {
                        rfVar.H();
                    }
                    throw e;
                }
            }
            return b2Var;
        }
        blVar = (d38.bl) cj0Var.CJ;
        try {
            p51.j.F(objCC);
        } catch (CancellationException e14) {
            e = e14;
            if (((Boolean) blVar.invoke()).booleanValue()) {
                rfVar.H();
            }
            throw e;
        }
        d35 d35Var = (d35) objCC;
        if (((Boolean) blVar.invoke()).booleanValue()) {
            if (d35Var == null) {
                rfVar.H();
                return b2Var;
            }
            rfVar.F(d35Var, B6());
            return b2Var;
        }
        return b2Var;
    }

    public final Object C6(d64.dl dlVar) {
        int i;
        sv svVarBX;
        Object obj = dlVar.CH;
        p59.b bVar = p59.b.CF;
        boolean z = false;
        try {
            if (dlVar.CJ) {
                i = dlVar.CG;
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                int i24 = this.CD + 1;
                this.CD = i24;
                b4 b4VarC = this.F.C();
                js jsVar = new js(this, (byte) 11);
                dlVar.CG = i24;
                dlVar.CJ = true;
                Object objBX = p90.b9.BX(b4VarC, jsVar, dlVar);
                if (objBX == bVar) {
                    return bVar;
                }
                obj = objBX;
                i = i24;
            }
            d27.g gVar = (d27.g) obj;
            int iB2 = p.B2(gVar);
            if (iB2 == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iB2 != 0) {
                i93.m.BK((d) gVar, "self-hosted pools listing failed", null, 14);
            } else {
                if (i < this.CF) {
                    return Boolean.TRUE;
                }
                List listB38 = ((zh) ((f) gVar).CG).B38();
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listB38) {
                    if (hashSet.add(((cj9) obj2).B38())) {
                        arrayList.add(obj2);
                    }
                }
                this.S.setValue(arrayList);
                this.CF = i;
                this.CG.P(this.CG.N() + 1);
                String str = (String) this.B4.getValue();
                if (str != null && (svVarBX = BX(str)) != null) {
                    DJ(svVarBX);
                }
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            g31.j jVar = g31.j.CG;
            m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", "Failed to load self-hosted pools: ".concat(f07.bb.BN(e14)));
            }
        }
    }

    public final Object C7(gr grVar) {
        Object objC2 = grVar.CG;
        p51.j.F(objC2);
        if (!grVar.CJ) {
            long jL = h1.L();
            js jsVar = new js(this, (byte) 12);
            grVar.CJ = true;
            objC2 = p90.b9.C2(jL, jsVar, grVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(p70.q.H(objC2, Boolean.TRUE));
    }

    public final void C8() {
        String strRW;
        Object next;
        q qVar = this.D.B;
        if (qVar.B.getBoolean("auto_environment_settled", false) || !BL().VN()) {
            return;
        }
        i58.p pVarB = qVar.B();
        pVarB.D("auto_environment_settled", true);
        pVarB.B();
        tl tlVarG = rj.G(B2());
        if (tlVarG == null || (strRW = tlVarG.RW()) == null) {
            return;
        }
        Iterator it = B6().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!p70.q.H(((tl) next).RW(), strRW));
        tl tlVar = (tl) next;
        if (tlVar == null || !tlVar.B43()) {
            return;
        }
        DJ(null);
        DH(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r3 != r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b2, code lost:
    
        if (r3 != r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0162, code lost:
    
        if (p90.b9.C1(5000, r3, r15) == r4) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C9(f34.b4 r10, java.lang.String r11, boolean r12, boolean r13, boolean r14, f34.gx r15) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.C9(f34.b4, java.lang.String, boolean, boolean, boolean, f34.gx):java.lang.Object");
    }

    public final Object CB(f34.b4 b4Var, String str, boolean z, boolean z8, boolean z10, g51.f fVar) {
        return C9(b4Var, str, z, z8, z10, new gx(this, fVar));
    }

    public final Object CC(gr grVar) {
        g31.j jVar = g31.j.CG;
        Object objC2 = grVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (grVar.CJ) {
                p51.j.F(objC2);
            } else {
                p51.j.F(objC2);
                long j = h1.G;
                js jsVar = new js(this, (byte) 15);
                grVar.CJ = true;
                objC2 = p90.b9.C2(j, jsVar, grVar);
                if (objC2 == bVar) {
                    return bVar;
                }
            }
            d27.g gVar = (d27.g) objC2;
            int iB2 = p.B2(gVar);
            if (iB2 == -1) {
                m mVar = g31.l.B;
                if (mVar != null && mVar.H(jVar)) {
                    mVar.J(jVar, "Claude", "Could not read GET /v1/code/session-preselect: no answer within " + p80.j.B7(h1.G) + ". A later full load asks again.");
                    return null;
                }
            } else {
                if (iB2 == 0) {
                    return (d35) ((f) gVar).CG;
                }
                m mVar2 = g31.l.B;
                if (mVar2 != null && mVar2.H(jVar)) {
                    mVar2.J(jVar, "Claude", "Could not read GET /v1/code/session-preselect: " + gVar + ". A later full load asks again.");
                    return null;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            m mVar3 = g31.l.B;
            if (mVar3 != null && mVar3.H(jVar)) {
                mVar3.J(jVar, "Claude", ss.N("Could not read GET /v1/code/session-preselect: ", f07.bb.BN(e14), ". A later full load asks again."));
            }
        }
        return null;
    }

    public final Object CD(String str, gn gnVar) {
        Object objCH = gnVar.CH;
        boolean z = gnVar.CK;
        f34.nl nlVar = f34.nl.CH;
        try {
            if (z) {
                str = gnVar.CG;
                p51.j.F(objCH);
            } else {
                p51.j.F(objCH);
                gnVar.CG = str;
                gnVar.CK = true;
                objCH = CH(new gr(this, gnVar, (byte) 5));
                p59.b bVar = p59.b.CF;
                if (objCH == bVar) {
                    return bVar;
                }
            }
            d27.g gVar = (d27.g) objCH;
            int iB2 = p.B2(gVar);
            if (iB2 == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iB2 != 0) {
                return h1.C((d) gVar) ? nm.CH : nlVar;
            }
            List list = (List) ((Map) this.BJ.getValue()).get(str);
            if (list == null) {
                list = b9.CF;
            }
            return new nn(list);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.L(e14, "readRepositoryList threw", null, 12);
            return nlVar;
        }
    }

    public final void CF() {
        cx cxVar = this.BK;
        if (cxVar == null || !cxVar.F()) {
            this.BK = p90.b9.BF(this.K, null, 0, new js(this, (byte) 16), 3);
        }
    }

    public final Object CG(String str, gn gnVar) {
        p51.j.F(gnVar.CH);
        if (gnVar.CK) {
            str = gnVar.CG;
        } else {
            CF();
            cx cxVar = this.BK;
            if (cxVar != null) {
                gnVar.CG = str;
                gnVar.CK = true;
                Object objC6 = cxVar.C6(gnVar);
                p59.b bVar = p59.b.CF;
                if (objC6 == bVar) {
                    return bVar;
                }
            }
        }
        List list = (List) ((Map) this.BJ.getValue()).get(str);
        return list == null ? b9.CF : list;
    }

    public final Object CH(gr grVar) {
        Object objBX = grVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objBX);
        if (!grVar.CJ) {
            b4 b4VarC = this.F.C();
            js jsVar = new js(this, (byte) 17);
            grVar.CJ = true;
            objBX = p90.b9.BX(b4VarC, jsVar, grVar);
            if (objBX == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objBX;
        int iB2 = p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            g31.j jVar = g31.j.CG;
            m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", "The repositories saved on environments could not be read; Auto falls back to the Default");
            }
            return objBX;
        }
        List<th> listB38 = ((tj) ((f) gVar).CG).B38();
        int iB7 = p52.bl.B7(p52.b3.B5(listB38, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (th thVar : listB38) {
            linkedHashMap.put(thVar.RW(), thVar.B38());
        }
        this.BJ.setValue(linkedHashMap);
        return objBX;
    }

    public final Object CJ(String str, gr grVar) {
        Object objBX = grVar.CG;
        p51.j.F(objBX);
        if (!grVar.CJ) {
            b4 b4VarC = this.F.C();
            gp gpVar = new gp(this, str, (byte) 7);
            grVar.CJ = true;
            objBX = p90.b9.BX(b4VarC, gpVar, grVar);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        return g7.G((d27.g) objBX);
    }

    public final void CK(boolean z) {
        tl tlVarB38;
        Object next;
        sv svVarB2 = B2();
        f34.ss ssVar = svVarB2 instanceof f34.ss ? (f34.ss) svVarB2 : null;
        if (ssVar == null || (tlVarB38 = ssVar.B38()) == null) {
            return;
        }
        Iterator it = BG().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!p70.q.H(((tl) next).RW(), tlVarB38.RW()));
        tl tlVar = (tl) next;
        if (tlVar != null) {
            if (!tlVar.B40()) {
                DJ(null);
                return;
            }
            if (tlVar.equals(tlVarB38)) {
                return;
            }
            f34.ss ssVar2 = new f34.ss(tlVar);
            if (!tl.B38(tlVar, null, null, null, tlVarB38.FH(), 2047).equals(tlVarB38) || z) {
                DJ(ssVar2);
            } else {
                this.B3.setValue(ssVar2);
            }
        }
    }

    public final void CL(sv svVar) {
        f34.dn dnVarB;
        k kVar = this.L.B;
        cw.C.getClass();
        if (!g21.p.N(kVar, cw.CC()) || (dnVarB = h1.B(svVar)) == null) {
            return;
        }
        List listS = v.S(new kf(dnVarB, this.M.D()));
        dd ddVar = this.D;
        ArrayList arrayListCZ = b2.CZ(listS, (List) ddVar.H.getValue());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size = arrayListCZ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListCZ.get(i);
            i++;
            if (hashSet.add(((kf) obj).B39())) {
                arrayList.add(obj);
            }
        }
        ddVar.B8(b2.DJ(arrayList, 20));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (C0(true, r5) == r3) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object CM(f34.gq r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r5.CG
            p51.j.F(r0)
            byte r1 = r5.CJ
            r2 = 1
            if (r1 == 0) goto Ld
            if (r1 != r2) goto L2b
            return r0
        Ld:
            r4.CF()
            boolean r0 = r4.BR()
            p59.b r3 = p59.b.CF
            if (r0 == 0) goto L21
            r5.CJ = r2
            java.lang.Object r4 = r4.CR(r5)
            if (r4 == r3) goto L2a
            return r4
        L21:
            r0 = 2
            r5.CJ = r0
            java.lang.Object r5 = r4.C0(r2, r5)
            if (r5 != r3) goto L2b
        L2a:
            return r3
        L2b:
            boolean r0 = r4.BB()
            r1 = 0
            if (r0 == 0) goto L39
            java.lang.Throwable r4 = r4.B7()
            if (r4 != 0) goto L39
            r1 = 1
        L39:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.CM(f34.gq):java.lang.Object");
    }

    public final Object CN(p58.f fVar) {
        return CM(new gq(this, fVar, (byte) 3));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0099 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        if (C0(true, r7) != r3) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object CP(f34.gq r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.CG
            p51.j.F(r0)
            byte r1 = r7.CJ
            r2 = 1
            if (r1 == 0) goto Ld
            if (r1 != r2) goto L7d
            return r0
        Ld:
            f16.b11 r0 = r6.N
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            p59.b r3 = p59.b.CF
            if (r0 == 0) goto L90
            boolean r0 = r6.BV()
            if (r0 != 0) goto L90
            boolean r0 = r6.BP()
            if (r0 != 0) goto L90
            f34.rd r0 = r6.BL()
            f34.sv r4 = r0.M()
            int r0 = f16.rj.V(r4)
            r1 = -1
            if (r0 == r1) goto L74
            if (r0 == 0) goto L90
            f16.fz r0 = r6.L
            boolean r0 = r0.BC()
            if (r0 == 0) goto L90
            java.util.List r0 = r6.BK()
            if (r0 == 0) goto L4e
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L74
        L4e:
            java.util.Iterator r5 = r0.iterator()
        L52:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r5.next()
            j18.cj9 r0 = (j18.cj9) r0
            java.lang.String r0 = r0.B38()
            r1 = r4
            f34.st r1 = (f34.st) r1
            j18.cj9 r1 = r1.B38()
            java.lang.String r1 = r1.B38()
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto L52
            goto L90
        L74:
            r0 = 2
            r7.CJ = r0
            java.lang.Object r7 = r6.C0(r2, r7)
            if (r7 == r3) goto L98
        L7d:
            boolean r0 = r6.BB()
            r1 = 0
            if (r0 == 0) goto L8b
            java.lang.Throwable r6 = r6.B7()
            if (r6 != 0) goto L8b
            r1 = 1
        L8b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L90:
            r7.CJ = r2
            java.lang.Object r0 = r6.CN(r7)
            if (r0 != r3) goto L99
        L98:
            return r3
        L99:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.CP(f34.gq):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r0.V(r7) != r4) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        if (r0.V(r7) != r4) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object CQ(f34.gq r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.CG
            p51.j.F(r0)
            byte r1 = r7.CJ
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L10
            if (r1 == r2) goto L1e
            if (r1 == r3) goto L3d
            return r0
        L10:
            p90.bf r0 = r6.C2
            p59.b r4 = p59.b.CF
            if (r0 == 0) goto L31
            r7.CJ = r2
            java.lang.Object r7 = r0.V(r7)
            if (r7 == r4) goto L75
        L1e:
            boolean r0 = r6.BB()
            r1 = 0
            if (r0 == 0) goto L2c
            java.lang.Throwable r6 = r6.B7()
            if (r6 != 0) goto L2c
            r1 = 1
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L31:
            p90.bf r0 = r6.C4
            if (r0 == 0) goto L50
            r7.CJ = r3
            java.lang.Object r7 = r0.V(r7)
            if (r7 == r4) goto L75
        L3d:
            boolean r0 = r6.BB()
            r1 = 0
            if (r0 == 0) goto L4b
            java.lang.Throwable r6 = r6.B7()
            if (r6 != 0) goto L4b
            r1 = 1
        L4b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L50:
            p90.bf r3 = r6.C0
            r5 = 3
            if (r3 != 0) goto L6d
            f16.js r0 = new f16.js
            r1 = 19
            r0.<init>(r6, r1)
            g12.z r1 = r6.K
            r3 = 0
            p90.bf r3 = p90.b9.M(r1, r3, r3, r0, r5)
            r6.C0 = r3
            f34.gf r0 = new f34.gf
            r0.<init>(r6, r3, r2)
            r3.BM(r0)
        L6d:
            r7.CJ = r5
            java.lang.Object r0 = r3.V(r7)
            if (r0 != r4) goto L76
        L75:
            return r4
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.CQ(f34.gq):java.lang.Object");
    }

    public final Object CR(p58.f fVar) {
        return CQ(new gq(this, fVar, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    public final Object CS(gq gqVar) {
        Object objCR = gqVar.CG;
        p51.j.F(objCR);
        byte b = gqVar.CJ;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            gqVar.CJ = (byte) 1;
            objCR = CR(gqVar);
            if (objCR != bVar) {
            }
        }
        if (b != 1) {
            return objCR;
        }
        if (!((Boolean) objCR).booleanValue()) {
            return Boolean.FALSE;
        }
        if (BS()) {
            return Boolean.TRUE;
        }
        bf bfVarM = this.BT;
        cf cfVar = this.BW;
        byte b44 = 2;
        if (bfVarM == null) {
            bfVarM = p90.b9.M(this.K, null, 0, new js(this, (byte) 21), 3);
            this.BT = bfVarM;
            this.BV = cfVar.N();
            bfVarM.BM(new gf(this, bfVarM, b44));
        } else {
            if (this.BV != cfVar.N()) {
                bfVarM = null;
            }
            if (bfVarM == null) {
                bfVarM = p90.b9.M(this.K, null, 0, new js(this, (byte) 21), 3);
                this.BT = bfVarM;
                this.BV = cfVar.N();
                bfVarM.BM(new gf(this, bfVarM, b44));
            }
        }
        gqVar.CJ = (byte) 2;
        Object objV = bfVarM.V(gqVar);
        return objV == bVar ? bVar : objV;
    }

    public final void CT(Set set) {
        List listBG = BG();
        HashSet hashSet = new HashSet();
        Iterator it = listBG.iterator();
        while (it.hasNext()) {
            hashSet.add(((tl) it.next()).RW());
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            String str = (String) obj;
            if (!hashSet.contains(str) && this.CL.add(str)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        p90.b9.BF(this.K, null, 0, new qc(this, arrayList, (byte) 15), 3);
    }

    public final void CV() {
        st stVarB8;
        if (B2() == null && ((String) this.B4.getValue()) == null && !((Boolean) this.BM.getValue()).booleanValue() && BL().VN() && (stVarB8 = B8()) != null) {
            DJ(stVarB8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8 A[Catch: Exception -> 0x001e, CancellationException -> 0x0173, TryCatch #2 {CancellationException -> 0x0173, Exception -> 0x001e, blocks: (B:8:0x0019, B:69:0x014b, B:13:0x0025, B:51:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0104, B:59:0x0129, B:61:0x0131, B:64:0x0135, B:66:0x0139, B:71:0x0162, B:72:0x0167, B:16:0x0036, B:21:0x0051, B:23:0x0055, B:26:0x005b, B:27:0x0068, B:29:0x006e, B:31:0x0077, B:38:0x0093, B:33:0x007d, B:35:0x0084, B:39:0x0097, B:41:0x00a3, B:43:0x00b2, B:45:0x00b9, B:48:0x00c8, B:49:0x00cc, B:19:0x003d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0131 A[Catch: Exception -> 0x001e, CancellationException -> 0x0173, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0173, Exception -> 0x001e, blocks: (B:8:0x0019, B:69:0x014b, B:13:0x0025, B:51:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0104, B:59:0x0129, B:61:0x0131, B:64:0x0135, B:66:0x0139, B:71:0x0162, B:72:0x0167, B:16:0x0036, B:21:0x0051, B:23:0x0055, B:26:0x005b, B:27:0x0068, B:29:0x006e, B:31:0x0077, B:38:0x0093, B:33:0x007d, B:35:0x0084, B:39:0x0097, B:41:0x00a3, B:43:0x00b2, B:45:0x00b9, B:48:0x00c8, B:49:0x00cc, B:19:0x003d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0135 A[Catch: Exception -> 0x001e, CancellationException -> 0x0173, TRY_ENTER, TryCatch #2 {CancellationException -> 0x0173, Exception -> 0x001e, blocks: (B:8:0x0019, B:69:0x014b, B:13:0x0025, B:51:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0104, B:59:0x0129, B:61:0x0131, B:64:0x0135, B:66:0x0139, B:71:0x0162, B:72:0x0167, B:16:0x0036, B:21:0x0051, B:23:0x0055, B:26:0x005b, B:27:0x0068, B:29:0x006e, B:31:0x0077, B:38:0x0093, B:33:0x007d, B:35:0x0084, B:39:0x0097, B:41:0x00a3, B:43:0x00b2, B:45:0x00b9, B:48:0x00c8, B:49:0x00cc, B:19:0x003d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0139 A[Catch: Exception -> 0x001e, CancellationException -> 0x0173, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0173, Exception -> 0x001e, blocks: (B:8:0x0019, B:69:0x014b, B:13:0x0025, B:51:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0104, B:59:0x0129, B:61:0x0131, B:64:0x0135, B:66:0x0139, B:71:0x0162, B:72:0x0167, B:16:0x0036, B:21:0x0051, B:23:0x0055, B:26:0x005b, B:27:0x0068, B:29:0x006e, B:31:0x0077, B:38:0x0093, B:33:0x007d, B:35:0x0084, B:39:0x0097, B:41:0x00a3, B:43:0x00b2, B:45:0x00b9, B:48:0x00c8, B:49:0x00cc, B:19:0x003d), top: B:77:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0162 A[Catch: Exception -> 0x001e, CancellationException -> 0x0173, TRY_ENTER, TryCatch #2 {CancellationException -> 0x0173, Exception -> 0x001e, blocks: (B:8:0x0019, B:69:0x014b, B:13:0x0025, B:51:0x00ed, B:54:0x00f8, B:56:0x00fe, B:58:0x0104, B:59:0x0129, B:61:0x0131, B:64:0x0135, B:66:0x0139, B:71:0x0162, B:72:0x0167, B:16:0x0036, B:21:0x0051, B:23:0x0055, B:26:0x005b, B:27:0x0068, B:29:0x006e, B:31:0x0077, B:38:0x0093, B:33:0x007d, B:35:0x0084, B:39:0x0097, B:41:0x00a3, B:43:0x00b2, B:45:0x00b9, B:48:0x00c8, B:49:0x00cc, B:19:0x003d), top: B:77:0x000a }] */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0148, code lost:
    
        if (p90.b9.R(r3, r15) == r5) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum CW(java.lang.String r12, java.util.ArrayList r13, java.util.ArrayList r14, d70.v r15) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.CW(java.lang.String, java.util.ArrayList, java.util.ArrayList, d70.v):java.lang.Enum");
    }

    public final Object CX(String str, String str2, fc fcVar, gn gnVar) {
        Object objBX = gnVar.CH;
        p51.j.F(objBX);
        byte b = 1;
        if (gnVar.CK) {
            str = gnVar.CG;
        } else {
            b4 b4VarC = this.F.C();
            f21.k kVar = new f21.k((Object) this, (Object) str, (Object) str2, (Object) fcVar, (byte) 20);
            gnVar.CG = str;
            gnVar.CK = true;
            objBX = p90.b9.BX(b4VarC, kVar, gnVar);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objBX;
        DG(str, new f19.f5(this, b));
        int iB2 = p.B2(gVar);
        if (iB2 != -1) {
            return iB2 != 0 ? new nr(g7.F((d) gVar)) : new ns(((c92) ((f) gVar).CG).B38());
        }
        o80.k.X();
        return null;
    }

    public final void CZ(boolean z) {
        this.C8.setValue(Boolean.valueOf(z));
    }

    public final Object D(String str, gn gnVar) {
        Object cVar;
        Object objBX = gnVar.CH;
        try {
            if (gnVar.CK) {
                str = gnVar.CG;
                p51.j.F(objBX);
            } else {
                p51.j.F(objBX);
                b4 b4VarC = this.F.C();
                gp gpVar = new gp(this, str, (byte) 1);
                gnVar.CG = str;
                gnVar.CK = true;
                objBX = p90.b9.BX(b4VarC, gpVar, gnVar);
                p59.b bVar = p59.b.CF;
                if (objBX == bVar) {
                    return bVar;
                }
            }
            cVar = (d27.g) objBX;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            cVar = new d27.c(e14);
        }
        if (cVar instanceof f) {
            N(str);
        }
        return cVar;
    }

    public final void D0(boolean z) {
        this.X.setValue(Boolean.valueOf(z));
    }

    public final void D1() {
        this.W.setValue(Boolean.TRUE);
    }

    public final void D2() {
        this.Z.setValue(Boolean.TRUE);
    }

    public final void D3(int i) {
        this.BW.P(i);
    }

    public final void D4(ArrayList arrayList) {
        this.P.setValue(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((tl) obj).B40()) {
                arrayList2.add(obj);
            }
        }
        this.Q.setValue(arrayList2);
    }

    public final void D5(boolean z) {
        this.T.setValue(Boolean.valueOf(z));
    }

    public final void D6(gl glVar) {
        this.R.setValue(glVar);
    }

    public final void D7(Exception exc) {
        this.B1.setValue(exc);
        D2();
        g31.c cVar = g31.c.CG;
        m mVar = g31.l.B;
        if (mVar != null && mVar.H(cVar)) {
            ss.X(exc, "Exception while loading environments: ", mVar, cVar, "Claude");
        }
        DC(c68.m.D(exc), exc);
    }

    public final tl D9(tl tlVar) {
        p80.n nVarFH = tlVar.FH();
        if (nVarFH != null) {
            if (!this.BS.contains(new p51.k(tlVar.RW(), nVarFH))) {
                nVarFH = null;
            }
            if (nVarFH != null) {
                p80.h hVar = p80.j.CG;
                return D9(tl.B38(tlVar, null, null, null, nVarFH.J(p80.l.W(1, p80.m.NANOSECONDS)), 2047));
            }
        }
        return tlVar;
    }

    public final sv DB(List list) {
        sv svVarM;
        rd rdVarBL = BL();
        if (BP()) {
            rdVarBL = null;
        }
        if (p70.q.H(rdVarBL, r5.CH) || (rdVarBL instanceof rb)) {
            return null;
        }
        boolean zB = jp.B(list);
        if (rdVarBL != null && (svVarM = rdVarBL.M()) != null) {
            if (zB && (svVarM instanceof f34.ss)) {
                svVarM = null;
            }
            if (svVarM != null) {
                return svVarM;
            }
        }
        tl tlVarB0 = B0();
        if (tlVarB0 != null) {
            if (zB) {
                tlVarB0 = null;
            }
            if (tlVarB0 != null) {
                return new f34.ss(tlVarB0);
            }
        }
        Iterator it = B6().iterator();
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (!tn.M((tl) next)) {
                obj = next;
                if (!z) {
                    z = true;
                }
            }
            obj = null;
            break;
        }
        tl tlVar = (tl) obj;
        f34.ss ssVar = null;
        if (tlVar != null) {
            if (!BC() || !BS()) {
                tlVar = null;
            }
            if (tlVar != null) {
                ssVar = new f34.ss(tlVar);
            }
        }
        return ssVar != null ? ssVar : B8();
    }

    public final void DC(String str, Throwable th) {
        if (!s.H(this.J) && !g59.q.H(th)) {
            c68.m.H(this.G, new b6(str, (byte) 24));
            return;
        }
        g31.j jVar = g31.j.CG;
        m mVar = g31.l.B;
        if (mVar == null || !mVar.H(jVar)) {
            return;
        }
        mVar.J(jVar, "Claude", "Environment listing failed offline / server unreachable; skipping *_listing_failed telemetry");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final Object DD(g2 g2Var, f34.b4 b4Var, bp4 bp4Var) {
        b bVar;
        g2 g2Var2;
        ?? r12;
        Object objBX = bp4Var.CH;
        p59.b bVar2 = p59.b.CF;
        byte b = 1;
        try {
            if (bp4Var.CJ) {
                int i = bp4Var.CG;
                g2Var2 = (g2) bp4Var.CK;
                p51.j.F(objBX);
                bVar = this;
                r12 = i;
            } else {
                p51.j.F(objBX);
                boolean z = g2Var.F() || !p70.q.H(b4Var.B39(), g2Var.D().B39());
                ?? r10 = (g2Var.B() || !p70.q.H(b4Var.B38(), g2Var.D().B38()) || !p70.q.H(b4Var.B40(), g2Var.D().B40()) || z) ? 1 : 0;
                if (r10 != 0) {
                    g2Var.G();
                    DG(g2Var.C(), new f19.f5(this, b));
                }
                if (z) {
                    g2Var.H();
                }
                b4 b4VarC = this.F.C();
                bVar = this;
                h0 h0Var = new h0(bVar, g2Var, b4Var, r10, z);
                bp4Var.CK = g2Var;
                bp4Var.CG = r10;
                bp4Var.CJ = true;
                objBX = p90.b9.BX(b4VarC, h0Var, bp4Var);
                if (objBX == bVar2) {
                    return bVar2;
                }
                g2Var2 = g2Var;
                r12 = r10;
            }
            d27.g gVar = (d27.g) objBX;
            if (r12 != 0) {
                bVar.DG(g2Var2.C(), new f19.f5(bVar, b));
            }
            int iB2 = p.B2(gVar);
            if (iB2 == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iB2 == 0) {
                bVar.DG(g2Var2.C(), new cs(gVar, b));
                return tq.CH;
            }
            g31.j jVar = g31.j.CG;
            m mVar = g31.l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "Claude", "updateCloudEnvironment(" + g2Var2.C() + ") failed: " + c4.C((d) gVar));
            }
            return new tp(w.F((d) gVar), h1.H((d) gVar));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.L(e14, "updateCloudEnvironment threw", null, 12);
            return new tp();
        }
    }

    public final void DF(sv svVar) {
        String strP = svVar != null ? rj.P(svVar) : null;
        sv svVarB2 = B2();
        if (!p70.q.H(strP, svVarB2 != null ? rj.P(svVarB2) : null)) {
            J();
            if (svVar != null) {
                b5.B0(this.D.B, "auto_environment_settled", true);
            }
            CL(svVar);
        }
        DJ(svVar);
    }

    public final void DG(String str, g gVar) {
        List<tl> listBG = BG();
        ArrayList arrayList = new ArrayList(p52.b3.B5(listBG, 10));
        for (tl tlVar : listBG) {
            if (p70.q.H(tlVar.RW(), str)) {
                tlVar = (tl) gVar.invoke(tlVar);
            }
            arrayList.add(tlVar);
        }
        D4(arrayList);
        CK(false);
    }

    public final void DH(boolean z) {
        this.BM.setValue(Boolean.valueOf(z));
        b5.B0(this.D.B, "auto_environment_chosen", z);
    }

    public final void DJ(sv svVar) {
        this.B3.setValue(svVar);
        this.B4.setValue(null);
        this.D.B3(svVar);
        if (svVar != null) {
            DH(false);
        }
    }

    public final boolean F(boolean z) {
        return z || ((Boolean) this.N.invoke()).booleanValue();
    }

    public final Object G(bg bgVar) {
        bf bfVar;
        Object obj = bgVar.CG;
        p51.j.F(obj);
        byte b = bgVar.CH;
        fz fzVar = this.L;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            if (!fzVar.BC()) {
                return Boolean.TRUE;
            }
            bfVar = this.CH;
            if (bfVar == null) {
                return Boolean.FALSE;
            }
            bgVar.CJ = bfVar;
            bgVar.CH = (byte) 1;
            if (bfVar.C6(bgVar) != bVar) {
            }
        }
        bfVar = (bf) bgVar.CJ;
        if (b != 1) {
            return obj;
        }
        if (bfVar.isCancelled()) {
            return Boolean.valueOf(!fzVar.BC());
        }
        bgVar.CJ = null;
        bgVar.CH = (byte) 2;
        Object objB = bfVar.B(bgVar);
        return objB == bVar ? bVar : objB;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3 != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r5.V(r6) == r4) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
    
        if (r0 != 2) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(f34.gq r6) {
        /*
            r5 = this;
            java.lang.Object r3 = r6.CG
            p51.j.F(r3)
            byte r0 = r6.CJ
            p59.b r4 = p59.b.CF
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L12
            if (r0 == r2) goto L1e
            if (r0 == r1) goto L2a
            goto L3a
        L12:
            p90.bf r0 = r5.C2
            if (r0 == 0) goto L1e
            r6.CJ = r2
            java.lang.Object r0 = r0.V(r6)
            if (r0 == r4) goto L39
        L1e:
            p90.bf r0 = r5.C4
            if (r0 == 0) goto L2c
            r6.CJ = r1
            java.lang.Object r3 = r0.V(r6)
            if (r3 == r4) goto L39
        L2a:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
        L2c:
            p90.bf r5 = r5.C0
            if (r5 == 0) goto L3a
            r0 = 3
            r6.CJ = r0
            java.lang.Object r0 = r5.V(r6)
            if (r0 != r4) goto L3a
        L39:
            return r4
        L3a:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.H(f34.gq):java.lang.Object");
    }

    public final void J() {
        cf cfVar = this.BH;
        cfVar.P(cfVar.N() + 1);
        int iN = cfVar.N();
        i58.p pVarB = this.D.B.B();
        pVarB.F("default_session_target_changes", iN);
        pVarB.B();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r3 != r6) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(f34.b4 r9, java.lang.String r10, boolean r11, f34.gq r12) {
        /*
            r8 = this;
            java.lang.Object r3 = r12.CG
            p51.j.F(r3)
            byte r0 = r12.CJ
            f34.f5 r4 = f34.f5.CH
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L10
            if (r0 == r2) goto L5a
            return r3
        L10:
            e98.bn r3 = r8.BR
            p59.b r6 = p59.b.CF
            if (r3 == 0) goto L89
            f34.b4 r0 = r3.B8()
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = r9.getName()
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto L88
            f34.b4 r0 = r3.B8()
            f34.b5 r0 = r0.B38()
            f34.b5 r1 = r9.B38()
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto L88
            f34.b4 r0 = r3.B8()
            java.util.Map r0 = r0.B40()
            java.util.Map r9 = r9.B40()
            boolean r0 = p70.q.H(r0, r9)
            if (r0 == 0) goto L88
            p90.bd r0 = r3.B6()
            r12.CJ = r2
            p90.bf r0 = (p90.bf) r0
            java.lang.Object r3 = r0.V(r12)
            if (r3 == r6) goto Lb5
        L5a:
            f34.f9 r3 = (f34.f9) r3
            boolean r0 = r3 instanceof f34.f7
            if (r0 == 0) goto L67
            f34.f7 r3 = (f34.f7) r3
            f34.f7 r0 = f34.f7.B38(r3)
            return r0
        L67:
            boolean r0 = r3 instanceof f34.f8
            if (r0 == 0) goto L72
            f34.f8 r3 = (f34.f8) r3
            f34.f8 r0 = f34.f8.B38(r3)
            return r0
        L72:
            boolean r0 = r3 instanceof f34.f6
            if (r0 == 0) goto L7d
            f34.f6 r3 = (f34.f6) r3
            f34.f6 r0 = f34.f6.B38(r3)
            return r0
        L7d:
            boolean r0 = p70.q.H(r3, r4)
            if (r0 == 0) goto L84
            return r3
        L84:
            o80.k.X()
            return r7
        L88:
            return r4
        L89:
            d37.hw r0 = new d37.hw
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = 29
            r0.<init>(r1, r2, r3, r4, r5)
            g12.z r1 = r8.K
            r2 = 3
            p90.bf r3 = p90.b9.M(r1, r7, r7, r0, r2)
            e98.bn r0 = new e98.bn
            r1 = 12
            r0.<init>(r9, r3, r1)
            r8.BR = r0
            f34.gf r0 = new f34.gf
            r0.<init>(r8, r3, r2)
            r3.BM(r0)
            r0 = 2
            r12.CJ = r0
            java.lang.Object r0 = r3.V(r12)
            if (r0 != r6) goto Lb6
        Lb5:
            return r6
        Lb6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.K(f34.b4, java.lang.String, boolean, f34.gq):java.lang.Object");
    }

    public final Enum L(String str, String str2, gr grVar) {
        Object objBX = grVar.CG;
        p51.j.F(objBX);
        if (!grVar.CJ) {
            b4 b4VarC = this.F.C();
            gs gsVar = new gs(this, str, str2, (byte) 0);
            grVar.CJ = true;
            objBX = p90.b9.BX(b4VarC, gsVar, grVar);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        d dVar = objBX instanceof d ? (d) objBX : null;
        if (dVar != null) {
            return g7.D(dVar);
        }
        return null;
    }

    public final Object M(cj0 cj0Var) {
        b bVar;
        Object objV = cj0Var.CG;
        boolean z = cj0Var.CH;
        cj cjVar = this.V;
        try {
            try {
                try {
                    if (z) {
                        bVar = (b) cj0Var.CJ;
                        p51.j.F(objV);
                    } else {
                        p51.j.F(objV);
                        P(this.L.BC());
                        cj0Var.CJ = this;
                        cj0Var.CH = true;
                        objV = V(new gn(this, cj0Var, (byte) 2));
                        p59.b bVar2 = p59.b.CF;
                        bVar = this;
                        if (objV == bVar2) {
                            return bVar2;
                        }
                    }
                    bVar.C6 = ((Boolean) objV).booleanValue();
                    if (this.C6) {
                        CF();
                    }
                    if (this.C6) {
                        D0(true);
                    } else {
                        D1();
                    }
                    Boolean boolValueOf = Boolean.valueOf(this.C6);
                    cjVar.setValue(Boolean.FALSE);
                    return boolValueOf;
                } catch (Exception e) {
                    D7(e);
                    D1();
                    Boolean bool = Boolean.FALSE;
                    cjVar.setValue(bool);
                    return bool;
                }
            } catch (CancellationException e14) {
                throw e14;
            }
        } catch (Throwable th) {
            cjVar.setValue(Boolean.FALSE);
            throw th;
        }
    }

    public final void N(String str) {
        Map mapB4 = B4();
        LinkedHashMap linkedHashMap = new LinkedHashMap(p52.bl.B7(mapB4.size()));
        for (Map.Entry entry : mapB4.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!p70.q.H(((d59) obj).M4(), str)) {
                    arrayList.add(obj);
                }
            }
            linkedHashMap.put(key, arrayList);
        }
        this.B7.setValue(linkedHashMap);
        Map mapB5 = B4();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p52.bl.B7(mapB5.size()));
        for (Map.Entry entry2 : mapB5.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), Integer.valueOf(((List) entry2.getValue()).size()));
        }
        this.B6.setValue(linkedHashMap2);
        cj cjVar = this.B9;
        Map map = (Map) cjVar.getValue();
        LinkedHashMap linkedHashMap3 = null;
        if (map != null) {
            linkedHashMap3 = new LinkedHashMap(p52.bl.B7(map.size()));
            for (Map.Entry entry3 : map.entrySet()) {
                Object key2 = entry3.getKey();
                List list2 = (List) entry3.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!p70.q.H(((d59) obj2).M4(), str)) {
                        arrayList2.add(obj2);
                    }
                }
                linkedHashMap3.put(key2, arrayList2);
            }
        }
        cjVar.setValue(linkedHashMap3);
        this.BD = bk.BL(this.BD, new p51.k(new f5(str), Integer.valueOf(this.BB)));
    }

    public final void P(boolean z) {
        if (z) {
            return;
        }
        bf bfVar = this.CH;
        if (bfVar != null) {
            bfVar.J(null);
        }
        this.S.setValue(b9.CF);
        if (B2() instanceof st) {
            DJ(null);
        }
    }

    public final Object Q(gr grVar) {
        List listB6;
        Object objBX = grVar.CG;
        p51.j.F(objBX);
        boolean z = grVar.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            if (!this.C7 && BS() && tn.B(B6()) == null && ((listB6 = B6()) == null || !listB6.isEmpty())) {
                Iterator it = listB6.iterator();
                while (it.hasNext()) {
                    if (tn.H((tl) it.next())) {
                        this.C7 = true;
                        b4 b4VarC = this.F.C();
                        js jsVar = new js(this, (byte) 5);
                        grVar.CJ = true;
                        objBX = p90.b9.BX(b4VarC, jsVar, grVar);
                        p59.b bVar = p59.b.CF;
                        if (objBX == bVar) {
                            return bVar;
                        }
                    }
                }
            }
            return b2Var;
        }
        d27.g gVar = (d27.g) objBX;
        int iB2 = p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 == 0) {
            f fVar = (f) gVar;
            BW((tl) fVar.CG);
            DG(((tl) fVar.CG).RW(), new kb(this, gVar, (byte) 29));
            return b2Var;
        }
        d dVar = (d) gVar;
        if (!d27.n.S(dVar) && ((!(gVar instanceof d27.b) || !h1.F(((d27.b) gVar).CG)) && !h1.M(dVar))) {
            i93.m.BK(dVar, "ensure_default failed", null, 14);
            return b2Var;
        }
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C("ensure_default declined, as expected", (g59.b2[]) Arrays.copyOf(c4.D(dVar), 3), "Log");
        return b2Var;
    }

    public final gk R(String str) {
        Object next;
        Iterator it = BG().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((tl) next).RW(), str));
        tl tlVar = (tl) next;
        cj cjVar = this.BN;
        if (tlVar == null) {
            tlVar = (tl) ((Map) cjVar.getValue()).get(str);
        }
        if (tlVar != null) {
            return new gh(tlVar);
        }
        return ((Map) cjVar.getValue()).containsKey(str) ? gj.CH : gg.CH;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ed A[Catch: all -> 0x001e, Exception -> 0x0021, CancellationException -> 0x0024, LOOP:0: B:102:0x01eb->B:103:0x01ed, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0219 A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x022d A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0254  */
    /* JADX WARN: Code duplicated, block: B:124:0x0273 A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x027c A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0296 A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, LOOP:3: B:128:0x0294->B:129:0x0296, LOOP_END, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02f0 A[EDGE_INSN: B:144:0x02f0->B:145:0x02f1 BREAK  A[LOOP:4: B:140:0x02d7->B:184:?]] */
    /* JADX WARN: Code duplicated, block: B:147:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0307 A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0317 A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x031f A[Catch: Exception -> 0x0021, CancellationException -> 0x0024, all -> 0x0249, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0170 A[Catch: all -> 0x001e, Exception -> 0x0021, CancellationException -> 0x0024, TRY_ENTER, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0173  */
    /* JADX WARN: Code duplicated, block: B:88:0x018d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0191 A[Catch: all -> 0x001e, Exception -> 0x0021, CancellationException -> 0x0024, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x019a  */
    /* JADX WARN: Code duplicated, block: B:95:0x019d A[Catch: all -> 0x001e, Exception -> 0x0021, CancellationException -> 0x0024, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01b9 A[Catch: all -> 0x001e, Exception -> 0x0021, CancellationException -> 0x0024, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0024, blocks: (B:6:0x0019, B:73:0x0164, B:76:0x0168, B:78:0x0170, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:91:0x0191, B:95:0x019d, B:96:0x01a1, B:99:0x01b9, B:100:0x01d8, B:103:0x01ed, B:105:0x01fd, B:106:0x0213, B:108:0x0219, B:110:0x0226, B:112:0x022d, B:114:0x023f, B:116:0x0245, B:119:0x024c, B:122:0x0255, B:124:0x0273, B:126:0x027c, B:127:0x0280, B:129:0x0296, B:130:0x02a6, B:132:0x02b9, B:134:0x02bf, B:135:0x02c2, B:137:0x02cc, B:139:0x02d2, B:141:0x02d9, B:145:0x02f1, B:148:0x0307, B:149:0x0317, B:151:0x031f, B:14:0x0027, B:19:0x0042, B:26:0x0053, B:28:0x0063, B:30:0x0069, B:31:0x0079, B:33:0x0087, B:35:0x0092, B:36:0x009b, B:38:0x00ac, B:40:0x00b2, B:41:0x00c6, B:44:0x00d1, B:45:0x00e9, B:47:0x00ef, B:49:0x0100, B:52:0x0105, B:54:0x0119, B:58:0x0120, B:60:0x0126, B:63:0x012e, B:65:0x0134, B:67:0x013b, B:70:0x014d, B:154:0x032b, B:155:0x0330, B:17:0x002e), top: B:168:0x000b, outer: #0 }] */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0161, code lost:
    
        if (r4 == r9) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S(d38.g1 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 879
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.S(d38.g1):java.lang.Object");
    }

    public final void T(String str) {
        gk gkVarR = R(str);
        gh ghVar = gkVarR instanceof gh ? (gh) gkVarR : null;
        if (ghVar != null) {
            cj cjVar = this.BN;
            cjVar.setValue(bk.BL((Map) cjVar.getValue(), new p51.k(str, ghVar.B38())));
        } else if (this.BP.add(str)) {
            p90.b9.BF(this.K, null, 0, new gp(this, str, (byte) 3), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
    public final Object V(gn gnVar) throws Throwable {
        String strRW;
        tl tlVarB38;
        tl tlVarB39;
        Object objS = gnVar.CH;
        p51.j.F(objS);
        if (gnVar.CK) {
            strRW = gnVar.CG;
        } else {
            sv svVarB2 = B2();
            f34.ss ssVar = svVarB2 instanceof f34.ss ? (f34.ss) svVarB2 : null;
            strRW = null;
            if (ssVar != null && (tlVarB38 = ssVar.B38()) != null) {
                strRW = tlVarB38.RW();
            }
            gnVar.CG = strRW;
            gnVar.CK = true;
            objS = S(new g1(this, gnVar, (byte) 8));
            p59.b bVar = p59.b.CF;
            if (objS == bVar) {
                return bVar;
            }
        }
        if (!((Boolean) objS).booleanValue()) {
            return Boolean.FALSE;
        }
        sv svVarB3 = B2();
        f34.ss ssVar2 = svVarB3 instanceof f34.ss ? (f34.ss) svVarB3 : null;
        if (ssVar2 != null && (tlVarB39 = ssVar2.B38()) != null && p70.q.H(tlVarB39.RW(), strRW) && BS()) {
            List listBG = BG();
            if (listBG == null || !listBG.isEmpty()) {
                Iterator it = listBG.iterator();
                while (it.hasNext()) {
                    if (p70.q.H(((tl) it.next()).RW(), tlVarB39.RW())) {
                    }
                }
                if (tn.M(tlVarB39) || (tlVarB39.D() == tc.CF && ((Boolean) this.H.invoke()).booleanValue())) {
                    DJ(null);
                }
            } else if (tn.M(tlVarB39)) {
                DJ(null);
            } else {
                DJ(null);
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d A[Catch: Exception -> 0x0019, CancellationException -> 0x01da, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x01da, Exception -> 0x0019, blocks: (B:5:0x0015, B:18:0x005c, B:15:0x003d), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:66:0x0195  */
    /* JADX WARN: Code duplicated, block: B:68:0x019b  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0059 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object W(f34.gw r14) {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.stores.b.W(f34.gw):java.lang.Object");
    }

    public final Object X(String str, bg bgVar) {
        Object next;
        Object objB5 = bgVar.CG;
        p51.j.F(objB5);
        byte b = bgVar.CH;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            Iterator it = BG().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!p70.q.H(((tl) next).RW(), str));
            tl tlVar = (tl) next;
            if (tlVar == null) {
                bgVar.CH = (byte) 1;
                objB5 = B5(str, false, new l(this, bgVar, (byte) 7));
                if (objB5 != bVar) {
                }
                return bVar;
            }
            if (tlVar.B40()) {
                return tlVar;
            }
            return null;
        }
        if (b != 1) {
            return (tl) bgVar.CJ;
        }
        tl tlVar2 = (tl) objB5;
        if (tlVar2 != null) {
            if (!tlVar2.B40()) {
                tlVar2 = null;
            }
            if (tlVar2 != null) {
                if (tn.M(tlVar2)) {
                    Set setB1 = v.B1(tlVar2.RW());
                    bgVar.CJ = tlVar2;
                    bgVar.CH = (byte) 2;
                    if (C2(setB1, new bp4(this, bgVar, (byte) 9)) == bVar) {
                        return bVar;
                    }
                }
                return tlVar2;
            }
        }
        return null;
    }

    public final boolean Z() {
        return BB() && B7() == null && BS();
    }
}
