package d71;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d54.bp9;
import j84.c70;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k9 {
    public static final h9.b7 B = new h9.b7(new h6(5), (byte) 1);
    public static final long C;
    public static final long D;
    public static final long F;
    public static final long G;
    public static final long H;
    public static final long J;
    public static final long K;
    public static final long L;
    public static final long M;
    public static final long N;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.MILLISECONDS;
        C = p80.l.W(150, mVar);
        D = p80.l.W(1200, mVar);
        F = p80.l.W(450, mVar);
        G = p80.l.W(1500, mVar);
        H = p80.l.W(400, mVar);
        p80.m mVar2 = p80.m.SECONDS;
        J = p80.l.W(3, mVar2);
        K = p80.l.W(3300, mVar);
        p80.l.W(700, mVar);
        p80.l.W(10, mVar2);
        L = p80.l.W(60, mVar);
        M = p80.l.W(100, mVar);
        N = p80.l.W(10, mVar2);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0436  */
    /* JADX WARN: Code duplicated, block: B:12:0x0074  */
    /* JADX WARN: Code duplicated, block: B:159:0x0568  */
    /* JADX WARN: Code duplicated, block: B:168:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:179:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:189:0x0630  */
    /* JADX WARN: Code duplicated, block: B:211:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:223:0x0767  */
    /* JADX WARN: Code duplicated, block: B:251:0x082a  */
    /* JADX WARN: Code duplicated, block: B:258:0x0859  */
    /* JADX WARN: Code duplicated, block: B:265:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:290:0x0936  */
    /* JADX WARN: Code duplicated, block: B:293:0x093b  */
    /* JADX WARN: Code duplicated, block: B:307:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:314:0x0aa8  */
    /* JADX WARN: Code duplicated, block: B:37:0x011a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0138  */
    /* JADX WARN: Code duplicated, block: B:72:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0344  */
    public static final void B(final d68.fc fcVar, final q qVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final int i, final p69.b bVar4, final p69.b bVar5, final long j, final boolean z, final k3.b1 b1Var, final j6.w wVar, h9.m mVar, final int i24, final int i39) {
        boolean z8;
        h9.ct ctVarB5;
        p69.j jVar;
        mg mgVar;
        p69.g gVarV;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        i9.d dVarG;
        i9.d dVarG2;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        float f;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        p69.b bVar6;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        p51.b2 b2Var = p51.b2.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1864938816);
        int iFT = g51.d.FT(bfVar, z, i24, g51.d.F8(bfVar, j, i24, g51.d.GT(bfVar, bVar5, i24, g51.d.GQ(bfVar, bVar4, i24, g51.d.CR(bfVar, i, i24, g51.d.GJ(bfVar, bVar3, i24, g51.d.GF(bfVar, bVar2, i24, g51.d.GB(bfVar, bVar, i24, g51.d.H7(bfVar, qVar, i24, g51.d.H4(bfVar, fcVar, i24, i24))))))))));
        int iF = g51.d.F(bfVar, b1Var, i39, i39);
        if ((i39 & 48) == 0) {
            iF |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((306783379 & iFT) == 306783378) {
            z8 = (iF & 19) != 18;
        }
        if (bfVar.C1(z8, iFT & 1)) {
            byte b = 0;
            boolean z28 = false;
            boolean z29 = false;
            boolean z30 = false;
            boolean z31 = false;
            boolean z32 = false;
            if (qVar.W) {
                bfVar.CD(-1304033386);
                e4.z.B(wVar, bfVar, (iF >> 3) & 14);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar = new p69.j() { // from class: d71.jq
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var2 = p51.b2.B;
                        int i100 = i39;
                        int i101 = i24;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i101 | 1);
                                int iC3 = h9.j.C2(i100);
                                k9.B(fcVar, qVar, bVar, bVar2, bVar3, i, bVar4, bVar5, j, z, b1Var, wVar, (h9.m) obj, iC2, iC3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i101 | 1);
                                int iC5 = h9.j.C2(i100);
                                k9.B(fcVar, qVar, bVar, bVar2, bVar3, i, bVar4, bVar5, j, z, b1Var, wVar, (h9.m) obj, iC4, iC5);
                                break;
                        }
                        return b2Var2;
                    }
                };
            } else {
                bfVar.CD(-1303991102);
                bfVar.Z(false);
                d69.g1 g1Var = qVar.B;
                d69.f0 f0Var = qVar.F;
                d69.c7 c7Var = qVar.G;
                d69.bp bpVar = qVar.H;
                k84.hn hnVar = qVar.R;
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                Object obj = objBV;
                if (objBV == bsVar) {
                    r6 r6Var = new r6();
                    bfVar.CQ(r6Var);
                    obj = r6Var;
                }
                r6 r6Var2 = (r6) obj;
                if (f0Var.B6()) {
                    bfVar.CD(-1303215730);
                    if (f89.t.BD(bfVar)) {
                        bfVar.CD(1204888283);
                        z25 = !((Boolean) bfVar.Q(k61.bm.C)).booleanValue();
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-1303167654);
                        bfVar.Z(false);
                        z25 = false;
                    }
                    int i100 = iFT & 112;
                    if (i100 != 32) {
                        z26 = false;
                        if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                            z26 = true;
                        }
                    } else {
                        z26 = true;
                    }
                    f93.h.B((p69.b) g51.r.C(bfVar, z26, new d68.fx(qVar, (byte) 10)), z25, bfVar, 0, 0);
                    if (i100 != 32) {
                        z27 = false;
                        if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                            z27 = true;
                        }
                    } else {
                        z27 = true;
                    }
                    k56.dl.B((p69.b) g51.r.C(bfVar, z27, new d68.fx(qVar, (byte) 11)), bfVar, 0);
                    h9.j.J(b2Var, (p69.g) g51.r.C(bfVar, bfVar.N(r6Var2), new d54.nt(r6Var2, (byte) 28)), bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1302919742);
                    bfVar.Z(false);
                }
                int i101 = iFT & 112;
                D(f0Var, qVar, bfVar, i101);
                h9.c6 c6VarBS = h9.j.BS(bfVar.Q(d68.cf.B), bfVar);
                p69.g gVar = (p69.g) g51.r.C(bfVar, false, new b61.b(c6VarBS, (byte) 22));
                Object objBV2 = bfVar.BV();
                Object obj2 = objBV2;
                if (objBV2 == bsVar) {
                    k84.dk dkVarB = qVar.N.B(9);
                    bfVar.CQ(dkVarB);
                    obj2 = dkVarB;
                }
                k84.dk dkVar = (k84.dk) obj2;
                p69.b bVar7 = (p69.b) g51.r.C(bfVar, bfVar.L(g1Var) | bfVar.N(r6Var2), new d68.k5((Object) g1Var, (Object) r6Var2, (byte) 25));
                jj jjVar = qVar.V;
                jd jdVarG = jjVar != null ? jjVar.G(i) : null;
                int i102 = iFT & 14;
                int i103 = iFT >> 12;
                bfVar.CD(-634757022);
                h9.c6 c6VarBS2 = h9.j.BS(qVar.J, bfVar);
                jj jjVar2 = qVar.V;
                jd jdVarG2 = jjVar2 != null ? jjVar2.G(i) : null;
                if (jjVar2 == null) {
                    bfVar.CD(695411195);
                    k84.c6 c6VarT = k84.r.T(fcVar.C, true, bVar7, bfVar, 48, 0);
                    boolean zL = bfVar.L(fcVar.C) | bfVar.L(dkVar);
                    Object objBV3 = bfVar.BV();
                    Object obj3 = objBV3;
                    if (zL || objBV3 == bsVar) {
                        mg mgVarC = kh.C(qVar, fcVar.C, dkVar, c6VarT, gVar, new d56.k(c6VarBS2, (byte) 21));
                        bfVar.CQ(mgVarC);
                        obj3 = mgVarC;
                    }
                    mgVar = (mg) obj3;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(695730340);
                    bfVar.Z(false);
                    mgVar = null;
                }
                if (jdVarG2 != null) {
                    bfVar.CD(-116098463);
                    gVarV = k84.r.V(fcVar.C, true, bVar7, bfVar, 48);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(696012315);
                    bfVar.Z(false);
                    gVarV = null;
                }
                i9.d dVarG3 = i9.k.G(730525029, new bp9((Object) qVar, (Object) fcVar, (Object) dkVar, (Object) jdVarG2, (Object) mgVar, gVarV, (Object) gVar, c6VarBS2, (byte) 2), bfVar);
                bfVar.Z(false);
                int i104 = (iFT >> 3) & 14;
                h9.c6 c6VarBS3 = h9.j.BS(qVar, bfVar);
                h9.j.J(fcVar.C, (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS3) | g51.r.D(iFT, 16384), new jr(c6VarBS3, bVar3, b)), bfVar);
                h9.c6 c6VarBS4 = h9.j.BS(bfVar.Q(k61.bm.C), bfVar);
                Integer numValueOf = Integer.valueOf(i);
                d68.bm bmVar = fcVar.C;
                jj jjVar3 = qVar.V;
                boolean zN = bfVar.N(jdVarG) | bfVar.L(g1Var) | g51.r.D(iFT, 131072) | bfVar.L(c6VarBS4) | bfVar.L(bpVar);
                if (i102 != 4) {
                    z10 = false;
                    if ((iFT & 8) != 0 && bfVar.N(fcVar)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                boolean zD = zN | z10 | g51.r.D(iFT, 2304);
                if (i101 != 32) {
                    z11 = false;
                    if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                h9.j.N(numValueOf, bmVar, jjVar3, (p69.j) g51.r.C(bfVar, zD | z11, new k6(jdVarG, g1Var, i, bpVar, fcVar, bVar, bVar2, qVar, c6VarBS4)), bfVar);
                if (bfVar.Q(k61.bm.B) != null) {
                    o80.k.T();
                    return;
                }
                k61.bm.H(bfVar);
                d68.fd fdVar = (d68.fd) bfVar.Q(d68.hf.C);
                if (!((Boolean) bfVar.Q(d68.g3.B)).booleanValue()) {
                    z12 = ((Boolean) c6VarBS4.getValue()).booleanValue();
                }
                h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(g1Var) | bfVar.M(z12) | bfVar.L(null) | bfVar.N(null) | bfVar.N(fdVar), new d38.x((Object) g1Var, z12, (Object) fdVar, (byte) 12)), bfVar);
                if (!z12 || g1Var.S() == null) {
                    bfVar.CD(-1300105438);
                } else {
                    bfVar.CD(1204985833);
                    h9.j.R((p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(g1Var), new j1(0, g1Var, null, "", "3635fd042571", 0, (byte) 5))), bfVar);
                }
                bfVar.Z(false);
                String strS = g1Var.S();
                if (strS == null || z12) {
                    strS = null;
                }
                if (strS == null) {
                    bfVar.CD(-1299997993);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1299997992);
                    bfVar.CD(-1089171904);
                    Context context = (Context) bfVar.Q(m4.bf.C);
                    p69.j jVar2 = (p69.j) g51.r.C(bfVar, bfVar.N(context), new g(context, z28 ? 1 : 0));
                    bfVar.Z(false);
                    k54.bc_ bc_Var = (k54.bc_) bfVar.Q(k54.bd.B);
                    h9.b7 b7Var = g90.fl.B;
                    h9.j.C(b7Var.B((g90.fk) bfVar.Q(b7Var)), i9.k.G(312235394, new js(g1Var, strS, c6VarBS, bc_Var, jVar2), bfVar), bfVar, 48);
                    bfVar.Z(false);
                }
                Object value = g1Var.K3.getValue();
                if (value != null) {
                    bfVar.CD(-1298263015);
                    boolean zN2 = bfVar.N(hnVar) | bfVar.L(g1Var);
                    if (i101 != 32) {
                        z24 = false;
                        if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                            z24 = true;
                        }
                    } else {
                        z24 = true;
                    }
                    h9.j.L(bfVar, value, (p69.j) g51.r.C(bfVar, bfVar.N(value) | z24 | zN2, new d40.l(hnVar, g1Var, qVar, value)));
                    bfVar.Z(false);
                } else if (g1Var.B9() || hnVar.H() != k84.hm.CH) {
                    bfVar.CD(-1297952798);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1298009497);
                    h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.L(g1Var), new d38.b(g1Var, (byte) 21)));
                    bfVar.Z(false);
                }
                Class cls = null;
                if (g1Var.B9()) {
                    bfVar.CD(-1297925797);
                    k84.bk.G(dkVar, (Boolean) g1Var.K2.getValue(), null, null, bfVar, 8, 12);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1297826814);
                    bfVar.Z(false);
                }
                d69.c4 c4VarB = c7Var.B();
                d69.c3 c3Var = c4VarB instanceof d69.c3 ? (d69.c3) c4VarB : null;
                if (c3Var == null || !qVar.K()) {
                    c3Var = null;
                }
                k85.m mVar2 = (k85.m) bfVar.Q(k85.n.B);
                if (mVar2 == null || !f0Var.B8(d69.n.CP)) {
                    bfVar.CD(-1297392318);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1205067556);
                    h9.j.H(mVar2, f0Var, (p69.g) g51.r.C(bfVar, bfVar.L(f0Var) | bfVar.N(mVar2), new hq(mVar2, f0Var, (byte) 3)), bfVar);
                    bfVar.Z(false);
                }
                if (((d69.b8) g1Var.LV.getValue()) == d69.b8.CJ && c3Var == null && !bpVar.C()) {
                    bfVar.CD(1205079112);
                    p69.j jVar3 = (p69.j) bfVar.Q(d68.ct.B);
                    if (jVar3 == null) {
                        bfVar.CD(-1297253191);
                    } else {
                        d2.fn.R(bfVar, 1205079112, 0, jVar3, bfVar);
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1297245502);
                }
                bfVar.Z(false);
                if (bfVar.Q(d68.dd.B) != null) {
                    o80.k.T();
                    return;
                }
                if (c3Var != null || bpVar.C()) {
                    z13 = true;
                } else {
                    z13 = false;
                    if (fdVar != null && (bVar6 = fdVar.C) != null && ((Boolean) bVar6.invoke()).booleanValue()) {
                        z13 = true;
                    }
                }
                h9.c6 c6VarBS5 = h9.j.BS(Boolean.valueOf(z13), bfVar);
                qVar.C(g1Var.K3.getValue(), ((Boolean) c6VarBS5.getValue()).booleanValue(), bfVar, (iFT << 3) & 896);
                if (f0Var.D()) {
                    bfVar.CD(1205096660);
                    boolean zL2 = bfVar.L(f0Var);
                    if (i101 != 32) {
                        z23 = false;
                        if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                            z23 = true;
                        }
                    } else {
                        z23 = true;
                    }
                    h9.j.L(bfVar, f0Var, (p69.j) g51.r.C(bfVar, z23 | zL2, new d69.fp((Object) f0Var, (Object) qVar, (byte) 11)));
                } else {
                    bfVar.CD(-1296597726);
                }
                bfVar.Z(false);
                h9.b7 b7Var2 = k65.b3.F;
                k65.w wVar2 = (k65.w) bfVar.Q(b7Var2);
                Object objBV4 = bfVar.BV();
                Object obj4 = objBV4;
                if (objBV4 == bsVar) {
                    if (g1Var.K3.getValue() != null && wVar2 != null) {
                        z22 = ((Boolean) wVar2.BH.getValue()).booleanValue();
                    }
                    Boolean boolValueOf = Boolean.valueOf(z22);
                    bfVar.CQ(boolValueOf);
                    obj4 = boolValueOf;
                }
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                p69.b bVar8 = (p69.b) g51.r.C(bfVar, bfVar.L(wVar2), new jt(zBooleanValue, wVar2, z32 ? 1 : 0));
                byte b56 = 0;
                if (((Boolean) bVar8.invoke()).booleanValue()) {
                    bfVar.CD(-1296096766);
                } else {
                    bfVar.CD(1205115145);
                    if (i101 != 32) {
                        z21 = false;
                        if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                            z21 = true;
                        }
                    } else {
                        z21 = true;
                    }
                    C(g1Var, (p69.j) ((p70.m) g51.r.C(bfVar, z21, new b70.b5(2, qVar, cls, "", "081870de88e5", b56, (byte) 28))), bfVar, 0);
                }
                bfVar.Z(false);
                rh.B(qVar, bfVar, i104);
                q0.B(qVar, fcVar.C, bfVar, i104);
                if (g1Var.B2() != d69.gk.CJ || wVar2 == null) {
                    bfVar.CD(-1295907294);
                } else {
                    bfVar.CD(1205121102);
                    h9.j.L(bfVar, wVar2, (p69.j) g51.r.C(bfVar, bfVar.L(wVar2), new k0(wVar2, z31 ? 1 : 0)));
                }
                bfVar.Z(false);
                Object obj5 = Boolean.FALSE;
                h9.j.BN(obj5, obj5, (p69.j) g51.r.C(bfVar, bfVar.M(false), new d27.t((byte) 20, 2, z30 ? 1 : 0)), bfVar, 6);
                boolean zB1 = g1Var.B1();
                if (bfVar.Q(d68.t.B) != null) {
                    o80.k.T();
                    return;
                }
                p69.b bVar9 = (p69.b) g51.r.C(bfVar, bfVar.L(g1Var), new d68.ch(g1Var, (byte) 11));
                Object objBV5 = bfVar.BV();
                if (objBV5 == bsVar) {
                    bfVar.CQ(obj5);
                } else {
                    obj5 = objBV5;
                }
                Boolean bool = (Boolean) obj5;
                bool.getClass();
                Boolean boolValueOf2 = Boolean.valueOf(zB1);
                boolean zN3 = bfVar.N(null) | bfVar.M(zB1) | bfVar.L(g1Var) | bfVar.L(bVar9) | bfVar.L(f0Var);
                if (i101 != 32) {
                    z14 = false;
                    if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                        z14 = true;
                    }
                } else {
                    z14 = true;
                }
                h9.c6 c6VarBN = h9.j.BN(bool, boolValueOf2, (p69.j) g51.r.C(bfVar, zN3 | z14, new k7(zB1, bVar9, g1Var, f0Var, qVar)), bfVar, 6);
                p69.l lVar = (p69.l) bfVar.Q(B);
                boolean z33 = zB1 || (b1Var != null && ((Boolean) c6VarBN.getValue()).booleanValue());
                bfVar.CD(-1293668350);
                bfVar.Z(false);
                byte b78 = 1;
                g51.h.B(bfVar, wVar, e4.z.D(j6.c.CF, true));
                d69.fs fsVarR = g1Var.R();
                boolean Z = g1Var.Z();
                boolean zBooleanValue2 = ((Boolean) g1Var.LW.getValue()).booleanValue();
                if (!z33) {
                    z15 = ((Boolean) g1Var.LZ.getValue()).booleanValue();
                }
                k3.b1 b1Var2 = f0Var.B6() ? null : b1Var;
                if (lVar == null || (!z33 && !((Boolean) g1Var.LZ.getValue()).booleanValue())) {
                    lVar = null;
                }
                if (lVar == null) {
                    bfVar.CD(656536815);
                    bfVar.Z(false);
                    dVarG = null;
                } else {
                    bfVar.CD(656536816);
                    dVarG = i9.k.G(1197288759, new d47.d6(lVar, fcVar, (byte) 7), bfVar);
                    bfVar.Z(false);
                }
                if (dVarG == null && (dVarG = g1.D) == null) {
                    dVarG = new i9.d(779753851, new d37.cr((byte) 19), false);
                    g1.D = dVarG;
                }
                if (c3Var != null) {
                    bfVar.CD(656771734);
                    dVarG2 = i9.k.G(1810323294, new jz(c3Var, c7Var, fcVar, j, b56), bfVar);
                    bfVar.Z(false);
                } else if (bpVar.C()) {
                    bfVar.CD(656902523);
                    dVarG2 = i9.k.G(-1378681657, new d54.gm(j, b78), bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(656989911);
                    bfVar.Z(false);
                    dVarG2 = null;
                }
                j6.w wVarS = j6.s.CF;
                d68.bm bmVar2 = fcVar.C;
                boolean zL3 = bfVar.L(g1Var) | bfVar.L(f0Var);
                if (i101 != 32) {
                    z16 = false;
                    if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                        z16 = true;
                    }
                } else {
                    z16 = true;
                }
                p69.j jVar4 = (p69.j) g51.r.C(bfVar, z16 | zL3 | bfVar.L(bpVar), new k1((Object) g1Var, (Object) f0Var, (Object) qVar, (Object) bpVar, (p58.f) null, (byte) 0));
                boolean zL4 = bfVar.L(g1Var);
                if (i101 != 32) {
                    z17 = false;
                    if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                        z17 = true;
                    }
                } else {
                    z17 = true;
                }
                p69.j jVar5 = (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS5) | z17 | zL4 | bfVar.L(c6VarBS4) | bfVar.L(f0Var), new k2(g1Var, qVar, f0Var, c6VarBS5, c6VarBS4, (p58.f) null));
                boolean zL5 = bfVar.L(g1Var) | bfVar.L(wVar2) | bfVar.L(bVar8);
                if (i101 != 32) {
                    z18 = false;
                    if ((iFT & 64) != 0 && bfVar.N(qVar)) {
                        z18 = true;
                    }
                } else {
                    z18 = true;
                }
                p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.L(bpVar) | z18 | zL5 | bfVar.L(f0Var), new k5(wVar2, zBooleanValue, bVar8, g1Var, qVar, bpVar, f0Var));
                bfVar.CD(-1645736981);
                k65.w wVar3 = (k65.w) bfVar.Q(b7Var2);
                if (wVar3 == null) {
                    bfVar.Z(false);
                } else {
                    if (!wVar3.B.B3()) {
                        wVar3 = null;
                    }
                    if (wVar3 != null) {
                        boolean zL6 = bfVar.L(wVar3) | bfVar.L(bmVar2);
                        Object objBV6 = bfVar.BV();
                        Object obj6 = objBV6;
                        if (zL6 || objBV6 == bsVar) {
                            Boolean boolValueOf3 = Boolean.valueOf(wVar3.V == null);
                            bfVar.CQ(boolValueOf3);
                            obj6 = boolValueOf3;
                        }
                        boolean zBooleanValue3 = ((Boolean) obj6).booleanValue();
                        boolean zL7 = bfVar.L(wVar3) | bfVar.L(bmVar2);
                        Object objBV7 = bfVar.BV();
                        byte b88 = 1;
                        Object obj7 = objBV7;
                        if (zL7 || objBV7 == bsVar) {
                            if (zBooleanValue3) {
                                if (wVar3.B.Z() != null) {
                                    z20 = wVar3.B0;
                                } else if (wVar3.B.T() != null) {
                                    z20 = true;
                                    if (wVar3.B.W() == 1) {
                                        z20 = false;
                                    }
                                } else {
                                    z20 = false;
                                }
                                f = z20 ? 1.0f : 0.0f;
                            }
                            d3.g gVarB = d3.h.B(f);
                            bfVar.CQ(gVarB);
                            obj7 = gVarB;
                        }
                        d3.g gVar3 = (d3.g) obj7;
                        h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(wVar3) | bfVar.N(gVar3), new k65.b0(wVar3, gVar3, z29 ? 1 : 0)), bfVar);
                        h9.c6 c6VarBS6 = h9.j.BS(jVar4, bfVar);
                        h9.c6 c6VarBS7 = h9.j.BS(gVar2, bfVar);
                        h9.c6 c6VarBS8 = h9.j.BS(jVar5, bfVar);
                        Object objBV8 = bfVar.BV();
                        Object obj8 = objBV8;
                        if (objBV8 == bsVar) {
                            p90.b8 b8VarB0 = h9.j.B0(bfVar);
                            bfVar.CQ(b8VarB0);
                            obj8 = b8VarB0;
                        }
                        p90.b8 b8Var = (p90.b8) obj8;
                        h9.j.L(bfVar, gVar3, (p69.j) g51.r.C(bfVar, bfVar.L(wVar3) | bfVar.N(gVar3) | bfVar.L(c6VarBS7) | bfVar.M(zBooleanValue3) | bfVar.L(c6VarBS6), new k65.b2(wVar3, gVar3, zBooleanValue3, c6VarBS7, c6VarBS6)));
                        k7.c cVarB0 = k3.k.B0(bfVar);
                        p69.g gVar4 = (p69.g) g51.r.C(bfVar, bfVar.N(b8Var) | bfVar.L(wVar3) | bfVar.N(gVar3) | bfVar.L(c6VarBS8), new c70((Object) b8Var, (Object) wVar3, (Object) gVar3, (Object) c6VarBS8, (byte) 28));
                        j6.w wVarT = m1.x.T(wVarS, (p69.g) g51.r.C(bfVar, bfVar.L(wVar3), new e00.cz(wVar3, (byte) 2)));
                        boolean zL8 = bfVar.L(wVar3) | bfVar.L(gVar4);
                        Object objBV9 = bfVar.BV();
                        Object obj9 = objBV9;
                        if (zL8 || objBV9 == bsVar) {
                            e19.bk bkVar = new e19.bk(wVar3, gVar4, (byte) 15);
                            bfVar.CQ(bkVar);
                            obj9 = bkVar;
                        }
                        j6.w wVarC = l8.bd.C(wVarT, gVar3, (PointerInputEventHandler) obj9);
                        boolean zL9 = bfVar.L(wVar3);
                        Object objBV10 = bfVar.BV();
                        Object obj10 = objBV10;
                        if (zL9 || objBV10 == bsVar) {
                            k65.v vVar = new k65.v(wVar3, b88);
                            bfVar.CQ(vVar);
                            obj10 = vVar;
                        }
                        wVarS = k3.k.S(k0.l.J(l8.bd.C(wVarC, gVar3, (PointerInputEventHandler) obj10), (p69.g) g51.r.C(bfVar, bfVar.L(wVar3) | bfVar.N(gVar3) | bfVar.N(cVarB0), new k39.b6((Object) wVar3, (Object) gVar3, (Object) cVarB0, (byte) 22))), (p69.g) g51.r.C(bfVar, bfVar.N(gVar3) | bfVar.L(wVar3), new k56.h6((Object) gVar3, (Object) wVar3, (byte) 17)));
                        bfVar.Z(false);
                    } else {
                        bfVar.Z(false);
                    }
                }
                m9.F(fsVarR, Z, bVar4, bVar5, i9.k.G(-2070450795, new d44.dl(fcVar, i, bVar8, wVar2, qVar, g1Var, z, hnVar, dVarG3), bfVar), wVarS, dVarG2, z15, b1Var2, zBooleanValue2, dVarG, bfVar, (i103 & 7168) | (i103 & 896) | 24576, 0);
                bfVar.CD(662638483);
                bfVar.Z(false);
                if (wVar2 != null && wVar2.BG) {
                    z19 = g1Var.T() ? false : true;
                }
                F(z19, bfVar, 0);
                bfVar.Z(true);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b100 = 1;
            jVar = new p69.j() { // from class: d71.jq
                @Override // p69.j
                public final Object invoke(Object obj11, Object obj12) {
                    byte b510 = b100;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i105 = i39;
                    int i106 = i24;
                    switch (b510) {
                        case 0:
                            ((Integer) obj12).getClass();
                            int iC2 = h9.j.C2(i106 | 1);
                            int iC3 = h9.j.C2(i105);
                            k9.B(fcVar, qVar, bVar, bVar2, bVar3, i, bVar4, bVar5, j, z, b1Var, wVar, (h9.m) obj11, iC2, iC3);
                            break;
                        default:
                            ((Integer) obj12).getClass();
                            int iC4 = h9.j.C2(i106 | 1);
                            int iC5 = h9.j.C2(i105);
                            k9.B(fcVar, qVar, bVar, bVar2, bVar3, i, bVar4, bVar5, j, z, b1Var, wVar, (h9.m) obj11, iC4, iC5);
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    public static final void C(final d69.g1 g1Var, final p69.j jVar, h9.m mVar, final int i) {
        Boolean bool;
        Object obj;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-722892316);
        int iG7 = g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, g1Var, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            Object value = g1Var.K3.getValue();
            if (value == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: d71.jx
                        @Override // p69.j
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            p69.j jVar2 = jVar;
                            d69.g1 g1Var2 = g1Var;
                            h9.m mVar2 = (h9.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (b44) {
                                case 0:
                                    k9.C(g1Var2, jVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    k9.C(g1Var2, jVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            p69.b bVar = (p69.b) bfVar.Q(d68.cv.B);
            h9.c6 c6VarBS = h9.j.BS(bfVar.Q(k61.bm.C), bfVar);
            boolean zL = bfVar.L(value);
            Object objBV = bfVar.BV();
            if (zL) {
                m3.cf cfVar = new m3.cf();
                bool = Boolean.FALSE;
                if (g1Var.M0.contains(d68.bg.ReadAloudButton)) {
                    bool = null;
                } else {
                    bool = null;
                }
                cfVar.B = bool;
                bfVar.CQ(cfVar);
                obj = cfVar;
            } else {
                obj = objBV;
                if (objBV == h9.l.B) {
                    m3.cf cfVar2 = new m3.cf();
                    bool = Boolean.FALSE;
                    if (g1Var.M0.contains(d68.bg.ReadAloudButton) || g1Var.M0.contains(d68.bg.VoiceCall)) {
                        bool = null;
                    }
                    cfVar2.B = bool;
                    bfVar.CQ(cfVar2);
                    obj = cfVar2;
                }
            }
            m3.cf cfVar3 = (m3.cf) obj;
            h9.j.P(value, bVar, (p69.j) g51.r.C(bfVar, g51.r.D(iG7, 32) | bfVar.L(c6VarBS) | bfVar.L(bVar) | g51.r.D(iG7, 4) | bfVar.N(cfVar3) | bfVar.N(value), new d54.j8(bVar, g1Var, c6VarBS, cfVar3, value, jVar)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: d71.jx
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    p69.j jVar2 = jVar;
                    d69.g1 g1Var2 = g1Var;
                    h9.m mVar2 = (h9.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (b410) {
                        case 0:
                            k9.C(g1Var2, jVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            k9.C(g1Var2, jVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void D(d69.f0 f0Var, q qVar, h9.m mVar, int i) {
        boolean zBD;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1596830351);
        int iH7 = g51.d.H7(bfVar, qVar, i, g51.d.F(bfVar, f0Var, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            Class cls = null;
            if (f0Var.CM && f0Var.V()) {
                bfVar.CD(-1250638750);
                zBD = f89.t.BD(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-115094349);
                bfVar.Z(false);
                zBD = false;
            }
            if (zBD) {
                bfVar.CD(-1250638068);
                z = !((Boolean) bfVar.Q(k61.bm.C)).booleanValue();
                bfVar.Z(false);
            } else {
                bfVar.CD(-115073207);
                bfVar.Z(false);
                z = false;
            }
            if (z) {
                bfVar.CD(-115037521);
                p69.b bVar = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iH7, 4), new j1(0, f0Var, cls, "", "4a0f4a8ced9d", 0, (byte) 6)));
                bfVar.CD(1170950157);
                f07.bv.B("artifact-page-layer", bVar, bfVar, 6);
                bfVar.Z(false);
                h9.j.J(f0Var, (p69.g) g51.r.C(bfVar, g51.r.D(iH7, 4), new h4(f0Var, (byte) 1)), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-114758831);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.bq((Object) f0Var, (Object) qVar, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    public static final void F(boolean z, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1057028201);
        byte b = 3;
        if (g51.d.J9(bfVar, g51.d.G(bfVar, z, i, i))) {
            final k65.w wVar = (k65.w) bfVar.Q(k65.b3.F);
            byte b44 = 2;
            if (wVar == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new d50.d9(z, i, b44);
                    return;
                }
                return;
            }
            h9.c6 c6VarBN = h9.j.BN(Boolean.FALSE, wVar, (p69.j) g51.r.C(bfVar, bfVar.L(wVar), new d37.j7(wVar, (byte) 6)), bfVar, 6);
            boolean zL = bfVar.L(wVar);
            Object objBV = bfVar.BV();
            final byte b56 = 0;
            if (zL || objBV == h9.l.B) {
                objBV = h9.dl.C(new jv(wVar, b56));
                bfVar.CQ(objBV);
            }
            h9.dq dqVar = (h9.dq) objBV;
            if ((((Boolean) c6VarBN.getValue()).booleanValue() || ((Boolean) wVar.B8.getValue()).booleanValue()) && ((Boolean) dqVar.getValue()).booleanValue()) {
                z8 = z ? false : true;
            }
            final byte b78 = 1;
            d2.r.G(196992, 16, d2.c5.J(null, 0.01f, 1), (wVar.S() || wVar.BG || wVar.B9) ? d2.c5.K(d3.h.B7(50, 0, null, 6), 0.0f, 2) : d2.c5.K(null, 0.0f, 3), bfVar, m1.x.P(j6.s.CF, new p69.k() { // from class: d71.jw
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    byte b88 = b78;
                    k65.w wVar2 = wVar;
                    switch (b88) {
                        case 0:
                            h9.m mVar2 = (h9.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                                boolean zS = wVar2.S();
                                j6.w wVarK = j6.s.CF;
                                if (zS || wVar2.BG || (wVar2.B9 && !wVar2.B2)) {
                                    bfVar2.CD(-925594039);
                                } else {
                                    bfVar2.CD(-925593258);
                                    h14.g1 g1Var = h14.g1.B;
                                    wVarK = d5.t.K(wVarK, h14.g1.L(bfVar2), f3.n.B);
                                }
                                bfVar2.Z(false);
                                g51.h.B(bfVar2, n1.x.B(e4.q.B6(wVarK, 12.0f), (p69.g) g51.r.C(bfVar2, false, new fb((byte) 11))), e4.z.D(j6.c.CF, false));
                                h02.m.B(null, null, 0L, false, false, bfVar2, 0, 31);
                                bfVar2.Z(true);
                            } else {
                                bfVar2.C4();
                            }
                            return p51.b2.B;
                        default:
                            o6.b bVar = (o6.b) obj3;
                            m1.d2 d2VarBM = ((m1.c6) obj2).BM(o6.b.C(bVar.B, 0, 0, 0, 0, 10));
                            long j = bVar.B;
                            return ((m1.cc) obj).C7(o6.b.P(j), o6.b.N(j), p52.bb.CF, new d55.kv(bVar, d2VarBM, wVar2, (byte) 18));
                    }
                }
            }), null, i9.k.G(307416385, new p69.k() { // from class: d71.jw
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    byte b88 = b56;
                    k65.w wVar2 = wVar;
                    switch (b88) {
                        case 0:
                            h9.m mVar2 = (h9.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                                boolean zS = wVar2.S();
                                j6.w wVarK = j6.s.CF;
                                if (zS || wVar2.BG || (wVar2.B9 && !wVar2.B2)) {
                                    bfVar2.CD(-925594039);
                                } else {
                                    bfVar2.CD(-925593258);
                                    h14.g1 g1Var = h14.g1.B;
                                    wVarK = d5.t.K(wVarK, h14.g1.L(bfVar2), f3.n.B);
                                }
                                bfVar2.Z(false);
                                g51.h.B(bfVar2, n1.x.B(e4.q.B6(wVarK, 12.0f), (p69.g) g51.r.C(bfVar2, false, new fb((byte) 11))), e4.z.D(j6.c.CF, false));
                                h02.m.B(null, null, 0L, false, false, bfVar2, 0, 31);
                                bfVar2.Z(true);
                            } else {
                                bfVar2.C4();
                            }
                            return p51.b2.B;
                        default:
                            o6.b bVar = (o6.b) obj3;
                            m1.d2 d2VarBM = ((m1.c6) obj2).BM(o6.b.C(bVar.B, 0, 0, 0, 0, 10));
                            long j = bVar.B;
                            return ((m1.cc) obj).C7(o6.b.P(j), o6.b.N(j), p52.bb.CF, new d55.kv(bVar, d2VarBM, wVar2, (byte) 18));
                    }
                }
            }, bfVar), z8);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new d50.d9(z, i, b);
        }
    }
}
