package com.anthropic.claude.app.onboarding;

import c67.p;
import c67.t;
import c68.b1;
import d37.fn;
import d50.bq;
import d50.dq;
import d50.dt;
import d51.b4;
import d51.bd;
import d51.br;
import d51.bx;
import d51.cc;
import d51.cj;
import d51.cm;
import d51.cn;
import d51.cp;
import d51.cq;
import d51.cz;
import f07.bs;
import g16.b2;
import g51.r;
import h9.b0;
import h9.bf;
import h9.c6;
import h9.ct;
import j6.w;
import java.util.Set;
import org.chromium.net.R;
import p70.b8;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    /* JADX WARN: Code duplicated, block: B:37:0x015b  */
    public static final void B(final p69.b bVar, final p pVar, final w wVar, final p69.g gVar, final p69.g gVar2, final cz czVar, final boolean z, final p69.b bVar2, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(-403921577);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        if ((i & 48) == 0) {
            iG5 |= bfVar.J(pVar.ordinal()) ? 32 : 16;
        }
        byte b = 0;
        int iGW = g51.d.GW(bfVar, bVar2, i, 0, g51.d.DN(bfVar, z, i, 0, g51.d.HP(bfVar, czVar, i, 0, g51.d.GL(bfVar, gVar2, i, 0, g51.d.HH(bfVar, gVar, i, 0, g51.d.BN(bfVar, wVar, i, 0, iG5))))));
        if (g51.d.JB(bfVar, iGW)) {
            int i24 = iGW >> 3;
            b0 b0Var = g17.b.B;
            b2 b2Var = (b2) bfVar.Q(b0Var);
            boolean z10 = true;
            if ((((i24 & 14) ^ 6) <= 4 || !bfVar.J(pVar.ordinal())) && (i24 & 6) != 4) {
                z10 = false;
            }
            f fVar = (f) l01.b.Q(b8.B(f.class), l01.b.L(b8.B(f.class)), null, (p69.g) r.C(bfVar, bfVar.N(b2Var) | z10, new d51.p(pVar, b2Var, (byte) 1)), bfVar, 4);
            h9.j.L(bfVar, fVar, (p69.j) r.C(bfVar, bfVar.N(fVar), new bd(fVar, (byte) 0)));
            l58.n nVarD = ((l01.bd) bfVar.Q(l01.bf.B)).B.D();
            h9.j.H(fVar, nVarD, (p69.g) r.C(bfVar, bfVar.N(fVar) | bfVar.N(nVarD), new d51.p(fVar, nVarD, (byte) 2)), bfVar);
            boolean zL = bfVar.L(fVar);
            Object objBV = bfVar.BV();
            p51.b2 b2Var2 = p51.b2.B;
            if (zL || objBV == h9.l.B) {
                if (z) {
                    fVar.LX = true;
                    fVar.LN.setValue(Boolean.TRUE);
                    fVar.M0 = true;
                    fVar.LS = true;
                }
                bfVar.CQ(b2Var2);
            }
            p69.j jVar2 = (p69.j) r.C(bfVar, bfVar.N(fVar), new b4(fVar, (byte) 6));
            int i39 = f.MC;
            h9.j.L(bfVar, fVar, jVar2);
            c6 c6VarBS = h9.j.BS(bVar2, bfVar);
            if (z && ((Boolean) fVar.M2.getValue()).booleanValue()) {
                bfVar.CD(-1621528564);
                h9.j.L(bfVar, b2Var2, (p69.j) r.C(bfVar, bfVar.L(c6VarBS), new cn(c6VarBS, (byte) 0)));
            } else {
                bfVar.CD(1272273003);
            }
            bfVar.Z(false);
            boolean zN = bfVar.N(fVar);
            if ((iGW & 458752) != 131072) {
                z8 = false;
                if ((262144 & iGW) != 0 && bfVar.N(czVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            h9.j.R((p69.b) r.C(bfVar, z8 | zN, new bq(fVar, czVar, (byte) 6)), bfVar);
            c6 c6VarBS2 = h9.j.BS(gVar2, bfVar);
            i3.b.K(fVar.KC, (p69.j) r.C(bfVar, bfVar.L(c6VarBS2), new cp(c6VarBS2, null, (byte) 0)), bfVar, 0);
            int i100 = ((iGW >> 15) & 112) | 8;
            b2 b2Var3 = (b2) bfVar.Q(b0Var);
            boolean zN2 = bfVar.N(b2Var3) | bfVar.N(fVar);
            boolean z11 = true;
            if ((((i100 & 112) ^ 48) <= 32 || !bfVar.M(z)) && (i100 & 48) != 32) {
                z11 = false;
            }
            b bVar3 = (b) l01.b.Q(b8.B(b.class), l01.b.L(b8.B(b.class)), null, (p69.g) r.C(bfVar, z11 | zN2, new d03.b0(b2Var3, fVar, z, (byte) 3)), bfVar, 4);
            if (!z || ((Boolean) fVar.M4.getValue()).booleanValue()) {
                bfVar.CD(1272781899);
                bfVar.Z(false);
                Set set = b.K5;
                C(bVar, fVar, bVar3, gVar, !z, wVar, bfVar, (iGW & 14) | 64 | (iGW & 7168) | ((iGW << 9) & 458752));
            } else {
                bfVar.CD(1272702136);
                io.sentry.config.b.R(i9.k.G(1074185199, new cj(wVar, b), bfVar), bfVar, 6);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar = new p69.j() { // from class: d51.ck
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b56 = b44;
                        p51.b2 b2Var4 = p51.b2.B;
                        int i101 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i101 | 1);
                                com.anthropic.claude.app.onboarding.n.B(bVar, pVar, wVar, gVar, gVar2, czVar, z, bVar2, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i101 | 1);
                                com.anthropic.claude.app.onboarding.n.B(bVar, pVar, wVar, gVar, gVar2, czVar, z, bVar2, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var4;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar = new p69.j() { // from class: d51.ck
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var4 = p51.b2.B;
                    int i101 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i101 | 1);
                            com.anthropic.claude.app.onboarding.n.B(bVar, pVar, wVar, gVar, gVar2, czVar, z, bVar2, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i101 | 1);
                            com.anthropic.claude.app.onboarding.n.B(bVar, pVar, wVar, gVar, gVar2, czVar, z, bVar2, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var4;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0  */
    public static final void C(final p69.b bVar, final f fVar, final b bVar2, final p69.g gVar, final boolean z, final w wVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z8;
        c6 c6VarBS;
        boolean z10;
        bf bfVar = (bf) mVar;
        bfVar.CG(1156578541);
        byte b = 0;
        int iD5 = g51.d.D5(bfVar, wVar, i, 0, g51.d.CC(bfVar, z, i, g51.d.HF(bfVar, gVar, i, g51.d.HB(bfVar, bVar2, i, g51.d.H7(bfVar, fVar, i, g51.d.G5(bfVar, bVar, i, i))))));
        if (g51.d.J5(bfVar, iD5)) {
            b1 b1Var = (b1) g17.b.C(b1.class, bfVar);
            l01.b.D((p69.g) r.C(bfVar, bfVar.N(b1Var), new cq(b1Var, (byte) 0)), bfVar, 0);
            boolean zN = bfVar.N(b1Var);
            int i24 = iD5 & 112;
            if (i24 != 32) {
                z8 = false;
                if ((iD5 & 64) != 0 && bfVar.N(fVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            byte b44 = 1;
            bs.F((p69.g) r.C(bfVar, z8 | zN, new dq(b1Var, fVar, b44)), bfVar);
            if (gVar == null) {
                bfVar.CD(1404191188);
                bfVar.Z(false);
                c6VarBS = null;
            } else {
                bfVar.CD(1404191189);
                c6VarBS = h9.j.BS(gVar, bfVar);
                bfVar.Z(false);
            }
            if (bVar2.B().isEmpty()) {
                bfVar.CD(1404277679);
                if (i24 != 32) {
                    z10 = false;
                    if ((iD5 & 64) != 0 && bfVar.N(fVar)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                h9.j.L(bfVar, p51.b2.B, (p69.j) r.C(bfVar, r.D(iD5, 4) | z10, new t(fVar, bVar, (byte) 15)));
                if (fVar.M0) {
                    bfVar.CD(-924519728);
                    io.sentry.config.b.R(i9.k.G(-361372495, new fn(fVar, bVar, wVar, b44), bfVar), bfVar, 6);
                } else {
                    bfVar.CD(1404785397);
                }
                bfVar.Z(false);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b56 = 0;
                jVar = new p69.j() { // from class: d51.cl
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b78 = b56;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b78) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.app.onboarding.n.C(bVar, fVar, bVar2, gVar, z, wVar, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.app.onboarding.n.C(bVar, fVar, bVar2, gVar, z, wVar, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(1404806229);
                bfVar.Z(false);
                io.sentry.config.b.R(i9.k.G(-1538462489, new cm(bVar2, fVar, bVar, wVar, z, c6VarBS, b), bfVar), bfVar, 6);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 1;
            jVar = new p69.j() { // from class: d51.cl
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b710 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b710) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.app.onboarding.n.C(bVar, fVar, bVar2, gVar, z, wVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.app.onboarding.n.C(bVar, fVar, bVar2, gVar, z, wVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(w wVar, boolean z, p69.b bVar, h9.m mVar, int i) {
        ct ctVarB5;
        dt dtVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(27899153);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            if (z) {
                bfVar.CD(-2079839599);
                bfVar.Z(false);
                h11.b1.C(wVar, null, null, null, null, null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(-809506153, new br(bVar, (byte) 1), bfVar), bfVar, (iBB >> 6) & 14, 3072, 8190);
            } else {
                bfVar.CD(-2079880922);
                F(wVar, bfVar, (iBB >> 6) & 14);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    dtVar = new dt(z, bVar, wVar, i, (byte) 1);
                }
            }
            ctVarB5.F = dtVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            dtVar = new dt(z, bVar, wVar, i, (byte) 2);
            ctVarB5.F = dtVar;
        }
    }

    public static final void F(w wVar, h9.m mVar, int i) {
        bf bfVar;
        bf bfVar2 = (bf) mVar;
        bfVar2.CG(1582146439);
        int iF = g51.d.F(bfVar2, wVar, i, i);
        if (g51.d.J9(bfVar2, iF)) {
            bfVar = bfVar2;
            h11.b1.C(wVar, null, null, null, null, null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(1474084621, new bx(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e2, bfVar2), (byte) 1), bfVar2), bfVar, iF & 14, 3072, 8190);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cc(wVar, i, (byte) 0);
        }
    }
}
