package com.anthropic.claude.code.remote.bottomsheet;

import c70.bp;
import c70.hv;
import c70.kb;
import c70.kl;
import d48.c5;
import d68.gc;
import d98.f0;
import e00.bm;
import e00.fc;
import e58.c1;
import e82.bd;
import f16.bj2;
import f16.c64;
import f16.cn4;
import f16.df4;
import f16.ls;
import f16.p4;
import f16.p6;
import f16.sc;
import f19.bg;
import f19.br;
import f19.c9;
import f19.d1;
import f19.d2;
import f19.d3;
import f19.d4;
import f19.d8;
import f19.db;
import f19.df;
import f19.fk;
import f33.m5;
import f33.nq;
import f34.ff;
import f34.fm;
import f34.fn;
import f34.fp;
import f34.fq;
import f34.fr;
import f36.lf;
import f36.np;
import h0.jh;
import h14.cd;
import h14.gw;
import h14.gz;
import h14.h2;
import h14.h3;
import h14.h8;
import h14.h9;
import h23.cm;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import h9.dl;
import h9.dq;
import i36.bj;
import java.util.Set;
import k51.bk;
import k51.bl;
import k58.f5;
import k58.f6;
import k67.bc_;
import m3.cf;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r {
    /* JADX WARN: Code duplicated, block: B:19:0x009a  */
    public static final void B(final q qVar, final p6 p6Var, final Set set, final p69.g gVar, final p69.k kVar, final p93.p pVar, final p69.b bVar, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-638832566);
        int iGS = g51.d.GS(bfVar, bVar, i, 0, g51.d.HM(bfVar, pVar, i, g51.d.GJ(bfVar, kVar, i, g51.d.GF(bfVar, gVar, i, g51.d.HB(bfVar, set, i, g51.d.V(bfVar, p6Var, i, g51.d.F(bfVar, qVar, i, i)))))));
        if (g51.d.JD(bfVar, iGS)) {
            h9.j.J(qVar, (p69.g) g51.r.C(bfVar, g51.r.D(iGS, 4), new ls(qVar, (byte) 24)), bfVar);
            h3 h3Var = (h3) qVar.L.getValue();
            if ((h3Var == null || h3Var.Q()) && !qVar.M.B()) {
                bfVar.CD(262246385);
                h9.j.L(bfVar, qVar, (p69.j) g51.r.C(bfVar, g51.r.D(iGS, 36), new p4(qVar, p6Var)));
            } else {
                bfVar.CD(-460197672);
            }
            bfVar.Z(false);
            if ((458752 & iGS) != 131072) {
                z = false;
                if ((262144 & iGS) != 0 && bfVar.N(pVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.P(qVar, pVar, (p69.j) g51.r.C(bfVar, g51.r.D(iGS, 4) | z, new cn4((Object) pVar, (Object) qVar, (byte) 13)), bfVar);
            d1 d1VarC = qVar.C();
            p pVar2 = d1VarC instanceof p ? (p) d1VarC : null;
            if (pVar2 == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: f19.d7
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC4 = h9.j.C2(i24 | 1);
                                com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC4);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                boolean zD = g51.r.D(iGS, 4);
                Object objBV = bfVar.BV();
                if (zD || objBV == h9.l.B) {
                    objBV = dl.C(new d2(qVar, (byte) 2));
                    bfVar.CQ(objBV);
                }
                if (((Boolean) ((dq) objBV).getValue()).booleanValue()) {
                    bfVar.CD(-459738376);
                    bfVar.Z(false);
                    bk bkVar = (bk) bfVar.Q(bl.B);
                    p69.k kVar2 = (p69.k) g51.r.C(bfVar, bfVar.N(bkVar) | g51.r.D(iGS, 16384), new sc(bkVar, kVar, (byte) 1));
                    c6 c6VarBS = h9.j.BS(bVar, bfVar);
                    p69.b bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iGS, 4) | bfVar.L(c6VarBS) | bfVar.N(bkVar), new df4(qVar, bkVar, c6VarBS, (byte) 17));
                    bfVar.C8(262299903, pVar2.CG);
                    F(pVar2, qVar, p6Var, set, gVar, kVar2, bVar2, bfVar, (iGS << 3) & 65520);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-459948835);
                    h9.j.L(bfVar, pVar2, (p69.j) g51.r.C(bfVar, g51.r.D(iGS, 4), new d8(qVar, (byte) 0)));
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 1;
                    jVar = new p69.j() { // from class: f19.d7
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            switch (b410) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC4 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC4);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 2;
            jVar = new p69.j() { // from class: f19.d7
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC4 = h9.j.C2(i24 | 1);
                            com.anthropic.claude.code.remote.bottomsheet.r.B(qVar, p6Var, set, gVar, kVar, pVar, bVar, (h9.m) obj, iC4);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0073  */
    public static final void C(h3 h3Var, l08.j jVar, q qVar, d3 d3Var, h9.m mVar, int i) {
        boolean zBD;
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(490809104);
        int iGF = g51.d.GF(bfVar, d3Var, i, g51.d.BB(bfVar, qVar, i, g51.d.H7(bfVar, jVar, i, g51.d.H4(bfVar, h3Var, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            k56.dl.B((p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iGF, 256), new c9(0, qVar, null, "", "faa960077b75", 0, (byte) 6))), bfVar, 0);
            if (((Boolean) bfVar.Q(l07.j.F)).booleanValue()) {
                bfVar.CD(-778844159);
                zBD = f89.t.BD(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1625636084);
                bfVar.Z(false);
                zBD = false;
            }
            if (zBD && !h3Var.P()) {
                z = h3Var.Q() ? false : true;
            }
            boolean z8 = true;
            if ((iGF & 14) != 4 && ((iGF & 8) == 0 || !bfVar.N(h3Var))) {
                z8 = false;
            }
            f93.h.B((p69.b) g51.r.C(bfVar, z8, new br(h3Var, (byte) 2)), z, bfVar, 0, 0);
            k26.b4.F(jVar, null, null, i9.k.G(-2072169324, new gc((Object) d3Var, (Object) qVar, (Object) h3Var, (byte) 17), bfVar), bfVar, ((iGF >> 3) & 14) | 3072, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d4(h3Var, jVar, qVar, d3Var, i, (byte) 0);
        }
    }

    public static final void D(df dfVar, h3 h3Var, l08.j jVar, l07.f fVar, q qVar, m5 m5Var, d3 d3Var, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(83690828);
        int iGQ = g51.d.GQ(bfVar, d3Var, i, g51.d.GM(bfVar, m5Var, i, g51.d.CB(bfVar, qVar, i, g51.d.HF(bfVar, fVar, i, g51.d.HB(bfVar, jVar, i, g51.d.H7(bfVar, h3Var, i, g51.d.F(bfVar, dfVar, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            l39.b bVar = ((l51.b) jVar.CG.getValue()).B;
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h0.ct.B0(bfVar);
            }
            cf cfVar = (cf) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new int[1];
                bfVar.CQ(objBV2);
            }
            int[] iArr = (int[]) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = d37.b5.F(bfVar);
            }
            jh jhVar = (jh) objBV3;
            if (qVar.M.B()) {
                bfVar.CD(-1177475468);
                h9.j.L(bfVar, jhVar, (p69.j) g51.r.C(bfVar, g51.r.D(iGQ, 16384), new e76.x(qVar, jhVar, (byte) 19)));
            } else {
                bfVar.CD(-2141901194);
            }
            bfVar.Z(false);
            l01.b.F(bVar, i9.k.G(1462942410, new f0(bVar, d3Var, cfVar, dfVar, jVar, fVar, h3Var, qVar, m5Var, jhVar, iArr, (byte) 5), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e82.g((byte) 12, i, (Object) dfVar, (Object) h3Var, (Object) jVar, (Object) fVar, (Object) qVar, (Object) m5Var, (Object) d3Var);
        }
    }

    public static final void F(p pVar, q qVar, p6 p6Var, Set set, p69.g gVar, p69.k kVar, p69.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1881764418);
        int iGQ = g51.d.GQ(bfVar, bVar, i, g51.d.GM(bfVar, kVar, i, g51.d.GJ(bfVar, gVar, i, g51.d.HF(bfVar, set, i, g51.d.BB(bfVar, p6Var, i, g51.d.V(bfVar, qVar, i, g51.d.H4(bfVar, pVar, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            df dfVar = pVar.CG;
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            dfVar.V = (p90.b8) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new fk();
                bfVar.CQ(objBV2);
            }
            fk fkVar = (fk) objBV2;
            p69.b bVar2 = (p69.b) bfVar.Q(h8.B);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new np();
                bfVar.CQ(objBV3);
            }
            np npVar = (np) objBV3;
            boolean zBN = bc_.BN(false, bfVar, 1);
            boolean zD = g51.r.D(iGQ, 32);
            Object objBV4 = bfVar.BV();
            if (zD || objBV4 == bsVar) {
                objBV4 = dl.C(new d2(qVar, (byte) 0));
                bfVar.CQ(objBV4);
            }
            boolean zBooleanValue = ((Boolean) ((dq) objBV4).getValue()).booleanValue();
            cm cmVar = qVar.M;
            f5 f5Var = (f5) bfVar.Q(f6.B);
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(iGQ, 32) | bfVar.N(f5Var), new bg(qVar, f5Var, (byte) 6));
            if (!cmVar.B()) {
                bVar3 = null;
            }
            boolean zM = bfVar.M(zBooleanValue);
            Object objBV5 = bfVar.BV();
            if (zM || objBV5 == bsVar) {
                objBV5 = (!zBN || zBooleanValue) ? gz.CF : gz.CG;
                bfVar.CQ(objBV5);
            }
            gz gzVar = (gz) objBV5;
            p69.g gVar2 = (p69.g) g51.r.C(bfVar, false, new f19.ct((byte) 3));
            bg bgVar = new bg(qVar, npVar, (byte) 7);
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = f19.m.CJ;
                bfVar.CQ(objBV6);
            }
            p69.b bVar4 = (p69.b) objBV6;
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar) {
                objBV7 = f19.m.CK;
                bfVar.CQ(objBV7);
            }
            Object objBV8 = bfVar.BV();
            if (objBV8 == bsVar) {
                objBV8 = new f19.m((byte) 5);
                bfVar.CQ(objBV8);
            }
            l08.j jVarBK = k28.b.BK("code.diff_beside.pages", true, null, null, CodeRemoteBottomSheetDestination.Closed.CH, (p69.b) objBV8, bfVar);
            bfVar.CD(-375554523);
            fkVar.B = jVarBK;
            bj.V(jVarBK, (p69.g) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.L(cmVar), new bj2(bVar2, cmVar, (byte) 20)), bfVar, 8, 2);
            bfVar.Z(false);
            h14.b4 b4VarBM = g04.b.BM("code.diff_beside.pages", bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV9 = bfVar.BV();
            if (zN || objBV9 == bsVar) {
                objBV9 = new f16.df(b4VarBM, jVarBK, (byte) 3);
                bfVar.CQ(objBV9);
            }
            p69.b bVar5 = (p69.b) objBV9;
            bfVar.CD(-437761250);
            g04.b.H(jVarBK, "code.diff_beside.pages", bVar5, bfVar, 56);
            bfVar.Z(false);
            Object objBV10 = bfVar.BV();
            if (objBV10 == bsVar) {
                objBV10 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV10;
            Object objBV11 = bfVar.BV();
            if (objBV11 == bsVar) {
                objBV11 = h9.j.BH(null);
                bfVar.CQ(objBV11);
            }
            c6 c6Var = (c6) objBV11;
            boolean zL = bfVar.L(bVar5) | bfVar.L(null);
            Object objBV12 = bfVar.BV();
            if (zL || objBV12 == bsVar) {
                objBV12 = new d37.b8(bVar5, (byte) 18);
                bfVar.CQ(objBV12);
            }
            g04.b.J(c6Var, "code.diff_beside.pages", jVarBK, cfVar, h9.CH, null, gzVar, gVar2, false, bVar4, null, b4VarBM, (p69.b) objBV12, new c1(bVar5, bgVar, (byte) 17), bfVar, 12611126, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV13 = bfVar.BV();
            if (zL2 || objBV13 == bsVar) {
                objBV13 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar5);
                bfVar.CQ(objBV13);
            }
            h3 h3Var = (h3) objBV13;
            h9.j.J(h3Var, (p69.g) g51.r.C(bfVar, bfVar.N(h3Var), new fc(h3Var, (byte) 24)), bfVar);
            h9.j.P(pVar, Integer.valueOf(qVar.J.N()), (p69.j) g51.r.C(bfVar, bfVar.N(h3Var), new bm(h3Var, (byte) 8)), bfVar);
            bd bdVar = new bd((Object) pVar, (Object) h3Var, (Object) npVar, (Object) p6Var, (Object) set, (Object) gVar, (Object) kVar, bVar3, (Object) qVar, (byte) 2);
            db dbVar = db.CH;
            db dbVar2 = dbVar;
            if (!zBooleanValue) {
                dbVar2 = null;
            }
            boolean zBooleanValue2 = ((Boolean) p6Var.VV.getValue()).booleanValue();
            i9.d dVarG = i9.k.G(-1061187515, new c64(p6Var, h3Var, pVar, npVar, qVar, fkVar, zBooleanValue2, dbVar2, bVar, bdVar), bfVar);
            if (zBooleanValue2) {
                bfVar.CD(1736250478);
                Object objBV14 = bfVar.BV();
                if (objBV14 == bsVar) {
                    objBV14 = new cd();
                    bfVar.CQ(objBV14);
                }
                cd cdVar = (cd) objBV14;
                if (cmVar.B() || !(dbVar2 == null || cdVar.B())) {
                    bfVar.CD(1736514536);
                    dVarG.invoke(gw.CG, bfVar, 54);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1736577993);
                    h9.j.C(h8.C.B(cdVar), i9.k.G(-791086173, new c5(dVarG, (byte) 26), bfVar), bfVar, 56);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(1736707945);
                h8.B(dbVar, (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iGQ, 32), new c9(0, qVar, null, "", "faa960077b75", 0, (byte) 11))), null, null, false, dVarG, bfVar, 196614, 28);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e82.g((byte) 11, i, (Object) pVar, (Object) qVar, (Object) p6Var, (Object) set, (Object) gVar, (Object) kVar, (Object) bVar);
        }
    }

    public static final boolean G(p6 p6Var, q qVar, h3 h3Var, kl klVar, lf lfVar) {
        int i;
        hv hvVar;
        nq nqVar = p6Var.B54;
        boolean z = qVar.C() instanceof p;
        if (!z) {
            fr frVarB4 = nqVar.B4();
            if (frVarB4 instanceof fq) {
                i = ((fq) frVarB4).K1;
            } else if (p70.q.H(frVarB4, ff.CH)) {
                i = 1;
                if (nqVar.N()) {
                    i = 3;
                }
            } else {
                if (!p70.q.H(frVarB4, fn.CH) && !p70.q.H(frVarB4, fp.CH) && !(frVarB4 instanceof fm) && frVarB4 != null) {
                    o80.k.X();
                    return false;
                }
                i = 0;
            }
            c68.b1 b1Var = nqVar.G;
            k32.f5 f5Var = (k32.f5) nqVar.H.invoke();
            String str = f5Var != null ? f5Var.B : null;
            if (str == null) {
                str = null;
            }
            kb kbVarS6 = nqVar.J.CG.S6();
            if (i == 0) {
                hvVar = hv.UNSPECIFIED;
            } else {
                int iX = d2.fn.X(i);
                if (iX != 0) {
                    hvVar = iX != 1 ? hv.BRIDGE_LOCAL_DIFF : hv.TOOL_RESULTS;
                } else {
                    hvVar = hv.GITHUB_COMPARE;
                }
            }
            c68.m.H(b1Var, new bp(str, klVar, kbVarS6, hvVar, (byte) 9));
            p6Var.B99.S = klVar;
        }
        nqVar.K(z);
        CodeRemoteBottomSheetDestination.DiffView diffView = new CodeRemoteBottomSheetDestination.DiffView(lfVar);
        if (qVar.F(diffView, false)) {
            return true;
        }
        l08.j jVar = h3Var.B;
        if (((g32.j) h3Var.G()) instanceof CodeRemoteBottomSheetDestination.DiffView) {
            jVar.H(new h2((byte) 2), new d51.q(diffView, (byte) 26));
        } else {
            h3Var.X(diffView);
        }
        return false;
    }

    public static final q H(f19.k kVar, m5 m5Var, p69.b bVar, p69.b bVar2, h9.m mVar) {
        bf bfVar = (bf) mVar;
        c6 c6VarBS = h9.j.BS(bfVar.Q(h8.B), bfVar);
        c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
        c6 c6VarBS3 = h9.j.BS(bVar2, bfVar);
        boolean zL = bfVar.L(m5Var) | bfVar.L(kVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new q(kVar, m5Var, new f19.c1(c6VarBS2, (byte) 2), new f19.c1(c6VarBS, (byte) 3), new f19.c1(c6VarBS3, (byte) 4));
            bfVar.CQ(objBV);
        }
        return (q) objBV;
    }
}
