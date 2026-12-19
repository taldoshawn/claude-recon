package e32;

import android.content.Context;
import android.os.Build;
import android.os.ext.SdkExtensions;
import d54.bd4;
import d54.vs;
import d54.x7;
import d98.b66;
import d98.bm1;
import d98.c40;
import d98.cg3;
import d98.dj9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class k7 {
    public static final g16.v B = new g16.v(new fq(5));
    public static final g16.v C = new g16.v(new fq(6));

    public static final void B(int i, h9.m mVar, j6.w wVar, p69.j jVar) {
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1091306314);
        byte b = 0;
        if (g51.d.J6(bfVar, g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, jVar, i, i)))) {
            bfVar.C8(-773340861, Boolean.valueOf(jVar == null));
            n4.l lVar = new n4.l(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14149a, bfVar));
            if (jVar == null) {
                bfVar.CD(1796362946);
                bfVar.Z(false);
                dVarG = null;
            } else {
                bfVar.CD(1796362947);
                dVarG = i9.k.G(-1503709302, new d74.l(jVar, (byte) 5), bfVar);
                bfVar.Z(false);
            }
            D(lVar, dVarG, e4.dn.H(wVar, 1.0f), bfVar, 0);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b0(jVar, wVar, i, b);
        }
    }

    public static final p69.b B0(k0 k0Var, rd rdVar, k61.cc ccVar, p69.b bVar, h9.m mVar, int i) {
        int i24 = i & 8;
        h9.bs bsVar = h9.l.B;
        if (i24 != 0) {
            h9.bf bfVar = (h9.bf) mVar;
            Object objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = new c26.b5((byte) 13);
                bfVar.CQ(objBV);
            }
            bVar = (p69.b) objBV;
        }
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.C8(-622662214, k0Var);
        boolean zL = bfVar2.L(ccVar) | bfVar2.L(bVar);
        Object objBV2 = bfVar2.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = new e27.c(ccVar, bVar, (byte) 15);
            bfVar2.CQ(objBV2);
        }
        h9.c6 c6VarBH = k28.b.BH(ccVar, null, (p69.b) objBV2, bfVar2, 0, 2);
        bfVar2.Z(false);
        boolean zL2 = bfVar2.L(c6VarBH) | bfVar2.L(rdVar) | bfVar2.L(ccVar);
        Object objBV3 = bfVar2.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = new e19.bf(ccVar, c6VarBH, rdVar, (byte) 19);
            bfVar2.CQ(objBV3);
        }
        return (p69.b) objBV3;
    }

    public static final g3.d B1(p69.g gVar, h9.m mVar) {
        h9.c6 c6VarBS = h9.j.BS(gVar, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new d2(c6VarBS, (byte) 4);
            bfVar.CQ(objBV);
        }
        return (g3.d) objBV;
    }

    public static final boolean B2(p2 p2Var, boolean z) {
        if (V(p2Var)) {
            return !z || W(p2Var) || (p2Var instanceof nc) || p70.q.H(p2Var, nf.B);
        }
        return false;
    }

    public static final List B3(boolean z, k53.f fVar, r4 r4Var, p69.g gVar) {
        if (!z || ((Boolean) fVar.Q.getValue()).booleanValue()) {
            return p52.b9.CF;
        }
        return r4Var != null ? p52.v.S(r4Var) : (List) gVar.invoke(fVar.D());
    }

    public static final g3.d B4(g3.d dVar, g3.d dVar2) {
        if (dVar == null) {
            return dVar2;
        }
        return dVar2 == null ? dVar : new g3.b(dVar, dVar2);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:123:0x0240  */
    /* JADX WARN: Code duplicated, block: B:141:0x027b  */
    /* JADX WARN: Code duplicated, block: B:155:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:213:0x0507  */
    /* JADX WARN: Code duplicated, block: B:234:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:241:0x0631  */
    /* JADX WARN: Code duplicated, block: B:80:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x0165  */
    public static final void C(ng ngVar, p69.b bVar, p69.b bVar2, p69.g gVar, final p69.g gVar2, p69.b bVar3, c68.b1 b1Var, p69.b bVar4, p69.b bVar5, boolean z, p69.b bVar6, p69.b bVar7, p69.b bVar8, p69.j jVar, p69.g gVar3, p69.g gVar4, p69.g gVar5, j6.w wVar, h9.bm bmVar, p69.k kVar, p69.j jVar2, p69.j jVar3, h9.m mVar, int i, int i24, int i39) {
        boolean z8;
        boolean z10;
        p69.b bVar9;
        String str;
        k34.b bVar10;
        boolean z11;
        boolean z12;
        e41.k gVar6;
        String strBP;
        q6 q6Var;
        boolean z13;
        boolean z14;
        p69.b bVar11;
        e41.j jVar4;
        e41.g gVar7;
        List listC0;
        String strB38;
        e41.p nVar;
        e41.d dVar;
        p69.b bVar12;
        String strBP2;
        boolean z15;
        boolean z16;
        String strBP3;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-350564888);
        int iG4 = g51.d.G4(bfVar, z, i, 0, g51.d.H0(bfVar, bVar5, i, 0, g51.d.GW(bfVar, bVar4, i, 0, g51.d.HQ(bfVar, b1Var, i, g51.d.GM(bfVar, bVar3, i, g51.d.GJ(bfVar, gVar2, i, g51.d.GF(bfVar, gVar, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, ngVar, i, i))))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.N(bVar6) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.N(bVar7) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i100 |= bfVar.N(bVar8) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i100 |= bfVar.N(jVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i100 |= bfVar.N(gVar3) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            i100 |= bfVar.N(gVar4) ? 131072 : 65536;
        }
        if ((1572864 & i24) == 0) {
            i100 |= bfVar.N(gVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i24) == 0) {
            i100 |= bfVar.L(wVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i24) == 0) {
            i100 |= bfVar.L(bmVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i24) == 0) {
            i100 |= bfVar.N(kVar) ? 536870912 : 268435456;
        }
        int i101 = i39;
        if ((i39 & 6) == 0) {
            i101 = i39 | (bfVar.N(jVar2) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i101 |= bfVar.N(jVar3) ? 32 : 16;
        }
        if ((iG4 & 306783379) == 306783378 && (i100 & 306783379) == 306783378) {
            z8 = (i101 & 19) != 18;
        }
        if (bfVar.C1(z8, iG4 & 1)) {
            if (bVar3 == null) {
                bfVar.CD(1683511477);
                bfVar.Z(false);
                bVar9 = null;
            } else {
                bfVar.CD(1683511478);
                if ((iG4 & 3670016) != 1048576) {
                    z10 = false;
                    if ((iG4 & 2097152) != 0 && bfVar.N(b1Var)) {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
                bVar9 = (p69.b) g51.r.C(bfVar, bfVar.L(bVar3) | z10, new vs(b1Var, bVar3, (byte) 1));
                bfVar.Z(false);
            }
            final byte b = 0;
            switch (e19.cr.B3(ngVar)) {
                case 0:
                    bfVar.CD(1683775009);
                    R(wVar, bVar, bfVar, ((iG4 >> 3) & 14) | ((i100 >> 18) & 112));
                    bfVar.Z(false);
                    break;
                case 1:
                    bfVar.CD(1683983701);
                    G(new n4.l(g35.f.S(j77.b0.B9((k34.b) bfVar.Q(k34.c.B)), bfVar)), bVar, wVar, bfVar, (iG4 & 112) | ((i100 >> 15) & 896));
                    bfVar.Z(false);
                    break;
                case 2:
                    bfVar.CD(1684345440);
                    nx nxVar = (nx) ngVar;
                    String strS = nxVar.B;
                    boolean z17 = nxVar.G;
                    String strS2 = nxVar.F;
                    String str2 = nxVar.D;
                    c84.fc fcVar = nxVar.C;
                    if (strS2 == null || fcVar != null) {
                        str = null;
                    } else {
                        str = strS2;
                        if (str2 != null) {
                            str = null;
                        }
                    }
                    q2 q2Var = null;
                    if (!(fcVar == null && str2 == null && strS2 == null && !z17) && str == null) {
                        bfVar.CD(1684541173);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1684508190);
                        if (kVar == null) {
                            bfVar.CD(1684508189);
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(-1885323676);
                            q2Var = (q2) kVar.invoke(Boolean.valueOf(str != null), bfVar, Integer.valueOf((i100 >> 24) & 112));
                            bfVar.Z(false);
                        }
                        bfVar.Z(false);
                    }
                    if ((q2Var != null ? q2Var.D() : null) != null && str == null) {
                        bfVar.CD(1684616535);
                        h0.ct.B3((i100 >> 21) & 14, q2Var.D(), wVar, bfVar, false);
                    } else if (q2Var != null) {
                        bfVar.CD(1684724322);
                        e36.dm.F(q2Var.G(), q2Var.F(), q2Var.C(), p52.t.C0(new e36.cm[]{q2Var.B(), str != null ? new e36.cm(str, (g86.bt) null, (Boolean) null, bVar, 14) : null}), 1, wVar, null, bfVar, ((i100 >> 6) & 458752) | 28672, 64);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1685124501);
                        if (str2 != null) {
                            bfVar.CD(-1885303168);
                            f07.bs.D(strS, (p69.g) g51.r.C(bfVar, g51.r.D(iG4, 67108864), new d72.mk(bVar5, (byte) 1)), bfVar, 0);
                        } else {
                            bfVar.CD(1685197754);
                        }
                        bfVar.Z(false);
                        if (strS == null) {
                            bfVar.CD(-1885298439);
                            if (z) {
                                bfVar.CD(-1885297009);
                                bfVar.Z(false);
                                bVar10 = k34.b.Session;
                            } else {
                                bfVar.CD(-1885295889);
                                bVar10 = (k34.b) bfVar.Q(k34.c.B);
                                bfVar.Z(false);
                            }
                            strS = g35.f.S(d72.nt.BD(bVar10), bfVar);
                        } else {
                            bfVar.CD(-1885299121);
                        }
                        bfVar.Z(false);
                        p69.b bVar13 = fcVar == c84.fc.CG ? bVar2 : null;
                        String str3 = nxVar.D;
                        if (strS2 == null) {
                            if (z17) {
                                bfVar.CD(-1885278718);
                                strS2 = g35.f.S(((k34.b) bfVar.Q(k34.c.C)).CF, bfVar);
                                bfVar.Z(false);
                            } else {
                                bfVar.CD(1685963701);
                                bfVar.Z(false);
                                strS2 = null;
                            }
                        }
                        Q(strS, bVar13, str3, bVar4, strS2, bVar, jVar2, wVar, bfVar, (29360128 & i100) | ((i101 << 18) & 3670016) | ((iG4 >> 12) & 7168) | ((iG4 << 12) & 458752));
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                    break;
                case 3:
                    bfVar.CD(1686218026);
                    int i102 = i100 >> 12;
                    h9.j.J(gVar3, (p69.g) g51.r.C(bfVar, g51.r.D(i100, 16384), new b61.f(gVar3, (byte) 27)), bfVar);
                    c78.d dVar2 = ((nc) ngVar).B;
                    String str4 = dVar2.B;
                    boolean zD = g51.r.D(i100, 131072);
                    if ((iG4 & 14) != 4) {
                        z11 = false;
                        if ((iG4 & 8) != 0 && bfVar.N(ngVar)) {
                            z11 = true;
                        }
                    } else {
                        z11 = true;
                    }
                    f07.bs.D(str4, (p69.g) g51.r.C(bfVar, z11 | zD, new d50.dq(gVar4, ngVar, (byte) 23)), bfVar, 0);
                    e36.dm.B(dVar2, wVar, gVar5, bfVar, ((i100 >> 18) & 112) | (i102 & 896), 0);
                    bfVar.Z(false);
                    break;
                case 4:
                    bfVar.CD(-1885252528);
                    B(((i101 >> 3) & 14) | ((i100 >> 18) & 112), bfVar, wVar, jVar3);
                    bfVar.Z(false);
                    break;
                case 5:
                    bfVar.CD(1686826649);
                    p0 p0Var = (p0) ngVar;
                    boolean z18 = p0Var.D;
                    final m6 m6Var = p0Var.B;
                    String str5 = p0Var.C;
                    Boolean boolValueOf = Boolean.valueOf(m6Var != null);
                    if (z18) {
                        z12 = m6Var == null;
                    }
                    f07.bs.B(str5, boolValueOf, Boolean.valueOf(z12), (p69.g) g51.r.C(bfVar, g51.r.D(i100, 4), new d72.mk(bVar6, (byte) 2)), bfVar, 0);
                    if (m6Var == null) {
                        bfVar.CD(1687153357);
                        bfVar.Z(false);
                        gVar6 = null;
                    } else {
                        bfVar.CD(1687153358);
                        gVar6 = new e41.g((p69.b) g51.r.C(bfVar, g51.r.D(iG4, 16384) | bfVar.N(m6Var), new p69.b() { // from class: e32.b1
                            @Override // p69.b
                            public final Object invoke() {
                                byte b44 = b;
                                p51.b2 b2Var = p51.b2.B;
                                m6 m6Var2 = m6Var;
                                p69.g gVar8 = gVar2;
                                switch (b44) {
                                    case 0:
                                        gVar8.invoke(m6Var2);
                                        break;
                                    default:
                                        gVar8.invoke(m6Var2);
                                        break;
                                }
                                return b2Var;
                            }
                        }));
                        bfVar.Z(false);
                    }
                    if (gVar6 == null) {
                        bfVar.CD(-1885235262);
                        p80.n nVar2 = p0Var.F;
                        if (nVar2 == null) {
                            bfVar.CD(1687338520);
                            bfVar.Z(false);
                            strBP = null;
                        } else {
                            bfVar.CD(1687338521);
                            strBP = e36.dm.BP(nVar2, bfVar, 0);
                            bfVar.Z(false);
                        }
                        gVar6 = new e41.h(z18, strBP, bVar);
                    } else {
                        bfVar.CD(-1885238827);
                    }
                    bfVar.Z(false);
                    d72.ns.B7(gVar6, bVar9, p0Var.C, wVar, bmVar, bfVar, (i100 >> 12) & 64512);
                    bfVar.Z(false);
                    break;
                case 6:
                    bfVar.CD(1687827050);
                    nv nvVar = (nv) ngVar;
                    boolean z19 = nvVar.K;
                    String str6 = nvVar.F;
                    c84.d3 d3Var = nvVar.D;
                    final m6 m6Var2 = nvVar.G;
                    q8 q8Var = nvVar.H;
                    boolean z20 = q8Var instanceof q6;
                    q5 q5Var = q5.CH;
                    if (z20) {
                        q6Var = (q6) q8Var;
                    } else {
                        if (!(q8Var instanceof q7) && !q8Var.equals(q5Var)) {
                            o80.k.X();
                            return;
                        }
                        q6Var = null;
                    }
                    boolean zBR = d72.pf.BR(q8Var);
                    if (m6Var2 == null) {
                        z13 = true;
                        if (d3Var != null && str6 != null) {
                            z13 = false;
                        }
                    } else {
                        z13 = false;
                    }
                    if (zBR) {
                        bfVar.CD(1688257888);
                        String str7 = nvVar.B;
                        c84.d3 d3Var2 = nvVar.D;
                        String str8 = nvVar.F;
                        Boolean boolValueOf2 = Boolean.valueOf(m6Var2 != null);
                        String str9 = nvVar.J;
                        Boolean boolValueOf3 = Boolean.valueOf((q6Var != null ? q6Var.B39() : null) != null);
                        Boolean boolValueOf4 = Boolean.valueOf(q6Var != null);
                        if (z19) {
                            z15 = z13;
                        }
                        f07.bs.G(new Object[]{str7, d3Var2, str8, boolValueOf2, str9, boolValueOf3, boolValueOf4, Boolean.valueOf(z15)}, (p69.g) g51.r.C(bfVar, g51.r.D(i100, 4), new d72.mk(bVar6, (byte) 3)), bfVar);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(1688713402);
                        bfVar.Z(false);
                    }
                    String str10 = nvVar.J;
                    if (str10 == null || p79.x.D1(str10)) {
                        str10 = null;
                    }
                    m4.dm dmVar = (m4.dm) bfVar.Q(m4.cm.V);
                    boolean zM = bfVar.M(zBR);
                    if ((iG4 & 3670016) != 1048576) {
                        z14 = false;
                        if ((iG4 & 2097152) != 0 && bfVar.N(b1Var)) {
                            z14 = true;
                        }
                    } else {
                        z14 = true;
                    }
                    p69.g gVar8 = (p69.g) g51.r.C(bfVar, bfVar.L(str10) | z14 | zM | bfVar.N(dmVar), new d55.jz(zBR, (Object) b1Var, (Object) str10, (Object) dmVar, (byte) 6));
                    if (str10 == null) {
                        bfVar.CD(1689482356);
                        bfVar.Z(false);
                        bVar11 = null;
                    } else {
                        bfVar.CD(1689482357);
                        bVar11 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar8) | bfVar.L(str10), new d71.g5(gVar8, str10, (byte) 9));
                        bfVar.Z(false);
                    }
                    if (d3Var == null || str6 == null) {
                        bfVar.CD(1689723382);
                        bfVar.Z(false);
                        jVar4 = null;
                    } else {
                        bfVar.CD(1689602916);
                        jVar4 = new e41.j(str6, (p69.b) g51.r.C(bfVar, g51.r.D(iG4, 2048) | bfVar.L(d3Var), new e19.c5((Object) gVar, (Object) d3Var, (byte) 18)));
                        bfVar.Z(false);
                    }
                    if (m6Var2 == null) {
                        bfVar.CD(1689812909);
                        bfVar.Z(false);
                        gVar7 = null;
                    } else {
                        bfVar.CD(1689812910);
                        final byte b44 = 1;
                        gVar7 = new e41.g((p69.b) g51.r.C(bfVar, g51.r.D(iG4, 16384) | bfVar.N(m6Var2), new p69.b() { // from class: e32.b1
                            @Override // p69.b
                            public final Object invoke() {
                                byte b410 = b44;
                                p51.b2 b2Var = p51.b2.B;
                                m6 m6Var3 = m6Var2;
                                p69.g gVar9 = gVar2;
                                switch (b410) {
                                    case 0:
                                        gVar9.invoke(m6Var3);
                                        break;
                                    default:
                                        gVar9.invoke(m6Var3);
                                        break;
                                }
                                return b2Var;
                            }
                        }));
                        bfVar.Z(false);
                    }
                    e41.k[] kVarArr = new e41.k[2];
                    if (q6Var != null) {
                        kVarArr[0] = gVar7;
                        kVarArr[1] = jVar4;
                        listC0 = p52.t.C0(kVarArr);
                    } else {
                        kVarArr[0] = jVar4;
                        kVarArr[1] = gVar7;
                        listC0 = p52.t.C0(kVarArr);
                    }
                    bfVar.CD(-1885140636);
                    if (listC0.isEmpty()) {
                        p80.n nVar3 = nvVar.L;
                        if (nVar3 == null) {
                            bfVar.CD(1921852047);
                            bfVar.Z(false);
                            strBP2 = null;
                        } else {
                            bfVar.CD(1921852048);
                            strBP2 = e36.dm.BP(nVar3, bfVar, 0);
                            bfVar.Z(false);
                        }
                        listC0 = p52.v.S(new e41.h(z19, strBP2, bVar));
                    }
                    bfVar.Z(false);
                    String str11 = nvVar.B;
                    boolean z21 = q8Var instanceof q7;
                    if (z21) {
                        strB38 = ((q7) q8Var).B38();
                    } else {
                        if (!z20 && !q8Var.equals(q5Var)) {
                            o80.k.X();
                            return;
                        }
                        strB38 = null;
                    }
                    k26.bh bhVar = nvVar.C;
                    e41.k kVar2 = (e41.k) p52.b2.C1(listC0);
                    e41.k kVar3 = (e41.k) p52.b2.C4(listC0, 1);
                    p69.b bVar14 = bVar9;
                    if (z20) {
                        bfVar.CD(-1885112628);
                        q6 q6Var2 = (q6) q8Var;
                        if (q6Var2.B39() != null) {
                            bfVar.CD(1691121048);
                            dVar = new e41.d(i9.k.G(260219766, new d43.l(bVar7, (byte) 23), bfVar));
                            bfVar.Z(false);
                        } else {
                            bfVar.CD(1691284542);
                            bfVar.Z(false);
                            dVar = null;
                        }
                        p69.b bVar15 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar8) | bfVar.L(str10), new d71.g5(gVar8, str10, (byte) 10));
                        String strB39 = q6Var2.B38();
                        if (strB39 == null) {
                            bfVar.CD(1691561216);
                            bfVar.Z(false);
                            bVar12 = null;
                        } else {
                            bfVar.CD(1691561217);
                            bVar12 = (p69.b) g51.r.C(bfVar, g51.r.D(i100, 256) | bfVar.N(dmVar) | bfVar.L(strB39), new e04.q(bVar8, dmVar, strB39, (byte) 17));
                            bfVar.Z(false);
                        }
                        nVar = new e41.m(dVar, bVar14, bVar15, bVar12);
                        bfVar.Z(false);
                    } else if (z21) {
                        bfVar.CD(-1885086128);
                        bfVar.Z(false);
                        nVar = new e41.n(bVar14, bVar11);
                    } else {
                        if (!q8Var.equals(q5Var)) {
                            throw d37.b5.W(-1885115047, false, bfVar);
                        }
                        bfVar.CD(-1885077338);
                        bfVar.Z(false);
                        nVar = new e41.n(null, bVar11);
                    }
                    d75.j.S(str11, bhVar, kVar2, nVar, wVar, kVar3, strB38, bVar8, bmVar, bfVar, ((i100 >> 9) & 57344) | ((i100 << 18) & 234881024) | ((i100 << 3) & 1879048192), 0, 1056);
                    bfVar.Z(false);
                    break;
                case 7:
                    bfVar.CD(1692413314);
                    nw nwVar = (nw) ngVar;
                    boolean z22 = nwVar.F;
                    qx qxVar = nwVar.B;
                    String str12 = nwVar.C;
                    ArrayList arrayListB39 = qxVar.B39();
                    if (z22) {
                        z16 = qxVar.B40() == null;
                    }
                    f07.bs.B(str12, arrayListB39, Boolean.valueOf(z16), (p69.g) g51.r.C(bfVar, g51.r.D(i100, 4), new d72.mk(bVar6, (byte) 4)), bfVar, 0);
                    String str13 = nwVar.C;
                    k26.bh bhVar2 = nwVar.D;
                    p80.n nVar4 = nwVar.G;
                    if (nVar4 == null) {
                        bfVar.CD(1692975064);
                        bfVar.Z(false);
                        strBP3 = null;
                    } else {
                        bfVar.CD(1692975065);
                        strBP3 = e36.dm.BP(nVar4, bfVar, 0);
                        bfVar.Z(false);
                    }
                    int i103 = i100 >> 6;
                    d72.nr.N(qxVar, str13, bhVar2, jVar, new e41.h(z22, strBP3, bVar), wVar, bmVar, bfVar, (i100 & 7168) | (i103 & 458752) | (i103 & 3670016));
                    bfVar.Z(false);
                    break;
                default:
                    throw d37.b5.W(-1885340071, false, bfVar);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e05.p(ngVar, bVar, bVar2, gVar, gVar2, bVar3, b1Var, bVar4, bVar5, z, bVar6, bVar7, bVar8, jVar, gVar3, gVar4, gVar5, wVar, bmVar, kVar, jVar2, jVar3, i, i24, i39);
        }
    }

    public static final void D(n4.l lVar, p69.k kVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1839702413);
        if (g51.d.JF(bfVar, g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, kVar, i, g51.d.F(bfVar, lVar, i, i))))) {
            boolean zBZ = k67.fq.BZ(1500L, bfVar, 6);
            g51.h.B(bfVar, wVar, e4.z.D(j6.c.CN, false));
            lv.C(new e4.d3(12.0f, 12.0f, 12.0f, 4.0f), null, i9.k.G(-1582297476, new d71.d7(zBZ, (Object) lVar, (Object) kVar, (byte) 5), bfVar), bfVar, 390, 2);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.j9((Object) lVar, (Object) kVar, (Object) wVar, i, (byte) 18);
        }
    }

    public static final void F(r4 r4Var, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1587846428);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, r4Var, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            e4.df dfVarB = e4.dc.B(e4.q.B, j6.c.JZ, bfVar, 48);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, dfVarB);
            g51.h.B(bfVar, new e4.cj(1.0f, true), e4.z.D(j6.c.CF, false));
            J(r4Var, bfVar, iG7 & 14);
            bfVar.Z(true);
            g86.cl.X(bVar, e4.q.BB(sVar, 12.0f, 0.0f, 0.0f, 0.0f, 14), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b74, bfVar), null, bfVar, ((iG7 >> 3) & 14) | 48, 24);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.b1(r4Var, bVar, i, (byte) 20);
        }
    }

    public static final void G(n4.l lVar, p69.b bVar, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(340951083);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, lVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            D(lVar, i9.k.G(21626550, new d51.br(bVar, (byte) 10), bfVar), e4.dn.H(wVar, 1.0f), bfVar, (iBN & 14) | 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.j9((Object) lVar, (Object) bVar, (Object) wVar, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x022f  */
    public static final void H(final k53.f fVar, final boolean z, final float f, final r4 r4Var, final p69.b bVar, final p69.b bVar2, final p69.g gVar, final p69.g gVar2, h9.m mVar, final int i) {
        p69.g gVar3;
        String strQ;
        String str;
        k53.d dVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1071540096);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(fVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.H(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.L(r4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(bVar) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i24 |= bfVar.N(bVar2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= bfVar.N(gVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= bfVar.N(gVar2) ? 8388608 : 4194304;
        }
        if (bfVar.C1((4793491 & i24) != 4793490, i24 & 1)) {
            Object[] objArr = {fVar};
            int i39 = i24 & 14;
            boolean z8 = i39 == 4;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            byte b = 0;
            if (z8 || objBV == bsVar) {
                objBV = new kb(fVar, b);
                bfVar.CQ(objBV);
            }
            h9.c6 c6VarB4 = k67.bc_.B4(objArr, (p69.b) objBV, bfVar);
            boolean z10 = false;
            if (z && (r4Var != null || ((Boolean) c6VarB4.getValue()).booleanValue())) {
                z10 = true;
            }
            List listB3 = B3(z10, fVar, r4Var, gVar2);
            if (r4Var != null || listB3.isEmpty()) {
                bfVar.CD(2055060962);
            } else {
                bfVar.CD(-1042087391);
                boolean z11 = (458752 & i24) == 131072;
                Object objBV2 = bfVar.BV();
                if (z11 || objBV2 == bsVar) {
                    objBV2 = new d72.mk(bVar2, (byte) 5);
                    bfVar.CQ(objBV2);
                }
                f07.bs.F((p69.g) objBV2, bfVar);
            }
            bfVar.Z(false);
            List list = null;
            if (z10 && r4Var == null) {
                list = (List) gVar2.invoke(fVar.D());
            }
            r4 r4Var2 = (r4) (list != null ? fVar.F(list) : null);
            if (listB3.isEmpty()) {
                bfVar.CD(2055359554);
            } else {
                bfVar.CD(-1042077852);
                L(fVar, bfVar, i39);
            }
            bfVar.Z(false);
            if (r4Var == null) {
                bfVar.CD(2055689239);
                boolean z12 = (i39 == 4) | ((3670016 & i24) == 1048576);
                Object objBV3 = bfVar.BV();
                if (z12 || objBV3 == bsVar) {
                    objBV3 = new e00.cv((Object) fVar, (Object) gVar, (byte) 21);
                    bfVar.CQ(objBV3);
                }
                gVar3 = (p69.g) objBV3;
                bfVar.Z(false);
            } else {
                bfVar.CD(2055768381);
                bfVar.Z(false);
                gVar3 = null;
            }
            boolean z13 = i39 == 4;
            Object objBV4 = bfVar.BV();
            Class cls = null;
            if (z13 || objBV4 == bsVar) {
                objBV4 = new fm(0, fVar, cls, "", "a1a4d184403a", b, (byte) 7);
                bfVar.CQ(objBV4);
            }
            p69.b bVar3 = (p69.b) ((p70.m) objBV4);
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = new fq((byte) 16);
                bfVar.CQ(objBV5);
            }
            p69.g gVar4 = (p69.g) objBV5;
            Object objF = r4Var2;
            if (r4Var2 == null) {
                objF = null;
                if (k67.bc_.M(bfVar)) {
                    List list2 = null;
                    if (z10 && r4Var == null) {
                        list2 = (List) gVar2.invoke(fVar.D());
                    }
                    if (list2 != null && (((dVar = (k53.d) fVar.K.getValue()) == null || !dVar.C().equals(fVar.C()) || fVar.F(list2) != null) && (objF = fVar.F(list2)) == null)) {
                        Object objC3 = p52.b2.C3(list2);
                        String str2 = (String) fVar.P.getValue();
                        if (str2 == null || str2.length() == 0) {
                            objC3 = null;
                        }
                        objF = (r4) objC3;
                    }
                    objF = (r4) objF;
                }
            }
            String strC9 = null;
            if (r4Var2 != null) {
                String str3 = r4Var2.C;
                String str4 = r4Var2.B;
                if (str3 != null) {
                    str = str3;
                    if (p79.x.D1(str3)) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                String strW = e8.l.W("/", str4);
                if (p70.q.H(str3, str4)) {
                    strW = null;
                }
                String str5 = r4Var2.D;
                if (str5 == null || p79.x.D1(str5)) {
                    str5 = null;
                }
                strC9 = p52.b2.C9(p52.t.C0(new String[]{str, strW, str5}), ", ", null, null, null, 62);
            }
            if (r4Var == null) {
                strQ = d37.b5.Q(bfVar, -1042055374, R.string._0_resource_name_obfuscated_res_0x7f1423c8, bfVar, false);
            } else {
                bfVar.CD(2056075901);
                bfVar.Z(false);
                strQ = null;
            }
            h03.cl.B(listB3, f, gVar3, bVar3, null, gVar4, 0.0f, 0.0f, objF, strC9, strQ, i9.k.G(-772413523, new d2.bd(r4Var, bVar, (byte) 7), bfVar), bfVar, ((i24 >> 3) & 112) | 196608, 384, 2256);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e32.kd
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    k7.H(fVar, z, f, r4Var, bVar, bVar2, gVar, gVar2, (h9.m) obj, iC2);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void J(r4 r4Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-413730598);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, r4Var, i, i))) {
            g51.h.B(bfVar, j6.s.CF, e4.b5.B(new e4.m(2.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            if (r4Var.C != null) {
                bfVar.CD(2125085676);
                String str = r4Var.C;
                j93.b3 b3Var = j93.b4.B;
                f04.f2.R(str, i9.k.G(-1754852049, new c40((Object) r4Var, (byte) 16), bfVar), null, null, n4.bs.B(j93.b4.D(bfVar).W.B.N, j93.b4.B(bfVar).B.DR(), 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777214), 0, 0.0f, bfVar, 48, 108);
                bfVar.Z(false);
            } else {
                bfVar.CD(2125325368);
                String str2 = r4Var.B;
                j93.b3 b3Var2 = j93.b4.B;
                d72.rz.B4(0, 12, 0L, bfVar, null, str2, j93.b4.D(bfVar).W.B.N);
                bfVar.Z(false);
            }
            String str3 = r4Var.D;
            if (str3 == null || p79.x.D1(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                bfVar.CD(2125475221);
                bfVar.Z(false);
            } else {
                bfVar.CD(2125475222);
                h0.kt.C(str3, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 24960, 110586);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e00.fs(r4Var, i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f1  */
    public static final void K(p69.b bVar, p69.b bVar2, p69.b bVar3, p69.k kVar, c68.b1 b1Var, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1355717844);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(kVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= (i & 32768) == 0 ? bfVar.L(b1Var) : bfVar.N(b1Var) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            p52.d dVar = new p52.d(k9.CJ, (byte) 0);
            while (dVar.hasNext()) {
                k9 k9Var = (k9) dVar.next();
                p69.b bVar4 = bVar3;
                if (k9Var.ordinal() == 0) {
                    bVar4 = bVar2;
                }
                bfVar.C8(1666104764, k9Var);
                k56.pd pdVar = k9Var.CF;
                String str = (String) kVar.invoke(k9Var, bfVar, Integer.valueOf((i24 >> 6) & 112));
                int i39 = i24 & 14;
                boolean zL = bfVar.L(bVar4) | (i39 == 4);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (zL || objBV == bsVar) {
                    objBV = new x7(bVar4, bVar, (byte) 8);
                    bfVar.CQ(objBV);
                }
                p69.b bVar5 = (p69.b) objBV;
                boolean zL2 = (i39 == 4) | bfVar.L(bVar4);
                if ((57344 & i24) != 16384) {
                    z = false;
                    if ((i24 & 32768) != 0 && bfVar.N(b1Var)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                boolean zJ = z | zL2 | bfVar.J(k9Var.ordinal());
                Object objBV2 = bfVar.BV();
                if (zJ || objBV2 == bsVar) {
                    objBV2 = new b66((Object) bVar4, (Object) bVar, (Object) b1Var, (Object) k9Var, (byte) 17);
                    bfVar.CQ(objBV2);
                }
                k56.pz.B(pdVar, str, bVar5, null, false, null, (p69.b) objBV2, bfVar, 0, 56);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.h(i, (Object) bVar, (Object) bVar2, (Object) bVar3, (Object) kVar, (Object) b1Var, (byte) 23);
        }
    }

    public static final void L(final k53.f fVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2097054889);
        int iF = g51.d.F(bfVar, fVar, i, i);
        if (g51.d.J9(bfVar, iF)) {
            rb rbVar = (rb) bfVar.Q(rc.B);
            if (rbVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: e32.kf
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        k53.f fVar2 = fVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).intValue();
                        switch (b44) {
                            case 0:
                                k7.L(fVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                k7.L(fVar2, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                h9.j.H(rbVar, fVar, (p69.g) g51.r.C(bfVar, bfVar.L(rbVar) | g51.r.D(iF, 4), new b7((Object) rbVar, (Object) fVar, (byte) 9)), bfVar);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: e32.kf
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    k53.f fVar2 = fVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            k7.L(fVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            k7.L(fVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void M(boolean z, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(419120077);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(dVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            boolean z8 = (i24 & 14) == 4;
            Object objBV = bfVar.BV();
            if (z8 || objBV == h9.l.B) {
                objBV = new s5(z);
                bfVar.CQ(objBV);
            }
            m4.dc.B((m4.d6) objBV, dVar, bfVar, i24 & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bm1(z, dVar, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    public static final void N(k0 k0Var, rd rdVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        h9.cf cfVar = k0Var.RC;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-636366395);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(k0Var) : bfVar.N(k0Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(rdVar) : bfVar.N(rdVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            List listTG = k0Var.TG();
            int i39 = i24 & 14;
            if (i39 != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.L(k0Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (z || objBV == bsVar) {
                List[] listArr = {listTG};
                bfVar.CQ(listArr);
                obj = listArr;
            }
            List[] listArr2 = (List[]) obj;
            if (i39 != 4) {
                z8 = false;
                if ((i24 & 8) != 0 && bfVar.L(k0Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            Object objBV2 = bfVar.BV();
            if (z8 || objBV2 == bsVar) {
                objBV2 = h0.ct.M(cfVar.N(), bfVar);
            }
            h9.cf cfVar2 = (h9.cf) objBV2;
            bfVar.C8(-1662738473, k0Var);
            h9.c6 c6VarBH = k28.b.BH(hVarBJ, null, null, bfVar, 0, 6);
            bfVar.Z(false);
            if (cfVar2.N() != cfVar.N()) {
                cfVar2.P(cfVar.N());
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    List listX = X(hVarBJ, listArr2[0], listTG, rdVar);
                    j4.k.F(lVarB, lVarC, gVarG);
                    if (!listX.isEmpty()) {
                        c6VarBH.setValue(listX);
                    }
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            }
            boolean zN = bfVar.N(listArr2) | bfVar.N(listTG);
            Object objBV3 = bfVar.BV();
            if (zN || objBV3 == bsVar) {
                objBV3 = new e27.c(listArr2, listTG, (byte) 14);
                bfVar.CQ(objBV3);
            }
            h9.j.R((p69.b) objBV3, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g0(k0Var, rdVar, i, (byte) 1);
        }
    }

    public static final void P(e4.b7 b7Var, String str, p69.b bVar, j6.w wVar, boolean z, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1763289720);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, b7Var, i, i)));
        int i39 = i24 & 4;
        if (i39 != 0) {
            iGB |= 3072;
        } else if ((i & 3072) == 0) {
            iGB |= bfVar.L(wVar) ? 2048 : 1024;
        }
        int i100 = i24 & 8;
        if (i100 != 0) {
            iGB |= 24576;
        } else if ((i & 24576) == 0) {
            iGB |= bfVar.M(z) ? 16384 : 8192;
        }
        if (g51.d.J8(bfVar, iGB)) {
            if (i39 != 0) {
                wVar = j6.s.CF;
            }
            if (i100 != 0) {
                z = false;
            }
            g86.ds.B(str, z, b7Var.B(wVar, j6.c.K2), false, null, g86.br.CH, g86.b7.H, null, null, null, 0, null, null, false, bVar, bfVar, ((iGB >> 3) & 14) | 1769472 | ((iGB >> 9) & 112), (iGB << 9) & 458752, 32664);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e29.c1(b7Var, str, bVar, wVar, z, i, i24);
        }
    }

    public static final void Q(String str, p69.b bVar, String str2, p69.b bVar2, String str3, p69.b bVar3, p69.j jVar, j6.w wVar, h9.m mVar, int i) {
        e36.cm cmVar;
        i9.d dVarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2074967264);
        int iF4 = g51.d.F4(bfVar, wVar, i, 0, g51.d.GQ(bfVar, jVar, i, g51.d.GM(bfVar, bVar3, i, g51.d.CB(bfVar, str3, i, g51.d.GF(bfVar, bVar2, i, g51.d.BB(bfVar, str2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))))));
        if (g51.d.JB(bfVar, iF4)) {
            n4.l lVar = new n4.l(str);
            if (bVar != null) {
                bfVar.CD(-1178701200);
                dVarG = i9.k.G(1113312563, new d51.br(bVar, (byte) 11), bfVar);
                bfVar.Z(false);
            } else if (str2 != null) {
                bfVar.CD(-1178697426);
                dVarG = i9.k.G(-112111958, new cg3(str2, bVar2, (byte) 2), bfVar);
                bfVar.Z(false);
            } else if (str3 != null) {
                bfVar.CD(-1178694706);
                dVarG = i9.k.G(1378456747, new cg3(str3, bVar3, (byte) 3), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(2115264857);
                if (jVar == null) {
                    bfVar.CD(2115250937);
                    bfVar.Z(false);
                    cmVar = null;
                } else {
                    bfVar.CD(-1178692088);
                    cmVar = (e36.cm) jVar.invoke(bfVar, Integer.valueOf((iF4 >> 18) & 14));
                    bfVar.Z(false);
                }
                if (cmVar == null) {
                    bfVar.CD(2115264856);
                    bfVar.Z(false);
                    dVarG = null;
                } else {
                    bfVar.CD(2115264857);
                    dVarG = i9.k.G(1326012520, new e00.kf(cmVar, (byte) 8), bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            D(lVar, dVarG, e4.dn.H(wVar, 1.0f), bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d55.m7(str, (Object) bVar, (Object) str2, (Object) bVar2, (Object) str3, (Object) bVar3, (Object) jVar, (Object) wVar, i, (byte) 11);
        }
    }

    public static final void R(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-485366102);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            G(k67.c.B(g35.f.S(d72.nt.BL((k34.b) bfVar.Q(k34.c.B)), bfVar), ((k3.b1) bfVar.Q(h0.bw.B)).B, bfVar, 0, 0), bVar, wVar, bfVar, (iB5 << 3) & 1008);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bd4(bVar, wVar, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0055  */
    public static final boolean S(boolean z, p69.b bVar, h9.m mVar) {
        boolean zBooleanValue;
        boolean zC;
        boolean z8;
        if (z) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-2010330564);
            zBooleanValue = ((Boolean) bfVar.Q(m4.cm.B3)).booleanValue();
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(2104263193);
            bfVar2.Z(false);
            zBooleanValue = false;
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        if (zBooleanValue) {
            bfVar3.CD(-2010330189);
            zC = k47.cl.C(bfVar3);
            bfVar3.Z(false);
        } else {
            bfVar3.CD(2104274818);
            bfVar3.Z(false);
            zC = false;
        }
        if (zC) {
            z8 = ((Boolean) bVar.invoke()).booleanValue();
        }
        h9.bf bfVar4 = (h9.bf) mVar;
        Object objBV = bfVar4.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar4.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        Boolean boolValueOf = Boolean.valueOf(z8);
        boolean zM = bfVar4.M(z8);
        Object objBV2 = bfVar4.BV();
        if (zM || objBV2 == bsVar) {
            objBV2 = new d78.b2(z8, c6Var, null);
            bfVar4.CQ(objBV2);
        }
        h9.j.L(bfVar4, boolValueOf, (p69.j) objBV2);
        return z8 && ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final i9.d T(final p2 p2Var, boolean z, final boolean z8, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final p69.g gVar, final p69.g gVar2, final p69.b bVar5, final p69.b bVar6, final p69.b bVar7, final p69.b bVar8, final p69.j jVar, final p69.g gVar3, final p69.g gVar4, final p69.g gVar5, final h9.bm bmVar, final p69.k kVar, final p69.j jVar2, final i9.d dVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1276743613);
        if (!(p2Var instanceof ng) || !B2(p2Var, z)) {
            bfVar.Z(false);
            return null;
        }
        i9.d dVarG = i9.k.G(1331760687, new p69.k() { // from class: e32.z
            @Override // p69.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                j6.w wVar = (j6.w) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar2, wVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar2, iF)) {
                    k7.C((ng) p2Var, bVar, bVar2, gVar, gVar2, bVar5, (c68.b1) g17.b.C(c68.b1.class, mVar2), bVar3, bVar4, z8, bVar6, bVar7, bVar8, jVar, gVar3, gVar4, gVar5, wVar, bmVar, kVar, jVar2, dVar, mVar2, 0, (iF << 21) & 29360128, 0);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            }
        }, bfVar);
        bfVar.Z(false);
        return dVarG;
    }

    public static final boolean V(p2 p2Var) {
        if (p2Var != null) {
            if (p2Var instanceof ng) {
                return true;
            }
            if (!(p2Var instanceof nm)) {
                o80.k.X();
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean W(p2 p2Var) {
        ng ngVar = p2Var instanceof ng ? (ng) p2Var : null;
        if (p70.q.H(ngVar, nh.B) || (ngVar instanceof nx)) {
            return true;
        }
        if (!(ngVar instanceof nc) && !p70.q.H(ngVar, nf.B) && !p70.q.H(ngVar, p1.B) && !(ngVar instanceof p0) && !(ngVar instanceof nv) && !(ngVar instanceof nw) && ngVar != null) {
            o80.k.X();
        }
        return false;
    }

    public static final List X(k61.h hVar, List list, List list2, rd rdVar) {
        if (hVar.BD()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(((bn) it.next()).B17());
            }
            Iterator it2 = list.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                bn bnVar = (bn) it2.next();
                if (!linkedHashSet.contains(bnVar.B17())) {
                    k61.cm cmVarK = hVar.K(rdVar.B(bnVar.B17()));
                    k2.f fVar = null;
                    if (cmVarK != null) {
                        if (!hVar.B7(cmVarK)) {
                            cmVarK = null;
                        }
                        if (cmVarK != null) {
                            fVar = cmVarK.C;
                        }
                    }
                    if (hVar.B8(fVar)) {
                        break;
                    }
                }
                i++;
            }
            if (i >= 0) {
                ArrayList arrayListCZ = p52.b2.CZ(p52.b2.BT(list, i + 1), new p52.bp(p52.b2.DJ(list, i), (byte) 0));
                ArrayList arrayList = new ArrayList();
                int size = arrayListCZ.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayListCZ.get(i24);
                    i24++;
                    if (linkedHashSet.contains(((bn) obj).B17())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size2 = arrayList.size();
                int i39 = 0;
                while (i39 < size2) {
                    Object obj2 = arrayList.get(i39);
                    i39++;
                    arrayList2.add(rdVar.B(((bn) obj2).B17()));
                }
                return p52.b2.CZ(arrayList2, rdVar.F);
            }
        }
        return p52.b9.CF;
    }

    public static final t Z(p69.b bVar, p69.b bVar2, p69.b bVar3, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.b bVar4, p69.g gVar4, h9.m mVar, int i, int i24) {
        e39.bk bkVarB;
        p69.g gVar5 = gVar4;
        if ((i24 & 64) != 0) {
            bVar4 = null;
        }
        if ((i24 & 256) != 0) {
            gVar5 = null;
        }
        boolean z = true;
        if ((((i & 7168) ^ 3072) <= 2048 || !((h9.bf) mVar).L(gVar)) && (i & 3072) != 2048) {
            z = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (z || objBV == bsVar) {
            objBV = new d3.cr(gVar, (byte) 9);
            bfVar.CQ(objBV);
        }
        p69.g gVar6 = (p69.g) objBV;
        k64.n nVar = (k64.n) g17.b.C(k64.n.class, bfVar);
        h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(gVar6, bfVar);
        Context applicationContext = ((Context) bfVar.Q(m4.bf.C)).getApplicationContext();
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = new e38.dq(new dn(c6VarBS, (byte) 8));
            bfVar.CQ(objBV2);
        }
        e38.dq dqVar = (e38.dq) objBV2;
        boolean zL = bfVar.L(gVar6) | bfVar.N(applicationContext) | bfVar.N(nVar);
        Object objBV3 = bfVar.BV();
        byte b = 0;
        if (zL || objBV3 == bsVar) {
            objBV3 = new e38.db(gVar6, applicationContext, nVar, b);
            bfVar.CQ(objBV3);
        }
        b7.x xVarBK = k26.b4.BK(dqVar, (p69.g) objBV3, bfVar, 0);
        boolean zL2 = bfVar.L(xVarBK);
        Object objBV4 = bfVar.BV();
        if (zL2 || objBV4 == bsVar) {
            objBV4 = new e38.d9(xVarBK, new e38.dc(nVar, c6VarBS2, (byte) 0));
            bfVar.CQ(objBV4);
        }
        e38.d9 d9Var = (e38.d9) objBV4;
        boolean z8 = true;
        if ((((57344 & i) ^ 24576) <= 16384 || !bfVar.L(gVar2)) && (i & 24576) != 16384) {
            z8 = false;
        }
        Object objBV5 = bfVar.BV();
        if (z8 || objBV5 == bsVar) {
            objBV5 = new d3.cr(gVar2, (byte) 10);
            bfVar.CQ(objBV5);
        }
        int i39 = i >> 3;
        e39.b4 b4VarB = e39.b5.B(bVar2, bVar3, (p69.g) objBV5, bfVar, (i39 & 112) | (i39 & 14) | 384);
        int i100 = (458752 & i) ^ 196608;
        boolean z10 = true;
        if ((i100 <= 131072 || !bfVar.L(gVar3)) && (i & 196608) != 131072) {
            z10 = false;
        }
        Object objBV6 = bfVar.BV();
        if (z10 || objBV6 == bsVar) {
            objBV6 = new d3.cr(gVar3, (byte) 11);
            bfVar.CQ(objBV6);
        }
        p69.g gVar7 = (p69.g) objBV6;
        int i101 = e39.bq.C;
        Object objBV7 = bfVar.BV();
        if (objBV7 == bsVar) {
            objBV7 = new c1.q();
            bfVar.CQ(objBV7);
        }
        e39.bk bkVarB2 = e39.bq.B((c1.q) objBV7, "android.media.action.IMAGE_CAPTURE", ".jpg", gVar7, bfVar, 432);
        if (bVar4 == null) {
            bfVar.CD(1192692034);
            bfVar.Z(false);
            bkVarB = null;
        } else {
            bfVar.CD(1192692035);
            boolean z11 = true;
            if ((i100 <= 131072 || !bfVar.L(gVar3)) && (196608 & i) != 131072) {
                z11 = false;
            }
            Object objBV8 = bfVar.BV();
            if (z11 || objBV8 == bsVar) {
                objBV8 = new d3.cr(gVar3, (byte) 12);
                bfVar.CQ(objBV8);
            }
            p69.g gVar8 = (p69.g) objBV8;
            h9.c6 c6VarBS3 = h9.j.BS(bVar4, bfVar);
            Object objBV9 = bfVar.BV();
            if (objBV9 == bsVar) {
                objBV9 = new e39.bp(c6VarBS3);
                bfVar.CQ(objBV9);
            }
            bkVarB = e39.bq.B((e39.bp) objBV9, "android.media.action.VIDEO_CAPTURE", ".mp4", gVar8, bfVar, 432);
            bfVar.Z(false);
        }
        p69.b bVar5 = null;
        if (gVar5 == null) {
            bfVar.CD(1192801371);
            bfVar.Z(false);
        } else {
            bfVar.CD(1192801372);
            p69.g gVar9 = gVar5;
            boolean zL3 = bfVar.L(gVar9);
            Object objBV10 = bfVar.BV();
            if (zL3 || objBV10 == bsVar) {
                objBV10 = new d3.cr(gVar9, (byte) 13);
                bfVar.CQ(objBV10);
            }
            p69.g gVar10 = (p69.g) objBV10;
            WeakHashMap weakHashMap = e39.q.B;
            bfVar.CD(581216737);
            k64.n nVar2 = (k64.n) g17.b.C(k64.n.class, bfVar);
            j63.cd cdVar = (j63.cd) g17.b.C(j63.cd.class, bfVar);
            Object objQ = bfVar.Q(b7.s.B);
            b6.s sVar = objQ instanceof b6.s ? (b6.s) objQ : null;
            if (sVar == null) {
                bfVar.Z(false);
            } else {
                h9.c6 c6VarBS4 = h9.j.BS(bVar2, bfVar);
                h9.c6 c6VarBS5 = h9.j.BS(bVar3, bfVar);
                h9.c6 c6VarBS6 = h9.j.BS(gVar10, bfVar);
                boolean zL4 = bfVar.L(sVar) | bfVar.L(nVar2) | bfVar.L(cdVar);
                Object objBV11 = bfVar.BV();
                if (zL4 || objBV11 == bsVar) {
                    objBV11 = (Build.VERSION.SDK_INT < 34 || SdkExtensions.getExtensionVersion(34) < 15) ? null : new c68.bm(sVar, cdVar, nVar2, c6VarBS4, c6VarBS5, c6VarBS6, (byte) 16);
                    bfVar.CQ(objBV11);
                }
                bVar5 = (p69.b) objBV11;
                bfVar.Z(false);
            }
            bfVar.Z(false);
        }
        boolean zL5 = bfVar.L(d9Var) | bfVar.L(b4VarB) | bfVar.L(bkVarB2) | bfVar.L(bkVarB) | bfVar.L(bVar5);
        Object objBV12 = bfVar.BV();
        if (zL5 || objBV12 == bsVar) {
            int i102 = 0;
            Class cls = null;
            int i103 = 0;
            objBV12 = new t(new dj9(0, d9Var, null, "", "74eb60bd9382", 0, (byte) 20), new dj9(i102, b4VarB, cls, "", "68fb0133be6e", i103, (byte) 21), bkVarB2 != null ? new dj9(i102, bkVarB2, cls, "", "69dc15b2f7d5", i103, (byte) 22) : null, bkVarB != null ? new dj9(i102, bkVarB, cls, "", "69dc15b2f7d5", i103, (byte) 23) : null, null, false, bVar5, 48);
            bfVar.CQ(objBV12);
        }
        return (t) objBV12;
    }
}
