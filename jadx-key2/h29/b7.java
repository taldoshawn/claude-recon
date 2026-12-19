package h29;

import c78.ds;
import com.anthropic.claude.core.telemetry.SilentException;
import d00.cb;
import d00.cc;
import d00.cd;
import d00.cp;
import d00.dl;
import d00.dm;
import d00.dp;
import d00.dt;
import d00.dv;
import d00.dw;
import d3.cr;
import d38.gw;
import d54.ss;
import e54.d1;
import h9.cf;
import h9.cj;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p90.cx;
import p93.cl;

/* JADX INFO: loaded from: classes2.dex */
public final class b7 {
    public static final Set C5 = p52.t.D9(new Integer[]{401, 408, 429});
    public final g68.k B;
    public final b0 B0;
    public final b0 B1;
    public final b0 B2;
    public final b0 B3;
    public final b0 B4;
    public final b0 B5;
    public final b0 B6;
    public final b0 B7;
    public final b0 B8;
    public final b0 B9;
    public final b0 BB;
    public final b0 BC;
    public final b0 BD;
    public final b0 BF;
    public final List BG;
    public final cj BH;
    public boolean BJ;
    public p90.bp BK;
    public Map BL;
    public final c5 BM;
    public final f75.q BN;
    public cd BP;
    public boolean BQ;
    public p90.c7 BR;
    public final p90.b0 BS;
    public final cj BT;
    public Map BV;
    public final cj BW;
    public final cj BX;
    public cx BZ;
    public final c78.l C;
    public final cl C0;
    public final p93.cd C1;
    public final cl C2;
    public final p93.cd C3;
    public final cj C4;
    public final g67.h D;
    public final c78.b4 F;
    public final g62.c G;
    public final d00.b8 H;
    public final g21.k J;
    public final g66.bg K;
    public final o98.d L;
    public final p M;
    public final g12.z N;
    public final g66.c P;
    public final bw Q;
    public final c09.b6 R = new c09.b6((byte) 12);
    public final cf S = new cf(0);
    public final cj T;
    public final cj V;
    public final b0 W;
    public final b0 X;
    public final b0 Z;

    public b7(g68.k kVar, c78.l lVar, g67.h hVar, c78.b4 b4Var, g62.c cVar, d00.b8 b8Var, g21.k kVar2, g66.bg bgVar, o98.d dVar, p pVar, g12.z zVar, g66.c cVar2, bw bwVar) {
        this.B = kVar;
        this.C = lVar;
        this.D = hVar;
        this.F = b4Var;
        this.G = cVar;
        this.H = b8Var;
        this.J = kVar2;
        this.K = bgVar;
        this.L = dVar;
        this.M = pVar;
        this.N = zVar;
        this.P = cVar2;
        this.Q = bwVar;
        q.C.getClass();
        this.T = h9.j.BH(Boolean.valueOf(g21.p.C(kVar2, q.J())));
        p52.bb bbVar = p52.bb.CF;
        this.V = h9.j.BH(bbVar);
        b0 b0Var = new b0(d00.c8.CG, new h25.n((byte) 29), true, null, 152);
        this.W = b0Var;
        b0 b0Var2 = new b0(d00.c8.CH, new h25.n((byte) 15), false, null, 12);
        this.X = b0Var2;
        h25.n nVar = new h25.n((byte) 18);
        d00.c8 c8Var = d00.c8.CM;
        b0 b0Var3 = new b0(c8Var, nVar, false, null, 156);
        this.Z = b0Var3;
        h25.n nVar2 = new h25.n((byte) 19);
        Boolean bool = Boolean.TRUE;
        b0 b0Var4 = new b0(c8Var, nVar2, false, bool, 28);
        this.B0 = b0Var4;
        b0 b0Var5 = new b0(d00.c8.CN, new h25.n((byte) 20), false, null, 60);
        this.B1 = b0Var5;
        b0 b0Var6 = new b0(d00.c8.CJ, new h25.n((byte) 21), false, null, 156);
        this.B2 = b0Var6;
        b0 b0Var7 = new b0(d00.c8.CK, new h25.n((byte) 22), false, null, 156);
        this.B3 = b0Var7;
        b0 b0Var8 = new b0(d00.c8.CL, new h25.n((byte) 23), false, null, 156);
        this.B4 = b0Var8;
        b0 b0Var9 = new b0(d00.c8.CP, new h25.n((byte) 24), true, null, 152);
        this.B5 = b0Var9;
        b0 b0Var10 = new b0(d00.c8.JX, new h25.n((byte) 25), true, null, 152);
        this.B6 = b0Var10;
        b0 b0Var11 = new b0(d00.c8.JZ, new r((byte) 0), false, null, 172);
        b0 b0Var12 = new b0(d00.c8.K0, new r((byte) 1), false, null, 180);
        this.B7 = b0Var12;
        b0 b0Var13 = new b0(d00.c8.K1, new r((byte) 2), false, bool, 60);
        this.B8 = b0Var13;
        b0 b0Var14 = new b0(d00.c8.K2, new r((byte) 3), false, null, 188);
        this.B9 = b0Var14;
        b0 b0Var15 = new b0(d00.c8.K4, new r((byte) 4), true, null, 180);
        this.BB = b0Var15;
        b0 b0Var16 = new b0(d00.c8.K3, new r((byte) 5), false, null, 164);
        this.BC = b0Var16;
        b0 b0Var17 = new b0(d00.c8.K5, new r((byte) 6), false, null, 140);
        this.BD = b0Var17;
        b0 b0Var18 = new b0(d00.c8.K6, new h25.n((byte) 12), false, null, 152);
        this.BF = b0Var18;
        this.BG = p52.v.T(b0Var, b0Var2, b0Var3, b0Var4, b0Var5, b0Var6, b0Var7, b0Var8, b0Var9, b0Var10, b0Var11, b0Var12, b0Var13, b0Var14, b0Var16, b0Var15, b0Var17, b0Var18, new b0(d00.c8.K7, new h25.n((byte) 13), false, null, 152), new b0(d00.c8.K8, new h25.n((byte) 14), false, null, 152), new b0(d00.c8.KB, new h25.n((byte) 16), false, bool, 28), new b0(d00.c8.K9, new h25.n((byte) 17), false, null, 152));
        this.BH = h9.j.BH(null);
        this.BL = bbVar;
        this.BM = new c5(this, b8Var, bgVar, cVar, zVar);
        this.BN = new f75.q(this, kVar2, zVar);
        this.BS = p90.b9.C();
        Boolean bool2 = Boolean.FALSE;
        this.BT = h9.j.BH(bool2);
        this.BV = bbVar;
        this.BW = h9.j.BH(null);
        this.BX = h9.j.BH(bool2);
        cl clVarC = p93.v.C(0, 1, 2, 1);
        this.C0 = clVarC;
        this.C1 = p93.v.F(clVarC);
        cl clVarC2 = p93.v.C(0, 8, 2, 1);
        this.C2 = clVarC2;
        this.C3 = p93.v.F(clVarC2);
        this.C4 = h9.j.BH(null);
    }

    public static Object BB(b7 b7Var, b0 b0Var, String str, h hVar, List list, boolean z, d00.br brVar, boolean z8, dm dmVar, p58.f fVar, int i) {
        if ((i & 64) != 0) {
            z8 = true;
        }
        if ((i & 128) != 0) {
            dmVar = null;
        }
        boolean zB = b7Var.B(hVar);
        p51.b2 b2Var = p51.b2.B;
        if (!zB) {
            b7Var.C6(b0Var, str);
            return b2Var;
        }
        if (b0Var.F) {
            d00.b5 b5VarC = b0Var.C();
            if (p70.q.H(b5VarC != null ? b5VarC.B : null, str)) {
                b0Var.F(null);
            }
        }
        ((Set) b7Var.R.CK).add(str);
        b7Var.Q();
        d00.b5 b5Var = (d00.b5) b7Var.BV.get(str);
        if (b0Var.F) {
            BP(b0Var, b5Var);
        }
        if (b5Var == null || !c00.h.Q(b5Var)) {
            b7Var.D(b0Var.B, str);
            if (z8) {
                Object objC2 = b7Var.C2(str, cp.CF, new dt(list, z, b5Var != null ? b5Var.J : null, brVar, dmVar), new d51.bb(b7Var, fVar, (byte) 29));
                if (objC2 == p59.b.CF) {
                    return objC2;
                }
            }
        }
        return b2Var;
    }

    public static /* synthetic */ Object BD(b7 b7Var, b0 b0Var, String str, h hVar, String str2, p58.f fVar, int i) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return b7Var.BC(b0Var, str, hVar, str2, true, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [h29.b0] */
    public static void BP(b0 b0Var, d00.b5 b5Var) {
        ?? arrayList;
        if (!b0Var.G || b5Var == null) {
            return;
        }
        List listB = b0Var.B();
        if (listB == null || !listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                if (p70.q.H(((d00.b5) it.next()).B, b5Var.B)) {
                    if (c00.h.Q(b5Var)) {
                        List listB2 = b0Var.B();
                        arrayList = new ArrayList();
                        for (Object obj : listB2) {
                            if (!p70.q.H(((d00.b5) obj).B, b5Var.B)) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = p52.b9.CF;
                    }
                    b0Var.D(arrayList);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x016e A[EDGE_INSN: B:125:0x016e->B:77:0x016e BREAK  A[LOOP:5: B:73:0x0158->B:127:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x0148  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0178  */
    /* JADX WARN: Code duplicated, block: B:82:0x0181  */
    /* JADX WARN: Code duplicated, block: B:89:0x019b  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b9 A[RETURN] */
    public static Object C3(b7 b7Var, String str, boolean z, d00.c6 c6Var, p58.f fVar, int i) {
        Object next;
        d00.b5 b5VarC;
        List listB;
        ArrayList arrayList;
        int size;
        int i24;
        Object objC2;
        b0 b0Var;
        Iterator it;
        Object next2;
        d00.b5 b5Var;
        List listS;
        Object next3;
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            c6Var = null;
        }
        List<b0> list = b7Var.BG;
        c09.b6 b6Var = b7Var.R;
        d00.b5 b5Var2 = (d00.b5) b7Var.BV.get(str);
        if (b5Var2 != null) {
            if (c00.h.Q(b5Var2)) {
                if (((Set) b6Var.CH).add(str)) {
                    for (b0 b0Var2 : list) {
                        d00.b5 b5VarC2 = b0Var2.C();
                        if (p70.q.H(b5VarC2 != null ? b5VarC2.B : null, b5Var2.B)) {
                            List listB2 = b0Var2.B();
                            ArrayList arrayList2 = new ArrayList();
                            boolean z8 = false;
                            for (Object obj : listB2) {
                                if (z8) {
                                    arrayList2.add(obj);
                                } else if (p70.q.H(((d00.b5) obj).B, b5Var2.B)) {
                                    arrayList2.add(obj);
                                    z8 = true;
                                }
                            }
                            Iterator it2 = p52.b2.BT(arrayList2, 1).iterator();
                            while (true) {
                                next3 = null;
                                if (!it2.hasNext()) {
                                    break;
                                }
                                next3 = it2.next();
                                d00.b5 b5Var3 = (d00.b5) next3;
                                if (!((Set) b6Var.CH).contains(b5Var3.B) && !((Set) b6Var.CJ).contains(b5Var3.B) && !((Set) b6Var.CK).contains(b5Var3.B)) {
                                    break;
                                }
                            }
                            b7Var.BQ(b0Var2, (d00.b5) next3);
                        }
                    }
                    b7Var.R(str);
                    b7Var.Q();
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((b0) obj2).G) {
                            arrayList.add(obj2);
                        }
                    }
                    size = arrayList.size();
                    i24 = 0;
                    while (i24 < size) {
                        Object obj3 = arrayList.get(i24);
                        i24++;
                        b0Var = (b0) obj3;
                        it = b0Var.B().iterator();
                        do {
                            next2 = null;
                            if (it.hasNext()) {
                                break;
                            }
                            next2 = it.next();
                        } while (!p70.q.H(((d00.b5) next2).B, str));
                        b5Var = (d00.b5) next2;
                        if (b5Var == null) {
                            if (c00.h.Q(b5Var)) {
                                listS = p52.b2.CW(b0Var.B(), b5Var);
                            } else {
                                listS = p52.v.S(b5Var);
                            }
                            b0Var.D(listS);
                        }
                    }
                    if (z || c00.h.Q(b5Var2) || !p70.q.H(b5Var2.J, "")) {
                        objC2 = b7Var.C2(str, cp.CH, new dw(!c00.h.Q(b5Var2), b5Var2.J, c6Var), new d51.bb(b7Var, fVar, (byte) 29));
                        if (objC2 == p59.b.CF) {
                            return objC2;
                        }
                    }
                }
            } else if (((Set) b6Var.CG).add(str)) {
                Iterator it3 = list.iterator();
                loop6: while (true) {
                    next = null;
                    if (!it3.hasNext()) {
                        break;
                    }
                    next = it3.next();
                    b0 b0Var3 = (b0) next;
                    if (b0Var3.H && ((listB = b0Var3.B()) == null || !listB.isEmpty())) {
                        Iterator it4 = listB.iterator();
                        while (it4.hasNext()) {
                            if (p70.q.H(((d00.b5) it4.next()).B, b5Var2.B)) {
                                break loop6;
                            }
                        }
                    }
                }
                b0 b0Var4 = (b0) next;
                if (b0Var4 != null && (b5VarC = b0Var4.C()) != null && (!((Set) b6Var.CG).contains(b5VarC.B))) {
                    b0Var4.F(b5Var2);
                }
                b7Var.R(str);
                b7Var.Q();
                arrayList = new ArrayList();
                while (r4.hasNext()) {
                    if (((b0) obj2).G) {
                        arrayList.add(obj2);
                    }
                }
                size = arrayList.size();
                i24 = 0;
                while (i24 < size) {
                    Object obj4 = arrayList.get(i24);
                    i24++;
                    b0Var = (b0) obj4;
                    it = b0Var.B().iterator();
                    do {
                        next2 = null;
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        next2 = it.next();
                    } while (!p70.q.H(((d00.b5) next2).B, str));
                    b5Var = (d00.b5) next2;
                    if (b5Var == null) {
                        if (c00.h.Q(b5Var)) {
                            listS = p52.b2.CW(b0Var.B(), b5Var);
                        } else {
                            listS = p52.v.S(b5Var);
                        }
                        b0Var.D(listS);
                    }
                }
                if (z) {
                    objC2 = b7Var.C2(str, cp.CH, new dw(!c00.h.Q(b5Var2), b5Var2.J, c6Var), new d51.bb(b7Var, fVar, (byte) 29));
                    if (objC2 == p59.b.CF) {
                        return objC2;
                    }
                } else {
                    objC2 = b7Var.C2(str, cp.CH, new dw(!c00.h.Q(b5Var2), b5Var2.J, c6Var), new d51.bb(b7Var, fVar, (byte) 29));
                    if (objC2 == p59.b.CF) {
                        return objC2;
                    }
                }
            }
        }
        return p51.b2.B;
    }

    public static Object C4(b7 b7Var, String str, f fVar, boolean z, g51.f fVar2, int i) {
        if ((i & 8) != 0) {
            z = true;
        }
        Object objBC = b7Var.BC(b7Var.X, str, fVar, null, z, fVar2);
        return objBC == p59.b.CF ? objBC : p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    public static d00.b5 S(b7 b7Var, b0 b0Var, h hVar, boolean z, d1 d1Var, b7.b1 b1Var, p69.g gVar, int i) {
        boolean z8;
        boolean z10;
        if ((i & 4) != 0) {
            z = false;
        }
        byte b = 26;
        p69.g nVar = d1Var;
        if ((i & 8) != 0) {
            nVar = new h25.n(b);
        }
        p69.g nVar2 = b1Var;
        if ((i & 16) != 0) {
            nVar2 = new h25.n(b);
        }
        if ((i & 32) != 0) {
            gVar = new h25.n((byte) 27);
        }
        c09.b6 b6Var = b7Var.R;
        d00.b5 b5VarC = b0Var.C();
        if (b5VarC == null) {
            return null;
        }
        boolean z11 = b0Var.H;
        if (!hVar.J()) {
            z8 = z;
        }
        if (z11 || z8) {
            b7Var.Z();
        }
        List listB = b0Var.B();
        ArrayList arrayList = new ArrayList();
        boolean z12 = false;
        for (Object obj : listB) {
            if (z12) {
                arrayList.add(obj);
            } else if (p70.q.H(((d00.b5) obj).B, b5VarC.B)) {
                arrayList.add(obj);
                z12 = true;
            }
        }
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj2 = arrayList.get(i24);
            i24++;
            d00.b5 b5Var = (d00.b5) obj2;
            if (!((Set) b6Var.CH).contains(b5Var.B) && !((Set) b6Var.CJ).contains(b5Var.B) && (!b0Var.F || !((Set) b6Var.CK).contains(b5Var.B))) {
                if (((Boolean) nVar2.invoke(b5Var)).booleanValue()) {
                    continue;
                } else {
                    boolean zContains = ((Set) b6Var.CG).contains(b5Var.B);
                    if (b0Var.D && zContains) {
                        return null;
                    }
                    if (!z8 || !b7Var.J(b5Var)) {
                        if (!zContains && (z11 || !p70.q.H(b5Var.B, b5VarC.B))) {
                            z10 = b7Var.K(b5Var);
                        }
                        boolean zBooleanValue = ((Boolean) nVar.invoke(b5Var)).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) gVar.invoke(b5Var)).booleanValue();
                        if (z10 && b7Var.N(b5Var)) {
                            if (zBooleanValue) {
                                return null;
                            }
                            if (zBooleanValue2 && b7Var.C(hVar, b5Var)) {
                                return b5Var;
                            }
                        }
                        if (zContains || !z11) {
                            return null;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean B(h hVar) {
        q.C.getClass();
        if (!g21.p.N(this.J, q.L())) {
            return true;
        }
        if (hVar instanceof f) {
            if (!((f) hVar).CF) {
                return true;
            }
        } else {
            if (!(hVar instanceof g)) {
                if (hVar.equals(d.CH) || hVar.equals(bp.CH)) {
                    return true;
                }
                o80.k.X();
                return false;
            }
            if (!((g) hVar).CF) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    public final List B0() {
        List listB = this.BC.B();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            d00.b5 b5Var = (d00.b5) obj;
            if (!this.Q.B() || !J(b5Var)) {
                ArrayList arrayListK = c00.h.K(b5Var);
                d00.z zVar = d00.z.CL;
                if (!arrayListK.contains(zVar) || this.M.F(zVar)) {
                    arrayList.add(obj);
                }
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i24 = 0;
        while (i24 < size) {
            Object obj2 = arrayList.get(i24);
            i24++;
            if (!c00.h.Q((d00.b5) obj2)) {
                if (i < 0) {
                    return arrayList;
                }
                return p52.b2.DJ(arrayList, i + 1);
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return arrayList;
        }
        return p52.b2.DJ(arrayList, i + 1);
    }

    public final boolean B1() {
        s sVar;
        s sVarW;
        return ((Boolean) this.BX.getValue()).booleanValue() || !((sVar = (s) this.BW.getValue()) == null || (sVarW = W()) == null || !sVarW.B38(sVar));
    }

    public final Integer B2() {
        cc ccVar;
        cb cbVar;
        cd cdVar = this.BP;
        if (cdVar != null && (ccVar = cdVar.B) != null && (cbVar = ccVar.B) != null) {
            if (this.G.F().compareTo(cbVar.C) >= 0) {
                cbVar = null;
            }
            if (cbVar != null) {
                int i = cbVar.B;
                Set set = (Set) this.R.CG;
                int i24 = 0;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        d00.b5 b5Var = (d00.b5) this.BV.get((String) it.next());
                        if (b5Var == null || !c00.h.N(b5Var)) {
                            i24++;
                            if (i24 < 0) {
                                p52.v.B2();
                                throw null;
                            }
                        }
                    }
                }
                return Integer.valueOf(i - i24);
            }
        }
        return null;
    }

    public final d00.b5 B3(h hVar, boolean z) {
        return S(this, this.B9, hVar, false, null, new b7.b1((Object) this, z, (byte) 14), new d45.w(z, this, (byte) 3), 12);
    }

    public final boolean B4(d00.b5 b5Var) {
        Z();
        return ((Set) this.R.CG).contains(b5Var.B);
    }

    public final boolean B5(d00.b5 b5Var, d00.b5 b5Var2) {
        cj cjVar = this.V;
        Integer num = (Integer) ((Map) cjVar.getValue()).get(b5Var.B);
        if (num == null) {
            return false;
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) ((Map) cjVar.getValue()).get(b5Var2.B);
        return num2 != null && iIntValue < num2.intValue();
    }

    public final boolean B6(d00.b5 b5Var) {
        c09.b6 b6Var = this.R;
        return (!((Set) b6Var.CG).contains(b5Var.B) || ((Set) b6Var.CJ).contains(b5Var.B) || ((Set) b6Var.CK).contains(b5Var.B)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b4, code lost:
    
        if (F(r0, r11) == r4) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B7(java.lang.String r9, b7.j r10, f66.b r11) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.b7.B7(java.lang.String, b7.j, f66.b):java.lang.Object");
    }

    public final void B8(String str) {
        Object next;
        b0 b0Var = this.X;
        Iterator it = b0Var.B().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!p70.q.H(((d00.b5) next).B, str));
        d00.b5 b5Var = (d00.b5) next;
        if (b5Var == null) {
            return;
        }
        b0Var.D(p52.b2.CW(b0Var.B(), b5Var));
    }

    public final void B9(b0 b0Var, List list) {
        List<d00.bp> list2;
        d00.cl clVar;
        d00.bc_ bc_VarB;
        boolean z = b0Var.H;
        boolean z8 = b0Var.J;
        d00.c8 c8Var = b0Var.B;
        boolean z10 = b0Var.G;
        boolean z11 = false;
        if (z && !z10 && c8Var != d00.c8.CM) {
            z11 = true;
        }
        ArrayList arrayListBS = BS(b0Var, list, p52.bs.BD(z11 ? d00.z.CG : null, b0Var == this.BC ? d00.z.CL : null));
        int size = arrayListBS.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBS.get(i);
            i++;
            d00.b5 b5Var = (d00.b5) obj;
            d00.bx bxVar = b5Var.G;
            g59.z zVar = g59.z.CG;
            if (bxVar != null && (bc_VarB = d00.bz.B(bxVar)) != null && b4.b.L(bc_VarB)) {
                Float fB39 = bc_VarB.B39();
                Float fB38 = bc_VarB.B38();
                c8Var.getClass();
                String strH = g51.p.C(d00.c8.class).getDescriptor().H(c8Var.ordinal());
                StringBuilder sb = new StringBuilder("Experience: unusable declared asset size ");
                sb.append(fB39);
                sb.append("×");
                sb.append(fB38);
                sb.append(" (");
                SilentException.B(new SilentException(ss.P(sb, strH, ")")), zVar, p52.v.S("experience-asset-unusable-declared-size"), 2);
            }
            d00.bx bxVar2 = b5Var.G;
            d00.x xVar = bxVar2 instanceof d00.x ? (d00.x) bxVar2 : null;
            if (xVar != null && (clVar = xVar.C) != d00.cl.CG && xVar.D == d00.cj.CG) {
                String lowerCase = clVar.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                SilentException.B(new SilentException("Experience: " + lowerCase + " tooltip configured with open_model_selector action"), zVar, p52.v.S("experience-tooltip-unusable-action"), 2);
            }
            if (z8) {
                d00.bx bxVar3 = b5Var.G;
                dp dpVar = bxVar3 instanceof dp ? (dp) bxVar3 : null;
                if (dpVar != null) {
                    List<d00.bp> list3 = dpVar.G;
                    if (list3 == null || !list3.isEmpty()) {
                        for (d00.bp bpVar : list3) {
                            String icon = bpVar.getIcon();
                            if (icon != null && !p79.x.D1(icon) && g98.d.F.B(bpVar.getIcon()) == null) {
                                g59.b1 b1Var = g59.b1.B;
                                g59.b1.K(zVar, "Experience: a bullet's icon name is unknown to this build", new g59.b2[0], null, p52.v.S("experience-bullet-unknown-icon"), 40);
                                break;
                            }
                        }
                    }
                    if (dpVar.H == d00.l.CF && ((list2 = dpVar.G) == null || !list2.isEmpty())) {
                        for (d00.bp bpVar2 : list2) {
                            if (bpVar2.getTitle() != null || bpVar2.B38() != null) {
                                g59.b1 b1Var2 = g59.b1.B;
                                g59.b1.K(zVar, "Experience: bullet title or toggle dropped under plain bullets_style", new g59.b2[0], null, p52.v.S("experience-bullet-fields-dropped"), 40);
                                break;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListBS.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayListBS.get(i24);
            i24++;
            d00.b5 b5Var2 = (d00.b5) obj2;
            if ((b0Var != this.B9 && !z8) || !((Set) this.R.CH).contains(b5Var2.B)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (z10 && !b0Var.H) {
            arrayList2 = new ArrayList();
            int size3 = arrayList.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj3 = arrayList.get(i39);
                i39++;
                if (K((d00.b5) obj3)) {
                    arrayList2.add(obj3);
                }
            }
        }
        b0Var.D(arrayList2);
        BQ(b0Var, (d00.b5) p52.b2.C3(arrayList));
    }

    public final Object BC(b0 b0Var, String str, h hVar, String str2, boolean z, p58.f fVar) {
        d00.b5 b5Var;
        C6(b0Var, str);
        if (B(hVar) && ((b5Var = (d00.b5) this.BV.get(str)) == null || !c00.h.Q(b5Var))) {
            D(b0Var.B, str);
            if (z) {
                Object objC2 = C2(str, cp.CG, new dv(str2, b5Var != null ? b5Var.J : null), new d51.bb(this, fVar, (byte) 29));
                if (objC2 == p59.b.CF) {
                    return objC2;
                }
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r3 == r4) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BF(h29.b3 r7) {
        /*
            r6 = this;
            java.lang.Object r3 = r7.CG
            p51.j.F(r3)
            byte r0 = r7.CJ
            p59.b r4 = p59.b.CF
            r1 = 1
            r2 = 0
            r5 = -1
            if (r0 == 0) goto L11
            if (r0 == r1) goto L1d
            goto L40
        L11:
            r7.CJ = r1
            c78.l r0 = r6.C
            c78.n r0 = (c78.n) r0
            java.lang.Object r3 = r0.F(r7)
            if (r3 == r4) goto L3f
        L1d:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            if (r0 == r5) goto L54
            if (r0 == 0) goto L29
        L27:
            r1 = 0
            goto L4b
        L29:
            d27.f r3 = (d27.f) r3
            java.lang.Object r0 = r3.CG
            c78.j r0 = (c78.j) r0
            g67.h r1 = r6.D
            r1.V(r0)
            r0 = 2
            r7.CJ = r0
            g68.k r6 = r6.B
            java.lang.Object r3 = r6.F(r7)
            if (r3 != r4) goto L40
        L3f:
            return r4
        L40:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            if (r0 == r5) goto L50
            r1 = 1
            if (r0 != 0) goto L27
        L4b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L50:
            o80.k.X()
            return r2
        L54:
            o80.k.X()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.b7.BF(h29.b3):java.lang.Object");
    }

    public final Object BG(b4 b4Var) {
        Object objC = b4Var.CG;
        p51.j.F(objC);
        boolean z = false;
        if (!b4Var.CJ) {
            b4Var.CJ = true;
            objC = ((c78.b6) this.F).C(false, b4Var);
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
        if (iB2 == 0) {
            this.D.W((c78.b3) ((d27.f) gVar).CG);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final Object BH(d00.n nVar, p58.f fVar) {
        int iOrdinal = nVar.ordinal();
        return (iOrdinal == 0 || iOrdinal == 2) ? BF(new b3(this, fVar, (byte) 0)) : BG(new b4(this, fVar, (byte) 0));
    }

    public final Object BJ(e92.bn bnVar, b4 b4Var) {
        p51.j.F(b4Var.CG);
        if (!b4Var.CJ) {
            b4Var.CJ = true;
            Object objBM = BM(bnVar, false, new gw(this, b4Var, (byte) 22));
            p59.b bVar = p59.b.CF;
            if (objBM == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (F(r0, r6) == r3) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BK(g06.b r6) {
        /*
            r5 = this;
            java.lang.Object r2 = r6.CG
            p51.j.F(r2)
            byte r0 = r6.CH
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L13
            if (r0 == r1) goto L23
            java.lang.Object r2 = r6.CJ
            d00.cr r2 = (d00.cr) r2
            goto L42
        L13:
            g66.bg r0 = r5.K
            java.lang.String r0 = r0.F
            r6.CH = r1
            d00.b8 r1 = r5.H
            d00.b9 r1 = (d00.b9) r1
            java.lang.Object r2 = r1.B(r0, r6)
            if (r2 == r3) goto L41
        L23:
            d27.g r2 = (d27.g) r2
            int r0 = c68.p.B2(r2)
            r1 = -1
            if (r0 == r1) goto L81
            if (r0 != 0) goto L7e
            d27.f r2 = (d27.f) r2
            java.lang.Object r2 = r2.CG
            d00.cr r2 = (d00.cr) r2
            java.util.List r0 = r2.B
            r6.CJ = r2
            r1 = 2
            r6.CH = r1
            java.lang.Object r6 = r5.F(r0, r6)
            if (r6 != r3) goto L42
        L41:
            return r3
        L42:
            java.util.Map r4 = r5.BV
            java.util.List r3 = r2.B
            r0 = 10
            int r0 = p52.b3.B5(r3, r0)
            int r0 = p52.bl.B7(r0)
            r1 = 16
            if (r0 >= r1) goto L55
            r0 = r1
        L55:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L5e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r3.next()
            r1 = r0
            d00.b5 r1 = (d00.b5) r1
            java.lang.String r1 = r1.B
            r6.put(r1, r0)
            goto L5e
        L71:
            java.util.LinkedHashMap r0 = p52.bk.BJ(r4, r6)
            r5.BV = r0
            h29.b0 r0 = r5.B9
            java.util.List r1 = r2.B
            r5.B9(r0, r1)
        L7e:
            p51.b2 r0 = p51.b2.B
            return r0
        L81:
            o80.k.X()
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.b7.BK(g06.b):java.lang.Object");
    }

    public final LinkedHashMap BL(List list) {
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((d00.b5) it.next()).B);
        }
        List listDD = p52.b2.DD(((Map) this.V.getValue()).entrySet(), new b5((byte) 0));
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listDD, 10));
        Iterator it2 = listDD.iterator();
        while (it2.hasNext()) {
            arrayList2.add((String) ((Map.Entry) it2.next()).getKey());
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (!list.isEmpty()) {
                Iterator it3 = list.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (!p70.q.H(((d00.b5) it3.next()).B, str));
            }
            arrayList3.add(obj);
        }
        p52.x xVarF1 = p52.b2.F1(p52.b2.CZ(arrayList, arrayList3));
        int iB7 = p52.bl.B7(p52.b3.B5(xVarF1, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        Iterator it4 = xVarF1.iterator();
        while (true) {
            p52.bg bgVar = (p52.bg) it4;
            if (!bgVar.CH.hasNext()) {
                return linkedHashMap;
            }
            p52.bf bfVar = (p52.bf) bgVar.next();
            linkedHashMap.put((String) bfVar.C, Integer.valueOf(bfVar.B));
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x0152 A[EDGE_INSN: B:95:0x0152->B:61:0x0152 BREAK  A[LOOP:3: B:46:0x00ff->B:101:0x00ff], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (F(r0, r15) == r5) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BM(p69.g r13, boolean r14, d38.gw r15) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.b7.BM(p69.g, boolean, d38.gw):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (r3 == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BN(h29.b3 r9) {
        /*
            r8 = this;
            java.lang.Object r3 = r9.CG
            p51.j.F(r3)
            byte r0 = r9.CJ
            p51.b2 r5 = p51.b2.B
            p59.b r4 = p59.b.CF
            r2 = 2
            r6 = 0
            r7 = 1
            if (r0 == 0) goto L15
            if (r0 == r7) goto L33
            if (r0 == r2) goto Lb9
            goto L57
        L15:
            r9.CJ = r7
            h29.b1 r3 = new h29.b1
            r3.<init>(r8, r9, r6)
            java.lang.Object r0 = r3.CG
            p51.j.F(r0)
            boolean r0 = r3.CJ
        L23:
            p90.c7 r0 = r8.BR
            r1 = r5
            if (r0 == 0) goto L31
            r3.CJ = r7
            java.lang.Object r0 = r0.C6(r3)
            r1 = r4
            if (r0 != r4) goto L23
        L31:
            if (r1 == r4) goto L56
        L33:
            boolean r0 = r8.BQ
            if (r0 != 0) goto L40
            r9.CJ = r2
            java.lang.Object r8 = r8.V(r9)
            if (r8 != r4) goto Lb9
            goto L56
        L40:
            h24.c9 r0 = new h24.c9
            r1 = 6
            r0.<init>(r1)
            r1 = 3
            r9.CJ = r1
            d38.gw r1 = new d38.gw
            r2 = 22
            r1.<init>(r8, r9, r2)
            java.lang.Object r3 = r8.BM(r0, r7, r1)
            if (r3 != r4) goto L57
        L56:
            return r4
        L57:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            if (r0 == r1) goto Lbe
            if (r0 != 0) goto L6c
            r0 = r3
            d27.f r0 = (d27.f) r0
            java.lang.Object r0 = r0.CG
            d00.cr r0 = (d00.cr) r0
            r8.BV(r6)
        L6c:
            int r0 = c68.p.B2(r3)
            if (r0 == r1) goto Lba
            if (r0 == 0) goto Lb9
            d27.d r3 = (d27.d) r3
            boolean r0 = r3 instanceof d27.b
            if (r0 == 0) goto Lb9
            d27.b r3 = (d27.b) r3
            int r0 = r3.CF
            r1 = 400(0x190, float:5.6E-43)
            if (r1 > r0) goto Lb9
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r1) goto Lb9
            java.util.Set r1 = h29.b7.C5
            boolean r0 = z7.d.B3(r0, r1)
            if (r0 != 0) goto Lb9
            h9.cj r0 = r8.BX
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb6
            h29.b0 r3 = r8.Z
            d00.b5 r0 = r3.C()
            if (r0 == 0) goto Lb6
            c09.b6 r1 = r8.R
            java.lang.Object r1 = r1.CG
            java.util.Set r1 = (java.util.Set) r1
            java.lang.String r0 = r0.B
            boolean r0 = r1.contains(r0)
            r0 = r0 ^ r7
            if (r0 != r7) goto Lb6
            r3.F(r6)
        Lb6:
            r8.BV(r6)
        Lb9:
            return r5
        Lba:
            o80.k.X()
            return r6
        Lbe:
            o80.k.X()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.b7.BN(h29.b3):java.lang.Object");
    }

    public final void BQ(b0 b0Var, d00.b5 b5Var) {
        if (b5Var == null || (!b0Var.H && !((Set) this.R.CG).contains(b5Var.B) && !K(b5Var))) {
            b5Var = null;
        }
        b0Var.F(b5Var);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x010a A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x001b, B:27:0x009a, B:30:0x00b3, B:31:0x00bc, B:33:0x00c2, B:34:0x00cf, B:35:0x00e9, B:37:0x00ef, B:38:0x00fb, B:40:0x0104, B:43:0x010a, B:45:0x010f, B:50:0x0119, B:52:0x0123, B:55:0x012b, B:56:0x0130, B:10:0x0022, B:15:0x0051, B:17:0x0072, B:19:0x0077, B:24:0x0081, B:57:0x0131, B:58:0x0136, B:13:0x003f), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x010f A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x001b, B:27:0x009a, B:30:0x00b3, B:31:0x00bc, B:33:0x00c2, B:34:0x00cf, B:35:0x00e9, B:37:0x00ef, B:38:0x00fb, B:40:0x0104, B:43:0x010a, B:45:0x010f, B:50:0x0119, B:52:0x0123, B:55:0x012b, B:56:0x0130, B:10:0x0022, B:15:0x0051, B:17:0x0072, B:19:0x0077, B:24:0x0081, B:57:0x0131, B:58:0x0136, B:13:0x003f), top: B:61:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x012b A[Catch: all -> 0x001f, TRY_ENTER, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x001b, B:27:0x009a, B:30:0x00b3, B:31:0x00bc, B:33:0x00c2, B:34:0x00cf, B:35:0x00e9, B:37:0x00ef, B:38:0x00fb, B:40:0x0104, B:43:0x010a, B:45:0x010f, B:50:0x0119, B:52:0x0123, B:55:0x012b, B:56:0x0130, B:10:0x0022, B:15:0x0051, B:17:0x0072, B:19:0x0077, B:24:0x0081, B:57:0x0131, B:58:0x0136, B:13:0x003f), top: B:61:0x000d }] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0097, code lost:
    
        if (F(r4, r13) == r7) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BR(d38.q r13) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.b7.BR(d38.q):java.lang.Object");
    }

    public final ArrayList BS(b0 b0Var, List list, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            d00.b5 b5Var = (d00.b5) obj;
            if (b5Var.D == b0Var.B && ((Boolean) b0Var.C.invoke(b5Var.G)).booleanValue()) {
                Boolean bool = b0Var.K;
                d00.bv bvVar = b5Var.K;
                if (!p70.q.H(bool, Boolean.valueOf((bvVar != null ? bvVar.D : null) == null))) {
                    List listCX = p52.b2.CX(c00.h.K(b5Var), set);
                    if (!listCX.isEmpty()) {
                        Iterator it = listCX.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (this.M.F((d00.z) it.next()));
                    }
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    public final Serializable BT(b1 b1Var) {
        p51.j.F(b1Var.CG);
        if (!b1Var.CJ) {
            b1Var.CJ = true;
            Object objG = G(b1Var);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        Collection collectionValues = this.BV.values();
        HashSet hashSet = new HashSet();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            hashSet.add(((d00.b5) it.next()).C);
        }
        return hashSet;
    }

    public final void BV(boolean z) {
        this.BX.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    public final List BW(g gVar) {
        Z();
        List listL = L(gVar, this.BD, this.Q.B());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            d00.b5 b5Var = (d00.b5) obj;
            if (((Set) this.R.CG).contains(b5Var.B) || K(b5Var)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i24 = 0;
        while (i24 < size) {
            Object obj2 = arrayList.get(i24);
            i24++;
            if (!c00.h.Q((d00.b5) obj2)) {
                if (i < 0) {
                    return arrayList;
                }
                return p52.b2.DJ(arrayList, i + 1);
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return arrayList;
        }
        return p52.b2.DJ(arrayList, i + 1);
    }

    public final b0 BX(d00.c8 c8Var) {
        Object next;
        Iterator it = this.BG.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((b0) next).B != c8Var);
        return (b0) next;
    }

    public final b0 BZ(String str) {
        d00.c8 c8Var;
        d00.b5 b5Var = (d00.b5) this.BV.get(str);
        if (b5Var == null || (c8Var = b5Var.D) == null) {
            return null;
        }
        return BX(c8Var);
    }

    public final boolean C(h hVar, d00.b5 b5Var) {
        if (B(hVar)) {
            return true;
        }
        if (b5Var.D != d00.c8.CG) {
            return false;
        }
        d00.bx bxVar = b5Var.G;
        dp dpVar = bxVar instanceof dp ? (dp) bxVar : null;
        return (dpVar == null || dpVar.K || !c00.h.M(b5Var)) ? false : true;
    }

    public final boolean C0(String str) {
        c09.b6 b6Var = this.R;
        if (((Set) b6Var.CJ).contains(str)) {
            return BZ(str) == this.W || ((LinkedHashSet) b6Var.CN).contains(str);
        }
        return false;
    }

    public final Object C1(String str, List list, boolean z, d00.br brVar, b4 b4Var) {
        p51.j.F(b4Var.CG);
        boolean z8 = b4Var.CJ;
        p51.b2 b2Var = p51.b2.B;
        if (!z8) {
            b0 b0VarBZ = BZ(str);
            if (b0VarBZ == null) {
                return b2Var;
            }
            b4Var.CJ = true;
            Object objBB = BB(this, b0VarBZ, str, bp.CH, list, z, brVar, false, null, b4Var, 192);
            p59.b bVar = p59.b.CF;
            if (objBB == bVar) {
                return bVar;
            }
        }
        this.C0.C(b2Var);
        return b2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x007e, code lost:
    
        if (r3.C(r2.C(), q13.cm.C, r11) == r5) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C2(java.lang.String r8, d00.cp r9, d00.cn r10, d51.bb r11) {
        /*
            r7 = this;
            java.lang.Object r2 = r11.CG
            p51.j.F(r2)
            byte r0 = r11.CH
            p59.b r5 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L25
            if (r0 != r1) goto L81
            java.lang.Object r10 = r11.CN
            g51.c r10 = (g51.c) r10
            d00.cn r10 = (d00.cn) r10
            java.lang.Object r9 = r11.CM
            d00.cp r9 = (d00.cp) r9
            java.lang.Object r8 = r11.CL
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r4 = r11.CK
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r11.CJ
            d00.b8 r3 = (d00.b8) r3
            goto L46
        L25:
            g66.bg r0 = r7.K
            java.lang.String r4 = r0.F
            d00.b8 r3 = r7.H
            r11.CJ = r3
            r11.CK = r4
            r11.CL = r8
            r11.CM = r9
            r0 = r10
            g51.c r0 = (g51.c) r0
            r11.CN = r0
            r11.CH = r1
            g66.c r0 = r7.P
            i33.z r0 = (i33.z) r0
            g66.d r1 = g66.d.CF
            java.lang.Object r2 = r0.C(r1, r11)
            if (r2 == r5) goto L80
        L46:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            d00.cq r6 = new d00.cq
            r6.<init>(r8, r9, r10, r2)
            r0 = 0
            r11.CJ = r0
            r11.CK = r0
            r11.CL = r0
            r11.CM = r0
            r11.CN = r0
            r0 = 2
            r11.CH = r0
            d00.b9 r3 = (d00.b9) r3
            i22.k r3 = r3.B
            i22.m r2 = new i22.m
            i22.bh r0 = i22.bh.CG
            java.lang.String r1 = "organizations/{organization}/experiences/track"
            r2.<init>(r0, r1)
            java.lang.String r0 = "organization"
            r2.N(r0, r4)
            g51.n r0 = d89.cn.BH()
            r2.K(r6, r0)
            i22.n r0 = r2.C()
            q13.cm r1 = q13.cm.C
            java.lang.Object r0 = r3.C(r0, r1, r11)
            if (r0 != r5) goto L81
        L80:
            return r5
        L81:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h29.b7.C2(java.lang.String, d00.cp, d00.cn, d51.bb):java.lang.Object");
    }

    public final Object C5(String str, String str2, q14.b4 b4Var, b4 b4Var2) {
        Object objC = b4Var2.CG;
        p51.j.F(objC);
        if (!b4Var2.CJ) {
            String str3 = this.K.F;
            d00.b6 b6Var = new d00.b6(b4Var, str, str2);
            b4Var2.CJ = true;
            i22.k kVar = ((d00.b9) this.H).B;
            i22.m mVar = new i22.m(i22.bh.CG, "organizations/{organization}/experiences/action");
            mVar.N("organization", str3);
            mVar.K(b6Var, q69.c.BD());
            objC = kVar.C(mVar.C(), b06.l.BW(), b4Var2);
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
        return new d27.f(fVar.CF, ((d00.b7) fVar.CG).B38());
    }

    public final void C6(b0 b0Var, String str) {
        d00.b5 b5VarC = b0Var.C();
        if (p70.q.H(b5VarC != null ? b5VarC.B : null, str)) {
            b0Var.F(null);
        }
        ((Set) this.R.CJ).add(str);
        Q();
        BP(b0Var, (d00.b5) this.BV.get(str));
    }

    public final void D(d00.c8 c8Var, String str) {
        long jD = this.G.D();
        d00.b5 b5Var = (d00.b5) this.BV.get(str);
        c09.b6 b6Var = this.R;
        if (b5Var == null || !c00.h.M(b5Var)) {
            ((Map) b6Var.CL).put(c8Var, Long.valueOf(jD));
        }
        if (b5Var == null || !c00.h.N(b5Var)) {
            b6Var.CM = Long.valueOf(jD);
        }
    }

    public final Object F(List list, p58.f fVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p52.b7.BB(arrayList, c00.h.K((d00.b5) it.next()));
        }
        Object objD = this.M.D(arrayList, fVar);
        return objD == p59.b.CF ? objD : p51.b2.B;
    }

    public final Object G(p58.f fVar) {
        Object objV = this.BS.V(fVar);
        return objV == p59.b.CF ? objV : p51.b2.B;
    }

    public final d00.b5 H(b0 b0Var, f fVar, boolean z, p69.g gVar) {
        Object next;
        Z();
        Iterator it = L(fVar, b0Var, z).iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            d00.b5 b5Var = (d00.b5) next;
            if (((Boolean) gVar.invoke(b5Var)).booleanValue()) {
                boolean zB1 = B1();
                c09.b6 b6Var = this.R;
                if (!zB1 || ((Set) b6Var.CG).contains(b5Var.B)) {
                    if (!((Set) b6Var.CJ).contains(b5Var.B) && !((Set) b6Var.CK).contains(b5Var.B) && !((Set) b6Var.CH).contains(b5Var.B) && (((Set) b6Var.CG).contains(b5Var.B) || K(b5Var))) {
                        break;
                    }
                }
            }
        }
        return (d00.b5) next;
    }

    public final boolean J(d00.b5 b5Var) {
        return ((Boolean) this.T.getValue()).booleanValue() && !c00.h.P(b5Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0048, please report this as an issue */
    public final boolean K(d00.b5 b5Var) {
        cd cdVar;
        d00.c8 c8Var;
        cc ccVar;
        cb cbVar;
        Long l;
        d00.c0 c0Var;
        cc ccVar2;
        d00.c0 c0Var2;
        if (X() || c00.h.M(b5Var) || (cdVar = this.BP) == null) {
            return true;
        }
        boolean zN = c00.h.N(b5Var);
        g62.c cVar = this.G;
        c09.b6 b6Var = this.R;
        if (zN || (ccVar2 = cdVar.B) == null) {
            c8Var = b5Var.D;
            ccVar = (cc) cdVar.C.get(c8Var != null ? g51.p.C(d00.c8.class).getDescriptor().H(c8Var.ordinal()) : null);
            if (ccVar == null) {
                return true;
            }
            cbVar = ccVar.B;
            if (cbVar != null || cVar.F().compareTo(cbVar.C) >= 0) {
                l = (Long) ((Map) b6Var.CL).get(c8Var);
                if (l != null) {
                    return true;
                }
                c0Var = ccVar.C;
                if (c0Var != null) {
                    if (cVar.D() - l.longValue() < ((long) c0Var.B) * 1000) {
                        return true;
                    }
                }
            } else {
                Set set = (Set) b6Var.CG;
                int i = 0;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        d00.b5 b5Var2 = (d00.b5) this.BV.get((String) it.next());
                        if (b5Var2 != null && b5Var2.D == c8Var && !c00.h.M(b5Var2) && (i = i + 1) < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
                if (cbVar.B - i > 0) {
                    l = (Long) ((Map) b6Var.CL).get(c8Var);
                    if (l != null) {
                        return true;
                    }
                    c0Var = ccVar.C;
                    if (c0Var != null) {
                        if (cVar.D() - l.longValue() < ((long) c0Var.B) * 1000) {
                            return true;
                        }
                    }
                }
            }
        } else {
            Integer numB2 = B2();
            if (numB2 == null || numB2.intValue() > 0) {
                Long l52 = (Long) b6Var.CM;
                if (l52 == null || (c0Var2 = ccVar2.C) == null) {
                    c8Var = b5Var.D;
                    ccVar = (cc) cdVar.C.get(c8Var != null ? g51.p.C(d00.c8.class).getDescriptor().H(c8Var.ordinal()) : null);
                    if (ccVar == null) {
                        return true;
                    }
                    cbVar = ccVar.B;
                    if (cbVar != null) {
                        l = (Long) ((Map) b6Var.CL).get(c8Var);
                        if (l != null) {
                            return true;
                        }
                        c0Var = ccVar.C;
                        if (c0Var != null) {
                            if (cVar.D() - l.longValue() < ((long) c0Var.B) * 1000) {
                                return true;
                            }
                        }
                    } else {
                        l = (Long) ((Map) b6Var.CL).get(c8Var);
                        if (l != null) {
                            return true;
                        }
                        c0Var = ccVar.C;
                        if (c0Var != null) {
                            if (cVar.D() - l.longValue() < ((long) c0Var.B) * 1000) {
                                return true;
                            }
                        }
                    }
                } else if (cVar.D() - l52.longValue() >= ((long) c0Var2.B) * 1000) {
                    c8Var = b5Var.D;
                    ccVar = (cc) cdVar.C.get(c8Var != null ? g51.p.C(d00.c8.class).getDescriptor().H(c8Var.ordinal()) : null);
                    if (ccVar == null) {
                        return true;
                    }
                    cbVar = ccVar.B;
                    if (cbVar != null) {
                        l = (Long) ((Map) b6Var.CL).get(c8Var);
                        if (l != null) {
                            return true;
                        }
                        c0Var = ccVar.C;
                        if (c0Var != null) {
                            if (cVar.D() - l.longValue() < ((long) c0Var.B) * 1000) {
                                return true;
                            }
                        }
                    } else {
                        l = (Long) ((Map) b6Var.CL).get(c8Var);
                        if (l != null) {
                            return true;
                        }
                        c0Var = ccVar.C;
                        if (c0Var != null) {
                            if (cVar.D() - l.longValue() < ((long) c0Var.B) * 1000) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final List L(h hVar, b0 b0Var, boolean z) {
        if (!B(hVar)) {
            return p52.b9.CF;
        }
        List listB = b0Var.B();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            d00.b5 b5Var = (d00.b5) obj;
            if ((!hVar.J() && !z) || !J(b5Var)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final d00.b5 M(f fVar, boolean z, p69.g gVar) {
        d00.b5 b5VarS = S(this, this.Z, fVar, z, null, null, new cr(gVar, (byte) 20), 24);
        if (b5VarS == null || (B1() && !B4(b5VarS))) {
            return null;
        }
        return b5VarS;
    }

    public final boolean N(d00.b5 b5Var) {
        ArrayList arrayListK = c00.h.K(b5Var);
        if (arrayListK.isEmpty()) {
            return true;
        }
        int size = arrayListK.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListK.get(i);
            i++;
            if (!this.M.F((d00.z) obj)) {
                return false;
            }
        }
        return true;
    }

    public final Object P(f98.j jVar) {
        Iterator it;
        dl dlVarD;
        Object obj;
        p59.b bVar;
        p51.j.F(jVar.CG);
        if (jVar.CH) {
            it = (Iterator) jVar.CJ;
        } else {
            List listB = this.BC.B();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listB) {
                d00.b5 b5Var = (d00.b5) obj2;
                ArrayList arrayListK = c00.h.K(b5Var);
                d00.z zVar = d00.z.CL;
                if (arrayListK.contains(zVar) && !this.M.F(zVar) && (dlVarD = c6.D(b5Var)) != null && dlVarD.Q) {
                    arrayList.add(obj2);
                }
            }
            it = arrayList.iterator();
        }
        do {
            boolean zHasNext = it.hasNext();
            obj = p51.b2.B;
            if (!zHasNext) {
                return obj;
            }
            String str = ((d00.b5) it.next()).B;
            jVar.CJ = it;
            jVar.CH = true;
            Object objBD = BD(this, this.BC, str, bp.CH, null, jVar, 24);
            bVar = p59.b.CF;
            if (objBD == bVar) {
                obj = objBD;
            }
        } while (obj != bVar);
        return bVar;
    }

    public final void Q() {
        cf cfVar = this.S;
        cfVar.P(cfVar.N() + 1);
    }

    public final void R(String str) {
        cj cjVar = this.BH;
        d00.b5 b5Var = (d00.b5) cjVar.getValue();
        if (p70.q.H(b5Var != null ? b5Var.B : null, str)) {
            p90.bp bpVar = this.BK;
            if (bpVar != null) {
                bpVar.B();
            }
            cjVar.setValue(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object T(d54.h hVar) {
        p90.c7 c7Var;
        Object obj;
        p51.j.F(hVar.CG);
        byte b = hVar.CH;
        g12.z zVar = this.N;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        byte b44 = 1;
        p58.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (b != 0) {
            if (b == 1) {
            }
            return b2Var;
        }
        if (this.BZ == null) {
            this.BZ = p90.b9.BF(zVar, null, 0, new b2(this, objArr2 == true ? 1 : 0, b44), 3);
        }
        hVar.CH = (byte) 1;
        b1 b1Var = new b1(this, hVar, objArr == true ? 1 : 0);
        p51.j.F(b1Var.CG);
        boolean z = b1Var.CJ;
        do {
            c7Var = this.BR;
            obj = b2Var;
            if (c7Var == null) {
                break;
            }
            b1Var.CJ = true;
            obj = bVar;
        } while (c7Var.C6(b1Var) != bVar);
        if (obj != bVar) {
        }
        return bVar;
        if (this.BQ) {
            if (((Boolean) this.BX.getValue()).booleanValue()) {
                hVar.CH = (byte) 2;
                if (BN(new b3(this, hVar, (byte) 1)) == bVar) {
                    return bVar;
                }
            }
            return b2Var;
        }
        cx cxVarBF = p90.b9.BF(zVar, null, 4, new b2(this, fVar, objArr3 == true ? 1 : 0), 1);
        hVar.CH = (byte) 3;
        if (cxVarBF.C6(hVar) == bVar) {
            return bVar;
        }
        return b2Var;
    }

    public final Object V(p58.f fVar) {
        return T(new d54.h(this, fVar, (byte) 8));
    }

    public final s W() {
        ds dsVarB;
        g67.h hVar = this.D;
        if (!hVar.Q() || (dsVarB = g66.b3.B(hVar.G(), this.K.F)) == null) {
            return null;
        }
        return new s(dsVarB.T != null, dsVarB.W != null, c78.cf.G(dsVarB), dsVarB.M);
    }

    public final boolean X() {
        i59.g gVar = (i59.g) ((i59.d) this.L.CF);
        return ((Boolean) gVar.R.B(gVar, i59.g.V[11])).booleanValue();
    }

    public final int Z() {
        return this.S.N();
    }
}
