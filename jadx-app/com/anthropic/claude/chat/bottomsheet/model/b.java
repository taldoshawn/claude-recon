package com.anthropic.claude.chat.bottomsheet.model;

import d14.h;
import d2.bb;
import d37.db;
import d44.fh;
import d79.bg;
import d98.ds6;
import d98.zs;
import e00.bm;
import e00.c1;
import e00.cq;
import e00.fm;
import e00.fr;
import e02.k;
import e56.b3;
import g35.f;
import g90.d2;
import g90.q;
import g90.r;
import h14.d9;
import h14.dq;
import h14.h3;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import h9.l;
import h9.m;
import j6.s;
import j6.w;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;
import p51.b2;
import p52.v;
import p69.g;
import p69.j;
import p79.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final void B(b3 b3Var, p69.b bVar, Set set, Set set2, j jVar, g gVar, i9.d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(308107474);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b3Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= (i & 512) == 0 ? bfVar.L(set) : bfVar.N(set) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= (i & 4096) == 0 ? bfVar.L(set2) : bfVar.N(set2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(jVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.N(gVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.N(dVar) ? 1048576 : 524288;
        }
        if (bfVar.C1((599187 & i24) != 599186, i24 & 1)) {
            Object objBV = bfVar.BV();
            Object obj = l.B;
            if (objBV == obj) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            c6 c6VarBS = h9.j.BS(set, bfVar);
            c6 c6VarBS2 = h9.j.BS(set2, bfVar);
            c6 c6VarBS3 = h9.j.BS(jVar, bfVar);
            int i39 = i24 >> 15;
            c6 c6VarBS4 = h9.j.BS(gVar, bfVar);
            int i100 = i24 & 14;
            int i101 = i24 & 112;
            boolean z = (i100 == 4) | (i101 == 32);
            Object objBV2 = bfVar.BV();
            if (z || objBV2 == obj) {
                objBV2 = new k(b3Var, bVar, c6VarBS, c6VarBS2, c6VarBS3, c6VarBS4, c6Var);
                bfVar.CQ(objBV2);
            }
            dVar.invoke((j) objBV2, bfVar, Integer.valueOf(i39 & 112));
            e02.c cVar = (e02.c) c6Var.getValue();
            if (cVar == null) {
                bfVar.CD(485517390);
                bfVar.Z(false);
            } else {
                bfVar.CD(485517391);
                h hVarB = cVar.B();
                boolean zL = ((458752 & i24) == 131072) | (i100 == 4) | bfVar.L(cVar) | ((57344 & i24) == 16384) | (i101 == 32);
                Object objBV3 = bfVar.BV();
                if (zL || objBV3 == obj) {
                    objBV3 = new fh(b3Var, cVar, jVar, bVar, gVar, c6Var, (byte) 12);
                    bfVar.CQ(objBV3);
                }
                g gVar2 = (g) objBV3;
                Object objBV4 = bfVar.BV();
                if (objBV4 == obj) {
                    objBV4 = new ds6(c6Var, (byte) 23);
                    bfVar.CQ(objBV4);
                }
                C(hVarB, set, gVar2, (p69.b) objBV4, bfVar, ((i24 >> 3) & 112) | 3072);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb((byte) 16, i, (Object) b3Var, (Object) bVar, (Object) set, (Object) set2, (Object) jVar, (Object) gVar, (Object) dVar);
        }
    }

    public static final void C(h hVar, Set set, g gVar, p69.b bVar, m mVar, int i) {
        List listT;
        bf bfVar = (bf) mVar;
        bfVar.CG(1651324456);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.GB(bfVar, gVar, i, g51.d.H7(bfVar, set, i, g51.d.F(bfVar, hVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            d14.b bVar2 = hVar.D;
            if (bVar2 == null || x.D1(bVar2.B) || !set.contains(bVar2.C)) {
                bVar2 = null;
            }
            String str = hVar.B;
            if (str == null) {
                str = "";
            }
            String str2 = hVar.C;
            if (bVar2 == null) {
                bfVar.CD(51819077);
                listT = v.S(new r(f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c1, bfVar), null, false, false, bVar, 14));
                bfVar.Z(false);
            } else {
                bfVar.CD(51943511);
                listT = v.T(new r(bVar2.B, null, false, false, (p69.b) g51.r.C(bfVar, g51.r.D(iGF, 256) | bfVar.L(bVar2), new fm(gVar, bVar2, (byte) 11)), 14), new r(f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b5, bfVar), q.CK, false, false, bVar, 12));
                bfVar.Z(false);
            }
            d2.D(bVar, str, listT, null, str2, 0, false, null, bfVar, (iGF >> 9) & 14, 232);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg((Object) hVar, (Object) set, (Object) gVar, bVar, i, (byte) 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0151  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    public static final void D(final g gVar, final h3 h3Var, final p69.b bVar, final Set set, final Set set2, final j jVar, final w wVar, final p69.l lVar, final g gVar2, final boolean z, final p69.b bVar2, final p69.b bVar3, final g gVar3, final p69.k kVar, m mVar, final int i, final int i24, final int i39) {
        int i100;
        boolean z8;
        int i101;
        bf bfVar = (bf) mVar;
        bfVar.CG(-897640937);
        int i102 = i;
        if ((i & 6) == 0) {
            i102 = (bfVar.N(gVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i102 |= (i & 64) == 0 ? bfVar.L(h3Var) : bfVar.N(h3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i102 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i102 |= (i & 4096) == 0 ? bfVar.L(set) : bfVar.N(set) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i102 |= (32768 & i) == 0 ? bfVar.L(set2) : bfVar.N(set2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i102 |= bfVar.N(jVar) ? 131072 : 65536;
        }
        int i103 = i102 | 1572864;
        if ((12582912 & i) == 0) {
            if ((i39 & 128) == 0) {
                i101 = bfVar.N(lVar) ? 8388608 : 4194304;
            }
            i103 |= i101;
        }
        int i104 = i39 & 256;
        if (i104 != 0) {
            i103 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i103 |= bfVar.N(gVar2) ? 67108864 : 33554432;
        }
        int i105 = i39 & 512;
        if (i105 != 0) {
            i103 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i103 |= bfVar.M(z) ? 536870912 : 268435456;
        }
        int i106 = i39 & 1024;
        if (i106 != 0) {
            i100 = i24 | 6;
        } else {
            i100 = i24;
            if ((i24 & 6) == 0) {
                i100 = i24 | (bfVar.N(bVar2) ? 4 : 2);
            }
        }
        int i107 = i39 & 2048;
        if (i107 != 0) {
            i100 |= 48;
        } else if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar3) ? 32 : 16;
        }
        int i108 = i39 & 4096;
        if (i108 != 0) {
            i100 |= 384;
        } else if ((i24 & 384) == 0) {
            i100 |= bfVar.N(gVar3) ? 256 : 128;
        }
        int i109 = i39 & 8192;
        if (i109 != 0) {
            i100 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((306783379 & i103) == 306783378) {
            z8 = (i100 & 1171) != 1170;
        }
        if (bfVar.C1(z8, i103 & 1)) {
            bfVar.C6();
            int i110 = i & 1;
            bs bsVar = l.B;
            if (i110 == 0 || bfVar.BC()) {
                if ((i39 & 128) != 0) {
                    i103 &= -29360129;
                    lVar = e02.l.CF;
                }
                if (i104 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == bsVar) {
                        objBV = e02.m.CF;
                        bfVar.CQ(objBV);
                    }
                    gVar2 = (g) objBV;
                }
                if (i105 != 0) {
                    z = false;
                }
                if (i106 != 0) {
                    bVar2 = null;
                }
                if (i107 != 0) {
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = new db((byte) 26);
                        bfVar.CQ(objBV2);
                    }
                    bVar3 = (p69.b) objBV2;
                }
                if (i108 != 0) {
                    Object objBV3 = bfVar.BV();
                    if (objBV3 == bsVar) {
                        objBV3 = new cq((byte) 3);
                        bfVar.CQ(objBV3);
                    }
                    gVar3 = (g) objBV3;
                }
                wVar = s.CF;
                if (i109 != 0) {
                    kVar = null;
                }
            } else {
                bfVar.C4();
                if ((i39 & 128) != 0) {
                    i103 &= -29360129;
                }
            }
            bfVar.B0();
            boolean z10 = true;
            if ((i103 & 112) != 32 && ((i103 & 64) == 0 || !bfVar.L(h3Var))) {
                z10 = false;
            }
            Object objBV4 = bfVar.BV();
            if (z10 || objBV4 == bsVar) {
                objBV4 = new fr(0, h3Var, null, "", "a9d556a77c5a", 0, (byte) 22);
                bfVar.CQ(objBV4);
            }
            p70.m mVar2 = (p70.m) objBV4;
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = new cq((byte) 4);
                bfVar.CQ(objBV5);
            }
            dq.G(h3Var, wVar, null, false, false, 0.0f, bVar2, null, (g) objBV5, null, false, new e02.g(gVar, h3Var, kVar, bVar, mVar2, set, set2, jVar, gVar3, bVar3, lVar, gVar2, z), bfVar, ((i103 >> 3) & 14) | 100663296 | ((i103 >> 15) & 112) | ((i100 << 18) & 3670016), 0, 1724);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j() { // from class: e02.h
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    com.anthropic.claude.chat.bottomsheet.model.b.D(gVar, h3Var, bVar, set, set2, jVar, wVar, lVar, gVar2, z, bVar2, bVar3, gVar3, kVar, (h9.m) obj, iC2, iC3, i39);
                    return b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    public static final void F(final g gVar, final h3 h3Var, final i9.d dVar, m mVar, final int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(375597494);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(gVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(h3Var) : bfVar.N(h3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(dVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            ModelSelectorBottomSheetDestination modelSelectorBottomSheetDestination = (ModelSelectorBottomSheetDestination) h3Var.M();
            int iB7 = zs.B7(modelSelectorBottomSheetDestination);
            bs bsVar = l.B;
            b2 b2Var = b2.B;
            if (iB7 != 0) {
                bfVar.CD(1035950930);
                if ((i24 & 112) != 32) {
                    z = false;
                    if ((i24 & 64) != 0 && bfVar.N(h3Var)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                Object objBV = bfVar.BV();
                if (z || objBV == bsVar) {
                    objBV = new bm(h3Var, (byte) 1);
                    bfVar.CQ(objBV);
                }
                ct ctVarD = d26.g.D(b2Var, (j) objBV, bfVar, false);
                if (ctVarD != null) {
                    final byte b = 0;
                    ctVarD.F = new j() { // from class: e02.f
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            b2 b2Var2 = b2.B;
                            int i39 = i;
                            i9.d dVar2 = dVar;
                            h3 h3Var2 = h3Var;
                            p69.g gVar2 = gVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                case 1:
                                    com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(171950554);
            bfVar.Z(false);
            Object obj = (b3) gVar.invoke(Boolean.valueOf(((ModelSelectorBottomSheetDestination.SelectModel) modelSelectorBottomSheetDestination).C()));
            if (obj == null) {
                bfVar.CD(1036243849);
                boolean z8 = true;
                if ((i24 & 112) != 32 && ((i24 & 64) == 0 || !bfVar.N(h3Var))) {
                    z8 = false;
                }
                Object objBV2 = bfVar.BV();
                if (z8 || objBV2 == bsVar) {
                    objBV2 = new bm(h3Var, (byte) 2);
                    bfVar.CQ(objBV2);
                }
                ct ctVarD2 = d26.g.D(b2Var, (j) objBV2, bfVar, false);
                if (ctVarD2 != null) {
                    final byte b44 = 1;
                    ctVarD2.F = new j() { // from class: e02.f
                        @Override // p69.j
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b410 = b44;
                            b2 b2Var2 = b2.B;
                            int i39 = i;
                            i9.d dVar2 = dVar;
                            h3 h3Var2 = h3Var;
                            p69.g gVar2 = gVar;
                            h9.m mVar2 = (h9.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (b410) {
                                case 0:
                                    com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                case 1:
                                    com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var2;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(1036400492);
            bfVar.Z(false);
            dVar.invoke(obj, bfVar, Integer.valueOf((i24 >> 3) & 112));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 2;
            ctVarB5.F = new j() { // from class: e02.f
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b410 = b56;
                    b2 b2Var2 = b2.B;
                    int i39 = i;
                    i9.d dVar2 = dVar;
                    h3 h3Var2 = h3Var;
                    p69.g gVar2 = gVar;
                    h9.m mVar2 = (h9.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (b410) {
                        case 0:
                            com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        case 1:
                            com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                        default:
                            com.anthropic.claude.chat.bottomsheet.model.b.F(gVar2, h3Var2, dVar2, mVar2, h9.j.C2(i39 | 1));
                            break;
                    }
                    return b2Var2;
                }
            };
        }
    }

    public static final c70.s G(String str) {
        return new c70.s("model_picker", str, 28);
    }

    public static final d9 H(String str, g gVar, h3 h3Var, boolean z, i9.d dVar) {
        return new d9(str, 0, null, null, null, null, null, z, false, false, null, false, null, null, true, new i9.d(1503654214, new c1((Object) gVar, (Object) h3Var, (Object) dVar, (byte) 16), true), 130942);
    }
}
