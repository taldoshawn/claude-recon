package d37;

import f16.ch4;
import f36.sg;
import j18.d15;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k9 {
    public static final j15.g B = new j15.g(true, false);
    public static final long C;

    static {
        p80.h hVar = p80.j.CG;
        C = p80.l.W(1, p80.m.SECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0361  */
    /* JADX WARN: Code duplicated, block: B:108:0x0365  */
    /* JADX WARN: Code duplicated, block: B:111:0x037c A[LOOP:0: B:109:0x0376->B:111:0x037c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x047d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0076  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b5  */
    public static final void B(p69.b bVar, final p69.b bVar2, j63.bb bbVar, g20.b bVar3, j63.l lVar, n nVar, d6 d6Var, g56.b9 b9Var, c68.b1 b1Var, f16.f0 f0Var, j63.k kVar, e81.bk bkVar, e59.h hVar, g74.b0 b0Var, h9.m mVar, int i, int i24) {
        boolean z;
        int i39;
        j62.f fVar;
        boolean z8;
        ArrayList arrayList;
        Iterator it;
        Object obj;
        List list;
        boolean z10;
        List list2;
        c68.b1 b1Var2 = b1Var;
        j63.bb bbVar2 = bbVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1130606629);
        int iH2 = g51.d.H2(bfVar, f0Var, i, 16380, g51.d.HZ(bfVar, b1Var2, i, 16380, g51.d.GV(bfVar, b9Var, i, 16380, g51.d.HR(bfVar, d6Var, i, 16380, g51.d.HN(bfVar, nVar, i, 16380, g51.d.HK(bfVar, lVar, i, 16380, g51.d.C0(bfVar, bVar3, i, 16380, g51.d.HC(bfVar, bbVar2, i, 16380, g51.d.G7(bfVar, bVar2, i, g51.d.G5(bfVar, bVar, i, i))))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | 2;
        }
        if ((i24 & 48) == 0) {
            i100 |= 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= 1024;
        }
        if ((306783379 & iH2) == 306783378) {
            z = (i100 & 1171) != 1170;
        }
        if (bfVar.C1(z, iH2 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                bbVar2 = (j63.bb) g17.b.C(j63.bb.class, bfVar);
                bVar3 = (g20.b) g17.b.C(g20.b.class, bfVar);
                lVar = (j63.l) g17.b.C(j63.l.class, bfVar);
                nVar = (n) g17.b.C(n.class, bfVar);
                d6Var = (d6) g17.b.C(d6.class, bfVar);
                b9Var = (g56.b9) g17.b.C(g56.b9.class, bfVar);
                b1Var2 = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                f0Var = (f16.f0) g17.b.C(f16.f0.class, bfVar);
                i39 = iH2 & (-2147483521);
                kVar = (j63.k) g17.b.C(j63.k.class, bfVar);
                bkVar = (e81.bk) g17.b.C(e81.bk.class, bfVar);
                hVar = (e59.h) g17.b.C(e59.h.class, bfVar);
                b0Var = g74.q.D(bfVar);
            } else {
                bfVar.C4();
                i39 = iH2 & (-2147483521);
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            g74.b0 b0Var2 = b0Var;
            if (objBV == bsVar) {
                objBV = bbVar2.BP(b0Var2);
                bfVar.CQ(objBV);
            }
            final j63.b9 b9Var2 = (j63.b9) objBV;
            boolean zIsEmpty = b9Var2.F.isEmpty();
            p51.b2 b2Var = p51.b2.B;
            byte b = 0;
            if (zIsEmpty || !bbVar2.BP(b0Var2).equals(b9Var2)) {
                bfVar.CD(113791611);
                h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, g51.r.D(i39, 4), new b6(bVar, (byte) 3)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-767396601);
                bfVar.Z(false);
            }
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = j63.z.F(b9Var2.F, new b72.h(lVar, (byte) 16));
                bfVar.CQ(objBV2);
            }
            final List list3 = (List) objBV2;
            int i101 = b9Var2.K == null ? 0 : 3;
            f07.bs.F((p69.g) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1), new k3(b1Var2, i101, (byte) 0)), bfVar);
            boolean zBooleanValue = ((Boolean) bVar3.F.getValue()).booleanValue();
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = Boolean.valueOf(F(nVar, d6Var));
                bfVar.CQ(objBV3);
            }
            boolean zBooleanValue2 = ((Boolean) objBV3).booleanValue();
            j62.f fVar2 = j62.c.CH;
            if (zBooleanValue2) {
                bfVar.CD(-794271081);
                bfVar.CD(-1245791752);
                boolean z11 = !zBooleanValue;
                j15.k kVar2 = (j15.k) g17.b.C(j15.k.class, bfVar);
                ch4 ch4Var = (ch4) g17.b.C(ch4.class, bfVar);
                g66.bg bgVar = (g66.bg) g17.b.C(g66.bg.class, bfVar);
                g56.b9 b9Var3 = (g56.b9) g17.b.C(g56.b9.class, bfVar);
                h80.b1 b1Var3 = (h80.b1) g17.b.C(h80.b1.class, bfVar);
                p69.b bVar4 = (p69.b) g51.r.C(bfVar, bfVar.L(bgVar) | bfVar.L(b9Var3) | bfVar.L(b1Var3), new c09.b3(b9Var3, bgVar, b1Var3, (byte) 5));
                if ((7 & 8) != 0) {
                    z11 = false;
                }
                boolean zL = bfVar.L(kVar2);
                Object objBV4 = bfVar.BV();
                if (zL || objBV4 == bsVar) {
                    objBV4 = h9.j.BH(null);
                    bfVar.CQ(objBV4);
                }
                h9.c6 c6Var = (h9.c6) objBV4;
                h9.j.N(kVar2, ch4Var, Boolean.valueOf(z11), (p69.j) g51.r.C(bfVar, bfVar.M(z11) | bfVar.L(c6Var) | bfVar.L(bVar4) | bfVar.N(ch4Var) | bfVar.N(kVar2), new k8(kVar2, z11, c6Var, bVar4, ch4Var)), bfVar);
                cg cgVar = (cg) c6Var.getValue();
                List list4 = null;
                if (cgVar != null) {
                    if (cgVar.B.isEmpty() && z11 && !cgVar.C) {
                        cgVar = null;
                    }
                    if (cgVar != null) {
                        list4 = cgVar.B;
                    }
                }
                boolean zL2 = bfVar.L(list4);
                Object objBV5 = bfVar.BV();
                if (zL2 || objBV5 == bsVar) {
                    objBV5 = fVar2;
                    if (list4 != null) {
                        objBV5 = new j62.b(list4);
                    }
                    bfVar.CQ(objBV5);
                }
                fVar = (j62.f) objBV5;
                bfVar.Z(false);
                bfVar.Z(false);
            } else {
                bfVar.CD(-794270363);
                bfVar.Z(false);
                fVar = j62.d.CH;
            }
            byte b44 = 1;
            if (zBooleanValue) {
                z8 = false;
            } else {
                z8 = true;
                if (zBooleanValue2) {
                    j62.b bVar5 = fVar instanceof j62.b ? (j62.b) fVar : null;
                    if (bVar5 == null || (list2 = bVar5.B) == null || !list2.isEmpty()) {
                        z8 = false;
                    }
                }
            }
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = Boolean.valueOf(kc.B(zBooleanValue, d6Var, f0Var, nVar));
                bfVar.CQ(objBV6);
            }
            boolean zBooleanValue3 = ((Boolean) objBV6).booleanValue();
            int i102 = kc.D;
            bfVar.CD(1260697189);
            if (zBooleanValue3) {
                bfVar.CD(1509677143);
                f34.kl klVar = (f34.kl) g17.b.C(f34.kl.class, bfVar);
                bfVar.Z(false);
                bfVar.CD(728873986);
                j10.d8 d8Var = (j10.d8) g17.b.C(j10.d8.class, bfVar);
                bfVar.Z(false);
                boolean zL3 = bfVar.L(klVar);
                Object objBV7 = bfVar.BV();
                if (zL3 || objBV7 == bsVar) {
                    objBV7 = h9.j.BH(klVar.B() ? kc.C(klVar, d8Var) : null);
                    bfVar.CQ(objBV7);
                }
                h9.c6 c6Var2 = (h9.c6) objBV7;
                h9.j.L(bfVar, klVar, (p69.j) g51.r.C(bfVar, bfVar.L(klVar) | bfVar.L(c6Var2) | bfVar.N(d8Var), new fh(klVar, c6Var2, d8Var, b44)));
                List list5 = (List) c6Var2.getValue();
                j93.x xVarB = j93.b4.B(bfVar);
                boolean zL4 = bfVar.L(list5) | bfVar.L(xVarB);
                Object objBV8 = bfVar.BV();
                if (zL4) {
                    arrayList = null;
                    if (list5 != null) {
                        arrayList = new ArrayList(p52.b3.B5(list5, 10));
                        it = list5.iterator();
                        while (it.hasNext()) {
                            d15 d15Var = ((f34.k7) it.next()).B;
                            arrayList.add(new j62.b5(d15Var.B, d15Var.C, sg.K(d15Var.B45()), sg.H(d15Var.T, xVarB), d15Var.Q));
                        }
                    }
                    bfVar.CQ(arrayList);
                    obj = arrayList;
                } else {
                    obj = objBV8;
                    if (objBV8 == bsVar) {
                        arrayList = null;
                        if (list5 != null) {
                            arrayList = new ArrayList(p52.b3.B5(list5, 10));
                            it = list5.iterator();
                            while (it.hasNext()) {
                                d15 d15Var2 = ((f34.k7) it.next()).B;
                                arrayList.add(new j62.b5(d15Var2.B, d15Var2.C, sg.K(d15Var2.B45()), sg.H(d15Var2.T, xVarB), d15Var2.Q));
                            }
                        }
                        bfVar.CQ(arrayList);
                        obj = arrayList;
                    }
                }
                list = (List) obj;
                bfVar.Z(false);
            } else {
                bfVar.Z(false);
                list = p52.b9.CF;
            }
            Object objBV9 = bfVar.BV();
            if (objBV9 == bsVar) {
                objBV9 = h9.j.B0(bfVar);
                bfVar.CQ(objBV9);
            }
            final p90.b8 b8Var = (p90.b8) objBV9;
            if (z8) {
                bfVar.CD(113848806);
                h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.N(bbVar2) | bfVar.N(b9Var2), new c67.t(bbVar2, b9Var2, (byte) 1)));
            } else {
                bfVar.CD(-765582233);
            }
            bfVar.Z(false);
            Object objBV10 = bfVar.BV();
            if (objBV10 == bsVar) {
                objBV10 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV10;
            int i103 = i101;
            f07.bs.D(Boolean.valueOf(cfVar.N() > 0), (p69.g) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1), new k4(b1Var2, i103, cfVar, (byte) 0)), bfVar, 0);
            Object objBV11 = bfVar.BV();
            if (objBV11 == bsVar) {
                objBV11 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar2 = (h9.cf) objBV11;
            f07.bv.M((p69.b) g51.r.C(bfVar, false, new jz(cfVar2, b)), (p69.b) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1), new k0(b1Var2, i103, cfVar2, b)), bfVar, 6);
            j63.c0 c0Var = b9Var2.K;
            if (c0Var instanceof j63.c1) {
                String str = ((j63.c1) c0Var).CF;
                e59.h hVar2 = hVar;
                if (!hVar2.T(str)) {
                    z10 = hVar2.BC(str) ? false : true;
                }
            }
            bfVar.CD(113902781);
            Boolean boolValueOf = Boolean.valueOf(b9Var.B3());
            if (b9Var2.K != null) {
                bfVar.CD(1088738657);
                bfVar.Z(false);
                boolValueOf = null;
            } else {
                bfVar.CD(-103425845);
                bfVar.Z(false);
            }
            bfVar.Z(false);
            if (!z8 || !zBooleanValue2) {
                fVar2 = fVar;
            }
            byte b56 = 0;
            p77.b bVar6 = (p70.m) g51.r.C(bfVar, bfVar.N(bkVar), new c38.q(1, bkVar, null, "", "eda55ed6be14", b56, (byte) 5));
            j63.k kVar3 = kVar;
            final j63.k kVar4 = kVar;
            p69.b bVar7 = (p69.b) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1) | g51.r.D(i39, 32) | bfVar.N(list3) | bfVar.N(bbVar2) | bfVar.N(b9Var2) | bfVar.N(b8Var) | bfVar.N(kVar3), new k1((byte) 0, i101, bbVar2, b1Var2, bVar2, list3, b9Var2, b8Var, kVar4));
            final c68.b1 b1Var4 = b1Var2;
            final int i104 = i101;
            final j63.bb bbVar3 = bbVar2;
            final byte b78 = 1;
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1) | g51.r.D(i39, 32) | bfVar.N(list3) | bfVar.N(bbVar2) | bfVar.N(b9Var2) | bfVar.N(b8Var) | bfVar.N(kVar3), new p69.g() { // from class: d37.jw
                @Override // p69.g
                public final Object invoke(Object obj2) {
                    byte b88 = b78;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i105 = i104;
                    c68.b1 b1Var5 = b1Var4;
                    switch (b88) {
                        case 0:
                            k9.D(b1Var5, i105, 6);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c2(((j62.b5) obj2).B));
                            break;
                        case 1:
                            k9.D(b1Var5, i105, 3);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c1(((c84.m) obj2).B));
                            break;
                        default:
                            k9.D(b1Var5, i105, 5);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c3(((j15.h) obj2).B));
                            break;
                    }
                    return b2Var2;
                }
            });
            p69.g gVar2 = (p69.g) bVar6;
            final byte b88 = 2;
            p69.g gVar3 = (p69.g) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1) | g51.r.D(i39, 32) | bfVar.N(list3) | bfVar.N(bbVar2) | bfVar.N(b9Var2) | bfVar.N(b8Var) | bfVar.N(kVar3), new p69.g() { // from class: d37.jw
                @Override // p69.g
                public final Object invoke(Object obj2) {
                    byte b810 = b88;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i105 = i104;
                    c68.b1 b1Var5 = b1Var4;
                    switch (b810) {
                        case 0:
                            k9.D(b1Var5, i105, 6);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c2(((j62.b5) obj2).B));
                            break;
                        case 1:
                            k9.D(b1Var5, i105, 3);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c1(((c84.m) obj2).B));
                            break;
                        default:
                            k9.D(b1Var5, i105, 5);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c3(((j15.h) obj2).B));
                            break;
                    }
                    return b2Var2;
                }
            });
            g56.b9 b9Var4 = b9Var;
            final byte b100 = 0;
            j62.b4.J(list3, c0Var, z10, bVar7, gVar, gVar2, gVar3, (p69.b) g51.r.C(bfVar, bfVar.N(b1Var2) | bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1) | bfVar.N(bbVar2) | bfVar.N(b9Var2), new k2(bbVar2, b9Var2, b1Var2, i101, b56)), boolValueOf, (p69.g) g51.r.C(bfVar, bfVar.N(b9Var4) | bfVar.N(b1Var2), new b7.j(b9Var4, b1Var2, (byte) 11)), fVar2, (p69.g) g51.r.C(bfVar, false, new jv(cfVar, b)), list, (p69.g) g51.r.C(bfVar, bfVar.J(i101 != 0 ? d2.fn.X(i101) : -1) | bfVar.N(b1Var2) | g51.r.D(i39, 32) | bfVar.N(list3) | bfVar.N(bbVar2) | bfVar.N(b9Var2) | bfVar.N(b8Var) | bfVar.N(kVar3), new p69.g() { // from class: d37.jw
                @Override // p69.g
                public final Object invoke(Object obj2) {
                    byte b810 = b100;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i105 = i104;
                    c68.b1 b1Var5 = b1Var4;
                    switch (b810) {
                        case 0:
                            k9.D(b1Var5, i105, 6);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c2(((j62.b5) obj2).B));
                            break;
                        case 1:
                            k9.D(b1Var5, i105, 3);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c1(((c84.m) obj2).B));
                            break;
                        default:
                            k9.D(b1Var5, i105, 5);
                            k9.C(bVar2, list3, bbVar3, b9Var2, b8Var, kVar4, new j63.c3(((j15.h) obj2).B));
                            break;
                    }
                    return b2Var2;
                }
            }), (p69.g) g51.r.C(bfVar, false, new jv(cfVar2, (byte) 1)), zBooleanValue, null, null, null, bfVar, 0, 24624);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jx(bVar, bVar2, bbVar2, bVar3, lVar, nVar, d6Var, b9Var, b1Var2, f0Var, kVar, bkVar, hVar, b0Var, i, i24);
        }
    }

    public static final void C(p69.b bVar, List list, j63.bb bbVar, j63.b9 b9Var, p90.b8 b8Var, j63.k kVar, j63.c0 c0Var) {
        bVar.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof j63.m) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            bbVar.BL(c0Var, b9Var, j63.g.C);
        } else {
            p90.b9.BF(b8Var, null, 0, new k5(bbVar, c0Var, b9Var, kVar, arrayList), 3);
        }
    }

    public static final void D(c68.b1 b1Var, int i, int i24) {
        c68.m.H(b1Var, new c70.bx(i24, i, (byte) 8));
    }

    public static final boolean F(n nVar, d6 d6Var) {
        if (!d6Var.B.C()) {
            return false;
        }
        g21.k kVar = nVar.B;
        k.C.getClass();
        return g21.p.C(kVar, k.D8());
    }
}
