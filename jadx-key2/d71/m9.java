package d71;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d54.z7;
import d72.s4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m9 {
    public static final h9.b7 B = new h9.b7(ds.CK, (byte) 0);
    public static final float C = 200.0f;
    public static final float D = 24.0f;
    public static final h9.b7 F = new h9.b7(new d37.db((byte) 26), (byte) 1);
    public static final h9.b7 G = new h9.b7(new d37.db((byte) 26), (byte) 1);
    public static final Set H = p52.t.D9(new w[]{w.K1, w.K2, w.K3, w.CJ, w.CM, w.K6, w.K7});

    public static final void B(long j, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2089533037);
        if (g51.d.J9(bfVar, g51.d.D(bfVar, j, i, i))) {
            j6.m mVar2 = j6.c.CK;
            j6.w wVarK = d5.t.K(e4.dn.F(j6.s.CF, 1.0f), j, k3.k.C);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = dz.CJ;
                bfVar.CQ(objBV);
            }
            g51.h.B(bfVar, l8.bd.C(wVarK, p51.b2.B, (PointerInputEventHandler) objBV), e4.z.D(mVar2, false));
            h02.m.B(null, null, 0L, false, false, bfVar, 0, 31);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l1(j, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C(d69.c3 c3Var, d69.c7 c7Var, d68.bm bmVar, long j, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(565727937);
        int iBS = g51.d.BS(bfVar, j, i, g51.d.BB(bfVar, bmVar, i, g51.d.V(bfVar, c7Var, i, g51.d.H4(bfVar, c3Var, i, i))));
        if (g51.d.JC(bfVar, iBS)) {
            k54.k kVarD = k54.l.D(bfVar);
            f07.bs.F((p69.g) g51.r.C(bfVar, g51.r.D(iBS, 32), new z7(c7Var, (byte) 3)), bfVar);
            int i24 = 0;
            p69.b bVar = (p69.b) ((p70.m) g51.r.C(bfVar, g51.r.D(iBS, 32), new j1(i24, c7Var, null, "", "81a524c33fa0", 0, (byte) 16)));
            int i39 = (bfVar.N(kVarD) ? 1 : 0) | (g51.r.D(iBS, 256) ? 1 : 0);
            int i100 = iBS & 14;
            if (i100 == 4 || ((iBS & 8) != 0 && bfVar.N(c3Var))) {
                i24 = 1;
            }
            g1.D(c3Var, j, bVar, (p69.b) g51.r.C(bfVar, i24 | i39 | (g51.r.D(iBS, 32) ? 1 : 0), new c18.t(kVarD, bmVar, c3Var, c7Var, (byte) 26)), e4.dn.F(j6.s.CF, 1.0f), bfVar, ((iBS >> 6) & 112) | i100 | 24576);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l9((Object) c3Var, (Object) c7Var, (Object) bmVar, j, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e6  */
    public static final void D(final d68.fc fcVar, final d68.c8 c8Var, final q qVar, final p69.b bVar, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final int i, final p69.b bVar5, final p69.g gVar, final d69.db dbVar, final s4 s4Var, final d69.fq fqVar, final p69.g gVar2, final p69.b bVar6, final h14.gw gwVar, final p69.k kVar, final p69.j jVar, final boolean z, final List list, final d69.f8 f8Var, final b09.t tVar, final l88.cr crVar, final p69.b bVar7, final b2 b2Var, final qg qgVar, final d69.c cVar, final b2 b2Var2, final boolean z8, final boolean z10, final d68.gm gmVar, h9.m mVar, final int i24, final int i39, final int i100, final int i101) {
        boolean z11;
        boolean z12;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1153968862);
        int iH1 = g51.d.H1(bfVar, gVar, i24, g51.d.GX(bfVar, bVar5, i24, g51.d.DQ(bfVar, i, i24, g51.d.GQ(bfVar, bVar4, i24, g51.d.GM(bfVar, bVar3, i24, g51.d.GJ(bfVar, bVar2, i24, g51.d.GF(bfVar, bVar, i24, g51.d.HB(bfVar, qVar, i24, g51.d.H7(bfVar, c8Var, i24, g51.d.H4(bfVar, fcVar, i24, i24))))))))));
        int iF = g51.d.F(bfVar, dbVar, i39, i39);
        if ((i39 & 48) == 0) {
            iF |= (i39 & 64) == 0 ? bfVar.L(s4Var) : bfVar.N(s4Var) ? 32 : 16;
        }
        int iGJ = g51.d.GJ(bfVar, bVar6, i39, g51.d.GF(bfVar, gVar2, i39, g51.d.BB(bfVar, fqVar, i39, iF)));
        if ((i39 & 196608) == 0) {
            iGJ |= bfVar.J(gwVar.ordinal()) ? 131072 : 65536;
        }
        int iGQ = g51.d.GQ(bfVar, kVar, i39, iGJ);
        if ((i39 & 12582912) == 0) {
            iGQ |= bfVar.N(jVar) ? 8388608 : 4194304;
        }
        if ((i39 & 100663296) == 0) {
            iGQ |= bfVar.M(z) ? 67108864 : 33554432;
        }
        if ((i39 & 805306368) == 0) {
            iGQ |= (i39 & 1073741824) == 0 ? bfVar.L(list) : bfVar.N(list) ? 536870912 : 268435456;
        }
        int i102 = i100;
        if ((i100 & 6) == 0) {
            i102 = i100 | (bfVar.L(f8Var) ? 4 : 2);
        }
        int iV = g51.d.V(bfVar, tVar, i100, i102);
        if ((i100 & 384) == 0) {
            iV |= bfVar.L(crVar) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            iV |= bfVar.N(bVar7) ? 2048 : 1024;
        }
        int iCB = g51.d.CB(bfVar, b2Var, i100, iV);
        if ((i100 & 196608) == 0) {
            iCB |= (262144 & i100) == 0 ? bfVar.L(qgVar) : bfVar.N(qgVar) ? 131072 : 65536;
        }
        if ((1572864 & i100) == 0) {
            iCB |= (2097152 & i100) == 0 ? bfVar.L(cVar) : bfVar.N(cVar) ? 1048576 : 524288;
        }
        if ((i100 & 12582912) == 0) {
            iCB |= (16777216 & i100) == 0 ? bfVar.L(b2Var2) : bfVar.N(b2Var2) ? 8388608 : 4194304;
        }
        if ((i100 & 100663296) == 0) {
            iCB |= bfVar.M(z8) ? 67108864 : 33554432;
        }
        if ((i100 & 805306368) == 0) {
            iCB |= bfVar.M(z10) ? 536870912 : 268435456;
        }
        int i103 = i101;
        if ((i101 & 6) == 0) {
            i103 = i101 | (bfVar.J(gmVar != null ? gmVar.ordinal() : -1) ? 4 : 2);
        }
        if ((iH1 & 306783379) == 306783378 && (iGQ & 306783379) == 306783378 && (iCB & 306783379) == 306783378) {
            z11 = (i103 & 3) != 2;
        }
        if (bfVar.C1(z11, iH1 & 1)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            if (z8) {
                z12 = ((k3.c1) c6Var.getValue()) == null;
            }
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(null);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var2 = (h9.c6) objBV2;
            boolean zD = g51.r.D(iGQ, 131072) | bfVar.M(z12) | g51.r.D(iGQ, 67108864);
            Object objBV3 = bfVar.BV();
            if (zD || objBV3 == bsVar) {
                objBV3 = new m2(c6Var2, gwVar, z12, z);
                bfVar.CQ(objBV3);
            }
            int i104 = iGQ >> 3;
            int i105 = (iGQ & 14) | (i104 & 112) | (i104 & 896) | ((iGQ >> 18) & 7168);
            int i106 = iCB << 12;
            hw.F(fcVar, c8Var, qVar, bVar, bVar2, bVar3, bVar4, i, bVar5, gVar, dbVar, fqVar, gVar2, list, f8Var, tVar, crVar, b2Var, cVar, gmVar, b2Var2, s4Var, bVar7, (p69.g) objBV3, i9.k.G(-908937014, new l2(gwVar, z12, jVar, kVar, c8Var, z, c6Var, z10, qgVar, fcVar, bVar6, c6Var2), bfVar), bfVar, iH1 & 2147483646, i105 | (57344 & i106) | (458752 & i106) | (i106 & 3670016) | ((iCB << 9) & 29360128) | 134217728 | ((iCB << 6) & 234881024) | ((i103 << 27) & 1879048192), ((iCB >> 21) & 14) | 24576 | (iGQ & 112) | ((iCB >> 3) & 896));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d71.l3
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    int iC4 = h9.j.C2(i100);
                    int iC5 = h9.j.C2(i101);
                    m9.D(fcVar, c8Var, qVar, bVar, bVar2, bVar3, bVar4, i, bVar5, gVar, dbVar, s4Var, fqVar, gVar2, bVar6, gwVar, kVar, jVar, z, list, f8Var, tVar, crVar, bVar7, b2Var, qgVar, cVar, b2Var2, z8, z10, gmVar, (h9.m) obj, iC2, iC3, iC4, iC5);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    public static final void F(d69.fs fsVar, boolean z, p69.b bVar, p69.b bVar2, i9.d dVar, j6.w wVar, p69.j jVar, boolean z8, k3.b1 b1Var, boolean z10, p69.k kVar, h9.m mVar, int i, int i24) {
        boolean z11;
        boolean z12;
        j6.w wVarB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1935640333);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.J(fsVar.ordinal()) ? 4 : 2) | i;
        }
        int iG4 = g51.d.G4(bfVar, z10, i, 0, g51.d.FM(bfVar, b1Var, i, 0, g51.d.F5(bfVar, z8, i, 0, g51.d.GS(bfVar, jVar, i, 0, g51.d.D5(bfVar, wVar, i, 0, g51.d.GJ(bfVar, dVar, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, i39)))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.N(kVar) ? 4 : 2);
        }
        if ((iG4 & 306783379) == 306783378) {
            z11 = (i100 & 3) != 2;
        }
        if (bfVar.C1(z11, iG4 & 1)) {
            j6.m mVar2 = j6.c.CK;
            g51.h.B(bfVar, wVar, e4.z.D(mVar2, false));
            g35.h hVar = (g35.h) bfVar.Q(d68.cc.B);
            int iOrdinal = fsVar.ordinal();
            if (iOrdinal == 2) {
                bfVar.CD(-520319527);
                int i101 = R.string._0_resource_name_obfuscated_res_0x7f1403b4;
                if (hVar != null) {
                    i101 = hVar.B;
                }
                M(i101, bVar, bVar2, null, null, bfVar, (iG4 >> 3) & 1008, 24);
                bfVar.Z(false);
            } else if (iOrdinal == 3) {
                bfVar.CD(1050137294);
                boolean zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(k42.b1.B)).invoke()).booleanValue();
                int i102 = R.string._0_resource_name_obfuscated_res_0x7f1412d8;
                if (!zBooleanValue) {
                    i102 = R.string._0_resource_name_obfuscated_res_0x7f1412d3;
                    if (z10 && hVar == null) {
                        i102 = R.string._0_resource_name_obfuscated_res_0x7f1403b6;
                    }
                }
                bfVar.CD(-520293568);
                p69.b bVar3 = ((Boolean) bfVar.Q(G)).booleanValue() ? bVar2 : null;
                bfVar.Z(false);
                M(i102, bVar, bVar3, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1412d7), z10 ? g32.t.JX : g32.t.CH, bfVar, (iG4 >> 3) & 112, 0);
                bfVar.Z(false);
            } else if (iOrdinal == 4) {
                bfVar.CD(-520282440);
                int i103 = R.string._0_resource_name_obfuscated_res_0x7f1403b5;
                if (hVar != null) {
                    i103 = hVar.B;
                }
                M(i103, bVar, bVar2, null, null, bfVar, (iG4 >> 3) & 1008, 24);
                bfVar.Z(false);
            } else if (iOrdinal != 5) {
                bfVar.CD(1051601300);
                if (z8 || (fsVar == d69.fs.CF && !z)) {
                    z12 = jVar == null;
                }
                j6.s sVar = j6.s.CF;
                if (z || fsVar == d69.fs.CG) {
                    bfVar.CD(-520251478);
                    wVarB = n1.x.B(sVar, (p69.g) g51.r.C(bfVar, false, new fb((byte) 14)));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-520250565);
                    bfVar.Z(false);
                    wVarB = sVar;
                }
                if (z12 && b1Var == null) {
                    bfVar.CD(-520248798);
                    h0.ct.B3((i100 << 3) & 112, kVar, wVarB, bfVar, false);
                } else {
                    bfVar.CD(1052170863);
                    bfVar.Z(false);
                }
                dVar.invoke(bfVar, Integer.valueOf((iG4 >> 12) & 14));
                if (!z12 || b1Var == null) {
                    bfVar.CD(1052523023);
                } else {
                    bfVar.CD(-520240290);
                    j6.w wVarK = d5.t.K(e4.dn.F(sVar, 1.0f), b1Var.B, k3.k.C);
                    Object objBV = bfVar.BV();
                    if (objBV == h9.l.B) {
                        objBV = dz.CK;
                        bfVar.CQ(objBV);
                    }
                    g51.h.B(bfVar, l8.bd.C(wVarK, p51.b2.B, (PointerInputEventHandler) objBV), e4.z.D(mVar2, false));
                    h0.ct.B3((i100 << 3) & 112, kVar, wVarB, bfVar, true);
                }
                bfVar.Z(false);
                if (jVar == null) {
                    bfVar.CD(1052558982);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-520235813);
                    h0.ct.B1((iG4 >> 18) & 14, jVar, bfVar, false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-520274281);
                M(R.string._0_resource_name_obfuscated_res_0x7f1428d5, null, bVar2, null, g32.t.CL, bfVar, ((iG4 >> 3) & 896) | 24624, 8);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lr(fsVar, z, bVar, bVar2, dVar, wVar, jVar, z8, b1Var, z10, kVar, i, i24);
        }
    }

    public static final void G(List list, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2011396112);
        if (g51.d.J9(bfVar, g51.d.H4(bfVar, list, i, i))) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                v vVar = (v) it.next();
                bfVar.C8(-401784133, vVar.getId());
                p69.j jVarB = vVar.B();
                if (jVarB != null) {
                    bfVar.CD(-401781322);
                    t6.b8.H(jVarB, bfVar, d37.b5.L(j6.c.CF, false, bfVar, e4.dn.W(j6.s.CF, 0.0f), 0), true, false);
                } else {
                    bfVar.CD(429717426);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new x(list, i, (byte) 1);
        }
    }

    public static final void H(List list, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1397025616);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, list, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                r rVar = (r) obj;
                if (rVar.D || rVar.B == w.K2) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
            int size = arrayList.size();
            int i24 = 0;
            while (i24 < size) {
                Object obj2 = arrayList.get(i24);
                i24++;
                arrayList2.add(((r) obj2).B);
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                bfVar.CQ(arrayList2);
                objBV = arrayList2;
            }
            List list2 = (List) objBV;
            h9.j.L(bfVar, arrayList2, (p69.j) g51.r.C(bfVar, bfVar.N(arrayList2) | bfVar.N(list2) | g51.r.D(iG7, 32), new c76.f(arrayList2, list2, bVar, (byte) 8)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lb(list, bVar, i, (byte) 0);
        }
    }

    public static final void J(final boolean z, final k3.b1 b1Var, final i9.d dVar, final i9.d dVar2, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        k3.b1 b1VarW;
        long jL;
        long j;
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1418961260);
        int iGF = g51.d.GF(bfVar, dVar2, i, g51.d.GB(bfVar, dVar, i, g51.d.V(bfVar, b1Var, i, g51.d.G(bfVar, z, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            if (bfVar.Q(d68.t.B) != null) {
                bfVar.CD(2117149236);
                j93.b3 b3Var = j93.b4.B;
                b1VarW = h0.ct.W(bfVar, false, j93.b4.B(bfVar).B.B2());
            } else {
                bfVar.CD(1207130641);
                bfVar.Z(false);
                b1VarW = null;
            }
            if (z) {
                bfVar.CD(1207288246);
                bfVar.Z(false);
                j93.b3 b3Var2 = j93.b4.B;
                final boolean z8 = j93.b4.B(bfVar).C;
                final long j30 = j93.b4.B(bfVar).C5;
                p51.f fVar = j93.bm.B;
                if (b1Var != null) {
                    b1VarW = b1Var;
                }
                if (b1VarW == null) {
                    bfVar.CD(2117166106);
                    h14.g1 g1Var = h14.g1.B;
                    jL = h14.g1.L(bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(2117164773);
                    bfVar.Z(false);
                    jL = b1VarW.B;
                }
                final d3.j jVarC = d2.f8.C(jL, d3.h.B7(250, 0, d3.bd.C, 2), null, bfVar, 0, 12);
                final long j60 = jL;
                j93.d8.C(h14.f8.B(((k3.b1) jVarC.getValue()).B), i9.k.G(1749576955, new p69.j() { // from class: d71.ls
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        h9.m mVar2 = (h9.m) obj;
                        if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                            h14.g1 g1Var2 = h14.g1.B;
                            dVar2.invoke(h14.f7.B(h14.g1.G(((k3.b1) jVarC.getValue()).B, 0L, j30, mVar2, 24576, 6), 0L, 0L, null, null, 255), i9.k.G(1406957132, new lz(z8, j60, dVar, (byte) 0), mVar2), mVar2, 48);
                        } else {
                            ((h9.bf) mVar2).C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, 48);
            } else {
                bfVar.CD(1207168121);
                if (b1VarW != null) {
                    bfVar.CD(2117152497);
                    h14.g1 g1Var2 = h14.g1.B;
                    j = b1VarW.B;
                    i24 = 14;
                } else {
                    bfVar.CD(2117154292);
                    h14.g1 g1Var3 = h14.g1.B;
                    j = 0;
                    i24 = 15;
                }
                Object objG = h14.g1.G(j, 0L, 0L, bfVar, 24576, i24);
                bfVar.Z(false);
                dVar2.invoke(objG, dVar, bfVar, Integer.valueOf((iGF >> 3) & 1008));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d71.lq
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                m9.J(z, b1Var, dVar, dVar2, (h9.m) obj, iC2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                m9.J(z, b1Var, dVar, dVar2, (h9.m) obj, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d71.lq
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            m9.J(z, b1Var, dVar, dVar2, (h9.m) obj, iC2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            m9.J(z, b1Var, dVar, dVar2, (h9.m) obj, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void K(r5 r5Var, String str, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1794167527);
        int iGB = g51.d.GB(bfVar, jVar, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, r5Var, i, i)));
        if (!g51.d.JF(bfVar, iGB)) {
            bfVar.C4();
        } else if (r5Var == null) {
            bfVar.CD(-823085022);
            h0.ct.B1((iGB >> 6) & 14, jVar, bfVar, false);
        } else {
            bfVar.CD(-823053433);
            g51.h.B(bfVar, r5Var.C(str, bfVar, ((iGB >> 3) & 14) | ((iGB << 3) & 112)), e4.z.D(j6.c.CF, false));
            h0.ct.B2((iGB >> 6) & 14, jVar, bfVar, true, false);
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) r5Var, (Object) str, (Object) jVar, i, (byte) 22);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    public static final void L(List list, o6.h hVar, b2 b2Var, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        j6.w wVarJ;
        r rVar;
        j6.m mVar2 = j6.c.CF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1797995739);
        final byte b = 0;
        int iBN = g51.d.BN(bfVar, b2Var, i, 0, g51.d.V(bfVar, hVar, i, g51.d.H4(bfVar, list, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            G(list, bfVar, iBN & 14);
            h14.g1 g1Var = h14.g1.B;
            float fS = h14.g1.S(bfVar, 6);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(p52.bc_.CF);
                bfVar.CQ(objBV);
            }
            final h9.c6 c6Var = (h9.c6) objBV;
            boolean z10 = bfVar.Q(h23.b2.B) != null;
            if (z10) {
                z = true;
            } else {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((v) it.next()) instanceof r) {
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            }
            Set set = (Set) c6Var.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                v vVar = (v) it2.next();
                if (vVar == null) {
                    o80.k.X();
                    return;
                }
                if (vVar instanceof t) {
                    rVar = null;
                } else if (vVar instanceof s) {
                    s sVar = (s) vVar;
                    rVar = new r(sVar.B, sVar.D, false, null, 60);
                    if (!set.contains(sVar.B)) {
                        rVar = null;
                    }
                } else {
                    rVar = (r) vVar;
                }
                if (rVar != null) {
                    arrayList.add(rVar);
                }
            }
            List listDD = p52.b2.DD(arrayList, new m5());
            if (listDD.isEmpty()) {
                z8 = z10 ? false : true;
            }
            Iterator it3 = list.iterator();
            int i24 = 0;
            while (it3.hasNext()) {
                v vVar2 = (v) it3.next();
                int size = 0;
                if (vVar2 instanceof s) {
                    s sVar2 = (s) vVar2;
                    if (((Set) c6Var.getValue()).contains(sVar2.B)) {
                        size = sVar2.D.size();
                    }
                }
                i24 += size;
            }
            if (i24 > 0) {
                bfVar.CD(1297079665);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iBN, 256) | bfVar.J(i24), new m4(b2Var, i24, b)));
            } else {
                bfVar.CD(1554815847);
            }
            bfVar.Z(false);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var2 = (k1.b2) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = h9.j.BH(null);
                bfVar.CQ(objBV3);
            }
            final h9.c6 c6Var2 = (h9.c6) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                objBV4 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV4);
            }
            h9.c6 c6Var3 = (h9.c6) objBV4;
            Boolean bool = (Boolean) c6Var3.getValue();
            bool.getClass();
            h9.j.P(bool, Boolean.valueOf(listDD.isEmpty()), (p69.j) g51.r.C(bfVar, bfVar.N(listDD), new c76.f(listDD, b2Var2, c6Var3, (byte) 9)), bfVar);
            boolean z11 = z;
            boolean zH = bfVar.H(fS) | g51.r.D(iBN, 32) | bfVar.M(z11);
            Object objBV5 = bfVar.BV();
            if (zH || objBV5 == bsVar) {
                objBV5 = new m8(fS, hVar, z11, new l4(c6Var2, c6Var, c6Var3, b));
                bfVar.CQ(objBV5);
            }
            j6.s sVar3 = j6.s.CF;
            g51.h.B(bfVar, sVar3, (m1.c7) objBV5);
            bfVar.CD(1806763407);
            Iterator it4 = list.iterator();
            while (true) {
                final byte b44 = 1;
                if (!it4.hasNext()) {
                    break;
                }
                final v vVar3 = (v) it4.next();
                bfVar.C8(800094461, vVar3.getId());
                if (vVar3 instanceof t) {
                    bfVar.CD(800096381);
                    g51.h.B(bfVar, m1.x.Q(sVar3, new mx(w.CF, null)), e4.z.D(mVar2, false));
                    h0.ct.B2(0, ((t) vVar3).B, bfVar, true, false);
                } else if (vVar3 instanceof s) {
                    bfVar.CD(-966643200);
                    Object objBV6 = bfVar.BV();
                    if (objBV6 == bsVar) {
                        objBV6 = new g86.cq();
                        bfVar.CQ(objBV6);
                    }
                    g86.cq cqVar = (g86.cq) objBV6;
                    Set set2 = (Set) c6Var.getValue();
                    s sVar4 = (s) vVar3;
                    w wVar = sVar4.B;
                    boolean zContains = set2.contains(wVar);
                    h9.j.R((p69.b) g51.r.C(bfVar, bfVar.M(zContains), new b72.g((Object) cqVar, zContains, (byte) 11)), bfVar);
                    e4.m mVar3 = new e4.m(fS, true, new f62.bs((byte) 9));
                    j6.w wVarF = k1.d.F(k1.d.N(g86.fk.K(m1.x.Q(sVar3, new mx(wVar, sVar4.C)), cqVar), (p69.g) g51.r.C(bfVar, bfVar.N(vVar3), new p69.g() { // from class: d71.l5
                        @Override // p69.g
                        public final Object invoke(Object obj) {
                            w wVar2;
                            byte b56 = b;
                            p51.b2 b2Var3 = p51.b2.B;
                            h9.c6 c6Var4 = c6Var2;
                            v vVar4 = vVar3;
                            switch (b56) {
                                case 0:
                                    if (((k1.b6) obj).B()) {
                                        wVar2 = ((s) vVar4).B;
                                    } else {
                                        wVar2 = null;
                                        if (((w) c6Var4.getValue()) == ((s) vVar4).B) {
                                        }
                                    }
                                    c6Var4.setValue(wVar2);
                                    break;
                                default:
                                    k1.t tVar = (k1.t) obj;
                                    if (((Set) c6Var4.getValue()).contains(((s) vVar4).B)) {
                                        tVar.F(false);
                                    }
                                    break;
                            }
                            return b2Var3;
                        }
                    })), (p69.g) g51.r.C(bfVar, bfVar.N(vVar3), new p69.g() { // from class: d71.l5
                        @Override // p69.g
                        public final Object invoke(Object obj) {
                            w wVar2;
                            byte b56 = b44;
                            p51.b2 b2Var3 = p51.b2.B;
                            h9.c6 c6Var4 = c6Var;
                            v vVar4 = vVar3;
                            switch (b56) {
                                case 0:
                                    if (((k1.b6) obj).B()) {
                                        wVar2 = ((s) vVar4).B;
                                    } else {
                                        wVar2 = null;
                                        if (((w) c6Var4.getValue()) == ((s) vVar4).B) {
                                        }
                                    }
                                    c6Var4.setValue(wVar2);
                                    break;
                                default:
                                    k1.t tVar = (k1.t) obj;
                                    if (((Set) c6Var4.getValue()).contains(((s) vVar4).B)) {
                                        tVar.F(false);
                                    }
                                    break;
                            }
                            return b2Var3;
                        }
                    }));
                    if (wVar == w.CG) {
                        bfVar.CD(800136749);
                        wVarJ = qp.J(sVar3, bfVar, 6);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(800137786);
                        bfVar.Z(false);
                        wVarJ = sVar3;
                    }
                    g51.h.B(bfVar, wVarF.TS(wVarJ), e4.dc.B(mVar3, j6.c.JX, bfVar, 0));
                    z.C(sVar4.D, bfVar, 0);
                    bfVar.Z(true);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(800142998);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            bfVar.Z(false);
            boolean z12 = z8;
            g51.h.B(bfVar, k1.d.F(k1.d.H(m1.x.Q(sVar3, "more"), b2Var2), (p69.g) g51.r.C(bfVar, bfVar.M(z12), new d52.bj((byte) 3, z12))), e4.z.D(mVar2, false));
            bfVar.C8(415851963, Boolean.valueOf(z8));
            h03.bw.C(i9.k.G(1065568145, new l6(b2Var, i24, b), bfVar), new d47.d6(listDD, b2Var, (byte) 8), null, null, null, bfVar, 6, 60);
            h0.ct.B5(bfVar, false, true, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q((Object) list, (Object) hVar, (Object) b2Var, i, (byte) 21);
        }
    }

    public static final void M(int i, p69.b bVar, p69.b bVar2, g35.h hVar, g32.t tVar, h9.m mVar, int i24, int i39) {
        String strS;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-73436090);
        int iC5 = g51.d.C5(bfVar, hVar, i24, i39, g51.d.GB(bfVar, bVar2, i24, g51.d.G7(bfVar, bVar, i24, g51.d.C(bfVar, i, i24, i24))));
        int i100 = i39 & 16;
        if (i100 != 0) {
            iC5 |= 24576;
        } else if ((i24 & 24576) == 0) {
            iC5 |= bfVar.J(tVar != null ? tVar.ordinal() : -1) ? 16384 : 8192;
        }
        if (g51.d.J8(bfVar, iC5)) {
            if ((i39 & 8) != 0) {
                hVar = null;
            }
            if (i100 != 0) {
                tVar = g32.t.JX;
            }
            g32.s.C(tVar, bfVar, (iC5 >> 12) & 14, 0);
            qk qkVar = (qk) bfVar.Q(qp.B);
            Integer num = qkVar != null ? (Integer) qkVar.B.invoke() : null;
            p69.b bVar3 = (p69.b) bfVar.Q(d68.cv.B);
            boolean zBooleanValue = ((Boolean) bfVar.Q(F)).booleanValue();
            String strS2 = g35.f.S(i, bfVar);
            if (hVar == null) {
                bfVar.CD(-1595508319);
                bfVar.Z(false);
                strS = null;
            } else {
                bfVar.CD(-1595508318);
                strS = g35.f.S(hVar.B, bfVar);
                bfVar.Z(false);
            }
            j6.w wVarD = qp.D(j6.s.CF, bfVar, 6);
            h14.g1 g1Var = h14.g1.B;
            g04.b.D(48, 0, bfVar, i9.k.G(54272191, new d50.ds(hVar, num, zBooleanValue, bVar3, strS2, strS, bVar, bVar2), bfVar), d5.t.K(wVarD, h14.g1.L(bfVar), k3.k.C));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l7(i, (Object) bVar, (Object) bVar2, (Object) hVar, (Object) tVar, i24, i39, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    public static final p53.d N(List list, List list2, p69.g gVar, h9.bf bfVar, int i) {
        boolean z;
        String str;
        boolean z8;
        if ((i & 2) != 0) {
            list2 = p52.b9.CF;
        }
        bfVar.CD(1926988343);
        p53.d dVarP = p52.v.P();
        rm.B(bfVar, 0);
        int i24 = 0;
        h03.bh bhVar = new h03.bh(e4.q.B8(j6.s.CF, 0.0f, 4.0f, 1), 0L, false, 13);
        Iterable iterable = (Iterable) bfVar.Q(k85.l.B);
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            throw j7.b.Q(it);
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            throw j7.b.Q(it2);
        }
        if (bfVar.Q(d68.t.B) != null) {
            o80.k.T();
            return null;
        }
        bfVar.CD(-1749658991);
        bfVar.Z(false);
        if (bfVar.Q(d68.dd.B) != null) {
            o80.k.T();
            return null;
        }
        bfVar.CD(-1749588652);
        bfVar.Z(false);
        bfVar.CD(1926998078);
        for (Object obj : list) {
            int i39 = i24 + 1;
            if (i24 < 0) {
                p52.v.B3();
                throw null;
            }
            r rVar = (r) obj;
            if (rVar.F) {
                r rVar2 = (r) p52.b2.C4(list, i24 - 1);
                z = true;
                if (rVar2 != null && rVar2.F) {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                dVarP.addAll(arrayList2);
            }
            if (z && (!arrayList2.isEmpty() || (i24 > 0 && !((r) list.get(i24 - 1)).D))) {
                dVarP.add(bhVar);
            }
            if (z) {
                dVarP.addAll(list2);
            }
            bfVar.CD(1927009845);
            for (b0 b0Var : rVar.C) {
                Object obj2 = (p69.b) g51.r.C(bfVar, bfVar.L(gVar) | bfVar.L(b0Var), new kj(gVar, b0Var, (byte) 6));
                h9.b7 b7Var = z.B;
                g35.h hVar = b0Var.K3;
                int i100 = b0Var.K7;
                if (i100 > 0) {
                    bfVar.CD(-2121354570);
                    str = g3.BP(g35.k.B(bfVar), i100).C;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1337470387);
                    bfVar.Z(false);
                    str = null;
                }
                String strS = g35.f.S(hVar != null ? hVar.B : b0Var.K1, bfVar);
                g98.d dVar = b0Var.JZ;
                if (str == null) {
                    z8 = false;
                    if (b0Var.K2 && hVar == null) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                dVarP.add(new h03.bg(strS, dVar, z8, null, b0Var.K5, b0Var.JX, null, null, 0, str, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(obj2) | bfVar.L(b0Var), new d68.k5(obj2, b0Var, (byte) 13)), 4193224));
            }
            bfVar.Z(false);
            if (rVar.D && i24 < p52.v.R(list)) {
                dVarP.add(bhVar);
            }
            i24 = i39;
        }
        bfVar.Z(false);
        if (list.isEmpty()) {
            dVarP.addAll(arrayList2);
        } else {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                if (((r) it3.next()).F) {
                }
            }
            dVarP.addAll(arrayList2);
        }
        p53.d dVarJ = p52.v.J(dVarP);
        bfVar.Z(false);
        return dVarJ;
    }
}
