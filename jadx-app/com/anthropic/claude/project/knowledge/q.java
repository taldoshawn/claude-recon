package com.anthropic.claude.project.knowledge;

import d98.bf4;
import h03.bw;
import h9.bf;
import h9.bs;
import h9.ct;
import i36.bj;
import i50.cb;
import i75.cl;
import i79.b5;
import i79.cm;
import i79.cn;
import i79.cp;
import k26.b4;
import k67.bc_;
import p70.b8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q {
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    public static final void B(final boolean z, final p69.b bVar, final cp cpVar, final p69.b bVar2, h9.m mVar, final int i) {
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(895061005);
        int iGH = g51.d.GH(bfVar, bVar2, i, 0, g51.d.HB(bfVar, cpVar, i, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i))));
        if (!g51.d.JC(bfVar, iGH)) {
            bfVar.C4();
        } else {
            if (!bc_.BD(z, bfVar)) {
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: i79.b6
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.project.knowledge.q.B(z, bVar, cpVar, bVar2, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i24 | 1);
                                    com.anthropic.claude.project.knowledge.q.B(z, bVar, cpVar, bVar2, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            ProjectDocMenuDialogDestination.Dismissed dismissed = ProjectDocMenuDialogDestination.Dismissed.INSTANCE;
            String strW = e8.l.W(l01.b.L(b8.B(ProjectDocMenuDialogDestination.class)), cpVar.getId());
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = b5.CH;
                bfVar.CQ(objBV);
            }
            p69.b bVar3 = (p69.b) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new bf4(dismissed, (byte) 26);
                bfVar.CQ(objBV2);
            }
            l08.j jVarBK = k28.b.BK(strW, true, bVar3, null, dismissed, (p69.b) objBV2, bfVar);
            bj.V(jVarBK, null, bfVar, 0, 3);
            if (z) {
                z8 = p70.q.H(((l51.b) jVarBK.CG.getValue()).B.B, dismissed);
            }
            bw.B(z8, bVar, new cl((Object) bVar2, (Object) jVarBK, (byte) 4), null, (((long) Float.floatToRawIntBits(-8.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), null, null, null, null, 0.0f, false, false, false, null, null, bfVar, (iGH & 112) | 24576, 0, 131048);
            b4.F(jVarBK, null, null, i9.k.G(1955952922, new cb(cpVar, jVarBK, bVar, (byte) 7), bfVar), bfVar, 3072, 6);
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: i79.b6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i24 | 1);
                            com.anthropic.claude.project.knowledge.q.B(z, bVar, cpVar, bVar2, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i24 | 1);
                            com.anthropic.claude.project.knowledge.q.B(z, bVar, cpVar, bVar2, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void C(ProjectDocMenuDialogDestination projectDocMenuDialogDestination, cp cpVar, p69.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1192505956);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, cpVar, i, g51.d.H4(bfVar, projectDocMenuDialogDestination, i, i)));
        if (!g51.d.JF(bfVar, iGB)) {
            bfVar.C4();
        } else if (projectDocMenuDialogDestination.equals(ProjectDocMenuDialogDestination.Dismissed.INSTANCE)) {
            bfVar.CD(2024772484);
            bfVar.Z(false);
        } else {
            if (!projectDocMenuDialogDestination.equals(ProjectDocMenuDialogDestination.Delete.INSTANCE)) {
                throw d37.b5.W(758050567, false, bfVar);
            }
            bfVar.CD(2024867065);
            if (cpVar instanceof cm) {
                bfVar.CD(2024930801);
                cm cmVar = (cm) cpVar;
                h02.b5.C(cmVar.B, cmVar.G.B, cmVar.C, bVar, bVar, bfVar, ((iGB << 6) & 57344) | ((iGB << 3) & 7168));
                bfVar.Z(false);
            } else {
                bfVar.CD(2025386935);
                cn cnVar = (cn) cpVar;
                h02.b5.D(cnVar.B, cnVar.G.MB(), cnVar.C, bVar, bVar, bfVar, ((iGB << 6) & 57344) | ((iGB << 3) & 7168));
                bfVar.Z(false);
            }
            bfVar.Z(false);
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i63.c(projectDocMenuDialogDestination, cpVar, bVar, i, (byte) 12);
        }
    }
}
