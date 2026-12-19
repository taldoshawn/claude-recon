package com.anthropic.claude.chat.bottomsheet.model;

import d12.bn;
import d12.s;
import d12.x;
import d37.jr;
import d44.dr;
import d65.b1;
import d98.b97;
import d98.c40;
import d98.cg3;
import e00.g1;
import e00.h5;
import e02.p;
import e4.b5;
import e40.k;
import e40.n;
import e56.b3;
import e56.t;
import g51.h;
import h12.r;
import h14.fw;
import h14.h3;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import h9.l;
import h9.m;
import j6.w;
import j93.br;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k32.cv;
import k32.d7;
import k61.b9;
import p52.b2;
import p69.g;
import p69.j;
import p70.q;
import p90.b8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:103:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:128:0x0231  */
    /* JADX WARN: Code duplicated, block: B:139:0x0252  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    public static final void B(b3 b3Var, h3 h3Var, j jVar, fw fwVar, boolean z, m mVar, int i) {
        boolean z8;
        Object next;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean zH;
        bf bfVar = (bf) mVar;
        bfVar.CG(-145198083);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b3Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(h3Var) : bfVar.N(h3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(fwVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.M(z) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = h9.j.B0(bfVar);
                bfVar.CQ(objBV);
            }
            b8 b8Var = (b8) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) objBV2;
            if (!((Boolean) c6Var.getValue()).booleanValue()) {
                z8 = h3Var.R();
            }
            List listJG = b3Var.JG();
            String strDT = b3Var.DT();
            boolean z13 = !b3Var.C6().isEmpty();
            Iterator it = b3Var.C6().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                String str = ((x) next).B;
                String strM6 = b3Var.M6();
                zH = false;
                if (strM6 != null) {
                    zH = q.H(str, strM6);
                }
            } while (!zH);
            x xVar = (x) next;
            String str2 = xVar != null ? xVar.C : null;
            if (!b3Var.B1()) {
                str2 = null;
            }
            String str3 = (String) b97.BP(z8, str2, bfVar, 0);
            String strM7 = b3Var.M6();
            d7 d7Var = strM7 != null ? new d7(strM7) : null;
            if (!b3Var.B1()) {
                d7Var = null;
            }
            String str4 = d7Var != null ? d7Var.B : null;
            Map mapN5 = b3Var.N5();
            boolean z14 = false;
            if (b3Var.B1() && b3Var.GT() && !b3Var.BP().isEmpty()) {
                z14 = true;
            }
            boolean zBooleanValue = ((Boolean) b97.BP(z8, Boolean.valueOf(z14), bfVar, 0)).booleanValue();
            bn bnVar = (bn) b97.BP(z8, b3Var.KP(), bfVar, 0);
            t tVarHF = b3Var.HF();
            if (!b3Var.B1() || !b3Var.GT()) {
                tVarHF = null;
            }
            t tVar = (t) b97.BP(z8, tVarHF, bfVar, 0);
            bn bnVarGR = b3Var.GR();
            if (!b3Var.B1() || !b3Var.GT()) {
                bnVarGR = null;
            }
            bn bnVar2 = (bn) b97.BP(z8, bnVarGR, bfVar, 0);
            boolean zBooleanValue2 = ((Boolean) b97.BP(z8, Boolean.valueOf(b3Var.NK()), bfVar, 0)).booleanValue();
            ArrayList arrayListCZ = b2.CZ(b3Var.JG(), b3Var.C6());
            String strM8 = b3Var.M6();
            int i39 = i24 & 14;
            boolean zN = bfVar.N(b8Var) | (i39 == 4) | ((57344 & i24) == 16384);
            int i100 = i24 & 112;
            if (i100 != 32) {
                z10 = false;
                if ((i24 & 64) != 0 && bfVar.N(h3Var)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean z15 = z10 | zN;
            Object objBV3 = bfVar.BV();
            if (z15 || objBV3 == bsVar) {
                objBV3 = new e02.t(z, b3Var, c6Var, b8Var, h3Var);
                bfVar.CQ(objBV3);
            }
            g gVarG = e40.d.G(arrayListCZ, strM8, (g) objBV3, bfVar, 0);
            boolean z16 = i39 == 4;
            Object objBV4 = bfVar.BV();
            if (z16 || objBV4 == bsVar) {
                objBV4 = new jr(1, b3Var, "58134a48420a", 8, (byte) 8);
                bfVar.CQ(objBV4);
            }
            g gVar = (g) objBV4;
            boolean z17 = i39 == 4;
            Object objBV5 = bfVar.BV();
            if (z17 || objBV5 == bsVar) {
                objBV5 = new h5(1, b3Var, null, "", "023d90ef172d", 0, (byte) 5);
                bfVar.CQ(objBV5);
            }
            p77.b bVar = (p70.m) objBV5;
            if (i100 != 32) {
                z11 = false;
                if ((i24 & 64) != 0 && bfVar.N(h3Var)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            Object objBV6 = bfVar.BV();
            if (z11 || objBV6 == bsVar) {
                objBV6 = new g1(h3Var, (byte) 1);
                bfVar.CQ(objBV6);
            }
            p69.b bVar2 = (p69.b) objBV6;
            if (i100 != 32) {
                z12 = false;
                if ((i24 & 64) != 0 && bfVar.N(h3Var)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            Object objBV7 = bfVar.BV();
            if (z12 || objBV7 == bsVar) {
                objBV7 = new g1(h3Var, (byte) 2);
                bfVar.CQ(objBV7);
            }
            D(listJG, strDT, z13, str3, str4, mapN5, zBooleanValue, bnVar, bnVar2, zBooleanValue2, gVarG, jVar, gVar, bVar2, (p69.b) objBV7, fwVar, null, z, tVar, (g) bVar, null, bfVar, 0, ((i24 << 9) & 29360128) | ((i24 >> 3) & 112) | ((i24 << 6) & 458752), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dr(b3Var, h3Var, jVar, fwVar, z, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x012f  */
    public static final void C(final b3 b3Var, final h3 h3Var, final j jVar, final fw fwVar, final k kVar, final boolean z, m mVar, final int i) {
        ct ctVarB5;
        j jVar2;
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(1903541108);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b3Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(h3Var) : bfVar.N(h3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(fwVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.L(kVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar.M(z) ? 131072 : 65536;
        }
        if (bfVar.C1((74899 & i24) != 74898, i24 & 1)) {
            if (kVar == null) {
                bfVar.CD(1940341660);
                B(b3Var, h3Var, jVar, fwVar, z, bfVar, (i24 & 8190) | ((i24 >> 3) & 57344));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar2 = new j() { // from class: e02.q
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.model.d.C(b3Var, h3Var, jVar, fwVar, kVar, z, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                com.anthropic.claude.chat.bottomsheet.model.d.C(b3Var, h3Var, jVar, fwVar, kVar, z, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(1940451214);
                bfVar.Z(false);
                boolean zC = s.C(b3Var.JG(), b3Var.C6());
                ArrayList arrayListCZ = b2.CZ(b3Var.JG(), b3Var.C6());
                String strDT = b3Var.DT();
                String strM6 = b3Var.M6();
                d7 d7Var = strM6 != null ? new d7(strM6) : null;
                if (!b3Var.B1()) {
                    d7Var = null;
                }
                String str = d7Var != null ? d7Var.B : null;
                Map mapN5 = b3Var.N5();
                ArrayList arrayListCZ2 = b2.CZ(b3Var.JG(), b3Var.C6());
                String strM7 = b3Var.M6();
                boolean z10 = (i24 & 14) == 4;
                if ((i24 & 112) != 32) {
                    z8 = false;
                    if ((i24 & 64) != 0 && bfVar.N(h3Var)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                boolean z11 = z8 | z10;
                Object objBV = bfVar.BV();
                if (z11 || objBV == l.B) {
                    objBV = new p(b3Var, h3Var, (byte) 1);
                    bfVar.CQ(objBV);
                }
                int i39 = i24 << 15;
                n.B(kVar, zC, arrayListCZ, strDT, str, mapN5, e40.d.G(arrayListCZ2, strM7, (g) objBV, bfVar, 0), jVar, fwVar, null, i9.k.G(1048365587, new d52.c(b3Var, h3Var, jVar, z, (byte) 7), bfVar), bfVar, ((i24 >> 12) & 14) | (29360128 & i39) | (i39 & 234881024), 6, 512);
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar2 = new j() { // from class: e02.q
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i310 | 1);
                            com.anthropic.claude.chat.bottomsheet.model.d.C(b3Var, h3Var, jVar, fwVar, kVar, z, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i310 | 1);
                            com.anthropic.claude.chat.bottomsheet.model.d.C(b3Var, h3Var, jVar, fwVar, kVar, z, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x019d  */
    public static final void D(List list, String str, boolean z, String str2, String str3, Map map, boolean z8, bn bnVar, bn bnVar2, boolean z10, g gVar, j jVar, g gVar2, p69.b bVar, p69.b bVar2, fw fwVar, w wVar, boolean z11, t tVar, g gVar3, k61.b8 b8Var, m mVar, int i, int i24, int i39) {
        boolean z12;
        h15.k kVarD;
        bf bfVar = (bf) mVar;
        bfVar.CG(-944924356);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = i | ((i & 8) == 0 ? bfVar.L(list) : bfVar.N(list) ? 4 : 2);
        }
        if ((i & 48) == 0) {
            i100 |= bfVar.L(str != null ? new cv(str) : null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i100 |= bfVar.M(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i100 |= bfVar.L(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i100 |= bfVar.L(str3 != null ? new d7(str3) : null) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i100 |= (262144 & i) == 0 ? bfVar.L(map) : bfVar.N(map) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i100 |= bfVar.M(z8) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i100 |= bfVar.L(bnVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i100 |= bfVar.L(bnVar2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i100 |= bfVar.M(z10) ? 536870912 : 268435456;
        }
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | (bfVar.N(gVar) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i101 |= bfVar.N(jVar) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i101 |= bfVar.N(gVar2) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i101 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i101 |= bfVar.N(bVar2) ? 16384 : 8192;
        }
        if ((i24 & 196608) == 0) {
            i101 |= bfVar.L(fwVar) ? 131072 : 65536;
        }
        int i102 = 1572864 | i101;
        if ((i24 & 12582912) == 0) {
            i102 |= bfVar.M(z11) ? 8388608 : 4194304;
        }
        if ((i24 & 100663296) == 0) {
            i102 |= bfVar.L(tVar) ? 67108864 : 33554432;
        }
        if ((i24 & 805306368) == 0) {
            i102 |= bfVar.N(gVar3) ? 536870912 : 268435456;
        }
        int i103 = i39;
        if ((i39 & 6) == 0) {
            i103 = i39 | 2;
        }
        if ((i100 & 306783379) == 306783378 && (i102 & 306783379) == 306783378) {
            z12 = (i103 & 3) != 2;
        }
        if (bfVar.C1(z12, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                b8Var = b9.B(bfVar);
                wVar = j6.s.CF;
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            boolean zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(br.B)).invoke()).booleanValue();
            h.B(bfVar, e4.q.BB(wVar, 0.0f, 0.0f, 0.0f, fwVar.C, 7), b5.B(new e4.m(h12.c.H, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 0));
            e40.j.D(list, str3, gVar, null, jVar, map, str, z11, bfVar, (i100 & 14) | ((i100 >> 9) & 112) | ((i102 << 6) & 896) | ((i102 << 9) & 57344) | (458752 & i100) | ((i100 << 15) & 3670016) | (i102 & 29360128), 8);
            if (z8) {
                bfVar.CD(-2092774038);
                String str4 = bnVar != null ? bnVar.C : null;
                t tVar2 = zBooleanValue ? null : tVar;
                if (tVar2 == null) {
                    bfVar.CD(-2092618481);
                    kVarD = null;
                } else {
                    bfVar.CD(-2092618480);
                    kVarD = tVar2.H.D(tVar2.G, bfVar, 0);
                }
                bfVar.Z(false);
                r.C(384, 3, bfVar, i9.k.G(-590681431, new b1((Object) tVar2, str4, (Object) bnVar, (Object) bVar, (Object) kVarD, (byte) 11), bfVar), null, false);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2091987940);
                bfVar.Z(false);
            }
            if (tVar == null || !zBooleanValue) {
                bfVar.CD(-2091851044);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2091933690);
                e40.d.C(new e40.b(tVar.B, tVar.G, gVar3, tVar.D, new c40(tVar, (byte) 29)), bfVar, 0);
                bfVar.Z(false);
            }
            if (z8 || bnVar2 == null) {
                bfVar.CD(-2091060420);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2091765794);
                r.C(384, 3, bfVar, i9.k.G(-98900111, new d52.c(bnVar2, z10, gVar2, b8Var, (byte) 8), bfVar), null, false);
                bfVar.Z(false);
            }
            if (z) {
                bfVar.CD(-2091016741);
                r.C(384, 3, bfVar, i9.k.G(804315728, new cg3(bVar2, str2, (byte) 1), bfVar), null, false);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2090677508);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e02.r(list, str, z, str2, str3, map, z8, bnVar, bnVar2, z10, gVar, jVar, gVar2, bVar, bVar2, fwVar, wVar, z11, tVar, gVar3, b8Var, i, i24, i39);
        }
    }
}
