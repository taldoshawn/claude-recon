package d71;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fd {
    public static final /* synthetic */ int B = 0;

    static {
        p52.v.T(new c79.b9("Restricted", c79.bb.CH, "This artifact is shared with specific people only. Don’t share what’s in it more widely."), new c79.b9("External", c79.bb.CG, "This artifact may be shared with people outside your company."));
    }

    public static final void B(c79.b9 b9Var, j6.w wVar, h9.m mVar, int i, int i24) {
        p51.k kVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1545418071);
        int iB5 = g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, b9Var, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            if ((i24 & 2) != 0) {
                wVar = j6.s.CF;
            }
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            int iOrdinal = b9Var.C.ordinal();
            if (iOrdinal != 0) {
                boolean z = b9Var.D;
                if (iOrdinal == 1) {
                    kVar = z ? new p51.k(new k3.b1(xVarB.B.D()), new k3.b1(xVarB.B.BT())) : new p51.k(new k3.b1(xVarB.B.C0()), new k3.b1(xVarB.B.BW()));
                } else if (iOrdinal != 2) {
                    kVar = z ? new p51.k(new k3.b1(xVarB.D7), new k3.b1(xVarB.B.DC())) : new p51.k(new k3.b1(xVarB.B.DL()), new k3.b1(xVarB.B.M()));
                } else {
                    kVar = z ? new p51.k(new k3.b1(xVarB.B.F()), new k3.b1(xVarB.B.C())) : new p51.k(new k3.b1(xVarB.B.D7()), new k3.b1(xVarB.B.CG()));
                }
            } else {
                kVar = b9Var.D ? new p51.k(new k3.b1(xVarB.B.BJ()), new k3.b1(xVarB.B.BL())) : new p51.k(new k3.b1(xVarB.B.B3()), new k3.b1(xVarB.B.BQ()));
            }
            long j = ((k3.b1) kVar.CF).B;
            f04.f1.N(b9Var.B, wVar, null, j93.bh.B5(j, k3.k.N(j, j93.bd.M(j93.b4.B(bfVar)))), ((k3.b1) kVar.CG).B, e4.q.C(6.0f, 0.0f, 2), null, f3.n.B, j93.b4.D(bfVar).W.B.W, 1, 2, false, bfVar, (iB5 & 112) | 1572864, 54, 4236);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b61.d((Object) b9Var, (Object) wVar, i, i24, (byte) 1);
        }
    }

    public static final void C(List list, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1903164828);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, list, i, i))))) {
            if (bVar != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    z = true;
                } while (((c79.b9) it.next()).F == null);
            } else {
                z = false;
                break;
            }
            String strH = H(list, bfVar);
            h03.c1.H(i9.k.G(906694058, new d44.dq(bVar2, bVar, z, strH, list), bfVar), null, null, i9.k.G(2031610781, new d38.fb(strH, list, (byte) 3), bfVar), bfVar, 3078);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f9(list, bVar, bVar2, i, (byte) 0);
        }
    }

    public static final void D(final d68.hb hbVar, final d69.f0 f0Var, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1857152749);
        int iV = g51.d.V(bfVar, f0Var, i, g51.d.F(bfVar, hbVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            if (hbVar.KC == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d71.f7
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        d69.f0 f0Var2 = f0Var;
                        d68.hb hbVar2 = hbVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                fd.D(hbVar2, f0Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                fd.D(hbVar2, f0Var2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                h9.j.P(hbVar, f0Var, (p69.j) g51.r.C(bfVar, g51.r.D(iV, 36), new d69.fp((Object) f0Var, (Object) hbVar, (byte) 6)), bfVar);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d71.f7
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    d69.f0 f0Var2 = f0Var;
                    d68.hb hbVar2 = hbVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            fd.D(hbVar2, f0Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            fd.D(hbVar2, f0Var2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void F(c79.b9 b9Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(768842414);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, b9Var, i, i))) {
            e4.m mVar2 = new e4.m(2.0f, true, new f62.bs((byte) 9));
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B7(e4.dn.B4(sVar, 0.0f, 280.0f, 1), h03.c9.D(bfVar), 6.0f), e4.b5.B(mVar2, j6.c.K1, bfVar, 6));
            String str = b9Var.B;
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.P;
            h18.n.B(str, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar, false, new d68.dn((byte) 29))), j93.b4.B(bfVar).B.DR(), 0, 0, null, bsVar, bfVar, 0, 56);
            String str2 = b9Var.F;
            if (str2 == null) {
                bfVar.CD(606502103);
            } else {
                bfVar.CD(606502104);
                h18.n.B(str2, null, j93.b4.B(bfVar).B.BQ(), 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 58);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(b9Var, i, (byte) 10);
        }
    }

    public static final i9.d G(d69.g1 g1Var, d69.f0 f0Var, b2 b2Var) {
        List listL = f0Var.L();
        if (listL == null) {
            return null;
        }
        if (((ArrayList) listL).isEmpty() || f0Var.B5()) {
            listL = null;
        }
        if (listL != null) {
            return new i9.d(-1309720796, new d37.jf((Object) b2Var, (Object) listL, (Object) g1Var, (Object) f0Var, (byte) 11), true);
        }
        return null;
    }

    public static final String H(List list, h9.m mVar) {
        return g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140207, new Object[]{p52.b2.C9(list, null, null, null, (p69.g) g51.r.C(mVar, false, new fb((byte) 0)), 31)}, mVar);
    }
}
