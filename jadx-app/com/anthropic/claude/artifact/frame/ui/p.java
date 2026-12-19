package com.anthropic.claude.artifact.frame.ui;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d2.bb;
import d37.b5;
import d37.b6;
import d37.bg;
import d37.db;
import d37.jf;
import d38.gf;
import d45.c5;
import d45.cq;
import d51.bq;
import d54.z7;
import d55.g0;
import d55.h2;
import d55.hz;
import d55.jz;
import d62.v;
import d64.b3;
import d64.bk;
import d64.c7;
import d64.cv;
import d64.df;
import d64.dm;
import d64.dx;
import d64.f1;
import d64.f9;
import d65.b4;
import d68.k5;
import d68.kq;
import d69.f0;
import d69.fl;
import d69.fq;
import d69.g1;
import d71.d6;
import d71.dd;
import d71.dg;
import d71.dh;
import d71.dj;
import d71.dk;
import d71.dn;
import d71.dp;
import d71.dr;
import d71.ds;
import d71.dv;
import d71.dw;
import d71.dz;
import d71.nn;
import d71.nt;
import d71.nv;
import d89.cn;
import e4.z;
import g51.r;
import h14.cx;
import h14.d2;
import h14.d9;
import h14.dq;
import h14.fw;
import h14.fx;
import h14.fz;
import h14.g6;
import h14.gk;
import h14.gz;
import h14.h3;
import h14.h8;
import h14.h9;
import h14.hj;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cf;
import h9.cj;
import h9.ct;
import i36.bj;
import j6.s;
import j6.w;
import k32.t;
import k56.dl;
import k61.bm;
import k67.bc_;
import l8.bd;
import m4.cm;
import n1.x;
import org.chromium.net.R;
import p51.b2;
import p70.b8;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    public static final void B(fq fqVar, final df dfVar, g1 g1Var, final q qVar, l07.h hVar, h9.m mVar, int i) {
        boolean z;
        p69.b bVar;
        boolean z8;
        fz fzVarJ;
        bf bfVar = (bf) mVar;
        bfVar.CG(-622970299);
        int iHJ = g51.d.HJ(bfVar, hVar, i, g51.d.GF(bfVar, qVar, i, g51.d.BB(bfVar, g1Var, i, g51.d.H7(bfVar, dfVar, i, g51.d.F(bfVar, fqVar, i, i)))));
        if (g51.d.J8(bfVar, iHJ)) {
            dm dmVar = fqVar.B1;
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                ArtifactCommentsDestination artifactCommentsDestination = qVar.CG;
                if (qVar.CF != dfVar) {
                    artifactCommentsDestination = null;
                }
                if (artifactCommentsDestination == null) {
                    artifactCommentsDestination = ArtifactCommentsDestination.ArtifactComments.CH;
                }
                objBV = h9.j.BH(artifactCommentsDestination);
                if (qVar.CF == dfVar) {
                    qVar.CH = true;
                }
                bfVar.CQ(objBV);
            }
            final c6 c6Var = (c6) objBV;
            boolean zN = bfVar.N(qVar);
            int i24 = iHJ & 112;
            if (i24 != 32) {
                z = false;
                if ((iHJ & 64) != 0 && bfVar.N(dfVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.R((p69.b) r.C(bfVar, z | zN, new p69.b() { // from class: com.anthropic.claude.artifact.frame.ui.b
                @Override // p69.b
                public final Object invoke() {
                    ArtifactCommentsDestination artifactCommentsDestination2 = (ArtifactCommentsDestination) c6Var.getValue();
                    q qVar2 = qVar;
                    df dfVar2 = qVar2.CF;
                    df dfVar3 = dfVar;
                    if (dfVar2 != dfVar3) {
                        qVar2.CH = false;
                    }
                    qVar2.CF = dfVar3;
                    if (artifactCommentsDestination2.equals(ArtifactCommentsDestination.ArtifactComments.CH)) {
                        artifactCommentsDestination2 = null;
                    }
                    qVar2.CG = artifactCommentsDestination2;
                    return b2.B;
                }
            }), bfVar);
            h9.j.J(fqVar, (p69.g) r.C(bfVar, r.D(iHJ, 4), new fl(fqVar, (byte) 1)), bfVar);
            h9.j.L(bfVar, dmVar, (p69.j) r.C(bfVar, bfVar.L(dmVar), new dp(dmVar, (byte) 0)));
            p69.b bVar2 = (p69.b) r.C(bfVar, false, new d56.k(c6Var, (byte) 23));
            ArtifactCommentsDestination artifactCommentsDestination2 = (ArtifactCommentsDestination) c6Var.getValue();
            ArtifactCommentsDestination.ArtifactCommentDraft artifactCommentDraft = artifactCommentsDestination2 instanceof ArtifactCommentsDestination.ArtifactCommentDraft ? (ArtifactCommentsDestination.ArtifactCommentDraft) artifactCommentsDestination2 : null;
            bk bkVar = artifactCommentDraft != null ? artifactCommentDraft.B : null;
            if (bkVar == null) {
                bfVar.CD(-353748546);
                bfVar.Z(false);
                bVar = null;
            } else {
                bfVar.CD(-353748545);
                bVar = (p69.b) r.C(bfVar, bfVar.L(bkVar) | bfVar.L(dmVar), new d67.l(bkVar, dmVar, bVar2, (byte) 14));
                bfVar.Z(false);
            }
            boolean zD = r.D(iHJ, 4);
            if (i24 != 32) {
                z8 = false;
                if ((iHJ & 64) != 0 && bfVar.N(dfVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            p69.b bVar3 = (p69.b) r.C(bfVar, z8 | zD, new dd(fqVar, dfVar, (byte) 1));
            p69.g gVar = (p69.g) r.C(bfVar, bfVar.L(dmVar), new h2(dmVar, c6Var, (byte) 23));
            bj.D((ArtifactCommentsDestination) c6Var.getValue(), null, bfVar, 0, 2);
            h9.j.L(bfVar, (ArtifactCommentsDestination) c6Var.getValue(), (p69.j) r.C(bfVar, bfVar.N(qVar) | bfVar.L(bkVar) | r.D(iHJ, 4), new c76.f(qVar, bkVar, fqVar, (byte) 6)));
            if (bkVar == null) {
                bfVar.CD(-353178735);
                bfVar.Z(false);
                fzVarJ = null;
            } else {
                bfVar.CD(-353178734);
                bfVar.C8(1505246448, bkVar);
                p69.b bVar4 = bVar;
                if (bVar == null) {
                    bVar4 = bVar2;
                }
                fzVarJ = J(bkVar, fqVar, bVar4, (p69.b) r.C(bfVar, false, new db((byte) 26)), bfVar, ((iHJ << 3) & 112) | 3072);
                bfVar.Z(false);
                bfVar.Z(false);
            }
            if (fzVarJ instanceof fx) {
                bfVar.CD(-1673955959);
                h9.j.L(bfVar, b2.B, (p69.j) r.C(bfVar, false, new b6(bVar2, (byte) 17)));
            } else {
                bfVar.CD(-352992579);
            }
            bfVar.Z(false);
            d9 d9VarK = fzVarJ instanceof d9 ? (d9) fzVarJ : null;
            if (d9VarK == null) {
                bfVar.CD(-1673948626);
                p69.b bVar5 = (p69.b) r.C(bfVar, false, new b4((byte) 26));
                t tVar = (t) dfVar.C.getValue();
                d9VarK = K(fqVar, g1Var, gVar, bVar5, tVar != null ? tVar.B : null, bfVar, 0);
            } else {
                bfVar.CD(-1673949866);
            }
            bfVar.Z(false);
            c6 c6VarBS = h9.j.BS(d9VarK, bfVar);
            b7 b7Var = h8.B;
            boolean z10 = true;
            if ((57344 & iHJ) != 16384 && ((iHJ & 32768) == 0 || !bfVar.L(hVar))) {
                z10 = false;
            }
            h9.j.C(b7Var.B((p69.b) r.C(bfVar, z10, new dx(hVar, (byte) 7))), i9.k.G(404860293, new cq((Object) bVar3, (Object) bVar, (Object) c6VarBS, (Object) fqVar, (Object) dfVar, (Object) c6Var, (byte) 5), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d(i, fqVar, dfVar, g1Var, qVar, hVar, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x015f  */
    public static final void C(final fq fqVar, df dfVar, final g1 g1Var, final q qVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(-232531348);
        int iGF = g51.d.GF(bfVar, qVar, i, g51.d.BB(bfVar, g1Var, i, g51.d.H7(bfVar, dfVar, i, g51.d.F(bfVar, fqVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            final dm dmVar = fqVar.B1;
            h9 h9Var = dfVar.B ? h9.CG : h9.CF;
            dd ddVar = new dd(fqVar, dfVar, (byte) 2);
            String strL = l01.b.L(b8.B(ArtifactCommentsDestination.class));
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = dr.CG;
                bfVar.CQ(objBV);
            }
            p69.g gVar = (p69.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = ds.CG;
                bfVar.CQ(objBV2);
            }
            p69.b bVar = (p69.b) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h.CF;
                bfVar.CQ(objBV3);
            }
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new ds((byte) 4);
                bfVar.CQ(objBV4);
            }
            l08.j jVarBK = k28.b.BK(strL, true, null, null, ArtifactCommentsDestination.Dismissed.CH, (p69.b) objBV4, bfVar);
            bfVar.CD(735788514);
            bj.F(jVarBK, null, bfVar, 8, 2);
            bfVar.Z(false);
            h14.b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV5 = bfVar.BV();
            if (zN || objBV5 == bsVar) {
                objBV5 = new j(b4VarBM, jVarBK);
                bfVar.CQ(objBV5);
            }
            p69.b bVar2 = (p69.b) objBV5;
            bfVar.CD(-437761250);
            g04.b.H(jVarBK, strL, bVar2, bfVar, 8);
            bfVar.Z(false);
            Object objBV6 = bfVar.BV();
            if (objBV6 == bsVar) {
                objBV6 = h0.ct.M(0, bfVar);
            }
            cf cfVar = (cf) objBV6;
            Object objBV7 = bfVar.BV();
            if (objBV7 == bsVar) {
                objBV7 = h9.j.BH(null);
                bfVar.CQ(objBV7);
            }
            c6 c6Var = (c6) objBV7;
            boolean zL = bfVar.L(null) | bfVar.L(bVar2);
            Object objBV8 = bfVar.BV();
            if (zL || objBV8 == bsVar) {
                objBV8 = new d37.b8(bVar2, (byte) 1);
                bfVar.CQ(objBV8);
            }
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9Var, null, gz.CG, gVar, false, bVar, null, b4VarBM, (p69.b) objBV8, new gf(bVar2, ddVar, (byte) 4), bfVar, 3590, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV9 = bfVar.BV();
            if (zL2 || objBV9 == bsVar) {
                objBV9 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar2);
                bfVar.CQ(objBV9);
            }
            final h3 h3Var = (h3) objBV9;
            boolean zN2 = bfVar.N(h3Var) | bfVar.N(qVar);
            if ((iGF & 112) != 32) {
                z = false;
                if ((iGF & 64) != 0 && bfVar.N(dfVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            h9.j.L(bfVar, b2.B, (p69.j) r.C(bfVar, r.D(iGF, 4) | z | zN2, new n(h3Var, qVar, dfVar, fqVar)));
            h9.j.L(bfVar, dmVar, (p69.j) r.C(bfVar, bfVar.L(dmVar), new dp(dmVar, (byte) 1)));
            dq.G(h3Var, j6.b.B(s.CF, new f53.k((byte) 29)), null, false, p70.q.H(h3Var.G(), ArtifactCommentsDestination.ArtifactComments.CH), 0.0f, null, null, null, null, false, new p69.k() { // from class: com.anthropic.claude.artifact.frame.ui.g
                /* JADX WARN: Code duplicated, block: B:8:0x002a  */
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean z8;
                    Object objJ;
                    final ArtifactCommentsDestination artifactCommentsDestination = (ArtifactCommentsDestination) obj;
                    int iIntValue = ((Integer) obj3).intValue();
                    bf bfVar2 = (bf) ((h9.m) obj2);
                    bfVar2.CD(973657166);
                    final h3 h3Var2 = h3Var;
                    boolean zN3 = bfVar2.N(h3Var2);
                    if (((iIntValue & 14) ^ 6) <= 4 || !bfVar2.N(artifactCommentsDestination)) {
                        z8 = (iIntValue & 6) == 4;
                    }
                    p69.b bVar3 = (p69.b) r.C(bfVar2, z8 | zN3, new p69.b() { // from class: com.anthropic.claude.artifact.frame.ui.c
                        @Override // p69.b
                        public final Object invoke() {
                            h3Var2.W(artifactCommentsDestination);
                            return b2.B;
                        }
                    });
                    dm dmVar2 = dmVar;
                    p69.g gVar2 = (p69.g) r.C(bfVar2, bfVar2.L(dmVar2) | bfVar2.N(h3Var2), new h2(dmVar2, h3Var2, (byte) 24));
                    ArtifactCommentsDestination.ArtifactComments artifactComments = ArtifactCommentsDestination.ArtifactComments.CH;
                    boolean zEquals = artifactCommentsDestination.equals(artifactComments);
                    q qVar2 = qVar;
                    fq fqVar2 = fqVar;
                    if (zEquals) {
                        bfVar2.CD(-618319334);
                        l01.b.D((p69.g) r.C(bfVar2, bfVar2.N(qVar2) | bfVar2.L(fqVar2), new d50.dq(qVar2, fqVar2, (byte) 5)), bfVar2, 0);
                    } else {
                        bfVar2.CD(-1987957132);
                    }
                    bfVar2.Z(false);
                    if (artifactCommentsDestination.equals(ArtifactCommentsDestination.Dismissed.CH)) {
                        bfVar2.CD(-1987874673);
                        bfVar2.Z(false);
                        objJ = null;
                    } else if (artifactCommentsDestination.equals(artifactComments)) {
                        bfVar2.CD(-618312127);
                        objJ = p.K(fqVar2, g1Var, gVar2, (p69.b) ((p70.m) r.C(bfVar2, bfVar2.N(h3Var2), new v(0, h3Var2, null, "", "a9d556a77c5a", 0, (byte) 22))), null, bfVar2, 16);
                        bfVar2.Z(false);
                    } else {
                        if (!(artifactCommentsDestination instanceof ArtifactCommentsDestination.ArtifactCommentDraft)) {
                            throw b5.W(-618316304, false, bfVar2);
                        }
                        bfVar2.CD(-618307262);
                        objJ = p.J(((ArtifactCommentsDestination.ArtifactCommentDraft) artifactCommentsDestination).B, fqVar2, bVar3, (p69.b) r.C(bfVar2, bfVar2.N(qVar2), new dx(qVar2, (byte) 8)), bfVar2, 0);
                        bfVar2.Z(false);
                    }
                    bfVar2.Z(false);
                    return objJ;
                }
            }, bfVar, 0, 0, 2028);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg(fqVar, dfVar, g1Var, qVar, i, (byte) 18);
        }
    }

    public static final void D(fq fqVar, g1 g1Var, f0 f0Var, boolean z, boolean z8, boolean z10, nv nvVar, h9.m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(484566752);
        int iHS = g51.d.HS(bfVar, nvVar, i, i24, g51.d.D6(bfVar, z10, i, i24, g51.d.CC(bfVar, z8, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, f0Var, i, g51.d.V(bfVar, g1Var, i, g51.d.F(bfVar, fqVar, i, i)))))));
        if (g51.d.JD(bfVar, iHS)) {
            if ((i24 & 32) != 0) {
                z10 = false;
            }
            if ((i24 & 64) != 0) {
                nvVar = nt.CH;
            }
            h9.j.F(fqVar, g1Var, f0Var, Boolean.valueOf(z8), (p69.g) r.C(bfVar, r.D(iHS, 260) | r.D(iHS, 16416), new jz(fqVar, f0Var, g1Var, z8, (byte) 2)), bfVar);
            boolean zB9 = g1Var.B9();
            h9.j.P(fqVar, Boolean.valueOf(zB9), (p69.j) r.C(bfVar, bfVar.M(zB9) | r.D(iHS, 4), new dv(zB9, fqVar, (byte) 0)), bfVar);
            h9.j.P(fqVar, Boolean.valueOf(fqVar.F()), (p69.j) r.C(bfVar, r.D(iHS, 4), new d38.b(fqVar, (byte) 19)), bfVar);
            h9.j.P(fqVar, Boolean.valueOf(z), (p69.j) r.C(bfVar, r.D(iHS, 2052), new dv(z, fqVar, (byte) 1)), bfVar);
            h47.d.W(fqVar, null, (p69.g) r.C(bfVar, r.D(iHS, 4), new fl(fqVar, (byte) 2)), bfVar, iHS & 14, 2);
            cx cxVarC = d2.C(bfVar);
            k61.h hVarBJ = k26.h.BJ(bfVar);
            c6 c6VarBS = h9.j.BS(g35.k.B(bfVar), bfVar);
            f89.p.F(fqVar.M, (p69.b) r.C(bfVar, bfVar.L(cxVarC) | r.D(iHS, 4), new k5(cxVarC, fqVar, (byte) 15)), bfVar, 0);
            i3.b.K(fqVar.P, (p69.j) r.C(bfVar, bfVar.L(hVarBJ) | bfVar.L(c6VarBS), new dw(hVarBJ, c6VarBS, null)), bfVar, 0);
            h9.j.C(d2.B.B(cxVarC), i9.k.G(992987680, new c5(nvVar, fqVar, g1Var, z10, (byte) 4), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dn(fqVar, g1Var, f0Var, z, z8, z10, nvVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0112  */
    public static final void F(fq fqVar, f9 f9Var, g1 g1Var, f0 f0Var, nn nnVar, cj cjVar, w wVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(1058460765);
        int iDM = g51.d.DM(bfVar, wVar, i, 0, g51.d.CT(bfVar, cjVar, i, g51.d.CB(bfVar, nnVar, i, g51.d.BT(bfVar, f0Var, i, g51.d.BB(bfVar, g1Var, i, g51.d.V(bfVar, f9Var, i, g51.d.F(bfVar, fqVar, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            int i24 = iDM & 14;
            int i39 = iDM & 112;
            b3 b3VarM = M(fqVar, f9Var, bfVar, iDM & 126);
            p69.b bVar = (p69.b) r.C(bfVar, r.D(iDM, 36), new dg(fqVar, f9Var, (byte) 2));
            if (f89.t.BD(bfVar)) {
                bfVar.CD(-726440936);
                z = !((Boolean) bfVar.Q(bm.C)).booleanValue();
                bfVar.Z(false);
            } else {
                bfVar.CD(-1044831299);
                bfVar.Z(false);
                z = false;
            }
            f93.h.B(bVar, z, bfVar, 0, 0);
            dl.B(bVar, bfVar, 0);
            h9.j.L(bfVar, g1Var, (p69.j) r.C(bfVar, r.D(iDM, 256) | bfVar.L(bVar), new kq(bVar, g1Var, (byte) 1)));
            boolean zB6 = f0Var.B6();
            b2 b2Var = b2.B;
            if (zB6) {
                bfVar.CD(-726433825);
                h9.j.L(bfVar, b2Var, (p69.j) r.C(bfVar, bfVar.L(bVar), new b6(bVar, (byte) 18)));
            } else {
                bfVar.CD(-1044579419);
            }
            bfVar.Z(false);
            h9.j.H(nnVar, f0Var, (p69.g) r.C(bfVar, r.D(iDM, 18432), new h2(f0Var, nnVar, (byte) 26)), bfVar);
            o6.d dVar = (o6.d) bfVar.Q(cm.H);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400ca, bfVar);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                if (f9Var.F) {
                    z8 = false;
                } else {
                    z8 = true;
                    if (!g1Var.B6() && !((Boolean) cjVar.getValue()).booleanValue()) {
                        z8 = false;
                    }
                }
                objBV = Boolean.valueOf(z8);
                bfVar.CQ(objBV);
            }
            boolean zBooleanValue = ((Boolean) objBV).booleanValue();
            h9.j.R((p69.b) r.C(bfVar, r.D(iDM, 32), new d71.dl(f9Var, (byte) 1)), bfVar);
            j6.m mVar2 = j6.c.CN;
            w wVarC = x.C(hj.C(m1.x.V(e4.dn.M(e4.dn.H(wVar, 1.0f), dVar.D1(nnVar.F.N()), 0.0f, 2), (p69.g) r.C(bfVar, r.D(iDM, 16384), new d6(nnVar, (byte) 2))), false, null, 3), false, (p69.g) r.C(bfVar, bfVar.L(strS), new hz(strS, (byte) 8)));
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = dz.CG;
                bfVar.CQ(objBV2);
            }
            w wVarC2 = bd.C(wVarC, b2Var, (PointerInputEventHandler) objBV2);
            h14.g1 g1Var2 = h14.g1.B;
            g51.h.B(bfVar, d5.t.K(wVarC2, h14.g1.L(bfVar), k3.k.C), z.D(mVar2, false));
            fw fwVar = new fw(h14.g1.H, 0.0f, 30);
            s sVar = s.CF;
            H(fqVar, f9Var, b3VarM, fwVar, e4.dn.B4(sVar, 0.0f, 640.0f, 1), zBooleanValue, bVar, ((Boolean) f0Var.LK.getValue()).booleanValue(), (p69.g) r.C(bfVar, r.D(iDM, 16384) | bfVar.L(dVar), new h2(nnVar, dVar, (byte) 27)), bfVar, i24 | 196608 | i39, 0);
            j93.b3 b3Var = j93.b4.B;
            f07.x.B(0.0f, 0, 4, j93.b4.B(bfVar).DG, bfVar, e4.b3.B.B(sVar, j6.c.CG));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb((byte) 6, i, wVar, (Object) fqVar, (Object) f9Var, (Object) g1Var, (Object) f0Var, (Object) nnVar, (Object) cjVar);
        }
    }

    public static final void G(fq fqVar, f9 f9Var, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1647645280);
        int iV = g51.d.V(bfVar, f9Var, i, g51.d.F(bfVar, fqVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            b3 b3VarM = M(fqVar, f9Var, bfVar, iV & 126);
            g6 g6VarC4 = f93.h.C4(h9.CK, null, null, false, null, false, null, null, null, null, null, (p69.b) r.C(bfVar, r.D(iV, 36), new dg(fqVar, f9Var, (byte) 3)), bfVar, 6, 0, 4094);
            gk.C(g6VarC4, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400ca, bfVar), null, null, null, 0, null, null, null, null, null, null, null, false, false, null, 0.0f, false, null, i9.k.G(-1934065933, new d47.bd(fqVar, f9Var, b3VarM, g6VarC4, (byte) 7), bfVar), bfVar, 1572872, 805306368, 524220);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bq(fqVar, f9Var, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    public static final void H(fq fqVar, f9 f9Var, b3 b3Var, fw fwVar, w wVar, boolean z, p69.b bVar, boolean z8, p69.g gVar, h9.m mVar, int i, int i24) {
        boolean z10;
        d64.bm bmVar = f9Var.C;
        cj cjVar = f9Var.D;
        bf bfVar = (bf) mVar;
        bfVar.CG(-504353662);
        int iH0 = g51.d.H0(bfVar, gVar, i, i24, g51.d.F5(bfVar, z8, i, i24, g51.d.GS(bfVar, bVar, i, i24, g51.d.D6(bfVar, z, i, i24, g51.d.CN(bfVar, wVar, i, i24, g51.d.BT(bfVar, fwVar, i, g51.d.BB(bfVar, b3Var, i, g51.d.V(bfVar, f9Var, i, g51.d.F(bfVar, fqVar, i, i)))))))));
        if (g51.d.J7(bfVar, iH0)) {
            if ((i24 & 16) != 0) {
                wVar = s.CF;
            }
            if ((i24 & 64) != 0) {
                bVar = null;
            }
            if ((i24 & 128) != 0) {
                z8 = false;
            }
            if ((i24 & 256) != 0) {
                gVar = (p69.g) r.C(bfVar, false, new d68.dn((byte) 24));
            }
            String str = ((f1) cjVar.getValue()).B;
            String str2 = ((f1) cjVar.getValue()).C;
            dm dmVar = fqVar.B1;
            c7 c7Var = dmVar.H().D;
            if (c7Var.G != null) {
                z10 = c7Var.D;
            }
            dmVar.getClass();
            j69.l.B(str, str2, bmVar, z10, dmVar.B1(((Boolean) f9Var.G.getValue()).booleanValue(), bmVar), ((Boolean) fqVar.G.invoke()).booleanValue(), dmVar.M(), ((Boolean) f9Var.H.getValue()).booleanValue(), b3Var, (p69.g) r.C(bfVar, r.D(iH0, 32), new d54.nt(f9Var, (byte) 22)), (p69.b) r.C(bfVar, r.D(iH0, 36), new dg(fqVar, f9Var, (byte) 0)), fwVar, wVar, z, bVar, z8, gVar, bfVar, (iH0 << 18) & 234881024, (iH0 >> 6) & 4194288);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dh(fqVar, f9Var, b3Var, fwVar, wVar, z, bVar, z8, gVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    public static final fz J(bk bkVar, fq fqVar, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        cv cvVar;
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CD(-916623097);
        dm dmVar = fqVar.B1;
        d64.d2 d2Var = (d64.d2) dmVar.M.getValue();
        d64.cx cxVar = d2Var instanceof d64.cx ? (d64.cx) d2Var : null;
        if (cxVar == null || (cvVar = cxVar.B) == null) {
            fx fxVar = new fx();
            bfVar.Z(false);
            return fxVar;
        }
        boolean zL = dmVar.L(bkVar);
        b2 b2Var = b2.B;
        if (!zL) {
            bfVar.CD(283750144);
            boolean zL2 = bfVar.L(dmVar);
            boolean z8 = true;
            if ((((i & 14) ^ 6) <= 4 || !bfVar.L(bkVar)) && (i & 6) != 4) {
                z8 = false;
            }
            h9.j.L(bfVar, b2Var, (p69.j) r.C(bfVar, z8 | zL2, new c67.t(dmVar, bkVar, (byte) 23)));
            fx fxVar2 = new fx();
            bfVar.Z(false);
            bfVar.Z(false);
            return fxVar2;
        }
        bfVar.CD(283868347);
        bfVar.Z(false);
        d64.bg bgVar = (d64.bg) dmVar.R.get(bkVar);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h0.ct.B0(bfVar);
        }
        m3.cf cfVar = (m3.cf) objBV;
        int i24 = (i & 112) ^ 48;
        boolean z10 = true;
        if ((i24 <= 32 || !bfVar.L(fqVar)) && (i & 48) != 32) {
            z10 = false;
        }
        p69.g gVar = (p69.g) r.C(bfVar, z10, new fl(fqVar, (byte) 3));
        boolean zL3 = bfVar.L(dmVar);
        int i39 = i & 14;
        int i100 = i39 ^ 6;
        if (i100 <= 4 || !bfVar.L(bkVar)) {
            z = (i & 6) == 4;
        }
        b3 b3VarW = c00.h.W(gVar, (p69.b) r.C(bfVar, z | zL3, new dj(dmVar, bkVar)), (p69.b) r.C(bfVar, false, new b4((byte) 27)), bfVar, 384);
        if (bgVar != null) {
            cfVar.B = bgVar;
        }
        d64.bg bgVar2 = (d64.bg) cfVar.B;
        if (bgVar2 == null) {
            fx fxVar3 = new fx();
            bfVar.Z(false);
            return fxVar3;
        }
        if (bgVar == null) {
            bfVar.CD(-406460312);
            h9.j.L(bfVar, b2Var, (p69.j) r.C(bfVar, (((i & 896) ^ 384) > 256 && bfVar.L(bVar)) || (i & 384) == 256, new b6(bVar, (byte) 19)));
        } else {
            bfVar.CD(284663931);
        }
        bfVar.Z(false);
        boolean z11 = (((i & 7168) ^ 3072) > 2048 && bfVar.L(bVar2)) || (i & 3072) == 2048;
        boolean z12 = true;
        if ((i24 <= 32 || !bfVar.L(fqVar)) && (i & 48) != 32) {
            z12 = false;
        }
        l01.b.D((p69.g) r.C(bfVar, z12 | z11, new d50.dq(bVar2, fqVar, (byte) 6)), bfVar, 0);
        String strBP = cn.BP(cn.B8(bkVar, cvVar, dmVar.H(), bfVar, i39).B, bfVar);
        boolean z13 = true;
        if ((i100 <= 4 || !bfVar.L(bkVar)) && (i & 6) != 4) {
            z13 = false;
        }
        d9 d9Var = new d9(strBP, 0, null, null, null, null, null, false, true, false, (p69.b) r.C(bfVar, bfVar.L(dmVar) | z13, new dj(bkVar, dmVar)), false, null, null, true, i9.k.G(1098533988, new dk(bkVar, cvVar, dmVar, bgVar2, fqVar, bgVar, b3VarW, bVar), bfVar), 128638);
        bfVar.Z(false);
        return d9Var;
    }

    public static final d9 K(fq fqVar, g1 g1Var, p69.g gVar, p69.b bVar, String str, h9.m mVar, int i) {
        String strQ;
        cv cvVar;
        if ((i & 16) != 0) {
            str = null;
        }
        dm dmVar = fqVar.B1;
        p80.n nVarB = k55.p.B(mVar);
        d64.d2 d2Var = (d64.d2) dmVar.M.getValue();
        d64.cx cxVar = d2Var instanceof d64.cx ? (d64.cx) d2Var : null;
        int i24 = 0;
        if (cxVar != null && (cvVar = cxVar.B) != null) {
            i24 = cvVar.K4;
        }
        if (i24 > 0) {
            bf bfVar = (bf) mVar;
            bfVar.CD(-124278212);
            strQ = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1400f3, new Object[]{Integer.valueOf(i24)}, bfVar);
            bfVar.Z(false);
        } else {
            bf bfVar2 = (bf) mVar;
            strQ = b5.Q(bfVar2, -124275961, R.string._0_resource_name_obfuscated_res_0x7f1400c9, bfVar2, false);
        }
        return new d9(strQ, 0, null, null, null, new g82.n(new jf((Object) dmVar, (Object) fqVar, (Object) g1Var, (Object) bVar, (byte) 10), null), null, false, false, false, null, false, null, null, true, i9.k.G(-569288866, new g0((Object) dmVar, (Object) fqVar, (Object) nVarB, (Object) gVar, (Object) g1Var, bVar, (Object) str, (byte) 1), mVar), 130910);
    }

    public static final boolean L(boolean z, h9.m mVar) {
        boolean z8;
        if (z) {
            bf bfVar = (bf) mVar;
            bfVar.CD(1231176545);
            z8 = !((Boolean) bc_.B7(bfVar).getValue()).booleanValue();
            bfVar.Z(false);
        } else {
            bf bfVar2 = (bf) mVar;
            bfVar2.CD(-488231532);
            bfVar2.Z(false);
            z8 = false;
        }
        bf bfVar3 = (bf) mVar;
        if (!z8) {
            bfVar3.CD(-488190488);
            bfVar3.Z(false);
            return false;
        }
        bfVar3.CD(1231177869);
        boolean z10 = !bc_.P(bfVar3);
        bfVar3.Z(false);
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static final b3 M(fq fqVar, f9 f9Var, h9.m mVar, int i) {
        boolean z;
        bf bfVar;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String strW = e8.l.W("artifact-new-comment-", f9Var.B);
        int i24 = (i & 14) ^ 6;
        if (i24 <= 4 || !((bf) mVar).L(fqVar)) {
            z = (i & 6) == 4;
        }
        l01.b.C(strW, (p69.g) r.C(mVar, z, new z7(fqVar, (byte) 2)), mVar, 0);
        bj.D(ArtifactNewComment.CH, null, mVar, 6, 2);
        if (!fqVar.B1.H().D.B38() || (fqVar.R.N() > 0 && fqVar.K() != null)) {
            bfVar = (bf) mVar;
            bfVar.CD(1823158557);
        } else {
            bfVar = (bf) mVar;
            bfVar.CD(-1326663398);
            dm dmVar = fqVar.B1;
            if (i24 <= 4 || !bfVar.L(fqVar)) {
                z13 = (i & 6) == 4;
            }
            h9.j.L(mVar, dmVar, (p69.j) r.C(mVar, z13, new dv(fqVar)));
        }
        bfVar.Z(false);
        if (i24 <= 4 || !((bf) mVar).L(fqVar)) {
            z8 = (i & 6) == 4;
        }
        p69.g gVar = (p69.g) r.C(mVar, z8, new fl(fqVar, (byte) 4));
        int i39 = (i & 112) ^ 48;
        if (i39 <= 32 || !((bf) mVar).L(f9Var)) {
            z10 = (i & 48) == 32;
        }
        p69.b bVar = (p69.b) r.C(mVar, z10, new d71.dl(f9Var, (byte) 0));
        if (i24 <= 4 || !((bf) mVar).L(fqVar)) {
            z11 = (i & 6) == 4;
        }
        if (i39 <= 32 || !((bf) mVar).L(f9Var)) {
            z12 = (i & 48) == 32;
        }
        return c00.h.W(gVar, bVar, (p69.b) r.C(mVar, z12 | z11, new dg(fqVar, f9Var, (byte) 1)), mVar, 0);
    }
}
