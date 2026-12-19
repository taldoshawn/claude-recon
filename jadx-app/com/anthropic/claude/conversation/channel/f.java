package com.anthropic.claude.conversation.channel;

import b05.b6;
import b08.bs;
import b08.c1;
import b64.q;
import c84.c8;
import c84.cs;
import d27.z;
import d38.d9;
import d54.dz;
import d54.ss;
import d54.tr;
import d55.ls;
import d98.d22;
import d98.fq;
import d98.n9;
import e77.db;
import e99.dj;
import f04.f0;
import f04.f2;
import f04.fh;
import f07.bv;
import f11.w;
import f14.c3;
import f14.c4;
import f16.db4;
import f34.tv;
import f36.b83;
import f36.p4;
import f36.xz;
import f60.b4;
import f60.b5;
import f60.bd;
import f60.ct;
import f60.d2;
import f60.d4;
import f60.dc;
import f60.dd;
import f60.dk;
import f60.dq;
import f60.fk;
import f60.fp;
import f60.fr;
import f60.fv;
import f60.g8;
import f60.gz;
import f60.hc;
import f60.hf;
import f60.jp;
import f60.jx;
import f60.jz;
import f62.c9;
import f67.v;
import f80.m;
import f84.b1;
import f84.b8;
import f84.bb;
import f84.bc_;
import f84.bh;
import f84.bp;
import f84.bq;
import f84.bt;
import f84.bw;
import f84.bz;
import f84.c2;
import f84.c5;
import f84.c6;
import f84.cc;
import f84.cg;
import f84.ch;
import f84.ck;
import f84.cm;
import f84.cn;
import f84.cq;
import f84.cv;
import f84.d0;
import f84.d1;
import f84.d6;
import f84.d7;
import f84.dh;
import f84.dl;
import f84.ds;
import f84.dt;
import f84.g;
import f84.x;
import f88.cw;
import f88.dx;
import f88.f1;
import f88.f7;
import f88.hr;
import f88.j8;
import f88.jv;
import f88.k3;
import f88.k8;
import f88.kp;
import f88.kq;
import f88.ks;
import f88.kt;
import f88.kv;
import f88.kw;
import f88.l6;
import f88.m0;
import f88.m3;
import f88.n7;
import f88.tp;
import f88.v5;
import f88.vl;
import g04.b0;
import g04.b2;
import g04.bf;
import h9.cj;
import j18.b76;
import j18.b77;
import j18.b92;
import j18.b94;
import j18.b95;
import j18.b97;
import j18.b99;
import j18.bb0;
import j18.bb1;
import j18.bb2;
import j18.bb3;
import j18.bb4;
import j18.bb6;
import j18.bb8;
import j18.bc0;
import j18.bc1;
import j18.bc2;
import j18.bc3;
import j18.bc4;
import j18.bc5;
import j18.bc6;
import j18.bc7;
import j18.bc8;
import j18.bc9;
import j18.bd0;
import j18.bj1;
import j18.bj9;
import j18.bk4;
import j18.bx;
import j18.d09;
import j18.d48;
import j18.dm7;
import j18.dq0;
import j18.dr1;
import j18.dr4;
import j18.ds2;
import j18.h9;
import j18.kh;
import j78.cf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import k26.r;
import k26.s;
import k32.d5;
import k32.dg;
import k32.f5;
import k32.fm;
import l88.cr;
import m90.jm;
import p51.p;
import p52.b3;
import p52.bl;
import p52.bm;
import p52.t;
import p70.b7;
import p80.h;
import p80.j;
import p80.l;
import p80.n;
import p90.b9;
import p90.cx;
import p92.k;
import p93.cd;
import p93.cl;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements d2 {
    public static final b5 KQ = new b5(new f1(false, (String) null, (String) null, (String) null, (String) null, (n7) null, (Long) null, (String) null, false, false, (String) null, (String) null, (c8) null, (vl) null, (String) null, (String) null, (n) null, false, (l6) null, (String) null, (Long) null, (m3) null, 8388604), null, null, false, null);
    public static final long KR;
    public static final long KS;
    public static final List KT;
    public static final Set KV;
    public static final long KW;
    public static final long KX;
    public static final long KZ;
    public static final long L0;
    public static final long L1;
    public final String CF;
    public final jz CG;
    public final String CH;
    public final String CJ;
    public final g CK;
    public final c5 CL;
    public final d22 CM;
    public final v CN;
    public final p96.f CP;
    public final q JX;
    public final m JZ;
    public final cl K0;
    public final cd K1;
    public final b6 K2;
    public final tr K3;
    public final b09.b K4;
    public final cn K5;
    public final bs K6;
    public final q00.d K7;
    public final cr K8;
    public final c1 K9;
    public final b1 KB;
    public final cn KC;
    public final b4 KD;
    public final b2 KF;
    public final bq KG;
    public final f80.d KH;
    public final k KJ;
    public cx KK;
    public cx KL;
    public c4 KM;
    public final cm KN;
    public final cn KP;

    static {
        h hVar = j.CG;
        KR = l.W(5, p80.m.MINUTES);
        p80.m mVar = p80.m.SECONDS;
        KS = l.W(10, mVar);
        KT = p52.v.T(new j(l.W(1, mVar)), new j(l.W(3, mVar)), new j(l.W(10, mVar)), new j(l.W(30, mVar)), new j(l.W(60, mVar)));
        KV = t.D9(new String[]{"channel_archived", "channel_disabled"});
        KW = l.W(30, mVar);
        KX = l.W(5, mVar);
        KZ = l.W(5, mVar);
        L0 = l.W(90, mVar);
        L1 = l.W(200, p80.m.MILLISECONDS);
    }

    public f(String str, jz jzVar, String str2, String str3, g gVar, c5 c5Var, d22 d22Var, v vVar, p96.f fVar, p90.b4 b4Var, q qVar, fv fvVar, f76.bq bqVar, p pVar, p pVar2, p pVar3, p pVar4, m mVar) {
        cr crVar = (cr) mVar.CJ;
        b09.b2 b2Var = (b09.b2) mVar.CH;
        this.CF = str;
        this.CG = jzVar;
        this.CH = str2;
        this.CJ = str3;
        this.CK = gVar;
        this.CL = c5Var;
        this.CM = d22Var;
        this.CN = vVar;
        this.CP = fVar;
        this.JX = qVar;
        this.JZ = mVar;
        cl clVarC = p93.v.C(0, 64, 2, 1);
        this.K0 = clVarC;
        this.K1 = p93.v.F(clVarC);
        b6 b6Var = (b6) ((dj) mVar.CG).invoke();
        this.K2 = b6Var;
        this.K3 = (tr) b6Var.CG;
        this.K4 = new b09.b(((dg) pVar4.getValue()).B, (byte) 3);
        this.K5 = new cn(this);
        cg cgVar = new cg(this);
        this.K6 = new bs((byte) 3);
        this.K7 = new q00.d();
        cr crVar2 = (cr) ((e16.j) mVar.CL).invoke(cgVar);
        this.K8 = crVar2;
        c1 c1Var = new c1(cgVar, (ls) crVar.CK);
        this.K9 = c1Var;
        b1 b1Var = new b1(pVar, pVar2, pVar3, (e77.f) crVar.CL, (dj) crVar.CJ);
        this.KB = b1Var;
        this.KC = new cn(this);
        this.KD = new b4(f08.b.BK(b6Var), 1, false, false, false, false, f08.b.BK(b6Var), null, false, false, true, false, 1, false, 2, true, b2Var.B, false, true, false, 3, 0, false, true, null, true, 0, false, false, false, 3, false, false, null, false, null, false, false, false, false, false, false, false, false, null, null, false, false, false, false, false, null, -1341948740, -1746484, 63);
        byte b = 5;
        b2 b2Var2 = new b2(b4Var, fVar, qVar, fvVar, bqVar, new c6(this, b), new c6(this, (byte) 6), new c6(this, (byte) 7), new f72.n(this, b), "rows store", new f76.bq((byte) 20), 896);
        this.KF = b2Var2;
        this.KG = new bq(b2Var2, b1Var);
        this.KH = new f80.d(gVar, str2, b2Var2, new c6(this, (byte) 1));
        this.KJ = jm.B(-1, 0, null, 6);
        this.KN = new cm(this, (byte) 0);
        this.KP = new cn(this);
        b9.BF(((cg) crVar2.CG).B.CP, null, 4, new db((Object) crVar2, (byte) 18), 1);
        c1Var.F = c1Var.P() == f84.h.CF;
        b9.BF(fVar, null, 4, new f43.q((Object) c1Var, (byte) 8), 1);
    }

    public static void B8(bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        if (((Boolean) dlVar.BT.getValue()).booleanValue()) {
            return;
        }
        bfVar.B();
        dlVar.BT.setValue(Boolean.TRUE);
        bfVar.D(cv.CH);
    }

    public static boolean BH(dl dlVar, bj9 bj9Var) {
        if (dlVar.FK() == null || dlVar.B.D() == g8.CH || fq.B4(dlVar.FR(), bj9Var.JX) || fq.B4(dlVar.FR(), bj9Var.JZ)) {
            return false;
        }
        return CS(dlVar, bj9Var);
    }

    public static boolean BS(bj9 bj9Var, long j, String str) {
        return p55.c.D(new p51.k(Long.valueOf(bj9Var.K5.K()), bj9Var.JX), new p51.k(Long.valueOf(j), str), new f76.bq((byte) 24), new f76.bq((byte) 25)) > 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    public static void BZ(bf bfVar, d6 d6Var, d4 d4Var) {
        Object objPrevious;
        boolean zEquals;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        p83.j<kw> jVarC9 = dlVar.B.C9();
        if (jVarC9 == null || !jVarC9.isEmpty()) {
            for (kw kwVar : jVarC9) {
                if (kwVar instanceof kt) {
                    kt ktVar = (kt) kwVar;
                    m0 m0Var = ktVar.KB;
                    m0Var.getClass();
                    if (!(m0Var instanceof ks) && p70.q.H(ktVar.CG.B, d6Var.CG)) {
                        String str = d6Var.CG;
                        ArrayList arrayListC4 = fh.C4(dlVar);
                        ListIterator listIterator = arrayListC4.listIterator(arrayListC4.size());
                        while (true) {
                            objPrevious = null;
                            if (!listIterator.hasPrevious()) {
                                break;
                            }
                            objPrevious = listIterator.previous();
                            kt ktVar2 = (kt) objPrevious;
                            if (fh.BH(ktVar2) && p70.q.H(ktVar2.CG.B, str)) {
                                break;
                            }
                        }
                        kt ktVar3 = (kt) objPrevious;
                        C2(bfVar, d4Var);
                        if (ktVar3 == null) {
                            return;
                        }
                        String strB8 = fh.B8(ktVar3);
                        bfVar.B();
                        ArrayList arrayListC5 = fh.C4(dlVar);
                        ArrayList arrayList = new ArrayList();
                        int size = arrayListC5.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayListC5.get(i);
                            i++;
                            kt ktVar4 = (kt) obj;
                            if (fh.BJ(dlVar, ktVar4)) {
                                String strB9 = fh.B8(ktVar4);
                                if (strB9 == null) {
                                    zEquals = true;
                                    if (strB8 != null) {
                                        zEquals = false;
                                    }
                                } else if (strB8 != null) {
                                    zEquals = strB9.equals(strB8);
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                        Iterator itF = dz.F(arrayList);
                        while (true) {
                            ListIterator listIterator2 = ((bm) itF).CG;
                            if (!listIterator2.hasPrevious()) {
                                return;
                            }
                            kt ktVar5 = (kt) listIterator2.previous();
                            p83.l lVarFG = dlVar.FG();
                            k3 k3Var = ktVar5.CG;
                            k3 k3Var2 = ktVar5.CF;
                            dlVar.BR.setValue(lVarFG.B5(new d5(k3Var.B)));
                            d4 d4Var2 = new d4(k3Var2 != null ? k3Var2.B : null, (com.anthropic.claude.api.errors.b) null, (cw) null, (f60.d6) null, false, false, false, false, 510);
                            bfVar.B();
                            bv.B0(dlVar, d4Var2, bfVar.F, null);
                            if (k3Var2 != null) {
                                bfVar.D(new cq(new f60.dz(k3Var2.B)));
                            }
                        }
                    }
                }
            }
        }
    }

    public static void C2(bf bfVar, d4 d4Var) {
        bfVar.B();
        f60.db dbVar = bfVar.C;
        bfVar.B();
        bv.B0((g04.h) dbVar, d4Var, bfVar.F, null);
        bfVar.B();
        dq dqVarF = gz.F(dbVar, d4Var);
        if (dqVarF != null) {
            bfVar.D(new cq(dqVarF));
        }
    }

    public static String CK(dl dlVar) {
        List listC;
        Object next;
        dx dxVarC1 = dlVar.B.C1();
        if (dxVarC1 == null || (listC = dxVarC1.C()) == null) {
            return null;
        }
        Iterator it = listC.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((k3) next).BQ);
        k3 k3Var = (k3) next;
        if (k3Var != null) {
            return k3Var.B;
        }
        return null;
    }

    public static void CL(bf bfVar) {
        bfVar.B();
        Collection collectionValues = ((dl) bfVar.C).FR().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((bj9) obj).K0) {
                arrayList.add(obj);
            }
        }
        bj9 bj9Var = (bj9) p52.b2.CM(arrayList, p55.c.B(new f76.bq((byte) 22), new f76.bq((byte) 23)));
        bfVar.D(new d1(4, true, bj9Var != null ? bj9Var.JX : null));
    }

    public static void CM(bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        if (((Boolean) dlVar.BP.getValue()).booleanValue()) {
            return;
        }
        dlVar.BP.setValue(Boolean.TRUE);
        bfVar.D(cv.CJ);
    }

    public static ArrayList CP(dl dlVar) {
        Collection collectionValues = dlVar.FR().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!dm7.B((bj9) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void CR(bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        dlVar.F5(dd.CF);
        bfVar.B();
        bfVar.B();
        ds dsVarG1 = dlVar.G1();
        dlVar.G8(ds.B38(dsVarG1, null, dsVarG1.C.B8(), null, null, null, null, 61));
        DH(bfVar);
    }

    public static boolean CS(dl dlVar, bj9 bj9Var) {
        Collection collectionValues = dlVar.FR().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            bj9 bj9Var2 = (bj9) obj;
            if (bj9Var2.K0 && !dlVar.FJ().contains(new d5(bj9Var2.JX))) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        n nVar = null;
        if (it.hasNext()) {
            nVar = ((bj9) it.next()).K5;
            while (it.hasNext()) {
                n nVar2 = ((bj9) it.next()).K5;
                nVar.getClass();
                if (nVar.compareTo(nVar2) > 0) {
                    nVar = nVar2;
                }
            }
        }
        return nVar != null && bj9Var.K5.compareTo(nVar) < 0;
    }

    public static void CX(dl dlVar) {
        p83.j<Object> jVarC9 = dlVar.B.C9();
        ArrayList arrayList = new ArrayList(b3.B5(jVarC9, 10));
        for (Object objB : jVarC9) {
            if (objB instanceof kt) {
                kt ktVar = (kt) objB;
                k3 k3Var = ktVar.CG;
                if (k3Var.BP != null && !k3Var.BQ) {
                    k3 k3Var2 = ktVar.CF;
                    objB = kt.B(ktVar, k3Var2 != null ? k3.B(k3Var2, null, null, null, 0, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -1, 2147482623) : null, k3.B(ktVar.CG, null, null, null, 0, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -1, 2147482623), null, false, null, null, false, null, null, false, false, false, false, false, null, 4194300);
                }
            }
            arrayList.add(objB);
        }
        dlVar.BZ(p83.b.J(arrayList));
    }

    public static final void D0(p70.b2 b2Var, f84.d5 d5Var, b7 b7Var, bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        f84.b9 b9Var = (f84.b9) ((bb) dlVar.V.getValue()).C.get(new ds2(d5Var.CF));
        boolean z = false;
        if (b9Var != null && b9Var.B) {
            z = true;
        }
        b2Var.CF = z;
        bfVar.B();
        bfVar.B();
        bb bbVar = (bb) dlVar.V.getValue();
        String str = d5Var.CF;
        String str2 = d5Var.CG;
        boolean zH = p70.q.H(b7Var.CF, f84.c.J);
        p83.l lVarBB = bbVar.B;
        if (zH) {
            lVarBB = lVarBB.BB(new p51.k(new ds2(str), new f5(str2)), new b8(0, 20));
        }
        dlVar.V.setValue(new bb(lVarBB, bbVar.C.B5(new ds2(str))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kt D2(dl dlVar, String str) {
        Object objPrevious;
        p83.j jVarC9 = dlVar.B.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                m0Var.getClass();
                if (!(m0Var instanceof ks) && ktVar.CL && p70.q.H(ktVar.CG.B, str)) {
                    break;
                }
            }
        }
        if (objPrevious instanceof kt) {
            return (kt) objPrevious;
        }
        return null;
    }

    public static boolean D4(dl dlVar, s sVar) {
        List list;
        if (!p70.q.H(sVar, r.INSTANCE)) {
            if (!(sVar instanceof k26.q)) {
                o80.k.X();
                return false;
            }
            bj9 bj9Var = (bj9) fq.H(dlVar.FR(), ((k26.q) sVar).B);
            if (bj9Var == null || (list = bj9Var.KD) == null || !list.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static void D7(bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        if (dlVar.FQ()) {
            return;
        }
        bfVar.B();
        dlVar.B3.setValue(Boolean.TRUE);
        bfVar.B();
        bfVar.D(new d7(dlVar.B.CP() instanceof fr, true));
    }

    public static fk D8(d27.d dVar) {
        z zVar;
        if (d27.n.Q(dVar)) {
            zVar = z.CG;
        } else {
            zVar = d27.n.J(dVar) ? z.CF : z.CH;
        }
        int iOrdinal = zVar.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? fk.CM : fk.CK;
        }
        return fk.CL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void D9(bf bfVar) {
        int i;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        cj cjVar = dlVar.V;
        cj cjVar2 = dlVar.V;
        bb bbVar = (bb) cjVar.getValue();
        tv tvVar = new tv(2, dlVar.FZ(), null, "", "e91076603ed2", 0, (byte) 18);
        p83.l lVar = bbVar.B;
        Set<p51.k> setKeySet = lVar.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            for (p51.k kVar : setKeySet) {
                if (((Boolean) tvVar.invoke(kVar.CF, kVar.CG)).booleanValue()) {
                    p83.k kVarBuilder = lVar.builder();
                    Iterator it = ((p52.n) kVarBuilder).C().iterator();
                    while (it.hasNext()) {
                        p51.k kVar2 = (p51.k) it.next();
                        if (((Boolean) tvVar.invoke(kVar2.CF, kVar2.CG)).booleanValue()) {
                            it.remove();
                        }
                    }
                    bbVar = new bb(kVarBuilder.build(), bbVar.C);
                    break;
                }
            }
        }
        cjVar2.setValue(bbVar);
        for (kh khVar : p52.b2.DD(dlVar.FZ().F.values(), new c2((byte) 0))) {
            String str = khVar.C;
            if (str != null) {
                ds2 ds2Var = new ds2(str);
                if (dlVar.FZ().B(ds2Var.B)) {
                    ds2Var = null;
                }
                String str2 = ds2Var != null ? ds2Var.B : null;
                if (str2 != null) {
                    bb bbVar2 = (bb) cjVar2.getValue();
                    String str3 = khVar.B;
                    p83.l lVar2 = bbVar2.C;
                    p83.l lVar3 = bbVar2.B;
                    b8 b8Var = (b8) lVar3.get(new p51.k(new ds2(str2), new f5(str3)));
                    bb bbVar3 = null;
                    if (b8Var != null) {
                        if (!lVar2.containsKey(new ds2(str2)) && (i = b8Var.B) != 0) {
                            bbVar3 = new bb(lVar3.BB(new p51.k(new ds2(str2), new f5(str3)), new b8(i - 1, b8Var.C)), lVar2.BB(new ds2(str2), new f84.b9(false)));
                        }
                    } else if (lVar3.size() < 64) {
                        b8Var = new b8(3, 0);
                        if (!lVar2.containsKey(new ds2(str2))) {
                            bbVar3 = new bb(lVar3.BB(new p51.k(new ds2(str2), new f5(str3)), new b8(i - 1, b8Var.C)), lVar2.BB(new ds2(str2), new f84.b9(false)));
                        }
                    }
                    if (bbVar3 != null) {
                        cjVar2.setValue(bbVar3);
                        bfVar.D(new f84.d5(str2, khVar.B));
                    }
                }
            }
        }
    }

    public static Object DG(f fVar, String str, bw bwVar, boolean z, n9 n9Var) {
        p51.j.F(n9Var.CG);
        if (!n9Var.CH) {
            b2 b2Var = fVar.KF;
            d55.jz jzVar = new d55.jz(z, (Object) fVar, (Object) str, (Object) bwVar, (byte) 25);
            n9Var.CH = true;
            Object objG = b2Var.G(jzVar, n9Var);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0020  */
    public static void DH(bf bfVar) {
        long j;
        bfVar.B();
        f60.db dbVar = bfVar.C;
        g04.h hVar = (g04.h) dbVar;
        bfVar.B();
        g04.b3 b3Var = bfVar.F;
        bfVar.B();
        dt dtVar = ((dl) dbVar).G1().B;
        if (dtVar != null) {
            j = dtVar.J != 0 ? g04.b8.B : 0L;
        }
        g04.b8.BM(hVar, b3Var, j, new f76.bq((byte) 26), new g04.g((byte) 10), null, b0.CH, null);
    }

    public static void DS(f fVar, dl dlVar, kt ktVar) {
        fVar.getClass();
        dt dtVar = dlVar.G1().B;
        String str = null;
        if (dtVar != null) {
            if (!p70.q.H(dtVar.B, ktVar.CG.B)) {
                dtVar = null;
            }
            if (dtVar != null) {
                str = dtVar.C;
            }
        }
        fVar.DR(dlVar, ktVar, str);
    }

    public static void DV(dl dlVar, dt dtVar) {
        ds dsVarG1 = dlVar.G1();
        dsVarG1.getClass();
        dlVar.G8(ds.B38(dsVarG1, dtVar, null, null, null, null, null, 62));
        f7 f7Var = dlVar.B.G;
        String strConcat = dtVar.B.concat("#0");
        String str = dtVar.B;
        int i = dtVar.J;
        f7Var.Q(p52.v.S(v5.B(strConcat, str, 0, i > 0 ? p52.b2.C9(p52.b2.BT(dtVar.G, i), "\n\n", null, null, null, 62) : dtVar.F, false, p52.b9.CF, false)));
        dlVar.T(dtVar.B);
    }

    public static void DZ(bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        if (((Boolean) dlVar.M.getValue()).booleanValue()) {
            return;
        }
        bfVar.B();
        dlVar.M.setValue(Boolean.TRUE);
        bfVar.D(cv.CK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static db4 F4(dl dlVar) {
        Object objPrevious;
        String str;
        p83.l lVar;
        g04.f fVar = dlVar.B;
        p83.j jVarC9 = fVar.C9();
        ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            kw kwVar = (kw) objPrevious;
            if (kwVar instanceof kt) {
                kt ktVar = (kt) kwVar;
                m0 m0Var = ktVar.KB;
                m0Var.getClass();
                if (!(m0Var instanceof ks) && ktVar.CL && ktVar.CG.BP == null) {
                    break;
                }
            }
        }
        kt ktVar2 = objPrevious instanceof kt ? (kt) objPrevious : null;
        if (ktVar2 == null || (str = ktVar2.CH) == null) {
            return null;
        }
        dx dxVarC1 = fVar.C1();
        k3 k3Var = null;
        if (dxVarC1 != null && (lVar = dxVarC1.B) != null) {
            k3Var = (k3) fq.H(lVar, str);
        }
        if (k3Var == null) {
            return null;
        }
        String str2 = ktVar2.CG.B;
        String str3 = k3Var.B;
        n nVar = n.CH;
        Long l = k3Var.K;
        if (l != null) {
            return new db4(str2, str3, h.B(l.longValue()));
        }
        return null;
    }

    public static ArrayList F5(List list, Map map, dl dlVar) {
        ArrayList arrayList = new ArrayList(b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bj9 bj9Var = (bj9) it.next();
            arrayList.add(bk4.J(bj9Var, (bj9) ss.B9(bj9Var.JX, map), (bj9) fq.H(dlVar.FR(), bj9Var.JX)));
        }
        return arrayList;
    }

    public static boolean S(dl dlVar) {
        p83.l lVarFW = dlVar.FW();
        if (lVarFW.isEmpty()) {
            return false;
        }
        Iterator it = lVarFW.entrySet().iterator();
        while (it.hasNext()) {
            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final b09.b B2(dl dlVar, k3 k3Var, String str) {
        Object next;
        Object next2;
        Long l = k3Var.K;
        String str2 = k3Var.B;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        k8 k8Var = k3Var.BP;
        String str3 = k8Var != null ? k8Var.B : null;
        ArrayList arrayListCP = CP(dlVar);
        ArrayList arrayList = new ArrayList();
        int size = arrayListCP.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListCP.get(i);
            i++;
            bj9 bj9Var = (bj9) obj;
            if ((str3 == null ? bj9Var.K0 : p70.q.H(bj9Var.JZ, str3)) && BS(bj9Var, jLongValue, str2)) {
                arrayList.add(obj);
            }
        }
        List listDD = p52.b2.DD(arrayList, f84.dq.B);
        Iterator it = listDD.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            bj9 bj9Var2 = (bj9) next;
            if ((bj9Var2.K1 instanceof b94) && p70.q.H(bj9Var2.KJ, str2) && !CV(bj9Var2)) {
                break;
            }
        }
        bj9 bj9Var3 = (bj9) next;
        if (bj9Var3 != null) {
            return new b09.b(bj9Var3.JX, (byte) 4);
        }
        if (str == null) {
            str = dlVar.FL();
        }
        f5 f5Var = str != null ? new f5(str) : null;
        if (str3 != null) {
            f5Var = null;
        }
        String str4 = f5Var != null ? f5Var.B : null;
        Iterator it2 = listDD.iterator();
        while (true) {
            next2 = null;
            if (!it2.hasNext()) {
                break;
            }
            next2 = it2.next();
            bj9 bj9Var4 = (bj9) next2;
            b97 b97Var = bj9Var4.K1;
            if (!(b97Var instanceof b95)) {
                if ((b97Var instanceof b94) && (str4 == null || p70.q.H(((b94) b97Var).B, str4))) {
                    if (bj9Var4.KJ == null && !CV(bj9Var4)) {
                        break;
                    }
                }
            } else {
                break;
            }
        }
        bj9 bj9Var5 = (bj9) next2;
        if (bj9Var5 == null) {
            return null;
        }
        d5 d5Var = new d5(bj9Var5.JX);
        if (!(bj9Var5.K1 instanceof b94)) {
            d5Var = null;
        }
        return new b09.b(d5Var != null ? d5Var.B : null, (byte) 4);
    }

    public final Object B3(d0 d0Var, f41.d2 d2Var) throws Throwable {
        x xVar;
        b83 b83Var;
        Object objD3 = d2Var.CG;
        p51.j.F(objD3);
        byte b = d2Var.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            xVar = d0Var.CF;
            b83Var = new b83(this, xVar, (byte) 22);
            xz xzVar = new xz(b83Var, (byte) 21);
            ch chVar = new ch(this, xVar, d0Var, (byte) 1);
            d2Var.CJ = xVar;
            d2Var.CK = b83Var;
            d2Var.CH = (byte) 1;
            objD3 = D3(xzVar, chVar, new f41.d2(this, d2Var, (byte) 20));
            if (objD3 != bVar) {
            }
            return bVar;
        }
        b83Var = (b83) d2Var.CK;
        if (b != 1) {
            return b2Var;
        }
        xVar = (x) d2Var.CJ;
        d27.g gVar = (d27.g) objD3;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.d) {
            cc ccVar = new cc(b83Var, gVar, (byte) 0);
            d2Var.CJ = null;
            d2Var.CK = null;
            d2Var.CH = (byte) 2;
            if (this.KF.G(ccVar, d2Var) == bVar) {
                return bVar;
            }
        } else if (!f04.ds.CD(xVar)) {
            ((w) ((cr) this.JZ.CJ).CG).invoke(new f84.m(xVar.B.B, xVar.J));
        }
        return b2Var;
    }

    @Override // f60.d2
    public final void B6(String str, c89.cd cdVar) {
        this.KF.C(new c9(str, cdVar, (byte) 1));
    }

    @Override // f60.d2
    public final void BB(s sVar) {
        this.KF.C(new f75.f(sVar, this, (byte) 11));
    }

    public final Object BD(p69.g gVar, ck ckVar) {
        Object objS = ckVar.CG;
        p51.j.F(objS);
        if (!ckVar.CJ) {
            d37.dj djVar = new d37.dj(gVar, (byte) 7);
            ckVar.CJ = true;
            objS = this.CL.S(djVar, ckVar);
            p59.b bVar = p59.b.CF;
            if (objS == bVar) {
                return bVar;
            }
        }
        d27.g gVar2 = (d27.g) objS;
        if (gVar2 == null) {
            o80.k.X();
            return null;
        }
        if (gVar2 instanceof d27.d) {
            return gVar2;
        }
        d27.f fVar = (d27.f) gVar2;
        if (((Boolean) fVar.CG).booleanValue()) {
            return new d27.f(fVar.CF, p51.b2.B);
        }
        return null;
    }

    @Override // f60.d2
    public final g04.h BF() {
        return this.KF.N;
    }

    @Override // f60.d2
    public final void BG(hf hfVar) {
        hc hcVar = hfVar instanceof hc ? (hc) hfVar : null;
        if (hcVar == null || !(hcVar.JX.B instanceof jp) || (!f08.b.BK(this.K2) && (!hcVar.K3.isEmpty() || !hcVar.K4.isEmpty()))) {
            hcVar = null;
        }
        if (hcVar != null) {
            this.KF.C(new f75.f(this, hcVar, (byte) 10));
            return;
        }
        String strFJ = hfVar.FJ();
        dk dkVar = new dk(new d27.c(new UnsupportedOperationException()));
        cl clVar = this.K0;
        clVar.C(dkVar);
        clVar.C(new f60.f1(strFJ));
    }

    @Override // f60.d2
    public final void BM(hr hrVar, j8 j8Var) {
        this.KF.C(new f61.h(hrVar, j8Var, this, (byte) 26));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:8:0x0017, B:23:0x0078, B:11:0x001d, B:18:0x004d, B:20:0x0055), top: B:29:0x0009 }] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (D3(r3, r5, new f41.d2(r7, r9, (byte) 20)) == r4) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BQ(java.lang.String r8, f41.d2 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r3 = r9.CG
            byte r5 = r9.CH
            p59.b r4 = p59.b.CF
            r0 = 1
            r1 = 2
            r6 = 0
            if (r5 == 0) goto L29
            java.lang.Object r2 = r9.CJ
            q00.b r2 = (q00.b) r2
            if (r5 == r0) goto L21
            java.lang.Object r8 = r9.CK
            java.lang.String r8 = (java.lang.String) r8
            if (r5 == r1) goto L1d
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L1b
            goto L78
        L1b:
            r0 = move-exception
            goto L7f
        L1d:
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L1b
            goto L4d
        L21:
            java.lang.Object r8 = r9.CK
            java.lang.String r8 = (java.lang.String) r8
            p51.j.F(r3)
            goto L3a
        L29:
            p51.j.F(r3)
            r9.CK = r8
            q00.d r2 = r7.K7
            r9.CJ = r2
            r9.CH = r0
            java.lang.Object r0 = r2.B(r6, r9)
            if (r0 == r4) goto L77
        L3a:
            g04.b2 r5 = r7.KF     // Catch: java.lang.Throwable -> L7e
            f84.cb r3 = new f84.cb     // Catch: java.lang.Throwable -> L7e
            r3.<init>(r7, r8, r6)     // Catch: java.lang.Throwable -> L7e
            r9.CK = r8     // Catch: java.lang.Throwable -> L7e
            r9.CJ = r2     // Catch: java.lang.Throwable -> L7e
            r9.CH = r1     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r3 = r5.J(r3, r9)     // Catch: java.lang.Throwable -> L7e
            if (r3 == r4) goto L77
        L4d:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1b
            boolean r0 = p70.q.H(r3, r0)     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L78
            f36.b83 r3 = new f36.b83     // Catch: java.lang.Throwable -> L1b
            r0 = 21
            r3.<init>(r7, r8, r0)     // Catch: java.lang.Throwable -> L1b
            d39.l r5 = new d39.l     // Catch: java.lang.Throwable -> L1b
            r0 = 13
            r5.<init>(r7, r8, r0)     // Catch: java.lang.Throwable -> L1b
            r9.CK = r6     // Catch: java.lang.Throwable -> L1b
            r9.CJ = r2     // Catch: java.lang.Throwable -> L1b
            r0 = 3
            r9.CH = r0     // Catch: java.lang.Throwable -> L1b
            f41.d2 r0 = new f41.d2     // Catch: java.lang.Throwable -> L1b
            r1 = 20
            r0.<init>(r7, r9, r1)     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r7 = r7.D3(r3, r5, r0)     // Catch: java.lang.Throwable -> L1b
            if (r7 != r4) goto L78
        L77:
            return r4
        L78:
            p51.b2 r0 = p51.b2.B     // Catch: java.lang.Throwable -> L1b
            r2.S(r6)
            return r0
        L7e:
            r0 = move-exception
        L7f:
            r2.S(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.BQ(java.lang.String, f41.d2):java.lang.Object");
    }

    @Override // f60.d2
    public final void BT(boolean z) {
        this.KF.C(new p4(z, (Object) this, (byte) 6));
    }

    @Override // f60.d2
    public final void BV(Integer num, String str) {
        this.KF.C(new f76.bq((byte) 21));
    }

    @Override // f60.d2
    public final b4 C() {
        return this.KD;
    }

    @Override // f60.d2
    public final ct C0() {
        return this.KC;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    public final void CD(dl dlVar) {
        Object objK;
        String str;
        p83.l lVarFR = dlVar.FR();
        c3 c3Var = new c3(dlVar, (byte) 1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (bj9 bj9Var : lVarFR.values()) {
            boolean zB57 = bj9Var.B57();
            String str2 = bj9Var.JZ;
            List list = bj9Var.KZ;
            if (zB57 && !list.isEmpty()) {
                dq0 dq0Var = new dq0(this.CH, str2);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    bx bxVarS4 = ((dr4) obj).S4();
                    bxVarS4.getClass();
                    if (bxVarS4 != bx.CH && bxVarS4 != bx.CJ) {
                        arrayList.add(obj);
                    }
                }
                p83.f fVarD = p83.b.D(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : fVarD) {
                    if (obj2 instanceof dr1) {
                        arrayList2.add(obj2);
                    }
                }
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    dr1 dr1Var = (dr1) obj3;
                    bj9 bj9Var2 = null;
                    if ((bj9Var.K1 instanceof b94) && !(bj9Var.K2 instanceof bc7)) {
                        bj9Var2 = bj9Var;
                    }
                    String str3 = bj9Var2 != null ? bj9Var2.JX : null;
                    String str4 = dr1Var.G;
                    if (str4 != null) {
                        d5 d5Var = new d5(str4);
                        if (p70.q.H(d5Var.B, bj9Var.JX)) {
                            d5Var = null;
                        }
                        str = d5Var != null ? d5Var.B : null;
                        if (str != null) {
                            bj9 bj9Var3 = (bj9) fq.H(lVarFR, str);
                            if (bj9Var3 == null || !(bj9Var3.K1 instanceof b94) || !p70.q.H(bj9Var3.JZ, str2) || f84.dq.D(bj9Var3) == null) {
                                str = null;
                                if (str3 != null) {
                                    d5 d5Var2 = new d5(str3);
                                    if (!((Boolean) c3Var.invoke(d5Var2)).booleanValue()) {
                                        d5Var2 = null;
                                    }
                                    if (d5Var2 != null) {
                                        str = d5Var2.B;
                                    }
                                }
                            }
                        } else {
                            str = str3;
                        }
                    } else {
                        str = str3;
                    }
                    if (str != null) {
                        d5 d5Var3 = new d5(str);
                        Object objP = linkedHashMap.get(d5Var3);
                        if (objP == null) {
                            objP = fq.P(linkedHashMap, d5Var3);
                        }
                        ((Collection) objP).add(new f85.d(dq0Var, dr1Var));
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            objK = p87.d.CL;
            objK.getClass();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(bl.B7(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry.getKey(), p83.b.D((Iterable) entry.getValue()));
            }
            objK = p83.b.K(linkedHashMap2);
        }
        dlVar.W.setValue(objK);
    }

    @Override // f60.d2
    public final void CH(String str) {
        this.KF.C(new f53.d4(str, (byte) 8));
    }

    public final dl CN() {
        g04.h hVar = this.KF.N;
        hVar.getClass();
        return (dl) hVar;
    }

    public final void CQ(bf bfVar) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        f84.t tVar = (f84.t) dlVar.BD.getValue();
        if (tVar == null) {
            return;
        }
        long j = tVar.D;
        dlVar.BD.setValue(null);
        g04.b8.BH(dlVar, kp.CH, j);
        g04.b8.BQ(dlVar, j);
        kt ktVarD2 = D2(dlVar, tVar.C);
        if (ktVarD2 != null) {
            DS(this, dlVar, ktVarD2);
        }
        DH(bfVar);
    }

    public final Object CT(x xVar, ck ckVar) {
        Object objJ = ckVar.CG;
        p51.j.F(objJ);
        if (!ckVar.CJ) {
            f84.cd cdVar = new f84.cd(this, xVar, (byte) 1);
            ckVar.CJ = true;
            objJ = this.KF.J(cdVar, ckVar);
            p59.b bVar = p59.b.CF;
            if (objJ == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(p70.q.H(objJ, Boolean.TRUE));
    }

    public final boolean CV(bj9 bj9Var) {
        boolean zBN;
        cr crVar = this.K8;
        crVar.getClass();
        bc8 bc8Var = bj9Var.K2;
        if (bc8Var instanceof b99) {
            b92 b92Var = ((b99) bc8Var).B;
            b76 b76Var = b92Var instanceof b76 ? (b76) b92Var : null;
            zBN = b76Var != null && (!b76Var.B39() || b76Var.L);
        } else if (bc8Var instanceof bc6) {
            zBN = i93.b5.BN(bj9Var, (bc6) bc8Var, ((f14.x) crVar.CJ) == f14.x.CF);
        } else {
            if (!(bc8Var instanceof bc7) && !(bc8Var instanceof bc4) && !(bc8Var instanceof bb1) && !(bc8Var instanceof bb8) && !(bc8Var instanceof bc5) && !(bc8Var instanceof bc1) && !(bc8Var instanceof bb6) && !(bc8Var instanceof bb0) && !(bc8Var instanceof bc0) && !(bc8Var instanceof bb4) && !(bc8Var instanceof bb2) && !p70.q.H(bc8Var, bc3.CH) && !(bc8Var instanceof bb3) && !(bc8Var instanceof bc2)) {
                o80.k.X();
                return false;
            }
        }
        return zBN || f84.q.B(bj9Var, "safety_banner") != null || d48.B(bj9Var) || (bc8Var instanceof bb0);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r4 != r5) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r6.G(r4, r9) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object CW(f84.dj r7, p69.g r8, f66.b r9) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r4 = r9.CG
            byte r0 = r9.CH
            g04.b2 r6 = r6.KF
            p59.b r5 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L25
            if (r0 != r1) goto L1b
            java.lang.Object r2 = r9.CK
            f78.b7 r2 = (f78.b7) r2
            java.lang.Object r7 = r9.CJ
            f84.dj r7 = (f84.dj) r7
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L19 java.util.concurrent.CancellationException -> L68
            goto L41
        L19:
            r3 = move-exception
            goto L47
        L1b:
            java.lang.Object r3 = r9.CL
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L23 java.util.concurrent.CancellationException -> L66
            goto L65
        L23:
            r0 = move-exception
            goto L60
        L25:
            p51.j.F(r4)
            f78.b7 r2 = new f78.b7
            r0 = 5
            r2.<init>(r7, r0)
            f75.f r3 = new f75.f     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L68
            r0 = 13
            r3.<init>(r2, r8, r0)     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L68
            r9.CJ = r7     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L68
            r9.CK = r2     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L68
            r9.CH = r1     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L68
            java.lang.Object r4 = r6.G(r3, r9)     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L68
            if (r4 == r5) goto L5e
        L41:
            g04.bd r4 = (g04.bd) r4     // Catch: java.lang.Throwable -> L46 java.util.concurrent.CancellationException -> L68
            p51.b2 r0 = p51.b2.B
            return r0
        L46:
            r3 = move-exception
        L47:
            f75.f r4 = new f75.f     // Catch: java.lang.Throwable -> L5f java.util.concurrent.CancellationException -> L66
            r0 = 14
            r4.<init>(r7, r2, r0)     // Catch: java.lang.Throwable -> L5f java.util.concurrent.CancellationException -> L66
            r0 = 0
            r9.CJ = r0     // Catch: java.lang.Throwable -> L5f java.util.concurrent.CancellationException -> L66
            r9.CK = r0     // Catch: java.lang.Throwable -> L5f java.util.concurrent.CancellationException -> L66
            r9.CL = r3     // Catch: java.lang.Throwable -> L5f java.util.concurrent.CancellationException -> L66
            r0 = 2
            r9.CH = r0     // Catch: java.lang.Throwable -> L5f java.util.concurrent.CancellationException -> L66
            java.lang.Object r9 = r6.G(r4, r9)     // Catch: java.lang.Throwable -> L5f java.util.concurrent.CancellationException -> L66
            if (r9 != r5) goto L65
        L5e:
            return r5
        L5f:
            r0 = move-exception
        L60:
            if (r0 == r3) goto L65
            l58.b.C(r3, r0)
        L65:
            throw r3
        L66:
            r0 = move-exception
            throw r0
        L68:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.CW(f84.dj, p69.g, f66.b):java.lang.Object");
    }

    public final Object CZ(f84.d5 d5Var, d9 d9Var) throws Throwable {
        b7 b7VarT;
        p70.b2 b2Var;
        b7 b7Var;
        Object objC2 = d9Var.CG;
        boolean z = d9Var.CH;
        b2 b2Var2 = this.KF;
        byte b = 23;
        if (z) {
            b7Var = (b7) d9Var.CM;
            b2Var = (p70.b2) d9Var.CL;
            b7VarT = (b7) d9Var.CK;
            d5Var = (f84.d5) d9Var.CJ;
            try {
                p51.j.F(objC2);
            } catch (Throwable th) {
                th = th;
                b2Var2.C(new f61.h(b2Var, d5Var, b7VarT, b));
                throw th;
            }
        } else {
            b7VarT = fq.T(objC2);
            b2Var = new p70.b2();
            try {
                long j = L0;
                f52.b0 b0Var = new f52.b0((Object) this, (Object) d5Var, (byte) 19);
                d9Var.CJ = d5Var;
                d9Var.CK = b7VarT;
                d9Var.CL = b2Var;
                d9Var.CM = b7VarT;
                d9Var.CH = true;
                objC2 = b9.C2(j, b0Var, d9Var);
                p59.b bVar = p59.b.CF;
                b7Var = b7VarT;
                if (objC2 == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                b2Var2.C(new f61.h(b2Var, d5Var, b7VarT, b));
                throw th;
            }
        }
        b7Var.CF = objC2;
        b2Var2.C(new f61.h(b2Var, d5Var, b7VarT, b));
        Object obj = b7VarT.CF;
        b2Var2.C(new f61.h(obj instanceof bc_ ? (bc_) obj : null, this, b2Var, (byte) 24));
        return p51.b2.B;
    }

    public final Object D1(ck ckVar) {
        Object objM = ckVar.CG;
        p51.j.F(objM);
        if (!ckVar.CJ) {
            ckVar.CJ = true;
            objM = this.CL.M(this.CH, ckVar);
            p59.b bVar = p59.b.CF;
            if (objM == bVar) {
                return bVar;
            }
        }
        if (!(objM instanceof d27.f)) {
            this.KF.C(new f76.bq((byte) 27));
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r5.G(r3, r8) == r4) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D3(p69.j r6, p69.g r7, f41.d2 r8) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r3 = r8.CG
            byte r0 = r8.CH
            p59.b r4 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L27
            if (r0 != r1) goto L17
            java.lang.Object r6 = r8.CJ
            p69.j r6 = (p69.j) r6
            p69.j r6 = (p69.j) r6
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L38
            return r3
        L15:
            r2 = move-exception
            goto L3a
        L17:
            java.lang.Object r2 = r8.CK
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r0 = r8.CJ
            p69.j r0 = (p69.j) r0
            p69.j r0 = (p69.j) r0
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L25 java.util.concurrent.CancellationException -> L59
            goto L58
        L25:
            r0 = move-exception
            goto L53
        L27:
            p51.j.F(r3)
            r0 = r6
            p69.j r0 = (p69.j) r0     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L38
            r8.CJ = r0     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L38
            r8.CH = r1     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L38
            java.lang.Object r7 = r7.invoke(r8)     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L38
            if (r7 == r4) goto L51
            return r7
        L38:
            r0 = move-exception
            goto L5b
        L3a:
            g04.b2 r5 = r5.KF     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> L59
            f75.f r3 = new f75.f     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> L59
            r0 = 12
            r3.<init>(r6, r2, r0)     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> L59
            r0 = 0
            r8.CJ = r0     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> L59
            r8.CK = r2     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> L59
            r0 = 2
            r8.CH = r0     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> L59
            java.lang.Object r8 = r5.G(r3, r8)     // Catch: java.lang.Throwable -> L52 java.util.concurrent.CancellationException -> L59
            if (r8 != r4) goto L58
        L51:
            return r4
        L52:
            r0 = move-exception
        L53:
            if (r0 == r2) goto L58
            l58.b.C(r2, r0)
        L58:
            throw r2
        L59:
            r0 = move-exception
            throw r0
        L5b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.D3(p69.j, p69.g, f41.d2):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:139:0x02c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:177:0x036f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0172 A[PHI: r14
      0x0172: PHI (r14v16 f84.cz) = (r14v0 f84.cz), (r14v0 f84.cz), (r14v18 f84.cz) binds: [B:68:0x0162, B:70:0x0170, B:11:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02d5, code lost:
    
        if (p90.b9.W(r7, r15) != r3) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02f0, code lost:
    
        if (p90.b9.W(com.anthropic.claude.conversation.channel.f.KZ, r15) != r3) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0319, code lost:
    
        if (p90.b9.C2(com.anthropic.claude.conversation.channel.f.KW, r0, r15) != r3) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0353, code lost:
    
        if (p90.b9.W(r0, r15) != r3) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x036d, code lost:
    
        if (p90.b9.W(r7, r15) == r3) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        if (p90.b9.W(r7, r15) != r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0183, code lost:
    
        if (r4 != r3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b9, code lost:
    
        if (r4 != r3) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D5(f84.cz r14, f41.d2 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.D5(f84.cz, f41.d2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0146  */
    /* JADX WARN: Code duplicated, block: B:56:0x0151  */
    /* JADX WARN: Code duplicated, block: B:59:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x0176 A[LOOP:5: B:62:0x0176->B:76:0x0198, LOOP_START, PHI: r5
      0x0176: PHI (r5v6 int) = (r5v2 int), (r5v7 int) binds: [B:61:0x0174, B:76:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x017c  */
    /* JADX WARN: Code duplicated, block: B:77:0x019b A[EDGE_INSN: B:77:0x019b->B:78:0x019c BREAK  A[LOOP:5: B:62:0x0176->B:76:0x0198]] */
    /* JADX WARN: Code duplicated, block: B:80:0x019f  */
    /* JADX WARN: Code duplicated, block: B:83:0x01af  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ef A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r4 != 2) goto L8;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0146, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(f84.d6 r20, f34.m9 r21) {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.D6(f84.d6, f34.m9):java.lang.Object");
    }

    public final Object DB(ck ckVar) {
        Object objC = ckVar.CG;
        p51.j.F(objC);
        if (!ckVar.CJ) {
            ckVar.CJ = true;
            objC = this.CG.C(this.CF, ckVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        this.KF.C(new f78.b7((jx) objC, this, false, (byte) 4));
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
    
        if (r7.KF.G(r0, r10) == r6) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object DC(boolean r8, boolean r9, d70.t r10) {
        /*
            r7 = this;
            java.lang.Object r2 = r10.CJ
            p51.j.F(r2)
            byte r0 = r10.CK
            p59.b r6 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L17
            boolean r9 = r10.CH
            if (r0 != r1) goto L51
            boolean r8 = r10.CG
            java.lang.Object r3 = r10.CL
            p83.l r3 = (p83.l) r3
            goto L34
        L17:
            f84.dl r0 = r7.CN()
            p83.l r3 = r0.FR()
            r10.CL = r3
            r10.CG = r8
            r10.CH = r9
            r10.CK = r1
            f84.g r0 = r7.CK
            java.lang.String r1 = r7.CH
            r2 = 50
            r4 = 4
            java.lang.Object r2 = f84.g.R(r0, r1, r2, r10, r4)
            if (r2 == r6) goto L50
        L34:
            d27.g r2 = (d27.g) r2
            d55.ht r0 = new d55.ht
            r1 = r7
            r4 = r9
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = 0
            r10.CL = r1
            r10.CG = r8
            r10.CH = r9
            r1 = 2
            r10.CK = r1
            g04.b2 r7 = r7.KF
            java.lang.Object r0 = r7.G(r0, r10)
            if (r0 != r6) goto L51
        L50:
            return r6
        L51:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.DC(boolean, boolean, d70.t):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004b, code lost:
    
        if (r10.KF.G(r3, r13) == r9) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object DD(java.lang.String r11, int r12, d37.hd r13) {
        /*
            r10 = this;
            java.lang.Object r4 = r13.CH
            p51.j.F(r4)
            byte r0 = r13.CJ
            p59.b r9 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L15
            int r12 = r13.CG
            java.lang.Object r6 = r13.CK
            p83.l r6 = (p83.l) r6
            if (r0 == r1) goto L32
            goto L4e
        L15:
            f84.dl r0 = r10.CN()
            p83.l r6 = r0.FR()
            r13.CK = r6
            r13.CG = r12
            r13.CJ = r1
            f84.g r0 = r10.CK
            java.lang.String r1 = r10.CH
            r3 = r11
            r5 = r13
            r2 = 50
            r4 = 1
            java.lang.Object r4 = r0.F(r1, r2, r3, r4, r5)
            if (r4 == r9) goto L4d
        L32:
            d27.g r4 = (d27.g) r4
            d55.lh r3 = new d55.lh
            r5 = r10
            r7 = r12
            r8 = 15
            r3.<init>(r4, r5, r6, r7, r8)
            r0 = 0
            r13.CK = r0
            r13.CG = r12
            r0 = 2
            r13.CJ = r0
            g04.b2 r10 = r10.KF
            java.lang.Object r0 = r10.G(r3, r13)
            if (r0 != r9) goto L4e
        L4d:
            return r9
        L4e:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.DD(java.lang.String, int, d37.hd):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x00de  */
    /* JADX WARN: Code duplicated, block: B:20:0x0123 A[PHI: r3 r6 r9 r10 r11 r12 r13 r14 r23 r24 r30 r31
      0x0123: PHI (r3v4 java.lang.Object) = (r3v23 java.lang.Object), (r3v0 java.lang.Object) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r6v3 l79.k) = (r6v4 l79.k), (r6v7 l79.k) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r9v2 p70.b7) = (r9v3 p70.b7), (r9v5 p70.b7) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r10v2 p70.b2) = (r10v3 p70.b2), (r10v6 p70.b2) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r11v2 p70.b7) = (r11v3 p70.b7), (r11v6 p70.b7) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r12v2 p70.b5) = (r12v3 p70.b5), (r12v6 p70.b5) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r13v2 java.lang.String) = (r13v3 java.lang.String), (r13v5 java.lang.String) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r14v2 java.lang.String) = (r14v3 java.lang.String), (r14v5 java.lang.String) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r23v2 p70.b5) = (r23v4 p70.b5), (r23v7 p70.b5) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r24v2 p70.b5) = (r24v4 p70.b5), (r24v7 p70.b5) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r30v2 java.lang.Long) = (r30v3 java.lang.Long), (r30v6 java.lang.Long) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r31v0 p83.l) = (r31v1 p83.l), (r31v3 p83.l) binds: [B:19:0x0121, B:14:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x012a  */
    /* JADX WARN: Code duplicated, block: B:24:0x012f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0143  */
    /* JADX WARN: Code duplicated, block: B:34:0x0148  */
    /* JADX WARN: Code duplicated, block: B:36:0x0150  */
    /* JADX WARN: Code duplicated, block: B:37:0x0153  */
    /* JADX WARN: Code duplicated, block: B:39:0x015b  */
    /* JADX WARN: Code duplicated, block: B:40:0x015e  */
    /* JADX WARN: Code duplicated, block: B:43:0x017d  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0204  */
    /* JADX WARN: Code duplicated, block: B:69:0x0214 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0216  */
    /* JADX WARN: Code duplicated, block: B:71:0x022a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0246  */
    /* JADX WARN: Code duplicated, block: B:74:0x024c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0253  */
    /* JADX WARN: Code duplicated, block: B:78:0x025b  */
    /* JADX WARN: Code duplicated, block: B:83:0x02df A[PHI: r3 r4 r6 r9 r10 r11 r12 r13 r14 r15 r23 r24 r30
      0x02df: PHI (r3v1 l79.k) = (r3v10 l79.k), (r3v26 l79.k) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r4v0 p70.b2) = (r4v1 p70.b2), (r4v7 p70.b2) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r6v1 l79.k) = (r6v3 l79.k), (r6v9 l79.k) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r9v1 p70.b7) = (r9v2 p70.b7), (r9v6 p70.b7) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r10v1 p70.b2) = (r10v2 p70.b2), (r10v8 p70.b2) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r11v1 p70.b7) = (r11v2 p70.b7), (r11v8 p70.b7) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r12v1 p70.b5) = (r12v2 p70.b5), (r12v8 p70.b5) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r13v1 java.lang.String) = (r13v2 java.lang.String), (r13v6 java.lang.String) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r14v1 java.lang.String) = (r14v2 java.lang.String), (r14v6 java.lang.String) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r15v0 j18.bk0) = (r15v2 j18.bk0), (r15v7 j18.bk0) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r23v1 p70.b5) = (r23v2 p70.b5), (r23v9 p70.b5) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r24v1 p70.b5) = (r24v2 p70.b5), (r24v9 p70.b5) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r30v1 java.lang.Long) = (r30v2 java.lang.Long), (r30v8 java.lang.Long) binds: [B:82:0x02dd, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ca A[EDGE_INSN: B:96:0x01ca->B:54:0x01ca BREAK  A[LOOP:0: B:50:0x01b4->B:98:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Path cross not found for [B:69:0x0214, B:81:0x0289], limit reached: 102 */
    /* JADX WARN: Path cross not found for [B:81:0x0289, B:69:0x0214], limit reached: 102 */
    /* JADX WARN: Path cross not found for [B:89:0x02ee, B:16:0x00da], limit reached: 102 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x02ec -> B:16:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x02f2 -> B:16:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0321 -> B:94:0x0324). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object DF(java.lang.String r36, java.lang.Long r37, f33.k5 r38) {
        /*
            Method dump skipped, instruction units count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.DF(java.lang.String, java.lang.Long, f33.k5):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0292  */
    /* JADX WARN: Code duplicated, block: B:188:0x039b  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a3 A[PHI: r16
      0x03a3: PHI (r16v5 java.lang.String) = (r16v4 java.lang.String), (r16v4 java.lang.String), (r16v8 java.lang.String) binds: [B:78:0x0208, B:191:0x03a1, B:187:0x0398] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:195:0x03ba A[LOOP:7: B:193:0x03b4->B:195:0x03ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:199:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:204:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:207:0x03ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0401  */
    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:210:0x0404  */
    /* JADX WARN: Code duplicated, block: B:212:0x0411  */
    /* JADX WARN: Code duplicated, block: B:215:0x0415  */
    /* JADX WARN: Code duplicated, block: B:217:0x0419  */
    /* JADX WARN: Code duplicated, block: B:219:0x0424  */
    /* JADX WARN: Code duplicated, block: B:222:0x042a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0436  */
    /* JADX WARN: Code duplicated, block: B:228:0x044c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0456  */
    /* JADX WARN: Code duplicated, block: B:233:0x0462  */
    /* JADX WARN: Code duplicated, block: B:234:0x0465  */
    /* JADX WARN: Code duplicated, block: B:237:0x046a  */
    /* JADX WARN: Code duplicated, block: B:239:0x0473  */
    /* JADX WARN: Code duplicated, block: B:241:0x0479  */
    /* JADX WARN: Code duplicated, block: B:244:0x047d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0481  */
    /* JADX WARN: Code duplicated, block: B:38:0x012f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0147  */
    /* JADX WARN: Code duplicated, block: B:87:0x0228  */
    /* JADX WARN: Instruction removed from duplicated block: B:202:0x03f3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:228:0x044c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v164 */
    /* JADX WARN: Type inference failed for: r0v165, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v171, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [byte] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4, types: [f88.k3] */
    /* JADX WARN: Type inference failed for: r15v9 */
    public final void DJ(dl dlVar) {
        boolean z;
        Object obj;
        boolean z8;
        boolean z10;
        ArrayList arrayList;
        c84.d0 d0Var;
        boolean z11;
        String str;
        Object objH;
        d5 d5Var;
        String str2;
        boolean z12;
        b95 b95Var;
        String strM;
        k32.c cVar;
        String str3;
        d5 d5Var2;
        p83.l lVar;
        p83.n nVarD2 = ((p83.n) dlVar.B5.getValue()).D2(dlVar.FR().keySet());
        cj cjVar = dlVar.B5;
        cjVar.setValue(nVarD2);
        g04.f fVar = dlVar.B;
        dx dxVarC1 = fVar.C1();
        Iterable iterable = null;
        if (dxVarC1 != null && (lVar = dxVarC1.B) != null) {
            iterable = (p83.c) lVar.values();
        }
        p52.b9 b9Var = p52.b9.CF;
        if (iterable == null) {
            iterable = b9Var;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : iterable) {
            if (((p83.n) cjVar.getValue()).contains(new d5(((k3) obj2).B))) {
                arrayList2.add(obj2);
            }
        }
        cr crVar = this.K8;
        crVar.getClass();
        Collection collectionValues = dlVar.FR().values();
        tr trVar = this.K3;
        if (trVar != null) {
            z = trVar.C;
        }
        p83.n nVarFJ = dlVar.FJ();
        p83.l lVar2 = dlVar.G1().H;
        p55.b bVar = f84.dq.B;
        ArrayList arrayList3 = new ArrayList(collectionValues.size());
        Collection<bj9> collection = collectionValues;
        int iB7 = bl.B7(b3.B5(collection, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (Object obj3 : collection) {
            linkedHashMap.put(((bj9) obj3).JX, obj3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (bj9 bj9Var : collection) {
            b97 b97Var = bj9Var.K1;
            List<d09> list = bj9Var.K4;
            bc8 bc8Var = bj9Var.K2;
            boolean z13 = b97Var instanceof b95;
            b95 b95Var2 = z13 ? (b95) b97Var : null;
            String str4 = this.CJ;
            if (b95Var2 != null) {
                z8 = f89.t.BR(b95Var2.B, str4);
            }
            b09.b bVar2 = this.K4;
            if (bVar2 != null && z && !z8) {
                z10 = f85.g.C(bj9Var).isEmpty() ? false : true;
            }
            p83.f fVarD = null;
            if (bVar2 != null && z13) {
                ArrayList arrayList5 = new ArrayList();
                for (d09 d09Var : list) {
                    c84.cq csVar = null;
                    if (cf.BS(d09Var.B)) {
                        String str5 = d09Var.B;
                        String strD = f85.g.D(d09Var.C);
                        String strB = g25.b4.B(strD);
                        if (f85.g.B(strB, d09Var.JX)) {
                            c84.cc ccVar = new c84.cc(fq.B5("/api/", bVar2.CG, "/files/", d09Var.B, "/preview"), d09Var.F, d09Var.G, null, 8);
                            csVar = new cs(str5, strD, ccVar, ccVar, d09Var.JZ, null, null, null, null, null, 65392);
                        } else {
                            Long l = d09Var.JZ;
                            if (strB.equals("pptx")) {
                                l = null;
                            }
                            csVar = new c84.cl(str5, strD, null, l, null, null, null, null, null, null, null, null, null, null, null, 524252);
                        }
                    }
                    if (csVar != null) {
                        arrayList5.add(csVar);
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    c84.cq cqVar = (c84.cq) obj4;
                    if (!z10 || !(cqVar instanceof cs)) {
                        arrayList6.add(obj4);
                    }
                }
                if (arrayList6.isEmpty()) {
                    arrayList6 = null;
                }
                if (arrayList6 != null) {
                    fVarD = p83.b.D(arrayList6);
                }
            }
            String str6 = bj9Var.JX;
            boolean z14 = bc8Var instanceof bb0;
            ?? k3Var = 0;
            k3Var = 0;
            k3Var = 0;
            if (!z14) {
                String str7 = "";
                if (z14) {
                    List<bj1> list2 = bj9Var.KM;
                    arrayList = new ArrayList(b3.B5(list2, 10));
                    for (bj1 bj1Var : list2) {
                        arrayList.add(new jv(bj1Var.B, bj1Var.C));
                    }
                    arrayList3.add(v5.B(str6.concat("#0"), str6, 0, str7, true, arrayList, i90.l.M(bj9Var)));
                    if (z13) {
                        d0Var = c84.d0.CF;
                    } else {
                        d0Var = c84.d0.CG;
                    }
                    long jK = bj9Var.K5.K();
                    if (z13) {
                        if (bj9Var.K6 != null) {
                        }
                    }
                    str = bj9Var.KJ;
                    if (str == null) {
                        objH = fq.H(lVar2, str6);
                        if (z13) {
                            objH = null;
                        }
                        d5Var = (d5) objH;
                        str2 = null;
                        if (d5Var != null) {
                            str2 = d5Var.B;
                        }
                    } else {
                        if (!z8) {
                            str = null;
                        }
                        if (str != null) {
                            d5Var2 = new d5(str);
                            if (p70.q.H(d5Var2.B, str6)) {
                                d5Var2 = null;
                            }
                            if (d5Var2 != null) {
                            }
                            if (str2 == null) {
                                objH = fq.H(lVar2, str6);
                                if (z13) {
                                    objH = null;
                                }
                                d5Var = (d5) objH;
                                str2 = null;
                                if (d5Var != null) {
                                    str2 = d5Var.B;
                                }
                            }
                        } else {
                            objH = fq.H(lVar2, str6);
                            if (z13) {
                                objH = null;
                            }
                            d5Var = (d5) objH;
                            str2 = null;
                            if (d5Var != null) {
                                str2 = d5Var.B;
                            }
                        }
                    }
                    boolean z15 = !z13;
                    if (bj9Var.B57()) {
                    }
                    if (!nVarFJ.contains(new d5(str6))) {
                        if (f84.dq.C(bj9Var, linkedHashMap)) {
                        }
                    }
                    boolean zB = f84.dq.B(bj9Var);
                    boolean z16 = bj9Var.LH;
                    if (z13) {
                        b95Var = (b95) b97Var;
                    } else {
                        b95Var = null;
                    }
                    strM = null;
                    if (b95Var != null) {
                        cVar = new k32.c(b95Var.B);
                        if (z8) {
                            cVar = null;
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                        }
                        if (str3 != null) {
                            strM = f89.t.M(new k32.c(str3).B);
                        }
                    }
                    k3Var = new k3(str6, null, d0Var, 0, false, false, null, Long.valueOf(jK), null, null, null, null, false, false, null, null, null, null, null, fVarD, null, null, null, str2, null, null, false, null, null, null, false, null, null, false, null, false, null, null, null, z15, k8Var, z12, null, false, false, zB, z16, z11, strM, null, null, false, false, null, false, -17825936, 2141845759);
                } else {
                    String strD2 = f84.dq.D(bj9Var);
                    c3 c3Var = new c3(dlVar, k3Var);
                    if (bc8Var instanceof bc7) {
                        strD2 = ((bc7) bc8Var).G;
                        if (strD2 == null) {
                            strD2 = (String) ((ls) crVar.CM).invoke();
                        } else {
                            if (p79.x.D1(strD2)) {
                                strD2 = null;
                            }
                            if (strD2 == null) {
                                strD2 = (String) ((ls) crVar.CM).invoke();
                            }
                        }
                    } else if (bc8Var instanceof b99) {
                        b92 b92Var = ((b99) bc8Var).B;
                        b76 b76Var = b92Var instanceof b76 ? (b76) b92Var : null;
                        if (b76Var != null) {
                            if (b76Var.B42() && !b76Var.L && !((Boolean) c3Var.invoke(new h9(b76Var.C))).booleanValue()) {
                                b76Var = null;
                            }
                            if (b76Var != null) {
                                bj9 bj9Var2 = (bj9) fq.H(dlVar.FR(), new h9(b76Var.C).B);
                                bc8 bc8Var2 = bj9Var2 != null ? bj9Var2.K2 : null;
                                b99 b99Var = bc8Var2 instanceof b99 ? (b99) bc8Var2 : null;
                                if ((b99Var != null ? b99Var.B : null) instanceof b77) {
                                    strD2 = null;
                                }
                            }
                        }
                    } else if (bc8Var instanceof bc6) {
                        if (i93.b5.BN(bj9Var, (bc6) bc8Var, ((f14.x) crVar.CJ) == f14.x.CF)) {
                            strD2 = null;
                        }
                    } else if (!(bc8Var instanceof bc4) && !(bc8Var instanceof bb1) && !(bc8Var instanceof bb8) && !(bc8Var instanceof bc5) && !(bc8Var instanceof bc1) && !(bc8Var instanceof bb6) && !z14 && !(bc8Var instanceof bc0) && !(bc8Var instanceof bb4) && !(bc8Var instanceof bb2) && !p70.q.H(bc8Var, bc3.CH) && !(bc8Var instanceof bb3) && !(bc8Var instanceof bc2)) {
                        o80.k.X();
                        return;
                    }
                    List listC = b9Var;
                    if ((strD2 == null || p79.x.D1(strD2)) && (bc8Var instanceof bc4) && ((Boolean) ((f09.v) crVar.CK).invoke()).booleanValue()) {
                        String str8 = ((k32.c) ((p) crVar.CL).getValue()).B;
                        Set set = f85.g.B;
                        b97 b97Var2 = bj9Var.K1;
                        b95 b95Var3 = b97Var2 instanceof b95 ? (b95) b97Var2 : null;
                        if (b95Var3 != null && (!f89.t.BR(b95Var3.B, str8))) {
                            listC = f85.g.C(bj9Var);
                        }
                    }
                    int size2 = listC.size();
                    int size3 = list.size();
                    ?? arrayList7 = b9Var;
                    if (size2 == size3) {
                        ArrayList arrayList8 = new ArrayList(b3.B5(listC, 10));
                        Iterator it = listC.iterator();
                        while (it.hasNext()) {
                            arrayList8.add(((d09) it.next()).C);
                        }
                        arrayList7 = new ArrayList();
                        int size4 = arrayList8.size();
                        int i24 = 0;
                        while (i24 < size4) {
                            Object obj5 = arrayList8.get(i24);
                            i24++;
                            if (!p79.x.D1((String) obj5)) {
                                arrayList7.add(obj5);
                            }
                        }
                    }
                    if (!arrayList7.isEmpty()) {
                        strD2 = p52.b2.C9(arrayList7, " ", null, null, new f09.c6((byte) 7), 30);
                    }
                    if (strD2 != null) {
                        if (p79.x.D1(strD2)) {
                            strD2 = null;
                        }
                        if (strD2 != null) {
                            str7 = strD2;
                        } else if (fVarD == null) {
                        }
                        List<bj1> list3 = bj9Var.KM;
                        arrayList = new ArrayList(b3.B5(list3, 10));
                        while (r17.hasNext()) {
                            arrayList.add(new jv(bj1Var.B, bj1Var.C));
                        }
                        arrayList3.add(v5.B(str6.concat("#0"), str6, 0, str7, true, arrayList, i90.l.M(bj9Var)));
                        if (z13) {
                            d0Var = c84.d0.CF;
                        } else {
                            d0Var = c84.d0.CG;
                        }
                        long jK2 = bj9Var.K5.K();
                        if (z13) {
                            if (bj9Var.K6 != null) {
                            }
                        }
                        str = bj9Var.KJ;
                        if (str == null) {
                            objH = fq.H(lVar2, str6);
                            if (z13) {
                                objH = null;
                            }
                            d5Var = (d5) objH;
                            str2 = null;
                            if (d5Var != null) {
                                str2 = d5Var.B;
                            }
                        } else {
                            if (!z8) {
                                str = null;
                            }
                            if (str != null) {
                                d5Var2 = new d5(str);
                                if (p70.q.H(d5Var2.B, str6)) {
                                    d5Var2 = null;
                                }
                                if (d5Var2 != null) {
                                }
                                if (str2 == null) {
                                    objH = fq.H(lVar2, str6);
                                    if (z13) {
                                        objH = null;
                                    }
                                    d5Var = (d5) objH;
                                    str2 = null;
                                    if (d5Var != null) {
                                        str2 = d5Var.B;
                                    }
                                }
                            } else {
                                objH = fq.H(lVar2, str6);
                                if (z13) {
                                    objH = null;
                                }
                                d5Var = (d5) objH;
                                str2 = null;
                                if (d5Var != null) {
                                    str2 = d5Var.B;
                                }
                            }
                        }
                        boolean z17 = !z13;
                        if (bj9Var.B57()) {
                        }
                        if (!nVarFJ.contains(new d5(str6))) {
                            if (f84.dq.C(bj9Var, linkedHashMap)) {
                            }
                        }
                        boolean zB2 = f84.dq.B(bj9Var);
                        boolean z18 = bj9Var.LH;
                        if (z13) {
                            b95Var = (b95) b97Var;
                        } else {
                            b95Var = null;
                        }
                        strM = null;
                        if (b95Var != null) {
                            cVar = new k32.c(b95Var.B);
                            if (z8) {
                                cVar = null;
                            } else {
                                cVar = null;
                            }
                            if (cVar != null) {
                            }
                            if (str3 != null) {
                                strM = f89.t.M(new k32.c(str3).B);
                            }
                        }
                        k3Var = new k3(str6, null, d0Var, 0, false, false, null, Long.valueOf(jK2), null, null, null, null, false, false, null, null, null, null, null, fVarD, null, null, null, str2, null, null, false, null, null, null, false, null, null, false, null, false, null, null, null, z17, k8Var, z12, null, false, false, zB2, z18, z11, strM, null, null, false, false, null, false, -17825936, 2141845759);
                    } else if ((fVarD == null || z10) && (bc8Var instanceof bc4)) {
                        List<bj1> list4 = bj9Var.KM;
                        arrayList = new ArrayList(b3.B5(list4, 10));
                        while (r17.hasNext()) {
                            arrayList.add(new jv(bj1Var.B, bj1Var.C));
                        }
                        arrayList3.add(v5.B(str6.concat("#0"), str6, 0, str7, true, arrayList, i90.l.M(bj9Var)));
                        if (z13) {
                            d0Var = c84.d0.CF;
                        } else {
                            d0Var = c84.d0.CG;
                        }
                        long jK3 = bj9Var.K5.K();
                        if (z13) {
                            z11 = bj9Var.K6 != null;
                        }
                        str = bj9Var.KJ;
                        if (str == null) {
                            objH = fq.H(lVar2, str6);
                            if (z13) {
                                objH = null;
                            }
                            d5Var = (d5) objH;
                            str2 = null;
                            if (d5Var != null) {
                                str2 = d5Var.B;
                            }
                        } else {
                            if (!z8) {
                                str = null;
                            }
                            if (str != null) {
                                d5Var2 = new d5(str);
                                if (p70.q.H(d5Var2.B, str6)) {
                                    d5Var2 = null;
                                }
                                str2 = d5Var2 != null ? d5Var2.B : null;
                                if (str2 == null) {
                                    objH = fq.H(lVar2, str6);
                                    if (z13) {
                                        objH = null;
                                    }
                                    d5Var = (d5) objH;
                                    str2 = null;
                                    if (d5Var != null) {
                                        str2 = d5Var.B;
                                    }
                                }
                            } else {
                                objH = fq.H(lVar2, str6);
                                if (z13) {
                                    objH = null;
                                }
                                d5Var = (d5) objH;
                                str2 = null;
                                if (d5Var != null) {
                                    str2 = d5Var.B;
                                }
                            }
                        }
                        boolean z19 = !z13;
                        k8 k8Var = bj9Var.B57() ? null : new k8(bj9Var.JZ, null);
                        if (!nVarFJ.contains(new d5(str6))) {
                            z12 = f84.dq.C(bj9Var, linkedHashMap);
                        }
                        boolean zB3 = f84.dq.B(bj9Var);
                        boolean z110 = bj9Var.LH;
                        if (z13) {
                            b95Var = (b95) b97Var;
                        } else {
                            b95Var = null;
                        }
                        strM = null;
                        if (b95Var != null) {
                            cVar = new k32.c(b95Var.B);
                            if (z8 || p79.x.D1(str4)) {
                                cVar = null;
                            }
                            str3 = cVar != null ? cVar.B : null;
                            if (str3 != null) {
                                strM = f89.t.M(new k32.c(str3).B);
                            }
                        }
                        k3Var = new k3(str6, null, d0Var, 0, false, false, null, Long.valueOf(jK3), null, null, null, null, false, false, null, null, null, null, null, fVarD, null, null, null, str2, null, null, false, null, null, null, false, null, null, false, null, false, null, null, null, z19, k8Var, z12, null, false, false, zB3, z110, z11, strM, null, null, false, false, null, false, -17825936, 2141845759);
                    }
                }
            }
            if (k3Var != 0) {
                arrayList4.add(k3Var);
            }
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList2, arrayList4);
        ArrayList arrayList9 = new ArrayList(arrayListCZ.size());
        for (k3 k3Var2 : p52.b2.DD(arrayListCZ, p55.c.B(new f84.cl((byte) 5), new f84.cl((byte) 6)))) {
            k3 k3Var3 = (k3) p52.b2.CF(arrayList9);
            String str9 = k3Var3 != null ? k3Var3.B : null;
            Long l52 = k3Var2.K;
            long jLongValue = 1767225600000L;
            if (l52 != null) {
                jLongValue = l52.longValue();
            }
            arrayList9.add(k3.B(k3Var2, null, str9, null, (int) ((jLongValue - 1767225600000L) / 100), false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, null, null, null, null, null, -11, Integer.MAX_VALUE));
        }
        p83.j jVarC9 = fVar.C9();
        ArrayList arrayList10 = new ArrayList();
        for (Object obj6 : jVarC9) {
            if (obj6 instanceof kt) {
                arrayList10.add(obj6);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        int size5 = arrayList10.size();
        int i39 = 0;
        while (i39 < size5) {
            Object obj7 = arrayList10.get(i39);
            i39++;
            m0 m0Var = ((kt) obj7).KB;
            m0Var.getClass();
            if (!(m0Var instanceof ks)) {
                arrayList11.add(obj7);
            }
        }
        HashSet hashSet = new HashSet();
        int size6 = arrayList11.size();
        int i100 = 0;
        while (i100 < size6) {
            Object obj8 = arrayList11.get(i100);
            i100++;
            kt ktVar = (kt) obj8;
            k3 k3Var4 = ktVar.CF;
            String str10 = k3Var4 != null ? k3Var4.B : null;
            d5 d5Var3 = null;
            if (str10 != null) {
                d5Var3 = new d5(str10);
            }
            p52.b7.BB(hashSet, t.C0(new d5[]{d5Var3, new d5(ktVar.CG.B)}));
        }
        ArrayList arrayList12 = new ArrayList(b3.B5(arrayList2, 10));
        int size7 = arrayList2.size();
        int i101 = 0;
        while (i101 < size7) {
            Object obj9 = arrayList2.get(i101);
            i101++;
            ss.Z(((k3) obj9).B, arrayList12);
        }
        LinkedHashSet linkedHashSetB8 = p52.bs.B8(hashSet, arrayList12);
        k3 k3Var5 = (k3) p52.b2.CF(arrayList9);
        f07.bs.T(dlVar, new f60.g((List) arrayList9, (List) arrayList3, k3Var5 != null ? k3Var5.B : null, (Set) linkedHashSetB8));
        this.K2.getClass();
        CD(dlVar);
        int size8 = arrayList11.size();
        int i102 = 0;
        while (i102 < size8) {
            Object obj10 = arrayList11.get(i102);
            i102++;
            kt ktVar2 = (kt) obj10;
            int size9 = arrayList9.size();
            int i103 = 0;
            while (true) {
                obj = null;
                if (i103 >= size9) {
                    break;
                }
                obj = arrayList9.get(i103);
                i103++;
                String str11 = ((k3) obj).B4;
                if (str11 != null) {
                    k3 k3Var6 = ktVar2.CF;
                    String str12 = k3Var6 != null ? k3Var6.B : null;
                    if (str12 != null ? str11.equals(str12) : false) {
                        break;
                    }
                }
            }
            k3 k3Var7 = (k3) obj;
            if (k3Var7 != null) {
                String str13 = k3Var7.B;
                k3 k3Var8 = ktVar2.CF;
                if (k3Var8 != null) {
                    f07.bs.T(dlVar, new f60.f(k3Var8.B, str13, ktVar2.CG.B));
                }
            }
        }
        p78.b6 b6Var = new p78.b6(p78.t.BR(new p52.b0(dlVar.FR().values(), (byte) 1), new f76.bq((byte) 19)), bt.CF);
        p88.d dVar = new p88.d(p88.c.CJ);
        p52.b7.BC(dVar, b6Var);
        dlVar.B1.setValue(dVar.build());
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[Catch: all -> 0x00f4, TRY_ENTER, TryCatch #10 {all -> 0x00f4, blocks: (B:69:0x00f0, B:72:0x00f6), top: B:80:0x000c }] */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r5 != r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b0, code lost:
    
        if (CW(r2, r4, new f66.b(r14, r16, 7)) != r7) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e3, code lost:
    
        if (CW(r2, r5, new f66.b(r14, r16, 7)) == r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e5, code lost:
    
        return r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [p90.b0, p90.cm] */
    /* JADX WARN: Type inference failed for: r1v0, types: [p90.b0, p90.cm] */
    /* JADX WARN: Type inference failed for: r3v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [f60.dj] */
    /* JADX WARN: Type inference failed for: r3v14, types: [f60.dj] */
    /* JADX WARN: Type inference failed for: r3v16, types: [f60.dj] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object DK(f84.df r15, d98.f7 r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.DK(f84.df, d98.f7):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    public final void DL(bf bfVar) {
        String str;
        Long l;
        List listC;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        dx dxVarC1 = dlVar.B.C1();
        k3 k3Var = null;
        if (dxVarC1 != null && (listC = dxVarC1.C()) != null) {
            k3Var = (k3) p52.b2.CF(listC);
        }
        cj cjVar = dlVar.BH;
        bj9 bj9Var = (bj9) dlVar.BV.getValue();
        if (bj9Var != null) {
            boolean zBS = true;
            if (k3Var != null && (l = k3Var.K) != null) {
                zBS = BS(bj9Var, l.longValue(), k3Var.B);
            }
            if (!zBS) {
                bj9Var = null;
            }
        } else {
            bj9Var = null;
        }
        if (bj9Var != null) {
            str = bj9Var.JX;
        } else if (k3Var == null) {
            return;
        } else {
            str = k3Var.B;
        }
        if (((f75.q) this.JX.CH).BF()) {
            d5 d5Var = (d5) cjVar.getValue();
            String str2 = d5Var != null ? d5Var.B : null;
            if (str2 != null ? p70.q.H(str, str2) : false) {
                return;
            }
            cjVar.setValue(str != null ? new d5(str) : null);
            if (this.K2.CF) {
                bfVar.D(cv.CG);
            }
        }
    }

    public final void DM(bf bfVar, f84.t tVar, String str) {
        int i;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        String str2 = tVar.C;
        long j = tVar.D;
        if (D2(dlVar, str2) != null) {
            bfVar.B();
            long j30 = bfVar.F.B - j;
            String str3 = tVar.G;
            p80.m mVar = p80.m.SECONDS;
            if (str3 == null) {
                h hVar = j.CG;
                i = 10;
            } else {
                h hVar2 = j.CG;
                i = 90;
            }
            if (j30 <= j.P(l.W(i, mVar))) {
                dlVar.BD.setValue(null);
                dlVar.G5(new bh(j, tVar.F, p88.c.CJ.addAll((Collection) t.B5(new f5[]{new f5(str)}))));
                b bVar = new b(str, j);
                dlVar.BC.setValue(dlVar.FW().BB(bVar, Boolean.FALSE));
                bfVar.D(new f84.d2(bVar));
                return;
            }
        }
        CQ(bfVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:48:0x010c A[PHI: r3 r4 r14
      0x010c: PHI (r3v12 java.lang.Object) = (r3v11 java.lang.Object), (r3v0 java.lang.Object) binds: [B:47:0x010a, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r4v3 java.util.Map) = (r4v2 java.util.Map), (r4v9 java.util.Map) binds: [B:47:0x010a, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r14v3 p69.j) = (r14v2 p69.j), (r14v12 p69.j) binds: [B:47:0x010a, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x012a  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0123, code lost:
    
        if (r3 == r5) goto L52;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00cf, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object DN(f84.x r12, p69.g r13, p69.j r14, f44.jz r15) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.channel.f.DN(f84.x, p69.g, p69.j, f44.jz):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0169  */
    public final void DP(dl dlVar, kt ktVar, String str, Set set) {
        String str2;
        bj9 bj9Var;
        Object next;
        p83.l lVar;
        p83.l lVar2;
        p83.l lVar3;
        String str3 = ktVar.CG.B;
        ds dsVarG1 = dlVar.G1();
        g04.f fVar = dlVar.B;
        dt dtVar = dsVarG1.B;
        if (dtVar == null || !p70.q.H(dtVar.B, str3)) {
            dtVar = null;
        }
        String str4 = null;
        if (str != null) {
            d5 d5Var = new d5(str);
            String str5 = d5Var.B;
            dx dxVarC1 = fVar.C1();
            if (dxVarC1 == null || (lVar3 = dxVarC1.B) == null || !fq.B4(lVar3, str5)) {
                d5Var = null;
            }
            if (d5Var != null) {
                str4 = d5Var.B;
            }
        }
        if (dtVar == null || str4 == null || set.isEmpty()) {
            str2 = null;
        } else {
            String str6 = dtVar.C;
            String str7 = ktVar.CH;
            if (str7 != null) {
                dx dxVarC2 = fVar.C1();
                k3 k3Var = null;
                if (dxVarC2 != null && (lVar2 = dxVarC2.B) != null) {
                    k3Var = (k3) fq.H(lVar2, str7);
                }
                if (k3Var != null) {
                    String str8 = k3Var.B;
                    Long l = k3Var.K;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        bj9 bj9Var2 = (bj9) fq.H(dlVar.FR(), str4);
                        str2 = null;
                        if (bj9Var2 != null) {
                            ArrayList arrayListCP = CP(dlVar);
                            ArrayList arrayList = new ArrayList();
                            int size = arrayListCP.size();
                            int i = 0;
                            while (i < size) {
                                Object obj = arrayListCP.get(i);
                                i++;
                                bj9 bj9Var3 = (bj9) obj;
                                if (bj9Var3.K0 && (bj9Var3.K1 instanceof b95) && BS(bj9Var3, jLongValue, str8)) {
                                    arrayList.add(obj);
                                }
                            }
                            bj9 bj9Var4 = (bj9) p52.b2.CV(arrayList, f84.dq.B);
                            ArrayList arrayListCP2 = CP(dlVar);
                            ArrayList arrayList2 = new ArrayList();
                            int size2 = arrayListCP2.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj2 = arrayListCP2.get(i24);
                                i24++;
                                bj9 bj9Var5 = (bj9) obj2;
                                String str9 = bj9Var5.JX;
                                b97 b97Var = bj9Var5.K1;
                                String str10 = bj9Var5.KJ;
                                if (ss.B8(str9, set) && bj9Var5.K0) {
                                    b94 b94Var = b97Var instanceof b94 ? (b94) b97Var : null;
                                    String str11 = b94Var != null ? b94Var.B : null;
                                    if ((str11 == null ? false : str11.equals(str6)) && (b97Var instanceof b94) && !bj9Var5.L2 && (bj9Var5.K2 instanceof bc4) && (str10 == null || str10.equals(str8))) {
                                        if (BS(bj9Var5, jLongValue, str8) && !CV(bj9Var5)) {
                                            p55.b bVar = f84.dq.B;
                                            if (p55.c.F(bj9Var5, bj9Var2, bVar.CF) >= 0 && (p70.q.H(str10, str8) || bj9Var4 == null || p55.c.F(bj9Var5, bj9Var4, bVar.CF) < 0)) {
                                                dx dxVarC3 = fVar.C1();
                                                if (dxVarC3 != null && (lVar = dxVarC3.B) != null && fq.B4(lVar, bj9Var5.JX)) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            bj9 bj9Var6 = (bj9) p52.b2.CM(arrayList2, f84.dq.B);
                            if (bj9Var6 != null) {
                                str2 = bj9Var6.JX;
                            } else {
                                str2 = null;
                            }
                        }
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
            } else {
                str2 = null;
            }
        }
        if (dtVar != null) {
            ds dsVarB39 = dsVarG1.B39();
            if (str2 != null) {
                dsVarB39 = ds.B38(dsVarB39, null, null, null, null, null, dsVarB39.H.BB(new d5(str2), new d5(str3)), 31);
            }
            dlVar.G8(dsVarB39);
            String strCJ = fVar.CJ();
            if (strCJ != null ? strCJ.equals(dtVar.B) : false) {
                dlVar.T(null);
            }
        } else {
            b97 b97Var2 = null;
            if (str != null && (bj9Var = (bj9) fq.H(dlVar.FR(), str)) != null) {
                b97Var2 = bj9Var.K1;
            }
            b94 b94Var2 = b97Var2 instanceof b94 ? (b94) b97Var2 : null;
            String str12 = b94Var2 != null ? b94Var2.B : null;
            String str13 = null;
            if (str12 != null) {
                fm fmVar = (fm) dsVarG1.D.get(new f5(str12));
                String str14 = fmVar != null ? fmVar.B : null;
                fm fmVar2 = str14 != null ? new fm(str14) : null;
                String str15 = fmVar2 != null ? fmVar2.B : null;
                if (str15 != null) {
                    fm fmVar3 = new fm(str15);
                    String str16 = fmVar3.B;
                    dt dtVar2 = dsVarG1.B;
                    String str17 = dtVar2 != null ? dtVar2.D : null;
                    if (str17 != null ? p70.q.H(str16, str17) : false) {
                        fmVar3 = null;
                    }
                    if (fmVar3 != null) {
                        str13 = fmVar3.B;
                    }
                }
            }
            if (str12 != null && str13 != null) {
                dlVar.G8(ds.B38(dsVarG1, null, null, null, dsVarG1.F.BB(new f5(str12), new fm(str13)), null, null, 55));
            }
        }
        f89.p.CR(dlVar, kq.CH, str3);
        f89.p.CL(dlVar, p52.v.B1(new d5(str3)), new c3(dlVar, (byte) 2));
        if (str2 != null) {
            DJ(dlVar);
        }
        Iterator it = fVar.BC().entrySet().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (!((tp) entry.getValue()).J() && p70.q.H(((tp) entry.getValue()).C, str3)) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null) {
            return;
        }
        p83.l lVarBC = fVar.BC();
        Object key = entry2.getKey();
        Object value = entry2.getValue();
        dlVar.B3(lVarBC.BB(key, str4 != null ? tp.B((tp) value, null, str4, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -3, 65535) : tp.B((tp) value, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 1, null, false, false, 0, 0, 0, null, null, null, false, null, null, null, null, null, null, -1073741825, 65535)));
    }

    public final void DQ(bf bfVar, Set set) {
        bj9 bj9Var;
        Integer numValueOf;
        String str;
        p83.l lVar;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        p83.j jVarC9 = dlVar.B.C9();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarC9) {
            if (obj instanceof kt) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            kt ktVar = (kt) obj2;
            m0 m0Var = ktVar.KB;
            m0Var.getClass();
            if (!(m0Var instanceof ks) && ktVar.CL) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList2.get(i24);
            i24++;
            kt ktVar2 = (kt) obj3;
            String str2 = ktVar2.CH;
            k3 k3Var = ktVar2.CG;
            if (str2 != null) {
                cj cjVar = dlVar.B8;
                dx dxVarC1 = dlVar.B.C1();
                k3 k3Var2 = null;
                if (dxVarC1 != null && (lVar = dxVarC1.B) != null) {
                    k3Var2 = (k3) fq.H(lVar, str2);
                }
                if (k3Var2 != null) {
                    dt dtVar = dlVar.G1().B;
                    String str3 = null;
                    if (dtVar != null) {
                        if (!p70.q.H(dtVar.B, k3Var.B)) {
                            dtVar = null;
                        }
                        if (dtVar != null) {
                            str3 = dtVar.C;
                        }
                    }
                    b09.b bVarB2 = B2(dlVar, k3Var2, str3);
                    if (bVarB2 != null) {
                        String str4 = bVarB2.CG;
                        dt dtVar2 = dlVar.G1().B;
                        if (dtVar2 != null) {
                            if (!p70.q.H(dtVar2.B, k3Var.B)) {
                                dtVar2 = null;
                            }
                            if (dtVar2 != null) {
                                List list = dtVar2.G;
                                if (list.size() <= 1) {
                                    list = null;
                                }
                                if (list != null && str4 != null && (bj9Var = (bj9) fq.H(dlVar.FR(), str4)) != null) {
                                    b97 b97Var = bj9Var.K1;
                                    b94 b94Var = b97Var instanceof b94 ? (b94) b97Var : null;
                                    String str5 = b94Var != null ? b94Var.B : null;
                                    if (str5 != null ? str5.equals(dtVar2.C) : false) {
                                        ArrayList arrayListCP = CP(dlVar);
                                        ArrayList arrayList3 = new ArrayList();
                                        int size3 = arrayListCP.size();
                                        int i39 = 0;
                                        while (i39 < size3) {
                                            Object obj4 = arrayListCP.get(i39);
                                            i39++;
                                            bj9 bj9Var2 = (bj9) obj4;
                                            if (bj9Var2.K0 && p70.q.H(bj9Var2.K1, b97Var) && p55.c.F(bj9Var2, bj9Var, f84.dq.B.CF) >= 0) {
                                                arrayList3.add(obj4);
                                            }
                                        }
                                        List listDD = p52.b2.DD(arrayList3, f84.dq.B);
                                        ArrayList arrayList4 = new ArrayList(b3.B5(listDD, 10));
                                        Iterator it = listDD.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                if (arrayList4.size() >= list.size()) {
                                                    numValueOf = null;
                                                    break;
                                                }
                                                int size4 = arrayList4.size();
                                                int i100 = 0;
                                                int i101 = 0;
                                                while (true) {
                                                    if (i100 >= size4) {
                                                        numValueOf = Integer.valueOf(arrayList4.size());
                                                        break;
                                                    }
                                                    Object obj5 = arrayList4.get(i100);
                                                    i100++;
                                                    int i102 = i101 + 1;
                                                    if (i101 < 0) {
                                                        p52.v.B3();
                                                        throw null;
                                                    }
                                                    boolean zH = p70.q.H(f0.BQ((String) obj5), f0.BQ((String) list.get(i101)));
                                                    i101 = i102;
                                                    if (!zH) {
                                                        numValueOf = null;
                                                        break;
                                                    }
                                                }
                                                if (numValueOf != null) {
                                                    int iIntValue = numValueOf.intValue();
                                                    if (iIntValue == dtVar2.J) {
                                                        break;
                                                    }
                                                    DV(dlVar, dt.B38(dtVar2, null, null, iIntValue, null, 191));
                                                    break;
                                                }
                                            } else {
                                                bc8 bc8Var = ((bj9) it.next()).K2;
                                                bc4 bc4Var = bc8Var instanceof bc4 ? (bc4) bc8Var : null;
                                                if (bc4Var != null && (str = bc4Var.B) != null) {
                                                    arrayList4.add(str);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        DP(dlVar, ktVar2, str4, set);
                        break;
                    }
                    p83.n nVar = (p83.n) cjVar.getValue();
                    String str6 = k3Var.B;
                    String str7 = k3Var.B;
                    if (!nVar.contains(new d5(str6))) {
                        cjVar.setValue(((p83.n) cjVar.getValue()).DB(new d5(str7)));
                        bfVar.D(new dh(str7));
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public final void DR(dl dlVar, kt ktVar, String str) {
        b09.b bVarB2;
        p83.l lVar;
        String str2 = ktVar.CH;
        String str3 = null;
        if (str2 != null) {
            dx dxVarC1 = dlVar.B.C1();
            k3 k3Var = null;
            if (dxVarC1 != null && (lVar = dxVarC1.B) != null) {
                k3Var = (k3) fq.H(lVar, str2);
            }
            if (k3Var != null && (bVarB2 = B2(dlVar, k3Var, str)) != null) {
                str3 = bVarB2.CG;
            }
        }
        DP(dlVar, ktVar, str3, p52.bc_.CF);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070 A[RETURN] */
    public final Object DT(x xVar, p69.b bVar, p69.g gVar, f41.d2 d2Var) throws Throwable {
        c cVar;
        Object objD3 = d2Var.CG;
        p51.j.F(objD3);
        byte b = d2Var.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar2 = p59.b.CF;
        if (b == 0) {
            cVar = new c(this, xVar, bVar);
            xz xzVar = new xz(cVar, (byte) 22);
            f34.kp kpVar = new f34.kp(this, gVar, (byte) 17);
            d2Var.CJ = xVar;
            d2Var.CK = cVar;
            d2Var.CH = (byte) 1;
            objD3 = D3(xzVar, kpVar, new f41.d2(this, d2Var, (byte) 20));
            if (objD3 != bVar2) {
            }
            return bVar2;
        }
        cVar = (c) d2Var.CK;
        if (b != 1) {
            return b2Var;
        }
        xVar = (x) d2Var.CJ;
        d27.g gVar2 = (d27.g) objD3;
        if (gVar2 != null) {
            boolean z = gVar2 instanceof d27.d;
            b2 b2Var2 = this.KF;
            byte b44 = 0;
            if (z) {
                cc ccVar = new cc(cVar, gVar2, (byte) 1);
                d2Var.CJ = null;
                d2Var.CK = null;
                d2Var.CH = (byte) 2;
                if (b2Var2.G(ccVar, d2Var) == bVar2) {
                    return bVar2;
                }
            } else {
                f84.cd cdVar = new f84.cd(this, xVar, b44);
                d2Var.CJ = null;
                d2Var.CK = null;
                d2Var.CH = (byte) 3;
                if (b2Var2.G(cdVar, d2Var) == bVar2) {
                    return bVar2;
                }
            }
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void DW(bf bfVar, String str) {
        kv kvVarG;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        bh bhVar = (bh) dlVar.BF.getValue();
        if (bhVar != null) {
            if (!bhVar.D.contains(new f5(str))) {
                bhVar = null;
            }
            if (bhVar != null) {
                s sVar = bhVar.C;
                long j = bhVar.B;
                p83.n nVarRemove = bhVar.D.remove((Object) new f5(str));
                bh bhVar2 = new bh(j, sVar, nVarRemove);
                if (((p52.b) nVarRemove).isEmpty()) {
                    bhVar2 = null;
                }
                dlVar.G5(bhVar2);
                if (((bh) dlVar.BF.getValue()) == null) {
                    kv kvVarG2 = dc.G(dlVar);
                    if (kvVarG2 != null && kvVarG2.D == j && (kvVarG = dc.G(dlVar)) != null) {
                        g04.b8.BH(dlVar, kq.CH, kvVarG.D);
                        g04.b8.J(dlVar);
                    }
                    ArrayList arrayListBF = fh.BF(dlVar, fh.B9(sVar));
                    int size = arrayListBF.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayListBF.get(i);
                        i++;
                        DS(this, dlVar, (kt) obj);
                    }
                    DH(bfVar);
                }
            }
        }
    }

    public final void DX(dl dlVar, dt dtVar) {
        kt ktVarD2;
        g04.f fVar = dlVar.B;
        fVar.G.J(p52.v.B1(new d5(dtVar.B)));
        String strCJ = fVar.CJ();
        if (strCJ != null ? strCJ.equals(dtVar.B) : false) {
            dlVar.T(null);
        }
        dlVar.G8(dlVar.G1().B39());
        if (dtVar.J <= 0 || (ktVarD2 = D2(dlVar, dtVar.B)) == null) {
            return;
        }
        DR(dlVar, ktVarD2, dtVar.C);
    }

    @Override // f60.d2
    public final f60.db F() {
        return this.KF.N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(dl dlVar, String str) {
        p83.l lVarFR = dlVar.FR();
        cj cjVar = dlVar.T;
        p83.k kVarBuilder = lVarFR.builder();
        Iterator it = ((p52.n) kVarBuilder).F().iterator();
        while (it.hasNext()) {
            bj9 bj9Var = (bj9) it.next();
            if (!p70.q.H(bj9Var.JZ, str)) {
                String strC3 = f2.C3(bj9Var);
                if (strC3 != null ? strC3.equals(str) : false) {
                }
            }
            it.remove();
        }
        dlVar.N.setValue(kVarBuilder.build());
        cjVar.setValue(((p83.l) cjVar.getValue()).remove((Object) new ds2(str)));
        p83.k kVarBuilder2 = dlVar.G0().B.builder();
        Iterator it2 = ((p52.n) kVarBuilder2).F().iterator();
        while (it2.hasNext()) {
            String str2 = ((j18.k3) it2.next()).K2;
            if (str2 != null ? str2.equals(str) : false) {
                it2.remove();
            }
        }
        dlVar.BG.setValue(new f84.c4(kVarBuilder2.build()));
        b1 b1Var = this.KB;
        b1Var.getClass();
        p83.j jVarFN = dlVar.FN();
        ArrayList arrayList = new ArrayList();
        for (Object obj : jVarFN) {
            String str3 = ((x) obj).F;
            if (!(str3 != null ? str3.equals(str) : false)) {
                arrayList.add(obj);
            }
        }
        dlVar.G4(p83.b.J(arrayList));
        f84.c3 c3VarFZ = dlVar.FZ();
        p83.l lVar = c3VarFZ.B;
        p83.n nVar = c3VarFZ.G;
        p83.l lVar2 = c3VarFZ.F;
        Collection collectionValues = lVar2.values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectionValues) {
            String str4 = ((kh) obj2).C;
            if (str4 != null ? str4.equals(str) : false) {
                arrayList2.add(obj2);
            }
        }
        int size = arrayList2.size();
        p83.l lVarB5 = lVar2;
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            lVarB5 = lVarB5.B5(new f5(((kh) obj3).B));
        }
        if (!nVar.contains(new ds2(str)) || lVar.containsKey(new ds2(str)) || lVarB5 != lVar2) {
            c3VarFZ = new f84.c3(lVar.B5(new ds2(str)), c3VarFZ.C, c3VarFZ.D.B5(new ds2(str)), lVarB5, nVar.DB(new ds2(str)));
        }
        dlVar.C7.setValue(c3VarFZ);
        if (b1Var.D() != null) {
            bp bpVarFV = dlVar.FV();
            p83.l lVar3 = bpVarFV.C;
            Set setEntrySet = lVar3.entrySet();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : setEntrySet) {
                String str5 = ((kh) ((Map.Entry) obj4).getValue()).C;
                if (str5 != null ? str5.equals(str) : false) {
                    arrayList3.add(obj4);
                }
            }
            int size2 = arrayList3.size();
            p83.l lVarB6 = lVar3;
            int i24 = 0;
            while (i24 < size2) {
                Object obj5 = arrayList3.get(i24);
                i24++;
                lVarB6 = lVarB6.B5(((Map.Entry) obj5).getKey());
            }
            if (lVarB6 != lVar3) {
                bpVarFV = bp.F(bpVarFV, null, lVarB6, null, 5);
            }
            dlVar.G6(bpVarFV);
        }
        DJ(dlVar);
    }

    public final int F1(dl dlVar, String str, l79.k kVar) {
        n nVar;
        this.K2.getClass();
        if (dlVar.FM().contains(new d5(str))) {
            int i = 0;
            if (kVar != null && (nVar = (n) kVar.CH) != null) {
                Collection<bj9> collectionValues = dlVar.FR().values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    for (bj9 bj9Var : collectionValues) {
                        if (p70.q.H(bj9Var.JZ, str) && !bj9Var.B57() && bj9Var.K5.compareTo(nVar) < 0 && (i = i + 1) < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
            }
            if ((kVar == null || !kVar.CG) && i < 200) {
                return 50;
            }
        }
        return 200;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    public final void F2(bf bfVar, List list, boolean z) {
        f80.d dVar;
        f84.c1 c1Var;
        String strB;
        bj9 bj9Var;
        bj9 bj9Var2;
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            bj9 bj9Var3 = (bj9) obj;
            if (!dlVar.FZ().B(bj9Var3.JZ)) {
                String strC3 = f2.C3(bj9Var3);
                if (strC3 != null) {
                    if (!dlVar.FZ().B(new ds2(strC3).B)) {
                    }
                }
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.K8.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            bj9 bj9Var4 = (bj9) obj2;
            if (f84.q.B(bj9Var4, "browser_window") != null || (((bj9Var4.K1 instanceof b94) && bj9Var4.L2 && (bj9Var4.K2 instanceof bc1)) || f84.q.B(bj9Var4, "thread_progress") != null)) {
                arrayList2.add(obj2);
            } else {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList3.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj3 = arrayList3.get(i24);
            i24++;
            d5 d5Var = new d5(((bj9) obj3).JX);
            if (fq.B4(dlVar.FR(), d5Var.B)) {
                d5Var = null;
            }
            String str = d5Var != null ? d5Var.B : null;
            d5 d5Var2 = str != null ? new d5(str) : null;
            if (d5Var2 != null) {
                hashSet.add(d5Var2);
            }
        }
        if (z && !dlVar.FJ().isEmpty()) {
            p83.n nVarFJ = dlVar.FJ();
            ArrayList arrayList4 = new ArrayList(b3.B5(arrayList3, 10));
            int size3 = arrayList3.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj4 = arrayList3.get(i39);
                i39++;
                ss.Z(((bj9) obj4).JX, arrayList4);
            }
            dlVar.BK.setValue(nVarFJ.D2(arrayList4));
        }
        p83.l lVarFR = dlVar.FR();
        cj cjVar = dlVar.BV;
        cj cjVar2 = dlVar.T;
        p83.k kVarBuilder = lVarFR.builder();
        int size4 = arrayList3.size();
        int i100 = 0;
        while (true) {
            dVar = this.KH;
            if (i100 >= size4) {
                break;
            }
            Object obj5 = arrayList3.get(i100);
            i100++;
            bj9 bj9Var5 = (bj9) obj5;
            bj9 bj9Var6 = (bj9) kVarBuilder.get(new d5(bj9Var5.JX));
            if (bj9Var6 == null) {
                bj9Var2 = null;
            } else {
                n nVar = bj9Var6.K6;
                if (nVar == null) {
                    nVar = bj9Var6.K5;
                }
                n nVar2 = bj9Var5.K6;
                if (nVar2 == null) {
                    nVar2 = bj9Var5.K5;
                }
                bj9Var2 = bj9Var6;
                if (nVar.compareTo(nVar2) <= 0) {
                    bj9Var2 = null;
                }
            }
            bj9 bj9VarB38 = bj9Var2;
            if (bj9Var2 == null) {
                bj9VarB38 = bj9Var5;
                if (dVar != null && bj9Var6 != null && bj9Var5.KZ.isEmpty()) {
                    bj9VarB38 = bj9.B38(bj9VarB38, null, null, 0L, null, null, false, null, null, null, null, null, null, null, null, null, null, null, bj9Var6.KZ, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, -1, 4095);
                }
                if (((bj9Var6 != null ? bj9Var6.LX : null) instanceof bd0) && !(bj9VarB38.LX instanceof bd0) && p70.q.H(bj9Var6.K6, bj9VarB38.K6)) {
                    bj9VarB38 = bj9.B38(bj9VarB38, null, null, 0L, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, null, bj9Var6.LX, null, null, null, null, null, null, null, null, null, -1, -536870913, 4095);
                }
            }
            List list2 = bj9VarB38.KD;
            List list3 = bj9Var6 != null ? bj9Var6.KD : null;
            if (list3 == null) {
                list3 = p52.b9.CF;
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj6 : list3) {
                bc9 bc9Var = (bc9) obj6;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!p70.q.H(((bc9) it.next()).B, bc9Var.B));
                }
                arrayList5.add(obj6);
            }
            if (!arrayList5.isEmpty()) {
                bj9VarB38 = bj9.B38(bj9VarB38, null, null, 0L, null, null, false, p52.b2.CZ(list2, arrayList5), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, null, null, null, null, null, null, null, null, null, null, null, -16385, -1, 4095);
            }
            if (bj9Var2 != null) {
                bj9Var6 = bj9Var5;
            }
            String str2 = bj9Var6 != null ? bj9Var6.LV : null;
            d5 d5Var3 = new d5(bj9Var5.JX);
            if (bj9VarB38.LV == null && str2 != null) {
                bj9VarB38 = bj9.B38(bj9VarB38, null, null, 0L, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, str2, null, null, null, null, null, null, null, null, null, null, -1, -134217729, 4095);
            }
            kVarBuilder.put(d5Var3, bj9VarB38);
        }
        dlVar.N.setValue(kVarBuilder.build());
        if (dVar != null) {
            bfVar.B();
            ArrayList arrayList6 = new ArrayList();
            int size5 = arrayList3.size();
            int i101 = 0;
            while (i101 < size5) {
                Object obj7 = arrayList3.get(i101);
                i101++;
                bj9 bj9Var7 = (bj9) obj7;
                if (p70.q.H(dlVar.FR().get(new d5(bj9Var7.JX)), bj9Var7)) {
                    arrayList6.add(obj7);
                }
            }
            HashSet hashSet2 = new HashSet();
            int size6 = arrayList6.size();
            int i102 = 0;
            while (i102 < size6) {
                Object obj8 = arrayList6.get(i102);
                i102++;
                ss.B0(((bj9) obj8).JX, hashSet2);
            }
            int size7 = arrayList3.size();
            int i103 = 0;
            while (i103 < size7) {
                Object obj9 = arrayList3.get(i103);
                i103++;
                bj9 bj9Var8 = (bj9) obj9;
                q14.b4 b4VarB = f84.q.B(bj9Var8, "attached_outputs_updated");
                if (b4VarB != null) {
                    Object obj10 = b4VarB.get("root");
                    q14.b9 b9Var = obj10 instanceof q14.b9 ? (q14.b9) obj10 : null;
                    if (b9Var == null) {
                        strB = null;
                    } else {
                        if (!b9Var.D()) {
                            b9Var = null;
                        }
                        if (b9Var != null) {
                            strB = b9Var.B();
                        } else {
                            strB = null;
                        }
                    }
                    if (strB == null) {
                        strB = null;
                    }
                } else {
                    strB = null;
                }
                if (strB != null) {
                    String str3 = bj9Var8.JX;
                    cj cjVar3 = dlVar.Z;
                    cj cjVar4 = dlVar.Z;
                    if (!((p83.n) cjVar3.getValue()).contains(new d5(str3))) {
                        cjVar4.setValue(((p83.n) cjVar4.getValue()).add((Object) new d5(str3)));
                        if (!hashSet2.contains(new d5(strB)) && (bj9Var = (bj9) fq.H(dlVar.FR(), strB)) != null && bj9Var.B57() && !(bj9Var.K2 instanceof bc7)) {
                            f80.d.S(bfVar, strB);
                        }
                    }
                }
            }
        }
        this.K2.getClass();
        p83.k kVarBuilder2 = ((p83.l) cjVar2.getValue()).builder();
        int size8 = arrayList2.size();
        int i104 = 0;
        while (i104 < size8) {
            Object obj11 = arrayList2.get(i104);
            i104++;
            bj9 bj9Var9 = (bj9) obj11;
            boolean z8 = false;
            if ((bj9Var9.K1 instanceof b94) && bj9Var9.L2 && (bj9Var9.K2 instanceof bc1)) {
                z8 = true;
            }
            String str4 = bj9Var9.JZ;
            if (z8 && !dlVar.FZ().B(str4)) {
                bj9 bj9Var10 = (bj9) kVarBuilder2.get(new ds2(str4));
                if (bj9Var10 != null) {
                    if (p70.q.H(bj9Var10.JX, bj9Var9.JX)) {
                        n nVar3 = bj9Var10.K6;
                        if (nVar3 == null) {
                            nVar3 = bj9Var10.K5;
                        }
                        n nVar4 = bj9Var9.K6;
                        if (nVar4 == null) {
                            nVar4 = bj9Var9.K5;
                        }
                        if (nVar3.compareTo(nVar4) > 0) {
                        }
                    } else if (p55.c.F(bj9Var10, bj9Var9, f84.dq.B.CF) <= 0) {
                    }
                }
                kVarBuilder2.put(new ds2(str4), bj9Var9);
            }
        }
        cjVar2.setValue(kVarBuilder2.build());
        b1 b1Var = this.KB;
        if (z) {
            b1Var.H(dlVar, arrayList3);
        } else {
            b1Var.G(dlVar);
        }
        DJ(dlVar);
        DQ(bfVar, hashSet);
        DZ(bfVar);
        ArrayList arrayList7 = new ArrayList();
        int size9 = arrayList3.size();
        int i105 = 0;
        while (i105 < size9) {
            Object obj12 = arrayList3.get(i105);
            i105++;
            bj9 bj9Var11 = (bj9) obj12;
            if (f84.q.B(bj9Var11, "safety_banner") != null || d48.B(bj9Var11) || (bj9Var11.K2 instanceof bb0)) {
                arrayList7.add(obj12);
            }
        }
        cjVar.setValue((bj9) p52.b2.CM(p52.b2.CZ(p52.b2.CZ(arrayList2, arrayList7), p52.v.V((bj9) cjVar.getValue())), f84.dq.B));
        DL(bfVar);
        bfVar.B();
        ArrayList arrayList8 = new ArrayList();
        int size10 = arrayList3.size();
        int i106 = 0;
        while (i106 < size10) {
            Object obj13 = arrayList3.get(i106);
            i106++;
            bj9 bj9Var12 = (bj9) obj13;
            if (bj9Var12.B57() && bj9Var12.K7 > 0 && ((c1Var = (f84.c1) fq.H(dlVar.FX(), bj9Var12.JX)) == null || (c1Var instanceof bw))) {
                arrayList8.add(obj13);
            }
        }
        List<bj9> listDJ = p52.b2.DJ(p52.b2.DD(arrayList8, new c2((byte) 1)), 20);
        if (!listDJ.isEmpty()) {
            p83.l lVarFX = dlVar.FX();
            int iB7 = bl.B7(b3.B5(listDJ, 10));
            if (iB7 < 16) {
                iB7 = 16;
            }
            Map linkedHashMap = new LinkedHashMap(iB7);
            Iterator it2 = listDJ.iterator();
            while (it2.hasNext()) {
                linkedHashMap.put(new d5(((bj9) it2.next()).JX), bz.CH);
            }
            dlVar.G7(lVarFX.putAll(linkedHashMap));
            for (bj9 bj9Var13 : listDJ) {
                bfVar.D(new f84.db(Long.valueOf(bj9Var13.K7), bj9Var13.JZ));
            }
        }
        CD(dlVar);
    }

    public final void F3(bf bfVar, bj9 bj9Var) {
        bfVar.B();
        dl dlVar = (dl) bfVar.C;
        p83.n nVarFJ = dlVar.FJ();
        String str = bj9Var.JZ;
        String str2 = bj9Var.JX;
        if (nVarFJ.contains(new d5(str)) && !fq.B4(dlVar.FR(), str2) && dlVar.FK() != null && CS(dlVar, bj9Var)) {
            dlVar.BK.setValue(dlVar.FJ().DB(new d5(str2)));
        }
        F2(bfVar, p52.v.S(bj9Var), false);
    }

    @Override // f60.d2
    public final p93.p H() {
        return this.K1;
    }

    @Override // f60.d2
    public final bd N() {
        return this.KP;
    }

    @Override // f60.d2
    public final void Z(fp fpVar) {
        c6 c6Var = new c6(this, (byte) 0);
        b2 b2Var = this.KF;
        b2Var.C(c6Var);
        b2Var.C(new f78.b7(fpVar, (byte) 2));
    }

    @Override // f60.d2
    public final void close() {
    }
}
