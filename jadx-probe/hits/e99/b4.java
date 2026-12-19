package e99;

import d54.m0;
import d54.ss;
import d71.mp;
import d72.nr;
import d72.nx;
import d98.bc2;
import d98.cm0;
import d98.cm2;
import d98.d54;
import d98.h4;
import d98.jp;
import d98.mm;
import d98.w4;
import d98.wh;
import d98.wz;
import e52.fs;
import e52.ft;
import e52.fx;
import e52.gk;
import e89.gd;
import e89.k9;
import e89.kb;
import e89.kg;
import e89.kh;
import e89.kk;
import e89.l3;
import e89.lg;
import e89.lh;
import e89.lq;
import e89.px;
import e89.sw;
import e89.x0;
import e89.z3;
import f15.j6;
import java.util.ArrayList;
import java.util.List;
import k51.gg;
import k51.gh;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b4 {
    public static final e4.d3 B = new e4.d3(4.0f, 4.0f, 12.0f, 4.0f);

    public static final void B(cm0 cm0Var, k67.k kVar, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1628932836);
        int iGB = g51.d.GB(bfVar, dVar, i, g51.d.V(bfVar, kVar, i, g51.d.H4(bfVar, cm0Var, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            d54.B(cm0Var, i9.k.G(-1534445956, new b0(kVar, dVar, (byte) 0), bfVar), bfVar, (iGB & 14) | 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e90.bl(cm0Var, kVar, dVar, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX WARN: Code duplicated, block: B:238:0x062a  */
    /* JADX WARN: Code duplicated, block: B:243:0x0638  */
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
    public static final void C(t tVar, bc2 bc2Var, e4.cz czVar, j6.w wVar, j6.w wVar2, h9.m mVar, int i, int i24) {
        boolean z;
        p25.bd bdVarB;
        b76.v vVarBZ;
        f00.f fVarQ;
        kk kkVar;
        Object objBZ;
        f00.f fVarQ2;
        e89.c7 c7Var;
        e89.c4 c4Var;
        e89.c7 c7Var2;
        e89.c4 c4Var2;
        gg ggVar;
        px pxVar;
        h9.cs[] csVarArrS;
        dt dtVar = tVar.B;
        f00.v vVar = dtVar.CF;
        boolean z8 = dtVar.CJ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1260642663);
        int iCN = g51.d.CN(bfVar, wVar2, i, i24, g51.d.C5(bfVar, wVar, i, i24, g51.d.BB(bfVar, czVar, i, g51.d.H7(bfVar, bc2Var, i, g51.d.F(bfVar, tVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            if ((i24 & 16) != 0) {
                wVar2 = j6.s.CF;
            }
            h9.c6 c6VarBS = h9.j.BS(czVar, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(bfVar.Q(m4.cm.H), bfVar);
            if (((iCN & 14) ^ 6) <= 4 || !bfVar.L(tVar)) {
                z = (iCN & 6) == 4;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z || objBV == bsVar) {
                objBV = new bs(tVar, c6VarBS, c6VarBS2);
                bfVar.CQ(objBV);
            }
            bs bsVar2 = (bs) objBV;
            bsVar2.M(bfVar, 0);
            bfVar.C8(296836248, tVar);
            ft ftVarH = fx.H((p69.g) g51.r.C(bfVar, bfVar.L(dtVar), new x(dtVar, (byte) 0)), bfVar);
            bfVar.Z(false);
            g16.b2 b2VarB = g17.b.B(bfVar);
            sw swVarF = vVar.F();
            kh khVar = null;
            if (swVarF == null) {
                bfVar.CD(1981014902);
                bfVar.Z(false);
            } else {
                bfVar.CD(1981014903);
                f00.f fVarQ3 = vVar.Q();
                if (fVarQ3 != null) {
                    e98.b0 b0Var = (e98.b0) fVarQ3;
                    boolean zL = bfVar.L(b0Var.L()) | bfVar.L(swVarF);
                    Object objBV2 = bfVar.BV();
                    if (zL || objBV2 == bsVar) {
                        objBV2 = new kh(swVarF, b0Var.L());
                        bfVar.CQ(objBV2);
                    }
                    khVar = (kh) objBV2;
                }
                bfVar.Z(false);
            }
            boolean zL2 = bfVar.L(b2VarB);
            Object objBV3 = bfVar.BV();
            if (zL2 || objBV3 == bsVar) {
                objBV3 = p51.j.D(new m0(b2VarB, (byte) 24));
                bfVar.CQ(objBV3);
            }
            p51.h hVar = (p51.h) objBV3;
            f00.k kVarB5 = vVar.B5();
            if (kVarB5 == null) {
                bfVar.CD(1981315106);
                bfVar.Z(false);
                bdVarB = null;
            } else {
                bfVar.CD(618102719);
                bdVarB = kVarB5.B(bfVar);
                bfVar.Z(false);
            }
            if (bdVarB == null) {
                bfVar.CD(1981335288);
                Object objBV4 = bfVar.BV();
                if (objBV4 == bsVar) {
                    objBV4 = new h99.f(null, null, null, null);
                    bfVar.CQ(objBV4);
                }
                bdVarB = (h99.f) objBV4;
                bfVar.Z(false);
            } else {
                bfVar.CD(618102161);
                bfVar.Z(false);
            }
            boolean zL3 = bfVar.L(ftVarH) | bfVar.L(bdVarB);
            Object objBV5 = bfVar.BV();
            if (zL3 || objBV5 == bsVar) {
                if (ftVarH != null) {
                    bdVarB = new fs(bdVarB, ftVarH);
                }
                bfVar.CQ(bdVarB);
                objBV5 = bdVarB;
            }
            byte b = 1;
            d79.bs bsVarC1 = nr.C1(khVar, hVar, (p25.bd) objBV5, (p69.g) g51.r.C(bfVar, bfVar.L(dtVar), new x(dtVar, (byte) 1)), bfVar, 0);
            bfVar.CD(-1930759978);
            sw swVarF2 = vVar.F();
            if (swVarF2 == null || (vVarBZ = vVar.BZ()) == null || (fVarQ = vVar.Q()) == null) {
                bfVar.Z(false);
                kkVar = null;
            } else {
                boolean zL4 = bfVar.L(vVarBZ) | bfVar.L(swVarF2);
                Object objBV6 = bfVar.BV();
                if (zL4 || objBV6 == bsVar) {
                    objBV6 = new kk(c6VarBS, new d89.bt((Object) vVarBZ, (Object) swVarF2, (Object) dtVar, (Object) fVarQ, (byte) 12));
                    bfVar.CQ(objBV6);
                }
                kkVar = (kk) objBV6;
                bfVar.Z(false);
            }
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar) {
                objBV7 = h9.j.BH(null);
                bfVar.CQ(objBV7);
            }
            h9.c6 c6Var = (h9.c6) objBV7;
            e98.br brVarJ = vVar.J();
            if (brVarJ == null || z8) {
                brVarJ = null;
            }
            if (brVarJ == null) {
                bfVar.CD(612305328);
            } else {
                bfVar.CD(612305329);
                D(brVarJ, c6Var, bfVar, 48);
            }
            bfVar.Z(false);
            e98.br brVarJ2 = vVar.J();
            z3 z3VarG6 = brVarJ2 != null ? brVarJ2.B.G6() : null;
            byte b44 = 4;
            boolean zJ = bfVar.J(z3VarG6 != null ? z3VarG6.ordinal() : -1) | g51.r.D(iCN, 4);
            Object objBV8 = bfVar.BV();
            if (zJ || objBV8 == bsVar) {
                cb cbVar = tVar.J;
                e98.br brVarJ3 = cbVar.B.B.CF.J();
                objBV8 = brVarJ3 != null ? new f07.br(new c9(cbVar), new c7(cbVar, b), brVarJ3.B.G6(), new br(c6Var, brVarJ3, b44), new e98.bq(brVarJ3, (byte) 4), new c7(cbVar, (byte) 2)) : null;
                bfVar.CQ(objBV8);
            }
            f07.br brVar = (f07.br) objBV8;
            if (brVar == null || !brVar.F()) {
                bfVar.CD(612514331);
            } else {
                bfVar.CD(296852447);
                F(brVar, tVar, bfVar, (iCN << 3) & 112);
            }
            bfVar.Z(false);
            bfVar.CD(150374222);
            sw swVarF3 = vVar.F();
            if (swVarF3 == null) {
                bfVar.CD(147709621);
                x0 x0VarC9 = vVar.C9();
                objBZ = nx.BZ(x0VarC9 != null ? x0VarC9.D() : null, bfVar);
                bfVar.Z(false);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1519256881);
                bfVar.Z(false);
                g16.b2 b2VarB2 = g17.b.B(bfVar);
                boolean zL5 = bfVar.L(b2VarB2);
                Object objBV9 = bfVar.BV();
                if (zL5 || objBV9 == bsVar) {
                    objBV9 = b2VarB2.H(kg.class);
                    bfVar.CQ(objBV9);
                }
                List list = (List) objBV9;
                bfVar.CD(-1777251207);
                if (list.isEmpty()) {
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1458578599);
                    ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                    for (Object obj : list) {
                        bfVar.C8(-541969219, obj);
                        bfVar.CD(-64807736);
                        boolean zB = ((kg) obj).B(swVarF3, bfVar);
                        bfVar.Z(false);
                        bfVar.Z(false);
                        arrayList.add(Boolean.valueOf(zB));
                    }
                    bfVar.Z(false);
                    boolean zL6 = bfVar.L(list) | bfVar.L(arrayList);
                    Object objBV10 = bfVar.BV();
                    Object obj2 = objBV10;
                    if (zL6 || objBV10 == bsVar) {
                        ArrayList arrayList2 = new ArrayList();
                        int i39 = 0;
                        for (Object obj3 : list) {
                            int i100 = i39 + 1;
                            if (i39 < 0) {
                                p52.v.B3();
                                throw null;
                            }
                            if (((Boolean) arrayList.get(i39)).booleanValue()) {
                                arrayList2.add(obj3);
                            }
                            i39 = i100;
                        }
                        bfVar.CQ(arrayList2);
                        obj2 = arrayList2;
                    }
                    list = (List) obj2;
                    bfVar.Z(false);
                }
                g16.b2 b2VarB3 = g17.b.B(bfVar);
                boolean zL7 = bfVar.L(b2VarB3);
                Object objBV11 = bfVar.BV();
                if (zL7 || objBV11 == bsVar) {
                    objBV11 = b2VarB3.H(kb.class);
                    bfVar.CQ(objBV11);
                }
                List list2 = (List) objBV11;
                bfVar.CD(-1777251207);
                if (!list2.isEmpty()) {
                    bfVar.CD(1458578599);
                    ArrayList arrayList3 = new ArrayList(p52.b3.B5(list2, 10));
                    for (Object obj4 : list2) {
                        bfVar.C8(-541969219, obj4);
                        bfVar.CD(1552569224);
                        boolean zB2 = ((kb) obj4).B(swVarF3, bfVar);
                        bfVar.Z(false);
                        bfVar.Z(false);
                        arrayList3.add(Boolean.valueOf(zB2));
                    }
                    bfVar.Z(false);
                    boolean zL8 = bfVar.L(list2) | bfVar.L(arrayList3);
                    Object objBV12 = bfVar.BV();
                    Object obj5 = objBV12;
                    if (zL8 || objBV12 == bsVar) {
                        ArrayList arrayList4 = new ArrayList();
                        int i101 = 0;
                        for (Object obj6 : list2) {
                            int i102 = i101 + 1;
                            if (i101 < 0) {
                                p52.v.B3();
                                throw null;
                            }
                            if (((Boolean) arrayList3.get(i101)).booleanValue()) {
                                arrayList4.add(obj6);
                            }
                            i101 = i102;
                        }
                        bfVar.CQ(arrayList4);
                        obj5 = arrayList4;
                    }
                    list2 = (List) obj5;
                }
                bfVar.Z(false);
                g16.b2 b2VarB4 = g17.b.B(bfVar);
                boolean zL9 = bfVar.L(b2VarB4);
                Object objBV13 = bfVar.BV();
                if (zL9 || objBV13 == bsVar) {
                    objBV13 = b2VarB4.H(l3.class);
                    bfVar.CQ(objBV13);
                }
                List list3 = (List) objBV13;
                bfVar.CD(-1777251207);
                if (!list3.isEmpty()) {
                    bfVar.CD(1458578599);
                    ArrayList arrayList5 = new ArrayList(p52.b3.B5(list3, 10));
                    for (Object obj7 : list3) {
                        bfVar.C8(-541969219, obj7);
                        bfVar.CD(216644818);
                        j6 j6Var = (j6) ((l3) obj7);
                        j6Var.getClass();
                        bfVar.CD(-536518497);
                        boolean zF = j6Var.B.F(swVarF3.B, j6Var.C, bfVar);
                        bfVar.Z(false);
                        bfVar.Z(false);
                        bfVar.Z(false);
                        arrayList5.add(Boolean.valueOf(zF));
                    }
                    bfVar.Z(false);
                    boolean zL10 = bfVar.L(list3) | bfVar.L(arrayList5);
                    Object objBV14 = bfVar.BV();
                    Object obj8 = objBV14;
                    if (zL10 || objBV14 == bsVar) {
                        ArrayList arrayList6 = new ArrayList();
                        int i103 = 0;
                        for (Object obj9 : list3) {
                            int i104 = i103 + 1;
                            if (i103 < 0) {
                                p52.v.B3();
                                throw null;
                            }
                            if (((Boolean) arrayList5.get(i103)).booleanValue()) {
                                arrayList6.add(obj9);
                            }
                            i103 = i104;
                        }
                        bfVar.CQ(arrayList6);
                        obj8 = arrayList6;
                    }
                    list3 = (List) obj8;
                }
                bfVar.Z(false);
                g16.b2 b2VarB5 = g17.b.B(bfVar);
                boolean zL11 = bfVar.L(b2VarB5);
                Object objBV15 = bfVar.BV();
                if (zL11 || objBV15 == bsVar) {
                    objBV15 = b2VarB5.H(k9.class);
                    bfVar.CQ(objBV15);
                }
                List list4 = (List) objBV15;
                bfVar.CD(-1777251207);
                if (list4.isEmpty()) {
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1458578599);
                    ArrayList arrayList7 = new ArrayList(p52.b3.B5(list4, 10));
                    for (Object obj10 : list4) {
                        bfVar.C8(-541969219, obj10);
                        bfVar.CD(1573726439);
                        boolean zB3 = ((k9) obj10).B(swVarF3, bfVar);
                        bfVar.Z(false);
                        bfVar.Z(false);
                        arrayList7.add(Boolean.valueOf(zB3));
                    }
                    bfVar.Z(false);
                    boolean zL12 = bfVar.L(arrayList7) | bfVar.L(list4);
                    Object objBV16 = bfVar.BV();
                    Object obj11 = objBV16;
                    if (zL12 || objBV16 == bsVar) {
                        ArrayList arrayList8 = new ArrayList();
                        int i105 = 0;
                        for (Object obj12 : list4) {
                            int i106 = i105 + 1;
                            if (i105 < 0) {
                                p52.v.B3();
                                throw null;
                            }
                            if (((Boolean) arrayList7.get(i105)).booleanValue()) {
                                arrayList8.add(obj12);
                            }
                            i105 = i106;
                        }
                        bfVar.CQ(arrayList8);
                        obj11 = arrayList8;
                    }
                    list4 = (List) obj11;
                    bfVar.Z(false);
                }
                boolean zIsEmpty = list.isEmpty();
                objBZ = lh.B;
                if ((zIsEmpty && list2.isEmpty() && list3.isEmpty() && list4.isEmpty()) || (fVarQ2 = vVar.Q()) == null) {
                    bfVar.Z(false);
                } else {
                    e98.b0 b0Var2 = (e98.b0) fVarQ2;
                    mm mmVar = b0Var2.CF;
                    lq lqVarL = b0Var2.L();
                    e89.cg cgVarQ4 = mmVar.Q4();
                    w4 w4VarK = b0Var2.K();
                    e89.c5 c5Var = e89.c5.CH;
                    if (w4VarK == null || (c7Var = w4VarK.C0) == null) {
                        c7Var = c5Var;
                    }
                    w4 w4VarK2 = b0Var2.K();
                    e89.c2 c2Var = e89.c2.CH;
                    if (w4VarK2 == null || (c4Var = w4VarK2.C1) == null) {
                        c4Var = c2Var;
                    }
                    boolean zL13 = bfVar.L(c7Var) | bfVar.L(cgVarQ4) | bfVar.L(swVarF3) | bfVar.L(list) | bfVar.L(list2) | bfVar.L(list3) | bfVar.L(list4) | bfVar.L(lqVarL) | bfVar.L(c4Var);
                    Object objBV17 = bfVar.BV();
                    if (zL13 || objBV17 == bsVar) {
                        lq lqVarL2 = b0Var2.L();
                        gd gdVarD = vVar.D();
                        e92.cg cgVar = mmVar.B71;
                        e89.cg cgVarQ5 = mmVar.Q4();
                        w4 w4VarK3 = b0Var2.K();
                        if (w4VarK3 != null) {
                            e89.c7 c7Var3 = w4VarK3.C0;
                            c7Var2 = c7Var3;
                            if (c7Var3 == null) {
                                c7Var2 = c5Var;
                            }
                        } else {
                            c7Var2 = c5Var;
                        }
                        w4 w4VarK4 = b0Var2.K();
                        if (w4VarK4 != null) {
                            e89.c4 c4Var3 = w4VarK4.C1;
                            c4Var2 = c4Var3;
                            if (c4Var3 == null) {
                                c4Var2 = c2Var;
                            }
                        } else {
                            c4Var2 = c2Var;
                        }
                        objBV17 = new lg(swVarF3, list, list2, list3, list4, lqVarL2, gdVarD, cgVar, cgVarQ5, c7Var2, c4Var2, bsVar2);
                        bfVar.CQ(objBV17);
                    }
                    objBZ = (lg) objBV17;
                    bfVar.Z(false);
                }
            }
            d5.cz czVarC = d5.d0.C(bfVar);
            boolean z10 = dtVar.B6() == e52.dw.CH;
            c13.q qVar = new c13.q(7);
            qVar.B(p25.g.D.B((p25.f) bsVarC1.CF));
            qVar.B(d54.B.B((p23.b6) bsVarC1.CH));
            h9.b7 b7Var = gh.B;
            if (vVar.BJ() == null) {
                bfVar.CD(612917299);
                bfVar.Z(false);
                ggVar = null;
            } else {
                bfVar.CD(296866190);
                bfVar.CD(1431509498);
                ggVar = ((e98.bw) bfVar.Q(e98.bz.B)).K5;
                bfVar.Z(false);
                bfVar.Z(false);
            }
            qVar.B(b7Var.B(ggVar));
            qVar.B(f00.w.B.B(Boolean.valueOf(z8)));
            h9.b7 b7Var2 = cm2.B;
            p69.j jVarR = vVar.R();
            if (jVarR == null || z8) {
                jVarR = null;
            }
            if (jVarR == null) {
                bfVar.CD(613077042);
                bfVar.Z(false);
                pxVar = null;
            } else {
                pxVar = (px) ss.G(bfVar, 296871343, 0, jVarR, bfVar);
                bfVar.Z(false);
            }
            qVar.B(b7Var2.B(pxVar));
            h9.b7 b7Var3 = h4.C;
            boolean zD = g51.r.D(iCN, 4);
            Object objBV18 = bfVar.BV();
            if (zD || objBV18 == bsVar) {
                objBV18 = new e86.cs(0, tVar.N, null, "", "1cb0908edd79", 0, (byte) 21);
                bfVar.CQ(objBV18);
            }
            qVar.B(b7Var3.B((p70.m) objBV18));
            if (z10) {
                bfVar.CD(296875482);
                csVarArrS = gk.S(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(296876275);
                bfVar.Z(false);
                csVarArrS = new h9.cs[0];
            }
            qVar.C(csVarArrS);
            ArrayList arrayList9 = qVar.B;
            h9.j.D((h9.cs[]) arrayList9.toArray(new h9.cs[arrayList9.size()]), i9.k.G(-2030324569, new mp(wVar2, czVarC, kkVar, bsVar2, dtVar, brVar, tVar, czVar, objBZ, bsVarC1, ftVarH, z10, c6Var, bc2Var, wVar, (byte) 1), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.bv((Object) tVar, (Object) bc2Var, (Object) czVar, wVar, (Object) wVar2, i, i24, (byte) 15);
        }
    }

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
    public static final void D(e98.br brVar, h9.c6 c6Var, h9.m mVar, int i) {
        e29.bp bpVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1358535500);
        int iV = g51.d.V(bfVar, c6Var, i, g51.d.F(bfVar, brVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            bfVar.CD(296160648);
            jp jpVar = brVar.B.XL;
            if (jpVar == null) {
                bfVar.CD(1059082481);
                bfVar.Z(false);
                bpVar = null;
            } else {
                bfVar.CD(1142542608);
                bpVar = (e29.bp) jpVar.invoke(bfVar, 0);
                bfVar.Z(false);
            }
            bfVar.Z(false);
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iV, 32) | bfVar.N(bpVar), new wz(c6Var, bpVar, (byte) 1)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e41.b3(brVar, c6Var, i, (byte) 27);
        }
    }

    public static final void F(final f07.br brVar, final t tVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        String str;
        Object next;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-51304937);
        int iV = g51.d.V(bfVar, tVar, i, g51.d.F(bfVar, brVar, i, i));
        final byte b = 1;
        if (g51.d.J6(bfVar, iV)) {
            f07.bt btVarK = brVar.K();
            final byte b44 = 0;
            if (btVarK == null || (str = btVarK.B) == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: e99.b2
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            t tVar2 = tVar;
                            f07.br brVar2 = brVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b56) {
                                case 0:
                                    b4.F(brVar2, tVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    b4.F(brVar2, tVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                p78.m mVar2 = new p78.m(p78.t.BX(p78.t.BR(new p52.b0(new p52.bp(tVar.J.B.G.S(), (byte) 0), (byte) 1), new e93.h(str, (byte) 6)), new e94.l((byte) 13)));
                while (true) {
                    next = null;
                    if (!mVar2.hasNext()) {
                        break;
                    }
                    next = mVar2.next();
                    f91.bq bqVar = (f91.bq) next;
                    if (!(bqVar instanceof f91.bp) && !(bqVar instanceof f91.bd)) {
                        f91.b9 b9Var = bqVar instanceof f91.b9 ? (f91.b9) bqVar : null;
                        if (b9Var == null || !f07.b3.BJ(new e55.b9(b9Var.B))) {
                            break;
                        }
                    }
                }
                f91.bk bkVar = next instanceof f91.bk ? (f91.bk) next : null;
                e55.b8 b8Var = bkVar != null ? bkVar.B : null;
                h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iV, 4) | bfVar.L(str) | bfVar.L(b8Var), new e82.l((Object) brVar, str, (Object) b8Var, (byte) 27)), bfVar);
                h9.j.H(brVar, new k32.d5(str), (p69.g) g51.r.C(bfVar, g51.r.D(iV, 4) | bfVar.L(str), new wh(brVar, str, (byte) 2)), bfVar);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jVar = new p69.j() { // from class: e99.b2
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b56 = b;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    t tVar2 = tVar;
                    f07.br brVar2 = brVar;
                    h9.m mVar3 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b56) {
                        case 0:
                            b4.F(brVar2, tVar2, mVar3, h9.j.C2(i24 | 1));
                            break;
                        default:
                            b4.F(brVar2, tVar2, mVar3, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final b3 G(t tVar) {
        return new b3(tVar);
    }
}
