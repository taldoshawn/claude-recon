package com.anthropic.claude.code.remote.bottomsheet;

import c70.pr;
import c70.pt;
import d55.m7;
import d71.p9;
import f04.fr;
import f16.c98;
import f16.cn4;
import f16.cs1;
import f16.mh;
import f16.p6;
import f16.st;
import f19.bg;
import f19.c0;
import f19.cl;
import f19.d4;
import f19.d8;
import f19.fs;
import f19.gv;
import f19.hv;
import f19.hx;
import f19.hz;
import f19.j0;
import f19.j1;
import f19.j2;
import f19.j3;
import f19.j4;
import f33.c50;
import f33.c51;
import f33.c52;
import f36.bn;
import f36.bp;
import f36.jx;
import f36.nd;
import f36.np;
import f36.pj;
import f36.rh;
import f44.ll;
import h0.jh;
import h14.h8;
import h34.h2;
import h35.c1;
import h35.c2;
import h35.cc;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cj;
import h9.ct;
import i36.bj;
import k51.bk;
import k51.bl;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x {
    public static final void B(p6 p6Var, p69.b bVar, h9.m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1284629002);
        int iG9 = g51.d.G9(bfVar, bVar, i, i24, g51.d.F(bfVar, p6Var, i, i));
        if (g51.d.J6(bfVar, iG9)) {
            if ((i24 & 2) != 0) {
                bVar = null;
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.M(bfVar);
            }
            bk bkVar = (bk) bfVar.Q(bl.B);
            c6 c6VarBS = h9.j.BS(bVar, bfVar);
            h9.j.J(objBV, (p69.g) g51.r.C(bfVar, g51.r.D(iG9, 4) | bfVar.N(objBV) | bfVar.L(c6VarBS) | bfVar.N(bkVar), new c98(p6Var, objBV, bkVar, c6VarBS, (byte) 8)), bfVar);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b61.d((Object) p6Var, (Object) bVar, i, i24, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    public static final void C(c50 c50Var, pj pjVar, cc ccVar, j3 j3Var, pr prVar, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-705526143);
        int iBT = g51.d.BT(bfVar, j3Var, i, g51.d.HB(bfVar, ccVar, i, g51.d.V(bfVar, pjVar, i, g51.d.F(bfVar, c50Var, i, i))));
        if ((i & 24576) == 0) {
            iBT |= bfVar.J(prVar.ordinal()) ? 16384 : 8192;
        }
        int iGM = g51.d.GM(bfVar, bVar, i, iBT);
        if (g51.d.J5(bfVar, iGM)) {
            j10.b bVar2 = c50Var.B;
            bj.D(new CodeRemoteBottomSheetDestination.AttachmentText(bVar2), bVar, bfVar, ((iGM >> 12) & 112) | 8, 0);
            boolean zL = bfVar.L(bVar2);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = new bn();
                bfVar.CQ(objBV);
            }
            bn bnVar = (bn) objBV;
            if ((iGM & 896) != 256) {
                z = false;
                if ((iGM & 512) != 0 && bfVar.L(ccVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV2 = bfVar.BV();
            if (z || objBV2 == bsVar) {
                objBV2 = new f36.bj(ccVar);
                bfVar.CQ(objBV2);
            }
            int i24 = iGM >> 3;
            bp bpVarD6 = rh.D6(c50Var.C, bVar2.getFileName(), ((Boolean) bnVar.B.getValue()).booleanValue() ? pt.NO_PREVIEW : pt.TEXT, prVar, (f36.bj) objBV2, (p69.j) g51.r.C(bfVar, g51.r.D(iGM, 2048), new hv(j3Var, (byte) 1)), null, null, null, null, bfVar, (i24 & 7168) | 32768, 960);
            D(bVar2, pjVar, j3Var, bpVarD6.B, h2.B(bpVarD6.C, bfVar, 0), bpVarD6.D, bpVarD6.F, (p69.g) g51.r.C(bfVar, bfVar.L(bnVar), new f19.b8(bnVar, (byte) 1)), bfVar, (iGM & 112) | (i24 & 896));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fr((byte) 14, i, (Object) c50Var, (Object) pjVar, (Object) ccVar, (Object) j3Var, (Object) prVar, (Object) bVar);
        }
    }

    public static final void D(j10.b bVar, pj pjVar, j3 j3Var, c2 c2Var, p69.b bVar2, c1 c1Var, c1 c1Var2, p69.g gVar, h9.m mVar, int i) {
        h35.b8 b8Var;
        bf bfVar = (bf) mVar;
        bfVar.CG(1207786985);
        int iGT = g51.d.GT(bfVar, gVar, i, g51.d.DB(bfVar, c1Var2, i, g51.d.CT(bfVar, c1Var, i, g51.d.GJ(bfVar, bVar2, i, g51.d.BT(bfVar, c2Var, i, g51.d.BB(bfVar, j3Var, i, g51.d.V(bfVar, pjVar, i, g51.d.G5(bfVar, bVar, i, i))))))));
        if (g51.d.JB(bfVar, iGT)) {
            String fileName = bVar.getFileName();
            nd ndVarB = pjVar.B();
            String strCT = ndVarB != null ? jx.CT(ndVarB) : null;
            if (strCT == null) {
                bfVar.CD(-2053342350);
                bfVar.Z(false);
                b8Var = null;
            } else {
                bfVar.CD(-2053342349);
                b8Var = new h35.b8((p69.b) g51.r.C(bfVar, bfVar.L(strCT), new d52.w(strCT, (byte) 2)), (p69.g) g51.r.C(bfVar, g51.r.D(iGT, 256), new j0(j3Var, (byte) 0)));
                bfVar.Z(false);
            }
            int i24 = iGT << 6;
            J(j3Var, fileName, (p69.b) g51.r.C(bfVar, bfVar.N(bVar) | g51.r.D(iGT, 32), new bg(bVar, pjVar, (byte) 25)), b8Var, new hz(bVar, (byte) 1), c2Var, bVar2, c1Var, i9.k.G(-1071707378, new f13.c2(c1Var2, bVar2, bVar, gVar, pjVar, c2Var, (byte) 3), bfVar), bfVar, ((iGT >> 6) & 14) | 100663296 | (458752 & i24) | (3670016 & i24) | (i24 & 29360128), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new m7(bVar, pjVar, j3Var, c2Var, bVar2, c1Var, c1Var2, gVar, i);
        }
    }

    public static final void F(c51 c51Var, nd ndVar, pj pjVar, j3 j3Var, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-424522307);
        if (g51.d.JC(bfVar, g51.d.BT(bfVar, j3Var, i, g51.d.BB(bfVar, pjVar, i, g51.d.V(bfVar, ndVar, i, g51.d.F(bfVar, c51Var, i, i)))))) {
            j77.cc.D(false, i9.k.G(1223931688, new f19.q((Object) c51Var, (Object) j3Var, (Object) ndVar, (Object) pjVar, (byte) 6), bfVar), bfVar, 48, 1);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d4(c51Var, ndVar, pjVar, j3Var, i, (byte) 6);
        }
    }

    public static final void G(c51 c51Var, pj pjVar, j3 j3Var, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1964009286);
        int iBB = g51.d.BB(bfVar, j3Var, i, g51.d.V(bfVar, pjVar, i, g51.d.F(bfVar, c51Var, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            int i24 = iBB << 3;
            F(c51Var, (nd) f07.bb.CP(c51Var.B, c51Var.C, bfVar, 0).getValue(), pjVar, j3Var, bfVar, (i24 & 7168) | (iBB & 14) | (i24 & 896));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c0(c51Var, pjVar, j3Var, i, (byte) 10);
        }
    }

    public static final void H(p6 p6Var, p69.b bVar, h9.m mVar, int i) {
        ct ctVarB5;
        f16.d dVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1249499749);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, p6Var, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            b01.c cVar = p6Var.B83;
            if (p6Var.ZB()) {
                bfVar.CD(634969447);
            } else {
                bfVar.CD(1821594421);
                h9.j.L(bfVar, p6Var, (p69.j) g51.r.C(bfVar, g51.r.D(iG7, 4), new cn4(p6Var, (byte) 16)));
            }
            byte b = 0;
            bfVar.Z(false);
            c52 c52VarB7 = cVar.B7();
            if (c52VarB7 == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    dVar = new f16.d(p6Var, bVar, i, (byte) 8);
                }
            } else {
                mh mhVar = (mh) p6Var.B79.getValue();
                if (mhVar == null) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    } else {
                        dVar = new f16.d(p6Var, bVar, i, (byte) 9);
                    }
                } else if (p6Var.WQ()) {
                    bfVar.CD(635232327);
                    bfVar.Z(false);
                    c6 c6VarBS = h9.j.BS(bfVar.Q(h8.B), bfVar);
                    boolean z = ((p69.b) c6VarBS.getValue()).invoke() != null;
                    if (!(c52VarB7 instanceof c51) || z || p70.q.H((c52) ((cj) cVar.CK).getValue(), c52VarB7)) {
                        bfVar.CD(635798759);
                        bfVar.Z(false);
                        if (z) {
                            bfVar.CD(636013031);
                        } else {
                            bfVar.CD(1821630813);
                            B(p6Var, null, bfVar, iG7 & 14, 2);
                        }
                        bfVar.Z(false);
                        bfVar.C8(1821638873, c52VarB7);
                        Object objBV = bfVar.BV();
                        bs bsVar = h9.l.B;
                        if (objBV == bsVar) {
                            objBV = new np();
                            bfVar.CQ(objBV);
                        }
                        np npVar = (np) objBV;
                        boolean zBD3 = p6Var.BD3();
                        Object objBV2 = bfVar.BV();
                        if (objBV2 == bsVar) {
                            objBV2 = d37.b5.F(bfVar);
                        }
                        jh jhVar = (jh) objBV2;
                        if (p6Var.ZB()) {
                            bfVar.CD(1821647666);
                            h9.j.L(bfVar, jhVar, (p69.j) g51.r.C(bfVar, g51.r.D(iG7, 4), new j2(p6Var, jhVar, b)));
                        } else {
                            bfVar.CD(636617159);
                        }
                        bfVar.Z(false);
                        int i24 = 1;
                        Class cls = null;
                        int i39 = 0;
                        ll.W(null, null, i9.k.G(-1153443312, new st(c52VarB7, p6Var, cVar, mhVar, new j3(new h35.bn(new h35.bg(c52VarB7.D(), c52VarB7.getId()), new h35.g(j4.CH, null, null), null, (p69.g) ((p70.m) g51.r.C(bfVar, g51.r.D(iG7, 4), new cl(i24, p6Var, cls, "", "f5efb5bcbb1e", i39, (byte) 9))), null, 116), jhVar, (p69.b) g51.r.C(bfVar, bfVar.L(cVar) | bfVar.L(c52VarB7), new gv(cVar, c52VarB7, npVar, (byte) 3)), (p69.b) g51.r.C(bfVar, bfVar.L(cVar) | bfVar.L(c52VarB7), new hx(cVar, c52VarB7, (byte) 1)), (p69.g) ((p70.m) g51.r.C(bfVar, g51.r.D(iG7, 4), new cl(i24, p6Var, cls, "", "236b3584e754", i39, (byte) 10))), i9.k.G(-400088164, new f19.q((Object) p6Var, c6VarBS, (Object) cVar, (Object) bVar, (byte) 7), bfVar), i9.k.G(-1440380003, new cs1(c52VarB7, cVar, (byte) 14), bfVar), npVar, zBD3), (byte) 10), bfVar), bfVar, 384);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(635728606);
                        h9.j.L(bfVar, c52VarB7, (p69.j) g51.r.C(bfVar, bfVar.L(cVar) | bfVar.L(c52VarB7), new j1(cVar, c52VarB7, b)));
                        bfVar.Z(false);
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 == null) {
                            return;
                        } else {
                            dVar = new f16.d(p6Var, bVar, i, (byte) 11);
                        }
                    }
                } else {
                    bfVar.CD(635110280);
                    h9.j.L(bfVar, c52VarB7, (p69.j) g51.r.C(bfVar, bfVar.L(cVar), new d8(cVar, (byte) 1)));
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    } else {
                        dVar = new f16.d(p6Var, bVar, i, (byte) 10);
                    }
                }
            }
            ctVarB5.F = dVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            dVar = new f16.d(p6Var, bVar, i, (byte) 7);
            ctVarB5.F = dVar;
        }
    }

    public static final void J(j3 j3Var, String str, p69.b bVar, h35.b8 b8Var, p69.j jVar, c2 c2Var, p69.b bVar2, c1 c1Var, i9.d dVar, h9.m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1362820112);
        int iGX = g51.d.GX(bfVar, dVar, i, g51.d.F4(bfVar, c1Var, i, i24, g51.d.GS(bfVar, bVar2, i, i24, g51.d.D5(bfVar, c2Var, i, i24, g51.d.GJ(bfVar, jVar, i, g51.d.BT(bfVar, b8Var, i, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, j3Var, i, i)))))))));
        if (g51.d.J7(bfVar, iGX)) {
            if ((i24 & 32) != 0) {
                c2Var = null;
            }
            if ((i24 & 64) != 0) {
                bVar2 = null;
            }
            if ((i24 & 128) != 0) {
                c1Var = null;
            }
            int i39 = iGX << 9;
            c2 c2Var2 = c2Var;
            p69.b bVar3 = bVar2;
            c1 c1Var2 = c1Var;
            h35.b7.F(str, j3Var.B, bVar, j3Var.D, j3Var.C, null, null, b8Var, c2Var2, bVar3, c1Var2, j3Var.K.B(), j3Var.F, false, null, jVar, false, null, i9.k.G(-2049409218, new fs(j3Var, dVar, (byte) 9), bfVar), bfVar, ((iGX >> 3) & 14) | (iGX & 896) | ((iGX << 12) & 29360128) | (234881024 & i39) | (i39 & 1879048192), ((iGX >> 21) & 14) | 100663296 | ((iGX << 3) & 458752), 221280);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p9(j3Var, str, bVar, b8Var, jVar, c2Var, bVar2, c1Var, dVar, i, i24);
        }
    }
}
