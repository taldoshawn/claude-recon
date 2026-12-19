package e27;

import d2.fs;
import d50.bj;
import d55.js;
import d72.pf;
import d98.b79;
import d98.ch7;
import d98.l6;
import d98.mm;
import d98.q8;
import e00.cv;
import e19.t;
import e4.b2;
import e4.q;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.cs;
import h9.ct;
import j6.s;
import j6.w;
import j77.f6;
import k26.b4;
import k50.v;
import k56.ds;
import k67.g2;
import m4.cm;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final b7 B = new b7(new e22.k((byte) 1), (byte) 1);
    public static final b7 C = new b7(new e22.k((byte) 2), (byte) 0);

    public static final void B(final b2 b2Var, final b79 b79Var, final boolean z, final g2 g2Var, final i9.d dVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(1680779101);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b2Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(b79Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(g2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(dVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            byte b = 0;
            boolean z8 = false;
            if (b4.B9(bfVar)) {
                bfVar.CD(1361631749);
                bfVar.Z(false);
                mm mmVar = b79Var.B;
                g16.b2 b2VarB = g17.b.B(bfVar);
                boolean zL = bfVar.L(mmVar);
                Object objBV = bfVar.BV();
                bs bsVar = h9.l.B;
                Object obj = objBV;
                if (zL || objBV == bsVar) {
                    m mVar2 = new m(new t(mmVar, (byte) 18), new l6(mmVar, (byte) 6), new bj(mmVar, b2VarB, z8 ? 1 : 0, (byte) 9));
                    bfVar.CQ(mVar2);
                    obj = mVar2;
                }
                m mVar3 = (m) obj;
                boolean zL2 = bfVar.L(mmVar) | bfVar.M(false);
                Object objBV2 = bfVar.BV();
                Object obj2 = objBV2;
                if (zL2 || objBV2 == bsVar) {
                    t tVar = new t(mmVar, (byte) 19);
                    v vVar = new v(new k50.l(false, new e19.bf(mmVar, tVar, mVar3, (byte) 5), new c(mVar3, tVar, (byte) 1), new cv(tVar, mVar3, (byte) 10)));
                    bfVar.CQ(vVar);
                    obj2 = vVar;
                }
                v vVar2 = (v) obj2;
                k50.l lVarC = vVar2.C();
                boolean zL3 = bfVar.L(vVar2);
                Object objBV3 = bfVar.BV();
                Object obj3 = objBV3;
                if (zL3 || objBV3 == bsVar) {
                    c cVar = new c(lVarC, mmVar, (byte) 2);
                    bfVar.CQ(cVar);
                    obj3 = cVar;
                }
                p69.b bVar = (p69.b) obj3;
                cs csVarB = B.B(vVar2);
                bfVar.CD(321070909);
                if (!((Boolean) bfVar.Q(ds.B)).booleanValue() || !mmVar.RL() || z) {
                    bVar = null;
                }
                bfVar.Z(false);
                h9.j.D(new cs[]{csVarB, C.B(bVar)}, i9.k.G(1175829533, new q8(dVar, b2Var, (byte) 11), bfVar), bfVar, 48);
                if (mmVar.RL()) {
                    o6.d dVar2 = (o6.d) bfVar.Q(cm.H);
                    boolean zL4 = bfVar.L(dVar2) | ((i24 & 112) == 32);
                    Object objBV4 = bfVar.BV();
                    Object obj4 = objBV4;
                    if (zL4 || objBV4 == bsVar) {
                        c cVar2 = new c(dVar2, b79Var, b);
                        bfVar.CQ(cVar2);
                        obj4 = cVar2;
                    }
                    p69.b bVar2 = (p69.b) obj4;
                    bfVar.CD(-643923420);
                    bfVar.CD(-729339134);
                    String strS = g35.f.S(pf.BS((k34.b) bfVar.Q(k34.c.B)), bfVar);
                    boolean zL5 = bfVar.L(b79Var);
                    Object objBV5 = bfVar.BV();
                    Object obj5 = objBV5;
                    if (zL5 || objBV5 == bsVar) {
                        d45.ct ctVar = new d45.ct(b79Var, (byte) 13);
                        bfVar.CQ(ctVar);
                        obj5 = ctVar;
                    }
                    p69.b bVar3 = (p69.b) obj5;
                    w wVarF = j6.b.F(b2Var.B(s.CF, j6.c.CH), 3.0f);
                    boolean zN = bfVar.N(vVar2);
                    Object objBV6 = bfVar.BV();
                    Object obj6 = objBV6;
                    if (zN || objBV6 == bsVar) {
                        fs fsVar = new fs(vVar2, false, (byte) 26);
                        bfVar.CQ(fsVar);
                        obj6 = fsVar;
                    }
                    p69.g gVar = (p69.g) obj6;
                    boolean zL6 = bfVar.L(mmVar);
                    Object objBV7 = bfVar.BV();
                    Object obj7 = objBV7;
                    if (zL6 || objBV7 == bsVar) {
                        ch7 ch7Var = new ch7(mmVar, (byte) 3);
                        bfVar.CQ(ch7Var);
                        obj7 = ch7Var;
                    }
                    f6.F(vVar2, strS, z, bVar3, wVarF, g2Var, bVar2, gVar, (p69.b) obj7, i9.k.G(1551523600, new js(lVarC, b79Var, mmVar, vVar2, mVar3, (byte) 1), bfVar), bfVar, 805306376, 0);
                    bfVar.Z(false);
                    bfVar.Z(false);
                } else {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 0;
                    jVar = new p69.j() { // from class: e27.b
                        @Override // p69.j
                        public final Object invoke(Object obj8, Object obj9) {
                            byte b56 = b44;
                            p51.b2 b2Var2 = p51.b2.B;
                            int i39 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj9).getClass();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj9).getClass();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC3);
                                    break;
                                default:
                                    ((Integer) obj9).getClass();
                                    int iC4 = h9.j.C2(i39 | 1);
                                    k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC4);
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                }
            } else {
                bfVar.CD(1361616373);
                dVar.invoke(b2Var, bfVar, Integer.valueOf((i24 & 14) | ((i24 >> 9) & 112)));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b56 = 1;
                jVar = new p69.j() { // from class: e27.b
                    @Override // p69.j
                    public final Object invoke(Object obj8, Object obj9) {
                        byte b510 = b56;
                        p51.b2 b2Var2 = p51.b2.B;
                        int i39 = i;
                        switch (b510) {
                            case 0:
                                ((Integer) obj9).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC2);
                                break;
                            case 1:
                                ((Integer) obj9).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC3);
                                break;
                            default:
                                ((Integer) obj9).getClass();
                                int iC4 = h9.j.C2(i39 | 1);
                                k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC4);
                                break;
                        }
                        return b2Var2;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 2;
            jVar = new p69.j() { // from class: e27.b
                @Override // p69.j
                public final Object invoke(Object obj8, Object obj9) {
                    byte b510 = b78;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i39 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj9).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC2);
                            break;
                        case 1:
                            ((Integer) obj9).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC3);
                            break;
                        default:
                            ((Integer) obj9).getClass();
                            int iC4 = h9.j.C2(i39 | 1);
                            k.B(b2Var, b79Var, z, g2Var, dVar, (h9.m) obj8, iC4);
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final w C(w wVar, bf bfVar) {
        v vVar = (v) bfVar.Q(B);
        int iB = 0;
        if (vVar != null) {
            if (!vVar.C().isOpen() || !vVar.D()) {
                vVar = null;
            }
            if (vVar != null) {
                iB = vVar.B();
            }
        }
        return q.BB(wVar, 0.0f, ((o6.d) bfVar.Q(cm.H)).D1(iB), 0.0f, 0.0f, 13);
    }
}
