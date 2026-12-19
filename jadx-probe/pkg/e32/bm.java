package e32;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class bm {
    public static final d2.cc B;
    public static final d2.cd C;

    static {
        j93.b4.D.getClass();
        d2.cc ccVar = j93.b1.G;
        d3.ck ckVar = j93.cp.K;
        j6.k kVar = j6.c.K2;
        B = ccVar.B(d2.c5.C(ckVar, kVar, 8));
        C = j93.b1.H.B(d2.c5.N(ckVar, kVar, 8));
    }

    public static final void B(c cVar, j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1201279902);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, wVar, i, g51.d.F(bfVar, cVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            g98.d dVar = cVar.C;
            String str = cVar.B;
            float f = cVar.F;
            p69.j jVar = cVar.G;
            j93.t tVar = cVar.H;
            k47.b0.N(dVar, str, true, (p69.g) g51.r.C(bfVar, g51.r.D(iGB, 260), new b7(bVar, cVar, (byte) 1)), wVar, false, str, g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140b6c, new Object[]{str}, bfVar), f, jVar, tVar, bfVar, ((iGB << 9) & 57344) | 384, 0, 32);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bk(cVar, wVar, bVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    public static final void C(p69.b bVar, l8 l8Var, j6.w wVar, boolean z, j6.w wVar2, e33.b bVar2, h9.m mVar, int i, int i24) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(468745911);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(l8Var) ? 32 : 16;
        }
        int i100 = i24 & 4;
        if (i100 != 0) {
            i39 |= 384;
        } else if ((i & 384) == 0) {
            i39 |= bfVar.L(wVar) ? 256 : 128;
        }
        int i101 = i24 & 8;
        if (i101 != 0) {
            i39 |= 3072;
        } else if ((i & 3072) == 0) {
            i39 |= bfVar.M(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.L(wVar2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= bfVar.L(bVar2) ? 131072 : 65536;
        }
        if (bfVar.C1((74899 & i39) != 74898, i39 & 1)) {
            if (i100 != 0) {
                wVar = j6.s.CF;
            }
            if (i101 != 0) {
                z = false;
            }
            if (bVar == null) {
                z8 = z;
            }
            k28.b.F(z8, "add button", null, null, null, i9.k.G(-1422503015, new d54.pt(bVar2, wVar, bVar, z, l8Var, wVar2), bfVar), bfVar, 196656, 28);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bl(bVar, l8Var, wVar, z, wVar2, bVar2, i, i24);
        }
    }

    public static final void D(d3.bw bwVar, c cVar, p69.g gVar, j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1991498548);
        int i24 = i;
        if ((i & 48) == 0) {
            i24 = ((i & 64) == 0 ? bfVar.L(bwVar) : bfVar.N(bwVar) ? 32 : 16) | i;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.N(bVar) ? 131072 : 65536;
        }
        if (bfVar.C1((74897 & i24) != 74896, i24 & 1)) {
            k28.b.D(bwVar, "artifact type pill", null, null, null, i9.k.G(-706105430, new e19.dz(cVar, wVar, gVar, bVar, (byte) 3), bfVar), bfVar, ((i24 >> 3) & 14) | 196656, 28);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.h(bwVar, cVar, gVar, wVar, bVar, i, (byte) 22);
        }
    }

    public static final void F(p69.k kVar, j6.w wVar, j6.w wVar2, boolean z, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-121455217);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(kVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(wVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.M(z) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            k28.b.F(kVar != null, "mode chip", null, B, C, i9.k.G(-1615135123, new d50.cw(kVar, z, wVar2, wVar, (byte) 5), bfVar), bfVar, 224304, 4);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.n8((Object) kVar, (Object) wVar, z, wVar2, i, (byte) 4);
        }
    }

    public static final void G(c cVar, j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(22189380);
        int iGD = g51.d.GD(bfVar, bVar, i, 0, g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, cVar, i, i)));
        if (g51.d.JF(bfVar, iGD)) {
            B(cVar, wVar, bVar, bfVar, iGD & 1022);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bk(cVar, wVar, bVar, i, (byte) 0);
        }
    }

    public static final void H(d3.bw bwVar, q9 q9Var, p69.g gVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1531233853);
        int i24 = i;
        if ((i & 48) == 0) {
            i24 = ((i & 64) == 0 ? bfVar.L(bwVar) : bfVar.N(bwVar) ? 32 : 16) | i;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(q9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(wVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9361) != 9360, i24 & 1)) {
            k28.b.D(bwVar, "research pill", null, null, null, i9.k.G(2012305951, new d37.bn((Object) q9Var, wVar, (Object) gVar, (byte) 21), bfVar), bfVar, ((i24 >> 3) & 14) | 196656, 28);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.dd(bwVar, q9Var, gVar, wVar, false, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    public static final void J(final int i, final d3.bw bwVar, final p69.g gVar, final p69.j jVar, final d3.bw bwVar2, final p69.k kVar, final boolean z, final boolean z8, final l8 l8Var, final boolean z10, h9.m mVar, final int i24, final int i39) {
        boolean z11;
        boolean zBooleanValue;
        d2.cc ccVar;
        d2.cd cdVar;
        d2.cc ccVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-244520649);
        int i100 = i24;
        if ((i24 & 48) == 0) {
            i100 = (bfVar.J(i) ? 32 : 16) | i24;
        }
        if ((i24 & 384) == 0) {
            i100 |= (i24 & 512) == 0 ? bfVar.L(bwVar) : bfVar.N(bwVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= bfVar.N(jVar) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            i100 |= (262144 & i24) == 0 ? bfVar.L(bwVar2) : bfVar.N(bwVar2) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            i100 |= bfVar.N(kVar) ? 1048576 : 524288;
        }
        if ((12582912 & i24) == 0) {
            i100 |= bfVar.M(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i24) == 0) {
            i100 |= bfVar.M(z8) ? 67108864 : 33554432;
        }
        if ((805306368 & i24) == 0) {
            i100 |= bfVar.L(l8Var) ? 536870912 : 268435456;
        }
        int i101 = i39;
        if ((i39 & 6) == 0) {
            i101 = i39 | (bfVar.M(z10) ? 4 : 2);
        }
        if ((306783377 & i100) == 306783376) {
            z11 = (i101 & 3) != 2;
        }
        if (bfVar.C1(z11, i100 & 1)) {
            k28.b.D(bwVar, "hidden attachments", null, null, null, i9.k.G(-952207463, new bh(i, gVar), bfVar), bfVar, 196656 | ((i100 >> 6) & 14), 28);
            if (z10) {
                bfVar.CD(-248851051);
                bfVar.Z(false);
                zBooleanValue = false;
            } else {
                bfVar.CD(1238898496);
                zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(j93.br.C)).invoke()).booleanValue();
                bfVar.Z(false);
            }
            if (zBooleanValue) {
                ccVar = B;
            } else {
                j93.b4.D.getClass();
                ccVar = j93.b1.G;
            }
            if (z10) {
                j93.b4.D.getClass();
                cdVar = j93.b1.H;
            } else {
                cdVar = C;
            }
            k28.b.D(bwVar2, "held content", null, ccVar, cdVar, i9.k.G(1536135938, new d45.br(jVar, (byte) 4), bfVar), bfVar, 196656 | ((i100 >> 15) & 14), 4);
            boolean z12 = kVar != null;
            if (((Boolean) bfVar.Q(j93.cq.B)).booleanValue()) {
                ccVar2 = d2.cc.C;
            } else {
                j93.b4.D.getClass();
                ccVar2 = j93.b1.G;
            }
            k28.b.F(z12, "model picker pill", null, ccVar2, null, i9.k.G(-337077599, new d98.jp(kVar, l8Var, z8, z, (byte) 1), bfVar), bfVar, 196656, 20);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e32.bj
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    bm.J(i, bwVar, gVar, jVar, bwVar2, kVar, z, z8, l8Var, z10, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final boolean K(d3.bw bwVar) {
        return ((Boolean) bwVar.C.getValue()).booleanValue() || ((Boolean) bwVar.D.getValue()).booleanValue();
    }

    public static final d3.bw L(boolean z, h9.bf bfVar) {
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new d3.bw(Boolean.valueOf(z));
            bfVar.CQ(objBV);
        }
        d3.bw bwVar = (d3.bw) objBV;
        bwVar.L(Boolean.valueOf(z));
        return bwVar;
    }
}
