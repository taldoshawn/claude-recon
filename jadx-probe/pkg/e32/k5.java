package e32;

import d54.vz;
import d98.v2;

/* JADX INFO: loaded from: classes.dex */
public abstract class k5 {
    public static final j6.w B = n1.x.B(j6.s.CF, new fq(2));
    public static final float C;

    static {
        float f = k47.b0.B;
        C = 128.0f;
    }

    public static final void B(final String str, final String str2, final p69.b bVar, final j6.w wVar, final String str3, final d12.d dVar, final boolean z, final String str4, final boolean z8, final boolean z10, h9.m mVar, final int i, final int i24) {
        String str5;
        j6.w wVarC;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1760731729);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(str) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.L(wVar) ? 2048 : 1024;
        }
        int i100 = i24 & 16;
        if (i100 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= bfVar.L(str3) ? 16384 : 8192;
        }
        int i101 = i24 & 32;
        if (i101 != 0) {
            i39 |= 196608;
        } else if ((196608 & i) == 0) {
            i39 |= bfVar.L(dVar) ? 131072 : 65536;
        }
        int i102 = i24 & 64;
        if (i102 != 0) {
            i39 |= 1572864;
        } else if ((1572864 & i) == 0) {
            i39 |= bfVar.M(z) ? 1048576 : 524288;
        }
        int i103 = i24 & 128;
        if (i103 != 0) {
            i39 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i39 |= bfVar.L(str4) ? 8388608 : 4194304;
        }
        int i104 = i24 & 256;
        if (i104 != 0) {
            i39 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i39 |= bfVar.M(z8) ? 67108864 : 33554432;
        }
        int i105 = i24 & 512;
        if (i105 != 0) {
            i39 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i39 |= bfVar.M(z10) ? 536870912 : 268435456;
        }
        if (bfVar.C1((306783379 & i39) != 306783378, i39 & 1)) {
            if (i100 != 0) {
                str3 = null;
            }
            if (i101 != 0) {
                dVar = null;
            }
            if (i102 != 0) {
                z = true;
            }
            if (i103 != 0) {
                str4 = null;
            }
            if (i104 != 0) {
                z8 = false;
            }
            if (i105 != 0) {
                z10 = false;
            }
            d12.d dVar2 = dVar;
            d12.f fVar = dVar != null ? dVar2.C : null;
            if (fVar == null || fVar.ordinal() != 3 || (str5 = dVar2.B) == null || p79.x.D1(str5)) {
                str5 = null;
            }
            float fD7 = ((o6.d) bfVar.Q(m4.cm.H)).D7();
            if (fD7 < 1.0f) {
                fD7 = 1.0f;
            }
            float f = (fD7 * 220.0f) + 0.0f;
            boolean zH = bfVar.H(f);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zH || objBV == bsVar) {
                objBV = new v2(f, (byte) 1);
                bfVar.CQ(objBV);
            }
            float f22 = ((o6.h) k67.bc_.Z((p69.g) objBV, bfVar)).CF;
            j6.m mVar2 = j6.c.CK;
            int i106 = i39 >> 3;
            j6.w wVarR = k47.b0.R(e4.dn.B4(wVar, 0.0f, f22, 1), bVar, z, str4, bfVar, 0);
            j6.s sVar = j6.s.CF;
            if (str5 == null) {
                bfVar.CD(-475652370);
                bfVar.Z(false);
                wVarC = null;
            } else {
                bfVar.CD(-475652369);
                boolean zL = bfVar.L(str5);
                Object objBV2 = bfVar.BV();
                if (zL || objBV2 == bsVar) {
                    objBV2 = new c17.c(str5, (byte) 28);
                    bfVar.CQ(objBV2);
                }
                wVarC = n1.x.C(sVar, false, (p69.g) objBV2);
                bfVar.Z(false);
            }
            if (wVarC == null) {
                wVarC = sVar;
            }
            g51.h.B(bfVar, wVarR.TS(wVarC).TS(z8 ? m1.x.P(sVar, new vz(f22, (byte) 5)) : e4.q.B8(sVar, 16.0f, 0.0f, 2)), e4.z.D(mVar2, false));
            e4.m mVar3 = new e4.m(4.0f, true, new f62.bs((byte) 9));
            j6.l lVar = j6.c.JZ;
            g51.h.B(bfVar, sVar, e4.dc.B(mVar3, lVar, bfVar, 54));
            e4.dh dhVar = e4.dh.B;
            g51.h.B(bfVar, dhVar.C(sVar, 1.0f, false), e4.dc.B(e4.q.B, lVar, bfVar, 48));
            if (z10) {
                bfVar.CD(-1349160762);
                qk.B(str, null, d75.j.B8(), bfVar, (i39 & 14) | 384, 2);
                String str6 = str2;
                if (str2 == null) {
                    str6 = "";
                }
                qk.B(qk.D(str6, bfVar), dhVar.C(sVar, 1.0f, false), i9.k.G(1400158343, new d48.v(str3, (byte) 16), bfVar), bfVar, 384, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1348841400);
                C(str, bfVar, i39 & 14);
                if (str2 == null || str2.length() == 0) {
                    bfVar.CD(-1348587293);
                } else {
                    bfVar.CD(-1151884077);
                    D(dhVar.C(sVar, 1.0f, false), (i106 & 14) | ((i39 >> 9) & 112), str2, str3, bfVar, 0);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (str5 != null) {
                bfVar.CD(-1887113399);
                g98.d dVar3 = g98.d.F.L4;
                j93.b3 b3Var = j93.b4.B;
                g98.j.D(dVar3, null, null, g98.l.CH, j93.b4.B(bfVar).B.CG(), bfVar, 3120, 4);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1886869305);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e32.k4
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    k5.B(str, str2, bVar, wVar, str3, dVar, z, str4, z8, z10, (h9.m) obj, iC2, i24);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void C(String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1708413324);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | (bfVar.L(str) ? 4 : 2);
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.R;
            h0.kt.C(str, str.length() == 0 ? B : j6.s.CF, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVar, bfVar, i24 & 14, 24960, 110584);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d0(str, i, (byte) 1);
        }
    }

    public static final void D(j6.w wVar, int i, String str, String str2, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1580682245);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(str) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(str2) ? 32 : 16;
        }
        int i100 = i24 & 4;
        if (i100 != 0) {
            i39 |= 384;
        } else if ((i & 384) == 0) {
            i39 |= bfVar.L(wVar) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            if (i100 != 0) {
                wVar = j6.s.CF;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h0.ct.B0(bfVar);
            }
            m3.cf cfVar = (m3.cf) objBV;
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar2 = j93.b4.D(bfVar).W.B.R;
            long j = j93.b4.B(bfVar).X;
            j6.w wVarB4 = k56.cr.B4(e4.q.BB(m1.x.P(k0.l.J(wVar, new fq((byte) 3)), new d48.v(cfVar, (byte) 15)), 4.0f, 0.0f, 0.0f, 0.0f, 14), str2);
            boolean zN = bfVar.N(cfVar);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new d47.dd(cfVar, (byte) 3);
                bfVar.CQ(objBV2);
            }
            h0.kt.C(str, wVarB4, j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, (p69.g) objBV2, bsVar2, bfVar, i39 & 14, 24960, 45048);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.m(str, str2, wVar, i, i24, (byte) 4);
        }
    }
}
