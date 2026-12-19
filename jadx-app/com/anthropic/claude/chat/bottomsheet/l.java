package com.anthropic.claude.chat.bottomsheet;

import d55.lg;
import d68.hc;
import d68.hf;
import d71.rk;
import d72.s1;
import d98.bg6;
import d98.zr;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    /* JADX WARN: Code duplicated, block: B:14:0x00dc  */
    public static final void B(final l08.j jVar, final e92.g gVar, final int i, final bg6 bg6Var, final l08.j jVar2, final l08.j jVar3, final p69.b bVar, final h99.f fVar, final d77.d dVar, final p69.j jVar4, final p69.g gVar2, final p69.b bVar2, final p69.j jVar5, final boolean z, final p69.j jVar6, final p69.g gVar3, final p69.b bVar3, final p69.g gVar4, final p69.b bVar4, final p69.g gVar5, final p69.b bVar5, final p69.j jVar7, final p69.b bVar6, final p69.g gVar6, final p69.g gVar7, final p69.b bVar7, final p69.g gVar8, final c68.b1 b1Var, h9.m mVar, final int i24, final int i39, final int i100) {
        boolean z8;
        h9.ct ctVarB5;
        p69.j jVar8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-144797015);
        int iH4 = g51.d.H4(bfVar, jVar, i24, i24);
        if ((i24 & 48) == 0) {
            iH4 |= bfVar.J(gVar.ordinal()) ? 32 : 16;
        }
        int iH1 = g51.d.H1(bfVar, jVar4, i24, g51.d.F9(bfVar, dVar, i24, g51.d.HT(bfVar, fVar, i24, g51.d.GQ(bfVar, bVar, i24, g51.d.HM(bfVar, jVar3, i24, g51.d.HJ(bfVar, jVar2, i24, g51.d.BT(bfVar, bg6Var, i24, g51.d.B8(bfVar, i, i24, iH4))))))));
        int iH2 = g51.d.H1(bfVar, gVar5, i39, g51.d.GX(bfVar, bVar4, i39, g51.d.GT(bfVar, gVar4, i39, g51.d.GQ(bfVar, bVar3, i39, g51.d.GM(bfVar, gVar3, i39, g51.d.GJ(bfVar, jVar6, i39, g51.d.BV(bfVar, z, i39, g51.d.GB(bfVar, jVar5, i39, g51.d.G7(bfVar, bVar2, i39, g51.d.G5(bfVar, gVar2, i39, i39))))))))));
        int iHT = g51.d.HT(bfVar, b1Var, i100, g51.d.GQ(bfVar, gVar8, i100, g51.d.GM(bfVar, bVar7, i100, g51.d.GJ(bfVar, gVar7, i100, g51.d.GF(bfVar, gVar6, i100, g51.d.GB(bfVar, bVar6, i100, g51.d.G7(bfVar, jVar7, i100, g51.d.G5(bfVar, bVar5, i100, i100))))))));
        if ((iH1 & 306783379) == 306783378 && (iH2 & 306783379) == 306783378) {
            z8 = (4793491 & iHT) != 4793490;
        }
        if (bfVar.C1(z8, iH1 & 1)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.M(bfVar);
            }
            h9.c6 c6VarBS = h9.j.BS(gVar6, bfVar);
            h9.j.J(objBV, (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS) | bfVar.N(objBV), new s1(objBV, c6VarBS)), bfVar);
            l39.b bVar8 = ((l51.b) jVar.CG.getValue()).B;
            Object obj = bVar8.B;
            String str = bVar8.D;
            ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact = obj instanceof ChatScreenArtifactSheetDestination.ViewArtifact ? (ChatScreenArtifactSheetDestination.ViewArtifact) obj : null;
            if (viewArtifact == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar8 = new p69.j() { // from class: e00.bt
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i101 = i100;
                        int i102 = i39;
                        int i103 = i24;
                        switch (b44) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iC2 = h9.j.C2(i103 | 1);
                                int iC3 = h9.j.C2(i102);
                                int iC4 = h9.j.C2(i101);
                                com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC2, iC3, iC4);
                                break;
                            case 1:
                                ((Integer) obj3).getClass();
                                int iC5 = h9.j.C2(i103 | 1);
                                int iC6 = h9.j.C2(i102);
                                int iC7 = h9.j.C2(i101);
                                com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC5, iC6, iC7);
                                break;
                            case 2:
                                ((Integer) obj3).getClass();
                                int iC8 = h9.j.C2(i103 | 1);
                                int iC9 = h9.j.C2(i102);
                                int iC10 = h9.j.C2(i101);
                                com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC8, iC9, iC10);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iC11 = h9.j.C2(i103 | 1);
                                int iC12 = h9.j.C2(i102);
                                int iC13 = h9.j.C2(i101);
                                com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC11, iC12, iC13);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                int iOrdinal = gVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 2) {
                        bfVar.CD(-1497925758);
                        bfVar.Z(false);
                        z10 = true;
                    } else if (iOrdinal != 3) {
                        bfVar.CD(-1497777815);
                        h9.j.J(objBV, (p69.g) g51.r.C(bfVar, g51.r.D(iHT, 32) | bfVar.N(objBV), new zr(jVar7, objBV, (byte) 19)), bfVar);
                        bfVar.Z(false);
                        ctVarB5 = bfVar.B5();
                        if (ctVarB5 == null) {
                            return;
                        }
                        final byte b44 = 2;
                        jVar8 = new p69.j() { // from class: e00.bt
                            @Override // p69.j
                            public final Object invoke(Object obj2, Object obj3) {
                                byte b410 = b44;
                                p51.b2 b2Var = p51.b2.B;
                                int i101 = i100;
                                int i102 = i39;
                                int i103 = i24;
                                switch (b410) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int iC2 = h9.j.C2(i103 | 1);
                                        int iC3 = h9.j.C2(i102);
                                        int iC4 = h9.j.C2(i101);
                                        com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC2, iC3, iC4);
                                        break;
                                    case 1:
                                        ((Integer) obj3).getClass();
                                        int iC5 = h9.j.C2(i103 | 1);
                                        int iC6 = h9.j.C2(i102);
                                        int iC7 = h9.j.C2(i101);
                                        com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC5, iC6, iC7);
                                        break;
                                    case 2:
                                        ((Integer) obj3).getClass();
                                        int iC8 = h9.j.C2(i103 | 1);
                                        int iC9 = h9.j.C2(i102);
                                        int iC10 = h9.j.C2(i101);
                                        com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC8, iC9, iC10);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int iC11 = h9.j.C2(i103 | 1);
                                        int iC12 = h9.j.C2(i102);
                                        int iC13 = h9.j.C2(i101);
                                        com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj2, iC11, iC12, iC13);
                                        break;
                                }
                                return b2Var;
                            }
                        };
                    } else {
                        bfVar.CD(-1497881081);
                        bfVar.Z(false);
                        z10 = false;
                    }
                    h9.j.J(objBV, (p69.g) g51.r.C(bfVar, g51.r.D(iHT, 16384) | bfVar.N(objBV), new zr(gVar7, objBV, (byte) 20)), bfVar);
                    i36.cb cbVarCH = h05.k.CH(viewArtifact, str, bfVar);
                    Object objBV2 = bfVar.BV();
                    Object obj2 = objBV2;
                    if (objBV2 == bsVar) {
                        String[] strArr = {str};
                        bfVar.CQ(strArr);
                        obj2 = strArr;
                    }
                    String[] strArr2 = (String[]) obj2;
                    h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(strArr2) | bfVar.N(bVar8) | g51.r.D(iHT, 32) | bfVar.N(objBV), new rk(strArr2, bVar8, jVar7, objBV, (byte) 28)), bfVar);
                    h9.c6 c6VarBS2 = h9.j.BS(jVar5, bfVar);
                    h9.c6 c6VarBS3 = h9.j.BS(gVar8, bfVar);
                    Object objBV3 = bfVar.BV();
                    if (objBV3 == bsVar) {
                        objBV3 = h9.j.BH(Boolean.FALSE);
                        bfVar.CQ(objBV3);
                    }
                    l01.b.F(bVar8, i9.k.G(533931431, new e00.bx(viewArtifact, bg6Var, z10, jVar6, gVar5, b1Var, jVar, bVar3, gVar4, bVar7, bVar8, z, i, jVar4, (h9.c6) objBV3, bVar5, bVar6, gVar3, jVar2, bVar2, c6VarBS2, bVar, jVar3, bVar4, fVar, dVar, jVar7, objBV, gVar2, c6VarBS3, cbVarCH), bfVar), bfVar, 48);
                } else {
                    bfVar.CD(-1497837645);
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b56 = 1;
                    jVar8 = new p69.j() { // from class: e00.bt
                        @Override // p69.j
                        public final Object invoke(Object obj3, Object obj4) {
                            byte b410 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            int i101 = i100;
                            int i102 = i39;
                            int i103 = i24;
                            switch (b410) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int iC2 = h9.j.C2(i103 | 1);
                                    int iC3 = h9.j.C2(i102);
                                    int iC4 = h9.j.C2(i101);
                                    com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC2, iC3, iC4);
                                    break;
                                case 1:
                                    ((Integer) obj4).getClass();
                                    int iC5 = h9.j.C2(i103 | 1);
                                    int iC6 = h9.j.C2(i102);
                                    int iC7 = h9.j.C2(i101);
                                    com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC5, iC6, iC7);
                                    break;
                                case 2:
                                    ((Integer) obj4).getClass();
                                    int iC8 = h9.j.C2(i103 | 1);
                                    int iC9 = h9.j.C2(i102);
                                    int iC10 = h9.j.C2(i101);
                                    com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC8, iC9, iC10);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int iC11 = h9.j.C2(i103 | 1);
                                    int iC12 = h9.j.C2(i102);
                                    int iC13 = h9.j.C2(i101);
                                    com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC11, iC12, iC13);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar8;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 3;
            jVar8 = new p69.j() { // from class: e00.bt
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) {
                    byte b410 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i101 = i100;
                    int i102 = i39;
                    int i103 = i24;
                    switch (b410) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iC2 = h9.j.C2(i103 | 1);
                            int iC3 = h9.j.C2(i102);
                            int iC4 = h9.j.C2(i101);
                            com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC2, iC3, iC4);
                            break;
                        case 1:
                            ((Integer) obj4).getClass();
                            int iC5 = h9.j.C2(i103 | 1);
                            int iC6 = h9.j.C2(i102);
                            int iC7 = h9.j.C2(i101);
                            com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC5, iC6, iC7);
                            break;
                        case 2:
                            ((Integer) obj4).getClass();
                            int iC8 = h9.j.C2(i103 | 1);
                            int iC9 = h9.j.C2(i102);
                            int iC10 = h9.j.C2(i101);
                            com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC8, iC9, iC10);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iC11 = h9.j.C2(i103 | 1);
                            int iC12 = h9.j.C2(i102);
                            int iC13 = h9.j.C2(i101);
                            com.anthropic.claude.chat.bottomsheet.l.B(jVar, gVar, i, bg6Var, jVar2, jVar3, bVar, fVar, dVar, jVar4, gVar2, bVar2, jVar5, z, jVar6, gVar3, bVar3, gVar4, bVar4, gVar5, bVar5, jVar7, bVar6, gVar6, gVar7, bVar7, gVar8, b1Var, (h9.m) obj3, iC11, iC12, iC13);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar8;
        }
    }

    public static final void C(final String str, final p69.b bVar, final p69.b bVar2, final p69.g gVar, final p69.b bVar3, h9.m mVar, final int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-3507463);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(str) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(bVar3) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            hc hcVar = (hc) bfVar.Q(hf.B);
            if (hcVar == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: e00.bv
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).intValue();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    com.anthropic.claude.chat.bottomsheet.l.C(str, bVar, bVar2, gVar, bVar3, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).intValue();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    com.anthropic.claude.chat.bottomsheet.l.C(str, bVar, bVar2, gVar, bVar3, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            j4.x xVar = hcVar.D;
            Object[] objArr = {xVar, new k32.bp(str), bVar, bVar2, gVar, bVar3};
            boolean zL = ((i24 & 57344) == 16384) | ((i24 & 14) == 4) | ((i24 & 112) == 32) | ((i24 & 896) == 256) | ((i24 & 7168) == 2048) | bfVar.L(xVar);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new d48.d4(str, bVar, gVar, bVar3, xVar, bVar2, (byte) 3);
                bfVar.CQ(objBV);
            }
            h9.j.K(objArr, (p69.g) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: e00.bv
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iC2 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.l.C(str, bVar, bVar2, gVar, bVar3, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iC3 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.chat.bottomsheet.l.C(str, bVar, bVar2, gVar, bVar3, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final h23.bl D(p69.b bVar, h9.bf bfVar) {
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14281a, bfVar);
        bfVar.CD(-1113954955);
        j93.b3 b3Var = j93.b4.B;
        j93.x xVarB = j93.b4.B(bfVar);
        long jBW = ((Boolean) ((p69.b) bfVar.Q(j93.br.B)).invoke()).booleanValue() ? xVarB.B.BW() : xVarB.B3;
        bfVar.Z(false);
        boolean zL = bfVar.L(strS) | bfVar.K(jBW) | bfVar.L(bVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new h23.bl(null, new h23.b9("waiting-ask", strS, g98.d.F.FR, null, null, null, null, null, false, null, new k3.b1(jBW), false, new lg(bVar, (byte) 17), 3064), null, null, 60);
            bfVar.CQ(objBV);
        }
        return (h23.bl) objBV;
    }
}
