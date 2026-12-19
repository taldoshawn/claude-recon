package d37;

import com.anthropic.claude.core.telemetry.SilentException;
import d54.b34;
import d54.xf;
import d89.lg;
import d98.b97;
import d98.bh9;
import d98.m6;
import d98.mm;
import e89.t6;
import e89.t7;
import e89.t8;
import e89.t9;
import e89.tb;
import f88.tp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cq implements p69.k {
    public final /* synthetic */ byte CF;

    public /* synthetic */ cq(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0416  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z8;
        String strB;
        String strB2;
        String strT;
        String str;
        String strD;
        String title;
        t7 t7Var;
        l09.z zVarZ;
        l09.d dVarB;
        l09.z zVarZ2;
        l09.d dVarB2;
        String str2;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        p52.bb bbVar = p52.bb.CF;
        p51.b2 b2Var = p51.b2.B;
        String strB3 = null;
        HashSet hashSet = null;
        switch (b) {
            case 0:
                p69.b bVar = (p69.b) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar, bVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iG5)) {
                    dt.B(bVar, mVar, iG5 & 14);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                e6.d dVar = (e6.d) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((h9.bf) mVar2).L(dVar) ? 4 : 2;
                }
                h9.bf bfVar = (h9.bf) mVar2;
                if (bfVar.C1((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    h12.r.D(0, 0, 4, bfVar, e6.d.G(dVar, sVar, null, 7), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1411c3, bfVar));
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 2:
                e6.d dVar2 = (e6.d) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((h9.bf) mVar3).L(dVar2) ? 4 : 2;
                }
                h9.bf bfVar2 = (h9.bf) mVar3;
                if (bfVar2.C1((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    h12.r.D(0, 0, 4, bfVar2, e6.d.G(dVar2, sVar, null, 7), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1411c1, bfVar2));
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 3:
                p69.j jVar = (p69.j) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((h9.bf) mVar4).N(jVar) ? 4 : 2;
                }
                h9.bf bfVar3 = (h9.bf) mVar4;
                if (bfVar3.C1((iIntValue4 & 19) != 18, iIntValue4 & 1)) {
                    jVar.invoke(bfVar3, Integer.valueOf(iIntValue4 & 14));
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 4:
                xf xfVar = (xf) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                String str3 = b34.B;
                l04.b6 b6Var = xfVar.B;
                if (((l04.cp) b6Var.D.getValue()).V(str3) == null) {
                    xfVar.B9.invoke();
                    z = false;
                } else {
                    xfVar.B3.F(b6Var, zBooleanValue, ((Boolean) xfVar.B4.invoke()).booleanValue(), false);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                ((Boolean) obj2).booleanValue();
                return Boolean.valueOf(((xf) obj).N(b34.C));
            case 6:
                ((Boolean) obj2).booleanValue();
                return Boolean.valueOf(((xf) obj).N(b34.F));
            case 7:
                xf xfVar2 = (xf) obj;
                ((Boolean) obj2).getClass();
                c70.k8 k8Var = (c70.k8) obj3;
                if (((l04.cp) xfVar2.B.D.getValue()).V(b34.D) == null) {
                    xfVar2.B9.invoke();
                    z8 = false;
                } else {
                    xfVar2.M(k8Var);
                    xfVar2.N(b34.D);
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 8:
                ((Boolean) obj2).booleanValue();
                return Boolean.valueOf(((xf) obj).N(b34.H));
            case 9:
                ((Boolean) obj2).booleanValue();
                return Boolean.valueOf(((xf) obj).N(b34.J));
            case 10:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int iG = g51.d.G(mVar5, zBooleanValue2, iIntValue5, iIntValue5);
                if (g51.d.J6(mVar5, iG)) {
                    d50.dd.B(zBooleanValue2, mVar5, iG & 14);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 11:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar6, g51.d.G(mVar6, zBooleanValue3, iIntValue6, iIntValue6))) {
                    d50.dd.B(!zBooleanValue3, mVar6, 0);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 12:
                ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) ((h9.m) obj2);
                bfVar4.CD(476265357);
                bfVar4.Z(false);
                return null;
            case 13:
                String str4 = (String) obj;
                i36.z.B.L("code_read_back", str4);
                p51.k[] kVarArr = {new p51.k("code_read_back", str4), new p51.k("code_read_back_mb", (Integer) obj2), new p51.k("code_read_back_ms", (Long) obj3)};
                for (int i = 0; i < 3; i++) {
                    p51.k kVar = kVarArr[i];
                    String str5 = (String) kVar.CF;
                    Object obj4 = kVar.CG;
                    g59.b1.H(str5);
                    if (obj4 != null) {
                        g59.b1.B(obj4, str5);
                    }
                }
                return b2Var;
            case 14:
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ((m1.cc) obj).C7(d2VarBM.CF, d2VarBM.CG, bbVar, new d98.ck(d2VarBM, (byte) 1));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                m1.cc ccVar = (m1.cc) obj;
                o6.b bVar2 = (o6.b) obj3;
                m1.d2 d2VarBM2 = ((m1.c6) obj2).BM(bVar2.B);
                int i24 = d2VarBM2.CG;
                long j = bVar2.B;
                int iBX = i24 > o6.b.N(j) ? ccVar.BX(43.0f) : 0;
                return ccVar.C7(d2VarBM2.CF, Math.max(d2VarBM2.CG - iBX, o6.b.N(j)), bbVar, new d51.bw(d2VarBM2, iBX, (byte) 6));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) ((h9.m) obj2);
                bfVar5.CD(-1887328879);
                String strBT = b97.BT((e32.k9) obj, bfVar5);
                bfVar5.Z(false);
                return strBT;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                m1.d2 d2VarBM3 = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ((m1.cc) obj).C7(d2VarBM3.CF, d2VarBM3.CG, bbVar, new e15.f((byte) 11));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                m1.cc ccVar2 = (m1.cc) obj;
                m1.c6 c6Var = (m1.c6) obj2;
                o6.b bVar3 = (o6.b) obj3;
                long j30 = bVar3.B;
                if (!o6.b.H(j30)) {
                    m1.d2 d2VarBM4 = c6Var.BM(j30);
                    return ccVar2.C7(d2VarBM4.CF, d2VarBM4.CG, bbVar, new e32.f(d2VarBM4, (byte) 20));
                }
                int iBX2 = ccVar2.BX(d98.h4.B);
                int iMin = Math.min((int) (o6.b.M(j30) * 0.81f), o6.b.M(j30) - (iBX2 * 2));
                if (iMin < 0) {
                    iMin = 0;
                }
                m1.d2 d2VarBM5 = c6Var.BM(o6.b.C(bVar3.B, 0, iMin, 0, 0, 12));
                return ccVar2.C7(o6.b.M(j30), d2VarBM5.CG, bbVar, new d51.bw(d2VarBM5, iBX2, (byte) 9));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                m6 m6Var = (m6) obj;
                ((Integer) obj3).getClass();
                mm mmVar = m6Var.D;
                bh9 bh9Var = mmVar.X3;
                h9.bf bfVar6 = (h9.bf) ((h9.m) obj2);
                bfVar6.CD(1518592098);
                if (m6Var.B() != null) {
                    bfVar6.CD(1486722706);
                    lg lgVarK = bh9Var.K();
                    if (lgVarK != null && (zVarZ2 = ((d92.br) lgVarK).Z()) != null && (dVarB2 = zVarZ2.B()) != null) {
                        strB3 = dVarB2.B();
                    }
                    String strB4 = strB3 != null ? k33.h.B(strB3) : null;
                    lg lgVarK2 = bh9Var.K();
                    String strC = null;
                    if (lgVarK2 != null && (zVarZ = ((d92.br) lgVarK2).Z()) != null && (dVarB = zVarZ.B()) != null) {
                        strC = dVarB.C();
                    }
                    if (strB4 != null || strC != null) {
                        String str6 = strC != null ? strC : "";
                        if (strB4 == null) {
                            bfVar6.CD(1486979044);
                            bfVar6.Z(false);
                            t7Var = null;
                        } else {
                            bfVar6.CD(1486979045);
                            t7Var = new t7(strB4, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b0d, bfVar6), false, null, 8);
                            bfVar6.Z(false);
                        }
                        t6 t6Var = new t6(str6, (t8) null, (String) null, new tb(t7Var), 22);
                        bfVar6.Z(false);
                        bfVar6.Z(false);
                        return t6Var;
                    }
                    bfVar6.Z(false);
                } else {
                    bfVar6.CD(1487105184);
                    bfVar6.Z(false);
                    List list = (List) ((g10.d) mmVar.Q0.J).getValue();
                    if (!list.isEmpty()) {
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b0a, bfVar6);
                        f88.jt jtVar = (f88.jt) p52.b2.D9(list);
                        if (jtVar == null || (title = jtVar.getTitle()) == null || (strB = k33.h.B(title)) == null) {
                            strB = strS;
                        }
                        if (jtVar == null) {
                            bfVar6.CD(-921850086);
                            strS = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f1200cc, list.size(), new Object[]{Integer.valueOf(list.size())}, bfVar6);
                            bfVar6.Z(false);
                        } else if (mmVar.XG()) {
                            strS = b5.Q(bfVar6, -921846210, R.string._0_resource_name_obfuscated_res_0x7f140ab5, bfVar6, false);
                        } else {
                            bfVar6.CD(1487614669);
                            bfVar6.Z(false);
                            String strB41 = jtVar.B41();
                            if (strB41 != null && (strB2 = k33.h.B(strB41)) != null) {
                                strS = strB2;
                            }
                        }
                        if (jtVar == null) {
                            bfVar6.CD(-921840698);
                            bfVar6.Z(false);
                            strT = strB;
                        } else {
                            bfVar6.CD(-921840321);
                            strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140b0b, new Object[]{strB}, bfVar6);
                            bfVar6.Z(false);
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : list) {
                            if (((f88.jt) obj5).B42() == f88.js.CF) {
                                arrayList.add(obj5);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i39 = 0;
                        while (i39 < size) {
                            Object obj6 = arrayList.get(i39);
                            i39++;
                            p80.n nVarVH = ((f88.jt) obj6).VH();
                            if (nVarVH != null) {
                                arrayList2.add(nVarVH);
                            }
                        }
                        p80.n nVar = (p80.n) p52.b2.CN(arrayList2);
                        t8 t8Var = new t8(strB.length(), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412fe, bfVar6));
                        if (jtVar != null) {
                            str = mmVar.XG() ? strS : null;
                        }
                        String strC9 = p52.b2.C9(p52.t.C0(new String[]{strT, str}), null, null, null, null, 63);
                        if (nVar == null) {
                            bfVar6.CD(1488216812);
                            strD = null;
                        } else {
                            bfVar6.CD(1488216813);
                            strD = e29.cd.D(nVar.K(), bfVar6);
                        }
                        bfVar6.Z(false);
                        t6 t6Var2 = new t6(strB, t8Var, strC9, new t9(strD != null ? strD : "", strS, mmVar.XG()), 16);
                        bfVar6.Z(false);
                        return t6Var2;
                    }
                }
                bfVar6.Z(false);
                return null;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                m1.d2 d2VarBM6 = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ((m1.cc) obj).C7(d2VarBM6.CF, 0, bbVar, new e89.bp(d2VarBM6, (byte) 7));
            case 21:
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar7 = (h9.bf) mVar7;
                if (bfVar7.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1413c9, bfVar7);
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.C(strS2, e4.q.BB(k67.d3.B(sVar, bfVar7), 0.0f, 0.0f, 0.0f, 4.0f, 7), j93.b4.B(bfVar7).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar7).W.B.R, bfVar7, 0, 0, 130040);
                } else {
                    bfVar7.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p69.j jVar2 = (p69.j) obj;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((h9.bf) mVar8).N(jVar2) ? 4 : 2;
                }
                h9.bf bfVar8 = (h9.bf) mVar8;
                if (bfVar8.C1((iIntValue8 & 19) != 18, iIntValue8 & 1)) {
                    i9.d dVar3 = e96.bb.B;
                    g51.h.B(bfVar8, e4.dn.M(sVar, 50.0f, 0.0f, 2), e4.z.D(j6.c.CK, false));
                    h0.ct.B1(iIntValue8 & 14, jVar2, bfVar8, true);
                } else {
                    bfVar8.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                f88.dx dxVar = (f88.dx) obj;
                f62.k0 k0Var = (f62.k0) obj3;
                p83.l lVar = dxVar.B;
                for (tp tpVar : (p83.c) ((p83.l) obj2).values()) {
                    if ((tpVar.BJ instanceof f60.d6) && tpVar.M != null) {
                        String str7 = tpVar.C;
                        f88.k3 k3Var = (f88.k3) d98.fq.H(lVar, str7);
                        if (k3Var != null && !k3Var.G) {
                            if (com.anthropic.claude.conversation.bardhub.sends.b.BF(k0Var.B) && (str2 = k0Var.C) != null) {
                                ArrayList arrayListBL = g04.b8.BL(dxVar, tpVar);
                                if (!arrayListBL.contains(new k32.d5(str2))) {
                                    if (!arrayListBL.isEmpty()) {
                                        int size2 = arrayListBL.size();
                                        int i100 = 0;
                                        while (true) {
                                            if (i100 < size2) {
                                                Object obj7 = arrayListBL.get(i100);
                                                i100++;
                                                f88.k3 k3Var2 = (f88.k3) d98.fq.H(lVar, ((k32.d5) obj7).B);
                                                String str8 = k3Var2 != null ? k3Var2.C : null;
                                                boolean zEquals = false;
                                                if (str8 != null) {
                                                    zEquals = str8.equals(str2);
                                                }
                                                if (zEquals) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (hashSet == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.add(new k32.d5(str7));
                        }
                    }
                }
                return hashSet == null ? p52.bc_.CF : hashSet;
            case 24:
                ((Map) obj).put((String) obj2, (String) obj3);
                return b2Var;
            case 25:
                m1.d2 d2VarBM7 = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ((m1.cc) obj).C7(d2VarBM7.CF, d2VarBM7.CG, bbVar, new h12.d((byte) 11));
            case 26:
                m1.cc ccVar3 = (m1.cc) obj;
                o6.b bVar4 = (o6.b) obj3;
                int iM = o6.b.M(bVar4.B);
                int iBX3 = ccVar3.BX(240.0f);
                long j60 = bVar4.B;
                m1.d2 d2VarBM8 = ((m1.c6) obj2).BM(o6.c.M(j60, -p76.v.K(iM - Math.max(iBX3, o6.b.P(j60)), 0, ccVar3.BX(48.0f)), 0, 2));
                return ccVar3.C7(d2VarBM8.CF, d2VarBM8.CG, bbVar, new d98.ck(d2VarBM8, (byte) 18));
            case 27:
                o5.m mVar9 = (o5.m) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((h9.bf) mVar10).J(mVar9.B) ? 4 : 2;
                }
                if (g51.d.J6(mVar10, iIntValue9)) {
                    h75.bc_.V(mVar9.B, (iIntValue9 << 6) & 896, 2, mVar10, null, true);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case 28:
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar9 = (h9.bf) mVar11;
                if (!bfVar9.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    bfVar9.C4();
                }
                return b2Var;
            default:
                SilentException.B(new SilentException("DI: " + ((g16.d) obj2).B() + " failed in a " + ((g16.b4) ((g16.b2) obj)).M + " scope: " + i3.b.B4((Throwable) obj3)), null, null, 7);
                return b2Var;
        }
    }
}
