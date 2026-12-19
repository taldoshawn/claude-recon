package com.anthropic.claude.settings;

import c78.ds;
import c78.g1;
import c92.bt;
import d37.db;
import d5.dl;
import d68.kk;
import d71.lb;
import d98.b77;
import d98.cj2;
import d98.x1;
import d98.x6;
import e4.b5;
import e4.b6;
import e4.dn;
import e4.q;
import f33.c49;
import g45.t;
import g98.w;
import h02.bj;
import h12.r;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cf;
import h9.ct;
import h9.l;
import h9.m;
import h93.ck;
import i64.n;
import i79.cs;
import i9.k;
import i94.c2;
import i98.b8;
import j01.b1;
import j18.bk1;
import j18.hj;
import j20.bg;
import j20.bh;
import j20.c1;
import j20.c4;
import j20.c7;
import j20.c8;
import j20.c9;
import j20.cd;
import j20.p;
import j6.s;
import j77.f6;
import j93.b3;
import j93.b4;
import j93.br;
import j93.cq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k51.ft;
import k51.hs;
import k67.bc_;
import k73.b0;
import k73.h2;
import n1.x;
import org.chromium.net.R;
import p52.b2;
import p52.b9;
import p76.v;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {
    public static final b7 B = new b7(new db((byte) 26), (byte) 0);
    public static final b7 C = new b7(new hj(19), (byte) 0);

    public static final void B(c7 c7Var, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-649816509);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(c7Var) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            k9.d dVarB = w.B(g98.d.F.FX, bfVar, 0);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14005f, bfVar);
            boolean z = (i24 & 14) == 4;
            Object objBV = bfVar.BV();
            if (z || objBV == l.B) {
                objBV = new b1(0, c7Var, null, "", "0a0584874992", 0, (byte) 10);
                bfVar.CQ(objBV);
            }
            r.L(dVarB, strS, (p69.b) ((p70.m) objBV), dn.H(s.CF, 1.0f), false, false, null, null, 0, null, null, 0, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar, 3080, 0, 0, 134217712);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j20.h(c7Var, i, (byte) 3);
        }
    }

    public static final void C(int i, i9.d dVar, m mVar, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-481464047);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(i) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.N(dVar) ? 32 : 16;
        }
        if (bfVar.C1((i39 & 19) != 18, i39 & 1)) {
            b6 b6VarB = b5.B(q.D, j6.c.K1, bfVar, 0);
            s sVar = s.CF;
            g51.h.B(bfVar, sVar, b6VarB);
            String strS = g35.f.S(i, bfVar);
            j6.w wVarK = dn.K(dn.H(sVar, 1.0f), R(bfVar));
            boolean zL = bfVar.L(strS);
            Object objBV = bfVar.BV();
            if (zL || objBV == l.B) {
                objBV = new b8(strS, (byte) 20);
                bfVar.CQ(objBV);
            }
            q.F(x.C(wVarK, false, (p69.g) objBV), bfVar);
            r.C((i39 << 3) & 896, 3, bfVar, dVar, null, false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c9(i, dVar, i24, (byte) 0);
        }
    }

    public static final void D(ArrayList arrayList, SettingsAppScreen settingsAppScreen, p69.g gVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-706054095);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(arrayList) : bfVar.N(arrayList) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(settingsAppScreen) : bfVar.N(settingsAppScreen) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(gVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i39 = 0;
                while (true) {
                    if (i39 >= size) {
                        bfVar.CD(-1602440687);
                        break;
                    }
                    Object obj = arrayList.get(i39);
                    i39++;
                    if (((bg) obj).D == 2) {
                        bfVar.CD(86853868);
                        L(c1.KC, settingsAppScreen, gVar, null, null, null, bfVar, (i24 & 112) | 6 | (i24 & 896), 56);
                        break;
                    }
                }
            } else {
                bfVar.CD(-1602440687);
                break;
            }
            bfVar.Z(false);
            int size2 = arrayList.size();
            int i100 = 0;
            while (i100 < size2) {
                Object obj2 = arrayList.get(i100);
                i100++;
                bg bgVar = (bg) obj2;
                if (bgVar.D != 2) {
                    bfVar.CD(681234900);
                    F(bgVar, bfVar, 0);
                } else {
                    bfVar.CD(-356544007);
                }
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i63.c((Object) arrayList, (Object) settingsAppScreen, (Object) gVar, i, (byte) 25);
        }
    }

    public static final void F(bg bgVar, m mVar, int i) {
        g98.d dVar = bgVar.C;
        bf bfVar = (bf) mVar;
        bfVar.CG(1849897264);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(bgVar) : bfVar.N(bgVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            bfVar.CD(1564545400);
            r.L(w.B(dVar, bfVar, 0), bgVar.B, bgVar.F, ft.G(dn.H(s.CF, 1.0f), null, 3), false, false, null, null, 0, null, null, 0, null, null, 0L, null, null, false, null, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141849, bfVar), null, null, null, null, false, null, bfVar, 8, 0, 0, 133169136);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs((Object) bgVar, i, (byte) 11);
        }
    }

    public static final void G(dl dlVar, p69.b bVar, j20.w wVar, String str, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(239909492);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(dlVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(wVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(str) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            Object[] objArr = new Object[0];
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = new hj((byte) 20);
                bfVar.CQ(objBV);
            }
            cf cfVar = (cf) j3.b.H(objArr, (p69.b) objBV, bfVar, 48);
            Object[] objArr2 = new Object[0];
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new hj((byte) 21);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) j3.b.H(objArr2, (p69.b) objBV2, bfVar, 48);
            Object[] objArr3 = new Object[0];
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new hj((byte) 22);
                bfVar.CQ(objBV3);
            }
            c6 c6Var2 = (c6) j3.b.H(objArr3, (p69.b) objBV3, bfVar, 48);
            Object[] objArr4 = new Object[0];
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new hj((byte) 23);
                bfVar.CQ(objBV4);
            }
            c6 c6Var3 = (c6) j3.b.H(objArr4, (p69.b) objBV4, bfVar, 48);
            c6 c6VarBS = h9.j.BS(str, bfVar);
            boolean zL = bfVar.L(c6Var3) | bfVar.L(c6VarBS) | ((i24 & 112) == 32) | ((i24 & 14) == 4) | bfVar.N(wVar) | bfVar.L(c6Var) | bfVar.L(c6Var2) | bfVar.L(cfVar);
            Object objBV5 = bfVar.BV();
            if (zL || objBV5 == bsVar) {
                objBV5 = new kk(bVar, dlVar, c6VarBS, wVar, c6Var, c6Var2, cfVar, c6Var3, (byte) 6);
                bfVar.CQ(objBV5);
            }
            h9.j.L(bfVar, dlVar, (p69.j) objBV5);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new n((Object) dlVar, (Object) bVar, (Object) wVar, (Object) str, i, (byte) 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x016b  */
    public static final void H(final c7 c7Var, final c1 c1Var, final SettingsAppScreen settingsAppScreen, final p69.g gVar, m mVar, final int i) {
        ds dsVarG;
        c49 c49Var;
        bf bfVar = (bf) mVar;
        bfVar.CG(1599403660);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(c7Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.J(c1Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= (i & 512) == 0 ? bfVar.L(settingsAppScreen) : bfVar.N(settingsAppScreen) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            c1 c1Var2 = c1.CL;
            if (c1Var != c1Var2 || (c49Var = c7Var.CK) == null || ((g66.bg) c49Var.F).N()) {
                bfVar.CD(-532410474);
            } else {
                bfVar.CD(-571365751);
                boolean z = (i24 & 14) == 4;
                Object objBV = bfVar.BV();
                byte b = 1;
                if (z || objBV == l.B) {
                    objBV = new j20.l(c7Var, b);
                    bfVar.CQ(objBV);
                }
                l01.m.C(null, (p69.g) objBV, bfVar, 0, 1);
            }
            bfVar.Z(false);
            boolean z8 = false;
            if (c1Var == c1Var2 && ((Boolean) c7Var.K2.getValue()).booleanValue()) {
                bfVar.CD(-571359636);
                float f = h13.q.B;
                float F = h13.q.F(bfVar);
                b4.C.getClass();
                z8 = o6.h.D(F, 48.0f) >= 0;
                bfVar.Z(false);
            } else {
                bfVar.CD(-532278295);
                bfVar.Z(false);
            }
            if (z8) {
                bfVar.CD(-532212043);
                j20.r rVarT = T(c1Var, settingsAppScreen, gVar, null, bfVar, (i24 >> 3) & 1022, 8);
                h2 h2Var = (h2) c7Var.K4.getValue();
                bt btVarD = h2Var.D();
                b0 b0Var = null;
                if (btVarD != null) {
                    if (h2Var.B.N(h2Var.G(), h2.L, h2Var.C())) {
                        btVarD = null;
                    }
                    if (btVarD != null) {
                        b0Var = new b0(v.K(btVarD.D, 0, 100), f6.C6(btVarD.F));
                    }
                }
                i93.x.B5(rVarT, b0Var, bfVar, 0);
                bfVar.Z(false);
                ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b44 = 0;
                    ctVarB5.F = new p69.j() { // from class: j20.cb
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            switch (b56) {
                                case 0:
                                    ((Integer) obj2).intValue();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    com.anthropic.claude.settings.j.H(c7Var, c1Var, settingsAppScreen, gVar, (h9.m) obj, iC2);
                                    break;
                                default:
                                    ((Integer) obj2).intValue();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    com.anthropic.claude.settings.j.H(c7Var, c1Var, settingsAppScreen, gVar, (h9.m) obj, iC3);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(-532088074);
            bfVar.Z(false);
            String strBX = null;
            if (c1Var == c1.CK) {
                bfVar.CD(-532001522);
                c49 c49Var2 = c7Var.CK;
                if (c49Var2 != null) {
                    dsVarG = ((g66.bg) c49Var2.F).G();
                    if (c78.cf.G(dsVarG) == g1.FREE && dsVarG.H == null) {
                        dsVarG = null;
                    }
                } else {
                    dsVarG = null;
                }
                if (dsVarG == null) {
                    bfVar.CD(-532001523);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-532001522);
                    strBX = c2.BX(c78.cf.G(dsVarG), dsVarG.G, dsVarG.H, bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-531926255);
                bfVar.Z(false);
            }
            String strS = g35.f.S(c7Var.K3.CF.B(c1Var), bfVar);
            Object objD9 = b2.D9(c7Var.K3.F(c1Var));
            if (c1Var != c1.K2) {
                objD9 = null;
            }
            c1 c1Var3 = (c1) objD9;
            if (c1Var3 == null) {
                c1Var3 = c1Var;
            }
            L(c1Var, settingsAppScreen, gVar, strS, strBX, g.B(c1Var3), bfVar, (i24 >> 3) & 1022, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b56 = 1;
            ctVarB6.F = new p69.j() { // from class: j20.cb
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b510 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iC2 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.settings.j.H(c7Var, c1Var, settingsAppScreen, gVar, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iC3 = h9.j.C2(i39 | 1);
                            com.anthropic.claude.settings.j.H(c7Var, c1Var, settingsAppScreen, gVar, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    public static final void J(p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1778679593);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | (bfVar.N(bVar) ? 4 : 2);
        }
        boolean z = false;
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            k9.d dVarB = w.B(g98.d.F.GS, bfVar, 0);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412ff, bfVar);
            float f = h13.q.B;
            b3 b3Var = b4.B;
            r.L(dVarB, strS, bVar, dn.H(s.CF, 1.0f), false, false, null, null, 0, null, null, 0, h13.q.B(b4.B(bfVar).B.M(), 0L, 0L, 0L, 0L, 0L, bfVar, 62), null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar, ((i24 << 6) & 896) | 3080, 0, 0, 134213616);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new t(bVar, z, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    public static final void K(j20.r rVar, String str, g98.d dVar, p69.j jVar, h01.b3 b3Var, m mVar, int i, int i24) {
        k9.d dVarB;
        int i39;
        int i100;
        c1 c1Var = rVar.B;
        bf bfVar = (bf) mVar;
        bfVar.CG(24705659);
        int i101 = i;
        if ((i & 6) == 0) {
            i101 = (bfVar.L(rVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            if ((i24 & 2) == 0) {
                i100 = bfVar.L(str) ? 32 : 16;
            }
            i101 |= i100;
        }
        if ((i & 384) == 0) {
            if ((i24 & 4) == 0) {
                i39 = bfVar.L(dVar) ? 256 : 128;
            }
            i101 |= i39;
        }
        int i102 = i24 & 8;
        if (i102 != 0) {
            i101 |= 3072;
        } else if ((i & 3072) == 0) {
            i101 |= bfVar.N(jVar) ? 2048 : 1024;
        }
        int i103 = i24 & 16;
        if (i103 != 0) {
            i101 |= 24576;
        } else if ((i & 24576) == 0) {
            i101 |= bfVar.L(b3Var) ? 16384 : 8192;
        }
        if (bfVar.C1((i101 & 9363) != 9362, i101 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    str = g35.f.S(c1Var.CG, bfVar);
                    i101 &= -113;
                }
                if ((i24 & 4) != 0) {
                    dVar = c1Var.CF;
                    i101 &= -897;
                }
                if (i102 != 0) {
                    jVar = null;
                }
                if (i103 != 0) {
                    b3Var = h01.b2.CH;
                }
            } else {
                bfVar.C4();
                if ((i24 & 2) != 0) {
                    i101 &= -113;
                }
                if ((i24 & 4) != 0) {
                    i101 &= -897;
                }
            }
            bfVar.B0();
            if (dVar == null) {
                bfVar.CD(1567164575);
                dVarB = null;
            } else {
                bfVar.CD(-2027656286);
                dVarB = w.B(dVar, bfVar, (i101 >> 6) & 14);
            }
            bfVar.Z(false);
            r.L(dVarB, str, rVar.D, dn.H(s.CF, 1.0f).TS(rVar.F), false, rVar.C, null, null, 0, null, null, 0, null, null, 0L, jVar, b3Var, false, null, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141849, bfVar), null, null, null, null, true, null, bfVar, (i101 & 112) | 8, (i101 << 6) & 4128768, 196608, 99516368);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h36.l((byte) 7, i, i24, (Object) rVar, (Object) str, (Object) dVar, (Object) jVar, (Object) b3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    public static final void L(c1 c1Var, SettingsAppScreen settingsAppScreen, p69.g gVar, String str, String str2, SettingsAppScreen settingsAppScreen2, m mVar, int i, int i24) {
        i9.d dVarG;
        int i39;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1736870391);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.J(c1Var.ordinal()) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i100 |= (i & 64) == 0 ? bfVar.L(settingsAppScreen) : bfVar.N(settingsAppScreen) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i100 |= bfVar.N(gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i24 & 8) == 0) {
                i39 = bfVar.L(str) ? 2048 : 1024;
            }
            i100 |= i39;
        }
        int i101 = i24 & 16;
        if (i101 != 0) {
            i100 |= 24576;
        } else if ((i & 24576) == 0) {
            i100 |= bfVar.L(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            int i102 = 65536;
            if ((i24 & 32) == 0) {
                if ((262144 & i) == 0 ? bfVar.L(settingsAppScreen2) : bfVar.N(settingsAppScreen2)) {
                    i102 = 131072;
                }
            }
            i100 |= i102;
        }
        if (bfVar.C1((74899 & i100) != 74898, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 8) != 0) {
                    str = g35.f.S(c1Var.CG, bfVar);
                    i100 &= -7169;
                }
                if (i101 != 0) {
                    str2 = null;
                }
                if ((i24 & 32) != 0) {
                    settingsAppScreen2 = g.B(c1Var);
                    i100 &= -458753;
                }
            } else {
                bfVar.C4();
                if ((i24 & 8) != 0) {
                    i100 &= -7169;
                }
                if ((i24 & 32) != 0) {
                    i100 &= -458753;
                }
            }
            bfVar.B0();
            int i103 = i100 >> 6;
            j20.r rVarT = T(c1Var, settingsAppScreen, gVar, settingsAppScreen2, bfVar, (i100 & 1022) | (i103 & 7168), 0);
            if (str2 == null) {
                bfVar.CD(-1634449968);
                dVarG = null;
            } else {
                bfVar.CD(-1634449967);
                dVarG = k.G(1740099569, new h88.b8(str2, (byte) 26), bfVar);
            }
            bfVar.Z(false);
            K(rVarT, str, null, dVarG, new h01.b1(1, 2), bfVar, (i103 & 112) | 24576, 4);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h01.v(c1Var, settingsAppScreen, gVar, str, str2, settingsAppScreen2, i, i24);
        }
    }

    public static final void M(c7 c7Var, List list, SettingsAppScreen settingsAppScreen, p69.g gVar, List list2, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-2097096763);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.L(c7Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= (i & 64) == 0 ? bfVar.L(list) : bfVar.N(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= (i & 512) == 0 ? bfVar.L(settingsAppScreen) : bfVar.N(settingsAppScreen) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(gVar) ? 2048 : 1024;
        }
        int i100 = i24 & 16;
        if (i100 != 0) {
            i39 |= 24576;
        } else if ((i & 24576) == 0) {
            i39 |= (32768 & i) == 0 ? bfVar.L(list2) : bfVar.N(list2) ? 16384 : 8192;
        }
        if (bfVar.C1((i39 & 9363) != 9362, i39 & 1)) {
            if (i100 != 0) {
                list2 = b9.CF;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c1 c1Var = (c1) it.next();
                bfVar.C8(-1662832407, c1Var);
                H(c7Var, c1Var, settingsAppScreen, gVar, bfVar, i39 & 8078);
                if (c1Var == c1.CJ) {
                    bfVar.CD(-8074365);
                    for (bg bgVar : list2) {
                        if (bgVar.D == 4) {
                            bfVar.CD(1350869823);
                            F(bgVar, bfVar, 0);
                        } else {
                            bfVar.CD(-1072697874);
                        }
                        bfVar.Z(false);
                    }
                } else {
                    bfVar.CD(-8002290);
                }
                bfVar.Z(false);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h36.l((byte) 6, i, i24, (Object) c7Var, (Object) list, (Object) settingsAppScreen, (Object) gVar, (Object) list2);
        }
    }

    public static final void N(p pVar, i9.d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(877305668);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(dVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            h9.cs csVarB = C.B(pVar);
            b7 b7Var = h13.t.B;
            Boolean bool = Boolean.FALSE;
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = new bk1((byte) 14);
                bfVar.CQ(objBV);
            }
            h9.j.D(new h9.cs[]{csVarB, bc_.B2(b7Var, p51.b2.B, bool, (p69.g) objBV, bfVar, 3504)}, k.G(-1582333308, new bj(dVar, (byte) 22), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c8(pVar, dVar, i, (byte) 0);
        }
    }

    public static final void P(p69.g gVar, k41.c cVar, p69.b bVar, p69.b bVar2, c7 c7Var, bh bhVar, SettingsAppScreen settingsAppScreen, boolean z, List list, j20.c cVar2, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1036901343);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(gVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(cVar) : bfVar.N(cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(c7Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i24 |= bfVar.L(bhVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= (2097152 & i) == 0 ? bfVar.L(settingsAppScreen) : bfVar.N(settingsAppScreen) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.M(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i24 |= (134217728 & i) == 0 ? bfVar.L(list) : bfVar.N(list) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i24 |= (1073741824 & i) == 0 ? bfVar.L(cVar2) : bfVar.N(cVar2) ? 536870912 : 268435456;
        }
        if (bfVar.C1((306783379 & i24) != 306783378, i24 & 1)) {
            c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            byte b = 0;
            byte b44 = 1;
            dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            boolean zB = com.anthropic.claude.ui.utils.motion.c.B(bfVar);
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                boolean z8 = false;
                if (!zB && !z) {
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    try {
                        boolean z10 = false;
                        if (cVar.C.J() && dlVarB0.B.N() == 0) {
                            z10 = true;
                        }
                        j4.k.F(lVarB, lVarC, gVarG);
                        if (z10) {
                            z8 = true;
                        }
                    } catch (Throwable th) {
                        j4.k.F(lVarB, lVarC, gVarG);
                        throw th;
                    }
                }
                objBV = d37.b5.G(z8, bfVar);
            }
            c6 c6Var = (c6) objBV;
            int i39 = 57344 & i24;
            boolean z11 = i39 == 16384;
            Object objBV2 = bfVar.BV();
            byte b56 = 4;
            if (z11 || objBV2 == bsVar) {
                objBV2 = new c4(c7Var, b56);
                bfVar.CQ(objBV2);
            }
            l01.m.B("settings list viewed", (p69.b) objBV2, bfVar, 6);
            boolean z12 = i39 == 16384;
            Object objBV3 = bfVar.BV();
            if (z12 || objBV3 == bsVar) {
                objBV3 = new cd(c7Var, b);
                bfVar.CQ(objBV3);
            }
            l01.b.D((p69.g) objBV3, bfVar, 0);
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = new b77(c6Var, b44);
                bfVar.CQ(objBV4);
            }
            h9.j.L(bfVar, p51.b2.B, (p69.j) objBV4);
            boolean z13 = i39 == 16384;
            Object objBV5 = bfVar.BV();
            if (z13 || objBV5 == bsVar) {
                objBV5 = new j20.l(c7Var, (byte) 2);
                bfVar.CQ(objBV5);
            }
            l01.m.G((p69.g) objBV5, bfVar, 0);
            boolean z14 = i39 == 16384;
            Object objBV6 = bfVar.BV();
            if (z14 || objBV6 == bsVar) {
                objBV6 = new j20.l(c7Var, (byte) 3);
                bfVar.CQ(objBV6);
            }
            l01.m.G((p69.g) objBV6, bfVar, 0);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14269a, bfVar);
            boolean z15 = (i24 & 14) == 4;
            Object objBV7 = bfVar.BV();
            if (z15 || objBV7 == bsVar) {
                objBV7 = new j20.b5(gVar, (byte) 13);
                bfVar.CQ(objBV7);
            }
            g82.l lVar = new g82.l(g98.d.F.G3, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141483, bfVar), (j6.w) null, false, false, (String) null, false, 0, (String) null, (String) null, (String) null, (p69.j) new j29.b0((i10.d) g17.b.C(i10.d.class, bfVar), (d57.b3) g17.b.C(d57.b3.class, bfVar), (p69.b) objBV7, (c68.b1) g17.b.C(c68.b1.class, bfVar)), (Object) null, (p69.k) null, (p69.b) null, 63484);
            i9.d dVarG = k.G(1457508845, new x6((Object) dlVarB0, (Object) settingsAppScreen, z, (Object) cVar2, (Object) bhVar, (Object) c7Var, (Object) b1Var, (Object) bVar, (Object) list, (Object) c6Var, (Object) gVar, (Object) bVar2, (byte) 8), bfVar);
            k41.c cVar3 = k41.c.J;
            j58.f.D(strS, cVar, null, lVar, null, dVarG, bfVar, 196608 | (i24 & 112));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new x1(gVar, cVar, bVar, bVar2, c7Var, bhVar, settingsAppScreen, z, list, cVar2, i);
        }
    }

    public static final void Q(List list, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(571975204);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = i | ((i & 8) == 0 ? bfVar.L(list) : bfVar.N(list) ? 4 : 2);
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            j58.f.F(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142631, bfVar), bVar, null, null, null, null, null, null, null, false, 0, k.G(-869816417, new cj2(list, (byte) 14), bfVar), bfVar, i24 & 112, 48, 2044);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lb(list, bVar, i, (byte) 1);
        }
    }

    public static final float R(m mVar) {
        boolean z;
        j93.bh.K().getClass();
        bf bfVar = (bf) mVar;
        bfVar.CD(2065994538);
        if (((Boolean) ((p69.b) bfVar.Q(br.B)).invoke()).booleanValue()) {
            bfVar.CD(2065995685);
            z = !((Boolean) bfVar.Q(cq.B)).booleanValue();
            bfVar.Z(false);
        } else {
            bfVar.CD(-378641968);
            bfVar.Z(false);
            z = false;
        }
        bfVar.Z(false);
        if (z) {
            return 24.0f;
        }
        return h12.c.H;
    }

    public static final b7 S() {
        return B;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    public static final j20.r T(c1 c1Var, SettingsAppScreen settingsAppScreen, p69.g gVar, SettingsAppScreen settingsAppScreen2, m mVar, int i, int i24) {
        boolean z;
        boolean z8;
        if ((i24 & 8) != 0) {
            settingsAppScreen2 = g.B(c1Var);
        }
        boolean z10 = false;
        if (settingsAppScreen != null && settingsAppScreen.getClass() == settingsAppScreen2.getClass()) {
            z10 = true;
        }
        bf bfVar = (bf) mVar;
        Object objBV = bfVar.BV();
        bs bsVar = l.B;
        if (objBV == bsVar) {
            objBV = e8.l.K(bfVar);
        }
        f1.d dVar = (f1.d) objBV;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = h9.j.BH(null);
            bfVar.CQ(objBV2);
        }
        c6 c6Var = (c6) objBV2;
        p pVar = (p) bfVar.Q(C);
        if (z10) {
            bfVar.CD(-1160331321);
            boolean zN = bfVar.N(pVar);
            if (((i & 14) ^ 6) <= 4 || !bfVar.J(c1Var.ordinal())) {
                z8 = (i & 6) == 4;
            }
            boolean zN2 = z8 | zN | bfVar.N(dVar);
            Object objBV3 = bfVar.BV();
            if (zN2 || objBV3 == bsVar) {
                objBV3 = new f94.b5((Object) pVar, (Object) c1Var, (Object) dVar, (Object) c6Var, (byte) 14);
                bfVar.CQ(objBV3);
            }
            h9.j.L(bfVar, p51.b2.B, (p69.j) objBV3);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1159977673);
            bfVar.Z(false);
        }
        if (((i & 7168) ^ 3072) <= 2048 || !bfVar.L(settingsAppScreen2)) {
            z = (i & 3072) == 2048;
        }
        boolean zL = bfVar.L(pVar) | bfVar.M(z10) | z;
        boolean z11 = true;
        if ((((i & 896) ^ 384) <= 256 || !bfVar.L(gVar)) && (i & 384) != 256) {
            z11 = false;
        }
        boolean z12 = z11 | zL;
        Object objBV4 = bfVar.BV();
        if (z12 || objBV4 == bsVar) {
            objBV4 = new j20.r(c1Var, z10, new ck((Object) pVar, (Object) c1Var, (Object) gVar, (Object) settingsAppScreen2, (byte) 26), hs.D(m1.x.V(f1.f.C(s.CF, dVar), new i53.q(c6Var, (byte) 22)), pVar.C, c1Var));
            bfVar.CQ(objBV4);
        }
        return (j20.r) objBV4;
    }
}
