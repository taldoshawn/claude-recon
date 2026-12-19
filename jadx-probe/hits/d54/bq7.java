package d54;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.anthropic.claude.app.ClaudeAppOverlay;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class bq7 {
    public static final d51.c6 B = new d51.c6((byte) 16);

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    public static final void B(final qt qtVar, final l01.bd bdVar, final l04.b6 b6Var, final h9.dq dqVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2034512433);
        int iBT = g51.d.BT(bfVar, dqVar, i, g51.d.HB(bfVar, b6Var, i, g51.d.H7(bfVar, bdVar, i, g51.d.H4(bfVar, qtVar, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            int i24 = iBT & 14;
            if (i24 != 4) {
                z = false;
                if ((iBT & 8) != 0 && bfVar.N(qtVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            int i39 = iBT & 896;
            if (i39 != 256) {
                z8 = false;
                if ((iBT & 512) != 0 && bfVar.N(b6Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z14 = z | z8;
            int i100 = iBT & 112;
            if (i100 != 32) {
                z10 = false;
                if ((iBT & 64) != 0 && bfVar.N(bdVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            h9.j.H(qtVar, bdVar, (p69.g) g51.r.C(bfVar, z10 | z14, new b61.g(bdVar, qtVar, b6Var, (byte) 25)), bfVar);
            fc fcVar = (fc) qtVar;
            if (fcVar.R.J() == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d54.bq0
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i101 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i101 | 1);
                                bq7.B(qtVar, bdVar, b6Var, dqVar, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i101 | 1);
                                bq7.B(qtVar, bdVar, b6Var, dqVar, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                boolean zN = fcVar.N(((l04.cp) dqVar.getValue()).D);
                boolean zF = fcVar.M.F();
                boolean zM = bfVar.M(zF) | bfVar.M(zN);
                if (i24 != 4) {
                    z11 = false;
                    if ((iBT & 8) != 0 && bfVar.N(qtVar)) {
                        z11 = true;
                    }
                } else {
                    z11 = true;
                }
                boolean z15 = zM | z11;
                if (i39 != 256) {
                    z12 = false;
                    if ((iBT & 512) != 0 && bfVar.N(b6Var)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                boolean z16 = z15 | z12;
                if (i100 != 32) {
                    int i101 = iBT & 64;
                    z13 = false;
                    if (i101 != 0 && bfVar.N(bdVar)) {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                }
                h9.j.R((p69.b) g51.r.C(bfVar, z16 | z13, new bq1(zF, zN, qtVar, b6Var, bdVar)), bfVar);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d54.bq0
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i102 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i102 | 1);
                            bq7.B(qtVar, bdVar, b6Var, dqVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i102 | 1);
                            bq7.B(qtVar, bdVar, b6Var, dqVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0206  */
    /* JADX WARN: Code duplicated, block: B:69:0x0231  */
    public static final void C(final l04.b6 b6Var, final p69.b bVar, final j6.w wVar, p69.m mVar, h9.m mVar2, final int i) {
        final p69.m mVar3;
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        Object objBV;
        dt dtVar;
        h0.jh jhVar;
        p69.j jVarT;
        p51.b2 b2Var = p51.b2.B;
        h9.bs bsVar = h9.l.B;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(1829936756);
        int iGH = g51.d.GH(bfVar, mVar, i, 8, g51.d.BN(bfVar, wVar, i, 8, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, b6Var, i, i))));
        if (g51.d.JC(bfVar, iGH)) {
            i9.d dVar = ft.B;
            final i9.d dVar2 = dVar;
            if (dVar == null) {
                i9.d dVar3 = new i9.d(-2036170006, new fs((byte) 0), false);
                ft.B = dVar3;
                dVar2 = dVar3;
            }
            qt qtVar = (qt) bfVar.Q(kb.B);
            if (qtVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d54.bp8
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var2 = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj, iC3);
                                break;
                            case 2:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i24 | 1);
                                bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj, iC4);
                                break;
                            case 3:
                                ((Integer) obj2).getClass();
                                int iC5 = h9.j.C2(i24 | 1);
                                bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj, iC5);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC6 = h9.j.C2(i24 | 1);
                                bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj, iC6);
                                break;
                        }
                        return b2Var2;
                    }
                };
            } else {
                l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
                h9.c6 c6VarV = h9.j.V(b6Var.D, bfVar, 0, 3);
                B(qtVar, bdVar, b6Var, c6VarV, bfVar, (iGH << 6) & 896);
                d2.bh bhVar = (d2.bh) bfVar.Q(k65.c6.C);
                d3.d5 d5VarC = bhVar != null ? bhVar.C() : null;
                p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(d5VarC), new k56.ck(d5VarC, (byte) 12));
                h9.j.H(qtVar, bVar2, (p69.g) g51.r.C(bfVar, bfVar.N(qtVar) | bfVar.L(bVar2), new d51.p(qtVar, bVar2, (byte) 24)), bfVar);
                k51.g gVar = (k51.g) bfVar.Q(k51.h.B);
                if (gVar == null) {
                    bfVar.CD(-372995124);
                    bfVar.Z(false);
                    gVar = null;
                } else {
                    bfVar.CD(-372995123);
                    if (gVar.B.BD()) {
                        bfVar.CD(1455574148);
                        bfVar.Z(false);
                        z = true;
                    } else {
                        bfVar.CD(2125164784);
                        z = !(((l4.c) bfVar.Q(m4.cm.M)).B() == 1);
                        bfVar.Z(false);
                    }
                    if (!z) {
                        gVar = null;
                    }
                    bfVar.Z(false);
                }
                h9.j.N(qtVar, bdVar, gVar, (p69.j) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.N(qtVar), new lw(gVar, qtVar, (byte) 11)), bfVar);
                fc fcVar = (fc) qtVar;
                gb gbVar = fcVar.M;
                if (bdVar.B.getLifecycle().F() == l56.d.CF) {
                    gbVar = null;
                }
                h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
                l07.g gVarJ = fcVar.R.J();
                boolean zL = bfVar.L(bdVar);
                Object objBV2 = bfVar.BV();
                Object obj = objBV2;
                if (zL || objBV2 == bsVar) {
                    gp gpVar = new gp();
                    gpVar.B = false;
                    bfVar.CQ(gpVar);
                    obj = gpVar;
                }
                gp gpVar2 = (gp) obj;
                if (gVarJ != null) {
                    bfVar.CD(-372287982);
                    h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(gpVar2), new gd(gpVar2, (byte) 20)), bfVar);
                    if (k67.bc_.BN(false, bfVar, 1)) {
                        bfVar.CD(-372185682);
                    } else {
                        bfVar.CD(1927655296);
                        h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS), new d51.cn(c6VarBS, (byte) 2)));
                    }
                    bfVar.Z(false);
                    hz hzVarM = fcVar.R.V.M();
                    if (hzVarM instanceof hw) {
                        z8 = true;
                        if (((hw) hzVarM).CG != bdVar) {
                        }
                        d61.n.D((p69.b) g51.r.C(bfVar, bfVar.M(z8), new d47.dh((byte) 0, z8)), bfVar, 0);
                        l07.l lVarF = F(bfVar);
                        objBV = bfVar.BV();
                        if (objBV == bsVar) {
                            objBV = new k56.dm();
                            bfVar.CQ(objBV);
                        }
                        k56.dm dmVar = (k56.dm) objBV;
                        dtVar = fcVar.R;
                        jhVar = dtVar.Z;
                        if (!dtVar.F()) {
                            jhVar = null;
                        }
                        if (!z8) {
                            jhVar = null;
                        }
                        jVarT = fcVar.T();
                        if (!z8) {
                            jVarT = null;
                        }
                        D(jhVar, jVarT, qtVar, lVarF, gbVar, wVar, i9.k.G(1855915874, new d45.c5(z8, lVarF, dmVar, gVarJ, (byte) 1), bfVar), bfVar, ((iGH << 9) & 458752) | 1572864);
                        bfVar.Z(false);
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 != null) {
                            return;
                        }
                        final byte b44 = 3;
                        jVar = new p69.j() { // from class: d54.bp8
                            @Override // p69.j
                            public final Object invoke(Object obj2, Object obj3) {
                                byte b410 = b44;
                                p51.b2 b2Var2 = p51.b2.B;
                                int i24 = i;
                                switch (b410) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int iC2 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC2);
                                        break;
                                    case 1:
                                        ((Integer) obj3).getClass();
                                        int iC3 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC3);
                                        break;
                                    case 2:
                                        ((Integer) obj3).getClass();
                                        int iC4 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC4);
                                        break;
                                    case 3:
                                        ((Integer) obj3).getClass();
                                        int iC5 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC5);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int iC6 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC6);
                                        break;
                                }
                                return b2Var2;
                            }
                        };
                    } else if (!p70.q.H(hzVarM, hx.CH) && !p70.q.H(hzVarM, hv.CH)) {
                        o80.k.X();
                        return;
                    }
                    z8 = false;
                    d61.n.D((p69.b) g51.r.C(bfVar, bfVar.M(z8), new d47.dh((byte) 0, z8)), bfVar, 0);
                    l07.l lVarF2 = F(bfVar);
                    objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = new k56.dm();
                        bfVar.CQ(objBV);
                    }
                    k56.dm dmVar2 = (k56.dm) objBV;
                    dtVar = fcVar.R;
                    jhVar = dtVar.Z;
                    if (!dtVar.F()) {
                        jhVar = null;
                    }
                    if (!z8) {
                        jhVar = null;
                    }
                    jVarT = fcVar.T();
                    if (!z8) {
                        jVarT = null;
                    }
                    D(jhVar, jVarT, qtVar, lVarF2, gbVar, wVar, i9.k.G(1855915874, new d45.c5(z8, lVarF2, dmVar2, gVarJ, (byte) 1), bfVar), bfVar, ((iGH << 9) & 458752) | 1572864);
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 != null) {
                        return;
                    }
                    final byte b410 = 3;
                    jVar = new p69.j() { // from class: d54.bp8
                        @Override // p69.j
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b411 = b410;
                            p51.b2 b2Var2 = p51.b2.B;
                            int i24 = i;
                            switch (b411) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj3).getClass();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC3);
                                    break;
                                case 2:
                                    ((Integer) obj3).getClass();
                                    int iC4 = h9.j.C2(i24 | 1);
                                    bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC4);
                                    break;
                                case 3:
                                    ((Integer) obj3).getClass();
                                    int iC5 = h9.j.C2(i24 | 1);
                                    bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC5);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iC6 = h9.j.C2(i24 | 1);
                                    bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC6);
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                } else {
                    bfVar.CD(-371154002);
                    bfVar.Z(false);
                    if (gpVar2.B) {
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 == null) {
                            return;
                        }
                        final byte b56 = 4;
                        jVar = new p69.j() { // from class: d54.bp8
                            @Override // p69.j
                            public final Object invoke(Object obj2, Object obj3) {
                                byte b411 = b56;
                                p51.b2 b2Var2 = p51.b2.B;
                                int i24 = i;
                                switch (b411) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int iC2 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC2);
                                        break;
                                    case 1:
                                        ((Integer) obj3).getClass();
                                        int iC3 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC3);
                                        break;
                                    case 2:
                                        ((Integer) obj3).getClass();
                                        int iC4 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC4);
                                        break;
                                    case 3:
                                        ((Integer) obj3).getClass();
                                        int iC5 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC5);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int iC6 = h9.j.C2(i24 | 1);
                                        bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC6);
                                        break;
                                }
                                return b2Var2;
                            }
                        };
                    } else {
                        gc gcVarQ = fcVar.Q(((l04.cp) c6VarV.getValue()).D);
                        if (gcVarQ == null) {
                            ctVarB5 = bfVar.B5();
                            if (ctVarB5 == null) {
                                return;
                            }
                            final byte b78 = 1;
                            jVar = new p69.j() { // from class: d54.bp8
                                @Override // p69.j
                                public final Object invoke(Object obj2, Object obj3) {
                                    byte b411 = b78;
                                    p51.b2 b2Var2 = p51.b2.B;
                                    int i24 = i;
                                    switch (b411) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            int iC2 = h9.j.C2(i24 | 1);
                                            bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC2);
                                            break;
                                        case 1:
                                            ((Integer) obj3).getClass();
                                            int iC3 = h9.j.C2(i24 | 1);
                                            bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC3);
                                            break;
                                        case 2:
                                            ((Integer) obj3).getClass();
                                            int iC4 = h9.j.C2(i24 | 1);
                                            bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC4);
                                            break;
                                        case 3:
                                            ((Integer) obj3).getClass();
                                            int iC5 = h9.j.C2(i24 | 1);
                                            bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC5);
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            int iC6 = h9.j.C2(i24 | 1);
                                            bq7.C(b6Var, bVar, wVar, dVar2, (h9.m) obj2, iC6);
                                            break;
                                    }
                                    return b2Var2;
                                }
                            };
                        } else {
                            h9.c6 c6VarBS2 = h9.j.BS(gcVarQ, bfVar);
                            if (k67.bc_.BN(false, bfVar, 1)) {
                                bfVar.CD(-370693714);
                            } else {
                                bfVar.CD(1927703424);
                                h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS), new d51.cn(c6VarBS, (byte) 1)));
                            }
                            bfVar.Z(false);
                            ClaudeAppOverlay.ShellPlacedViewer shellPlacedViewer = gcVarQ.B;
                            l1 l1Var = gcVarQ.C;
                            boolean zL2 = bfVar.L(shellPlacedViewer);
                            Object objBV3 = bfVar.BV();
                            if (zL2 || objBV3 == bsVar) {
                                objBV3 = new d77.d1(true, false, new d37.c9(c6VarBS2, (byte) 24), 30);
                                bfVar.CQ(objBV3);
                            }
                            d77.d1 d1Var = (d77.d1) objBV3;
                            p69.b bVar3 = (p69.b) g51.r.C(bfVar, false, new qb(c6VarBS2, c6VarBS, (byte) 1));
                            k56.dl.C(((Boolean) fcVar.M.L.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS2) | bfVar.L(c6VarBS), new qb(c6VarBS2, c6VarBS, (byte) 3)), bfVar, 0);
                            p69.b bVarBF = k67.bc_.BF(bfVar);
                            boolean z10 = true;
                            if ((iGH & 14) != 4 && ((iGH & 8) == 0 || !bfVar.L(b6Var))) {
                                z10 = false;
                            }
                            p69.b bVar4 = (p69.b) g51.r.C(bfVar, bfVar.L(bVarBF) | z10, new xs(b6Var, bVarBF));
                            dt dtVar2 = fcVar.R;
                            h0.jh jhVar2 = dtVar2.Z;
                            if (!dtVar2.F()) {
                                jhVar2 = null;
                            }
                            D(jhVar2, fcVar.T(), qtVar, F(bfVar), gbVar, wVar.TS(gcVarQ.G.C), i9.k.G(664298909, new bq3(shellPlacedViewer, l1Var, c6VarBS2, c6VarBS, bVar3, c6VarV, dVar2, d1Var, qtVar, bVar4), bfVar), bfVar, 1572864);
                            mVar3 = dVar2;
                        }
                    }
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        mVar3 = mVar;
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b88 = 2;
            jVar = new p69.j() { // from class: d54.bp8
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b411 = b88;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i24 = i;
                    switch (b411) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            bq7.C(b6Var, bVar, wVar, mVar3, (h9.m) obj2, iC2);
                            break;
                        case 1:
                            ((Integer) obj3).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            bq7.C(b6Var, bVar, wVar, mVar3, (h9.m) obj2, iC3);
                            break;
                        case 2:
                            ((Integer) obj3).getClass();
                            int iC4 = h9.j.C2(i24 | 1);
                            bq7.C(b6Var, bVar, wVar, mVar3, (h9.m) obj2, iC4);
                            break;
                        case 3:
                            ((Integer) obj3).getClass();
                            int iC5 = h9.j.C2(i24 | 1);
                            bq7.C(b6Var, bVar, wVar, mVar3, (h9.m) obj2, iC5);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iC6 = h9.j.C2(i24 | 1);
                            bq7.C(b6Var, bVar, wVar, mVar3, (h9.m) obj2, iC6);
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006e  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a3  */
    public static final void D(h0.jh jhVar, p69.j jVar, qt qtVar, l07.l lVar, gb gbVar, j6.w wVar, i9.d dVar, h9.m mVar, int i) {
        boolean z;
        e4.f2 bqVar;
        j6.w wVarC;
        j6.w wVarD;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1392799877);
        int iGQ = g51.d.GQ(bfVar, dVar, i, g51.d.CT(bfVar, wVar, i, g51.d.CB(bfVar, gbVar, i, g51.d.HF(bfVar, lVar, i, g51.d.HB(bfVar, qtVar, i, g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, jhVar, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            boolean zD = g51.r.D(iGQ, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            if (jVar == null) {
                if ((jhVar != null ? jhVar.B() : null) == null) {
                    z = ((Boolean) c6Var.getValue()).booleanValue();
                }
            }
            if (z) {
                bfVar.CD(-1549082749);
                WeakHashMap weakHashMap = e4.f4.B4;
                bqVar = new e4.cl(e4.cx.F(bfVar).R, 32);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1549081603);
                bfVar.Z(false);
                bqVar = new e4.bq(0, 0, 0);
            }
            boolean zD2 = g51.r.D(iGQ, 16384) | bfVar.M(z);
            Object objBV2 = bfVar.BV();
            if (zD2 || objBV2 == bsVar) {
                objBV2 = gbVar != null ? new b7.h(gbVar, !z, (byte) 2) : null;
                bfVar.CQ(objBV2);
            }
            p69.g gVar = (p69.g) objBV2;
            j6.s sVar = j6.s.CF;
            if (gbVar == null || !gbVar.F()) {
                bfVar.CD(-1549062918);
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = qh.CH;
                    bfVar.CQ(objBV3);
                }
                wVarC = l8.bd.C(sVar, p51.b2.B, (PointerInputEventHandler) objBV3);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1549063667);
                bfVar.Z(false);
                wVarC = sVar;
            }
            j6.w wVarF = e4.dn.F(wVar, 1.0f);
            if (gbVar == null) {
                bfVar.CD(-776243024);
                bfVar.Z(false);
                wVarD = null;
            } else {
                bfVar.CD(-1549060751);
                k65.b bVar = gbVar.F;
                if (gbVar.F()) {
                    bfVar.CD(864507877);
                    bfVar.Z(false);
                    wVarD = k0.l.C(sVar, 0.0f);
                } else if (bVar.F()) {
                    bfVar.CD(864509302);
                    wVarD = k65.bm.D(sVar, bVar, bfVar, 6);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(864510660);
                    bfVar.Z(false);
                    wVarD = sVar;
                }
                bfVar.Z(false);
            }
            if (wVarD == null) {
                wVarD = sVar;
            }
            j6.w wVarTS = wVarF.TS(wVarD);
            h14.g1 g1Var = h14.g1.B;
            j6.w wVarB = w4.B(d5.t.K(wVarTS, h14.g1.L(bfVar), k3.k.C).TS(wVarC), bfVar);
            e4.j jVar2 = e4.q.D;
            g51.h.B(bfVar, wVarB, e4.b5.B(jVar2, j6.c.K1, bfVar, 0));
            g51.h.B(bfVar, e4.q.T(e4.dn.H(new e4.cj(1.0f, true), 1.0f), bqVar), e4.z.D(j6.c.CF, false));
            h9.j.C(k65.bh.B.B(gVar), dVar, bfVar, ((iGQ >> 15) & 112) | 8);
            bfVar.Z(true);
            j6.w wVarH = e4.dn.H(sVar, 1.0f);
            if ((iGQ & 896) != 256) {
                z8 = false;
                if ((iGQ & 512) != 0 && bfVar.N(qtVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            j6.w wVarV = m1.x.V(wVarH, (p69.g) g51.r.C(bfVar, z8, new nt(qtVar, (byte) 5)));
            if (jVar != null) {
                bqVar = new e4.bq(0, 0, 0);
            }
            g51.h.B(bfVar, e4.q.BM(wVarV, bqVar), e4.b5.B(jVar2, j6.c.K2, bfVar, 48));
            if (jhVar != null) {
                bfVar.CD(549088425);
                h16.n.B(jhVar, m1.x.V(sVar, (p69.g) g51.r.C(bfVar, bfVar.L(c6Var), new b61.b(c6Var, (byte) 10))), null, null, null, false, bfVar, iGQ & 14, 60);
            } else {
                bfVar.CD(-158043439);
            }
            bfVar.Z(false);
            if (jVar != null) {
                bfVar.CD(549092487);
                h9.j.C(l07.j.C.B(lVar), jVar, bfVar, iGQ & 112);
            } else {
                bfVar.CD(-157919439);
            }
            bfVar.Z(false);
            bfVar.Z(true);
            bfVar.Z(true);
            if (gbVar == null) {
                bfVar.CD(-775462258);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1549035565);
                gbVar.C(bfVar, (iGQ >> 12) & 14);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.bb(jhVar, jVar, qtVar, lVar, gbVar, wVar, dVar, i, (byte) 3);
        }
    }

    public static final l07.l F(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        boolean zBooleanValue = ((Boolean) bfVar.Q(k67.b0.B)).booleanValue();
        p69.b bVar = (p69.b) bfVar.Q(k51.ft.B);
        k67.h hVar = (k67.h) bfVar.Q(k67.j.B);
        boolean zM = bfVar.M(zBooleanValue) | bfVar.L(bVar) | bfVar.L(hVar);
        Object objBV = bfVar.BV();
        if (zM || objBV == h9.l.B) {
            objBV = new bq6(zBooleanValue, bVar, hVar);
            bfVar.CQ(objBV);
        }
        return (l07.l) objBV;
    }
}
