package com.anthropic.claude.app;

import c62.bb;
import d37.kq;
import d37.kz;
import d54.gg;
import h9.bf;
import h9.bs;
import h9.ct;
import i33.bl;
import k67.dr;
import k67.ds;

/* JADX INFO: loaded from: classes.dex */
public abstract class b6 {
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    public static final void B(Object obj, p69.b bVar, p69.g gVar, p69.g gVar2, bl blVar, g29.d dVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(147446872);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(obj) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(gVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= (i & 32768) == 0 ? bfVar.L(blVar) : bfVar.N(blVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= (i & 262144) == 0 ? bfVar.L(dVar) : bfVar.N(dVar) ? 131072 : 65536;
        }
        if (bfVar.C1((74899 & i24) != 74898, i24 & 1)) {
            dr drVar = (dr) bfVar.Q(ds.B);
            boolean zL = bfVar.L(obj);
            if ((57344 & i24) != 16384) {
                z = false;
                if ((i24 & 32768) != 0 && bfVar.L(blVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = zL | z;
            boolean z10 = true;
            if ((458752 & i24) != 131072 && ((i24 & 262144) == 0 || !bfVar.L(dVar))) {
                z10 = false;
            }
            boolean zL2 = z10 | z8 | bfVar.L(drVar);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL2 || objBV == bsVar) {
                objBV = new kz(bVar, gVar, gVar2, blVar, dVar, drVar);
                bfVar.CQ(objBV);
            }
            kz kzVar = (kz) objBV;
            boolean zN = bfVar.N(kzVar);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new bb(kzVar, null, (byte) 6);
                bfVar.CQ(objBV2);
            }
            h9.j.L(bfVar, kzVar, (p69.j) objBV2);
            g74.b1 b1Var = (g74.b1) bfVar.Q(g74.p.B);
            if (b1Var != null) {
                bfVar.CD(-1161080446);
                gg ggVar = (gg) g17.b.C(gg.class, bfVar);
                boolean zN2 = bfVar.N(ggVar) | bfVar.L(b1Var) | bfVar.N(kzVar);
                Object objBV3 = bfVar.BV();
                if (zN2 || objBV3 == bsVar) {
                    objBV3 = new b00.j(ggVar, b1Var, kzVar, (byte) 10);
                    bfVar.CQ(objBV3);
                }
                h9.j.G(ggVar, b1Var, kzVar, (p69.g) objBV3, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1160826742);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kq((byte) 0, i, (l04.b6) obj, bVar, gVar, gVar2, blVar, dVar);
        }
    }
}
