package com.anthropic.claude.chat.bottomsheet;

import d98.bg6;
import d98.c40;
import e00.fm;
import e00.hl;
import e00.hm;
import e00.j1;
import e00.j3;
import e00.j7;
import h14.gw;
import h34.h2;

/* JADX INFO: loaded from: classes.dex */
public abstract class d7 {
    public static final void B(final l08.j jVar, final bg6 bg6Var, final hm hmVar, h9.m mVar, final int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1726064575);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(jVar) : bfVar.N(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(bg6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(hmVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            l39.b bVar = ((l51.b) jVar.CG.getValue()).B;
            Object obj = bVar.B;
            ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact = obj instanceof ChatScreenArtifactSheetDestination.ViewArtifact ? (ChatScreenArtifactSheetDestination.ViewArtifact) obj : null;
            if (viewArtifact == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: e00.j2
                        @Override // p69.j
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            hm hmVar2 = hmVar;
                            bg6 bg6Var2 = bg6Var;
                            l08.j jVar2 = jVar;
                            h9.m mVar2 = (h9.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (b44) {
                                case 0:
                                    com.anthropic.claude.chat.bottomsheet.d7.B(jVar2, bg6Var2, hmVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.chat.bottomsheet.d7.B(jVar2, bg6Var2, hmVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.C8(-890670408, bVar.D);
            h9.j.C(l01.bf.B.B(bVar.C), i9.k.G(-1868219212, new d37.bn((Object) viewArtifact, (Object) bg6Var, (Object) hmVar, (byte) 17), bfVar), bfVar, 56);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: e00.j2
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    hm hmVar2 = hmVar;
                    bg6 bg6Var2 = bg6Var;
                    l08.j jVar2 = jVar;
                    h9.m mVar2 = (h9.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.chat.bottomsheet.d7.B(jVar2, bg6Var2, hmVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            com.anthropic.claude.chat.bottomsheet.d7.B(jVar2, bg6Var2, hmVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void C(j1 j1Var, h37.h hVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1983303187);
        int iV = g51.d.V(bfVar, hVar, i, g51.d.G5(bfVar, j1Var, i, i));
        if (g51.d.J6(bfVar, iV)) {
            h02.c.R(j1Var.F(), j1Var.J(), j1Var.D(), j1Var.C(), j1Var.B(), null, hVar, bfVar, (iV << 15) & 3670016);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.b1(j1Var, hVar, i, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0086  */
    public static final void D(j1 j1Var, j7 j7Var, hm hmVar, p69.b bVar, String str, gw gwVar, d77.cz czVar, p69.b bVar2, p69.g gVar, d77.d1 d1Var, k51.bg bgVar, k51.bp bpVar, j6.w wVar, h9.m mVar, int i, int i24) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-971680937);
        int iCB = g51.d.CB(bfVar, str, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, hmVar, i, g51.d.V(bfVar, j7Var, i, g51.d.G5(bfVar, j1Var, i, i)))));
        if ((196608 & i) == 0) {
            iCB |= bfVar.J(gwVar.ordinal()) ? 131072 : 65536;
        }
        int iJ1 = g51.d.J1(bfVar, d1Var, i, g51.d.GX(bfVar, gVar, i, g51.d.GT(bfVar, bVar2, i, g51.d.DB(bfVar, czVar, i, iCB))));
        int iV = g51.d.V(bfVar, bpVar, i24, g51.d.F(bfVar, bgVar, i24, i24));
        if ((i24 & 384) == 0) {
            iV |= bfVar.L(wVar) ? 256 : 128;
        }
        if ((iJ1 & 306783379) == 306783378) {
            z = (iV & 147) != 146;
        }
        if (bfVar.C1(z, iJ1 & 1)) {
            boolean zL = bfVar.L(j1Var.F());
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV;
            q41.bf bfVarF = j1Var.F();
            hl hlVar = (hl) hmVar.B.getValue();
            h37.h hVarC = null;
            if (hlVar != null) {
                if (hlVar.B() != j7Var || !hlVar.D().equals(bfVarF)) {
                    hlVar = null;
                }
                if (hlVar != null) {
                    hVarC = hlVar.C();
                }
            }
            if (hVarC != null) {
                cfVar.B = hVarC;
            } else {
                hVarC = (h37.h) cfVar.B;
            }
            int i39 = iJ1 >> 9;
            h35.l lVarB8 = h35.b7.B8(j1Var.G(), h2.B(bVar, bfVar, i39 & 14));
            h35.br brVarBG = h35.b7.BG(str, j1Var.H().B38(), (p69.b) g51.r.C(bfVar, bfVar.N(j1Var) | bfVar.L(lVarB8), new fm(j1Var, lVarB8, (byte) 5)), false, bfVar, (iJ1 >> 12) & 14, 8);
            int i100 = iJ1 >> 15;
            int i101 = iJ1 >> 6;
            d77.dv.Q(gwVar, str, bVar2, czVar, i9.k.G(-1873989764, new d77.c4((Object) j1Var, (Object) bVar, (Object) brVarBG, (byte) 27), bfVar), wVar, gVar, d1Var, new c40((Object) j1Var, (byte) 5), bgVar, bpVar, i9.k.G(-174775232, new d47.bd((Object) j7Var, (Object) hVarC, (Object) brVarBG, (Object) j1Var, (byte) 23), bfVar), bfVar, (i100 & 896) | (i100 & 14) | 24576 | (i39 & 112) | (i39 & 7168) | ((iV << 9) & 458752) | (3670016 & i101) | (i101 & 29360128) | ((iV << 27) & 1879048192), ((iV >> 3) & 14) | 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j3(j1Var, j7Var, hmVar, bVar, str, gwVar, czVar, bVar2, gVar, d1Var, bgVar, bpVar, wVar, i, i24);
        }
    }

    public static final j7 F(d77.m mVar, bg6 bg6Var, h9.m mVar2) {
        g34.g gVar = (g34.g) g17.b.C(g34.g.class, mVar2);
        h9.bf bfVar = (h9.bf) mVar2;
        boolean z = bfVar.Q(l07.j.B) != null;
        l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
        p70.h hVarB = p70.b8.B(j7.class);
        j7 j7Var = (j7) bdVar.C.get(hVarB);
        if (j7Var != null) {
            return j7Var;
        }
        boolean z8 = false;
        if (mVar instanceof d77.m.b) {
            bg6Var.D.getClass();
            if (p70.q.H(d77.dt.F(((d77.m.b) mVar).F().getFileName()), d73.t.INSTANCE)) {
                z8 = true;
            }
        }
        boolean z10 = false;
        if (z && z8) {
            z10 = true;
        }
        j7 j7Var2 = new j7(z10, gVar);
        bdVar.C.put(hVarB, j7Var2);
        return j7Var2;
    }
}
