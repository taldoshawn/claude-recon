package j82;

import c70.n2;
import d09.jd;
import d09.nl;
import d09.p8;
import d09.st;
import d09.tp;
import j78.k3;
import j78.k8;
import j78.m3;
import j81.hj;
import j81.kh;
import j81.p5;
import j83.gm;
import j83.j7;
import j83.pb;
import j83.qs;
import j83.qt;
import j83.qv;
import j83.qx;
import j83.qz;
import j83.tf;
import j83.tn;
import j83.tz;
import j83.v3;
import j83.v5;
import j83.wx;
import j83.wz;
import j83.x0;
import j84.b12;
import j84.bn0;
import j84.kd;
import j84.l2;
import j84.n5;
import j84.p6;
import j84.q0;
import j84.z6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class fc extends p70.n implements p69.g {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fc(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:234:0x04fd  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        df dbVar;
        boolean z;
        String strSubstring;
        pb pbVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                nl nlVar = (nl) obj;
                fh fhVar = (fh) this.receiver;
                fhVar.getClass();
                String str = nlVar.B;
                p8 p8Var = nlVar.C;
                if (p8Var == null) {
                    dbVar = new dc(nlVar.D);
                } else if (p70.q.H(p8Var.B, "repair_item_id")) {
                    dbVar = new dd(p8Var.C);
                } else {
                    dbVar = null;
                    if (p70.q.H(p8Var.B, "consent_item_id") && fhVar.BM()) {
                        dbVar = new db(p8Var.C);
                    }
                }
                if (dbVar == null || str == null) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.K(g59.z.CG, "A bank link press that its page should have held reached the bank link and started nothing: it named a bank for something other than \"Sign in again\" or a \"Reconnect\" that may open Plaid's screens, or no notice was shown.", new g59.b2[0], null, p52.v.T("native_link", "press_that_starts_nothing"), 40);
                } else {
                    d6 d6VarB4 = fhVar.B4();
                    d6 d6Var = d6.CG;
                    if (d6VarB4 != d6Var && fhVar.B4() != d6.CH && !fhVar.B2() && !fhVar.T()) {
                        dh dhVar = fhVar.BJ;
                        if (dhVar != null) {
                            if (!dhVar.B()) {
                                dhVar = null;
                            }
                            if (dhVar != null) {
                                fhVar.H(dhVar);
                                fhVar.BJ = null;
                            }
                        }
                        dh dhVarZ = fhVar.Z();
                        if (dhVarZ != null) {
                            fhVar.BH.setValue(null);
                            if (!dhVarZ.L || dhVarZ.B()) {
                                fhVar.H(dhVarZ);
                            } else {
                                dh dhVar2 = fhVar.BJ;
                                if (dhVar2 != null) {
                                    fhVar.H(dhVar2);
                                }
                                fhVar.BJ = dhVarZ;
                            }
                        }
                        i02.dl dlVar = fhVar.BD;
                        if (dlVar != null) {
                            fhVar.BD = null;
                            ((p90.cx) dlVar.CF).J(null);
                        }
                        fhVar.BG = null;
                        fhVar.B1.setValue(null);
                        fhVar.B2 = null;
                        i46.bn bnVar = fhVar.H;
                        boolean z8 = dbVar instanceof dc;
                        int i = 2;
                        if (!z8) {
                            i = 3;
                            if (!(dbVar instanceof dd)) {
                                i = 4;
                            }
                        }
                        c68.m.H(bnVar, new n2(i, (byte) 4));
                        fhVar.BT(d6Var);
                        boolean z10 = dbVar instanceof dd;
                        dd ddVar = z10 ? (dd) dbVar : null;
                        b09.b bVar = new b09.b(ddVar != null ? ddVar.B : null, (byte) 11);
                        fhVar.BC = bVar;
                        dm dmVarB3 = fhVar.B3();
                        if (dmVarB3 != null) {
                            fhVar.B7 = dmVarB3;
                            fhVar.BS(null);
                        }
                        boolean zD = fhVar.F.D();
                        if (!z8) {
                            z = z10;
                        }
                        p90.b9.BF(z8 ? fhVar.L : fhVar.M, null, 0, new h82.db(fhVar, dbVar, str, zD, bVar, z), 3);
                    }
                }
                return b2Var;
            case 1:
                return j77.cm.BB((j81.fv) this.receiver, (j81.bd) obj);
            case 2:
                return new kh((j81.bd) obj);
            case 3:
                return ((hj) this.receiver).C((j81.d4) obj);
            case 4:
                return ((hj) this.receiver).B((j81.d4) obj);
            case 5:
                return ((hj) this.receiver).C((j81.d4) obj);
            case 6:
                return ((hj) this.receiver).B((j81.d4) obj);
            case 7:
                qv qvVar = (qv) obj;
                v5 v5Var = (v5) this.receiver;
                Set set = v5.V;
                v5Var.getClass();
                h9.cj cjVar = v5Var.Q;
                boolean z11 = qvVar instanceof qs;
                if (z11) {
                    v5Var.Q(false);
                } else {
                    qt qtVar = (qt) qvVar;
                    String str2 = qtVar.B;
                    if (v5Var.N() != null) {
                        v3 v3VarJ = v5Var.J();
                        tz tzVar = v3VarJ instanceof tz ? (tz) v3VarJ : null;
                        tn tnVar = tzVar != null ? tzVar.CF : null;
                        LinkedHashSet linkedHashSetB5 = p52.bs.B5(v5Var.B.D(), str2);
                        ArrayList arrayListBK = j78.bj.BK(j78.bj.B2(v5.R(tnVar, linkedHashSetB5)), v5.T(tnVar, linkedHashSetB5));
                        int iIndexOf = arrayListBK.indexOf(str2);
                        List listBT = p52.b2.BT(arrayListBK, iIndexOf + 1);
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        qx qxVar = new qx(qtVar, p52.b2.CZ(listBT, p52.b2.D5(p52.b2.DJ(arrayListBK, iIndexOf))));
                        qz qzVar = (qz) cjVar.getValue();
                        Collection collection = null;
                        if (qzVar != null) {
                            if (qzVar.C) {
                                qzVar = null;
                            }
                            if (qzVar != null) {
                                collection = qzVar.B;
                            }
                        }
                        if (collection == null) {
                            collection = p52.b9.CF;
                        }
                        cjVar.setValue(new qz(p52.b2.D0(collection, qxVar)));
                    }
                }
                v5Var.F.invoke(Boolean.valueOf(z11));
                return b2Var;
            case 8:
                j78.bz bzVar = (j78.bz) obj;
                l2 l2Var = (l2) this.receiver;
                l2Var.getClass();
                int iF = bzVar.F();
                b08.bm bmVar = l2Var.C;
                if (iF < 0) {
                    return p79.b5.C2(bmVar.B3(bzVar, 8), '-', (char) 8722);
                }
                String strB3 = bmVar.B3(bzVar, 5);
                int length = strB3.length();
                int i24 = 0;
                while (true) {
                    strSubstring = "";
                    if (i24 < length) {
                        if (Character.isDigit(strB3.charAt(i24))) {
                            strSubstring = strB3.substring(i24);
                        } else {
                            i24++;
                        }
                    }
                }
                for (int iCQ = p79.x.CQ(strSubstring); -1 < iCQ; iCQ--) {
                    if (Character.isDigit(strSubstring.charAt(iCQ))) {
                        return strSubstring.substring(0, iCQ + 1);
                    }
                }
                return "";
            case 9:
                j7 j7Var = (j7) this.receiver;
                p90.b9.BF(j7Var.J, null, 0, new j80.d7(j7Var, (e81.b7) obj, (byte) 16), 3);
                return b2Var;
            case 10:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                j7 j7Var2 = (j7) this.receiver;
                j7Var2.B0.setValue(bool);
                j7Var2.N();
                return b2Var;
            case 11:
                ((p6) this.receiver).V((q0) obj);
                return b2Var;
            case 12:
                return Boolean.valueOf(((k61.cc) this.receiver).B8((k2.f) obj));
            case 13:
                return Boolean.valueOf(((k61.cc) this.receiver).B8((k2.f) obj));
            case 14:
                ((z6) this.receiver).D(((Boolean) obj).booleanValue());
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((z6) this.receiver).D(((Boolean) obj).booleanValue());
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((z6) this.receiver).D(((Boolean) obj).booleanValue());
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((z6) this.receiver).D(((Boolean) obj).booleanValue());
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return Boolean.valueOf(((b12) this.receiver).J(((Number) obj).floatValue()));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.valueOf(((bn0) this.receiver).H((m1.bh) obj));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return Boolean.valueOf(((bn0) this.receiver).H((m1.bh) obj));
            case 21:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue = bool2.booleanValue();
                n5 n5Var = (n5) this.receiver;
                h9.c6 c6Var = n5Var.D;
                if (((Boolean) c6Var.getValue()).booleanValue() && !zBooleanValue) {
                    n5Var.F.G(null);
                }
                if (zBooleanValue != ((Boolean) c6Var.getValue()).booleanValue()) {
                    kd kdVar = n5Var.G;
                    boolean z12 = false;
                    if (zBooleanValue && kdVar.B.B() == k51.c1.CG) {
                        z12 = true;
                    }
                    kdVar.C.setValue(Boolean.valueOf(z12));
                }
                c6Var.setValue(bool2);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return Boolean.valueOf(((k61.cc) this.receiver).B7((k61.cm) obj));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                tp tpVar = (tp) obj;
                j78.f5 f5Var = (j78.f5) this.receiver;
                if (p70.q.H(f5Var.L(), j78.g0.CH)) {
                    f5Var.P(new j78.fx(tpVar));
                }
                return b2Var;
            case 24:
                return Boolean.valueOf(((k61.cc) this.receiver).B8((k2.f) obj));
            case 25:
                d09.ct ctVar = (d09.ct) obj;
                m3 m3Var = (m3) this.receiver;
                m3Var.getClass();
                List list = ctVar.F;
                if (list != null && list.isEmpty()) {
                    return null;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((d09.ch) it.next()) instanceof jd) {
                        p69.b bVar2 = m3Var.V3;
                        if (bVar2 == null || (pbVar = (pb) bVar2.invoke()) == null) {
                            return null;
                        }
                        return (String) ((Map) pbVar.B.getValue()).get(ctVar.B);
                    }
                }
                return null;
            case 26:
                st stVar = (st) obj;
                m3 m3Var2 = (m3) this.receiver;
                k8 k8VarQW = m3Var2.QW();
                k3 k3Var = k8VarQW instanceof k3 ? (k3) k8VarQW : null;
                if (k3Var != null) {
                    d09.cz czVar = k3Var.JX;
                    List list2 = czVar.V;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (!p70.q.H(((d09.fw) obj2).B39(), stVar)) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.size() != czVar.V.size()) {
                        m3Var2.WL(k3.B39(k3Var, d09.cz.B38(k3Var.JX, null, false, null, null, null, null, null, arrayList, null, null, 0, 0, 0, false, null, null, null, null, null, false, -65537, 63), null, null, null, false, null, null, null, null, null, false, null, null, 2097150));
                        p90.b8 b8Var = m3Var2.K2;
                        if (b8Var == null) {
                            b8Var = m3Var2.CF;
                        }
                        p90.b9.BF(b8Var, null, 4, new j29.v(m3Var2, k3Var, stVar, (byte) 27), 1);
                    }
                }
                return b2Var;
            case 27:
                ((m3) this.receiver).TG = ((Boolean) obj).booleanValue();
                return b2Var;
            case 28:
                j81.p6 p6Var = (j81.p6) obj;
                gm gmVar = ((m3) this.receiver).K0;
                if (gmVar != null) {
                    j76.j jVar = gmVar.BC;
                    boolean z13 = false;
                    if (p6Var.D && !jVar.B) {
                        z13 = true;
                    }
                    jVar.B = p6Var.F;
                    f92.bf bfVar = (f92.bf) jVar.D;
                    x0 x0Var = bfVar != null ? (x0) bfVar.F : null;
                    p5 p5VarD = j76.j.D(p6Var.B, x0Var, new j6.n((byte) 18));
                    Set set2 = p6Var.C;
                    Set setDZ = p52.b2.DZ(p6Var.B.JZ);
                    j81.g9 g9VarC = j76.j.C(new j81.g9(p52.bs.B6(setDZ, set2), p52.bs.B6(set2, setDZ)), x0Var);
                    jVar.D = new f92.bf((z13 || (x0Var instanceof wz)) ? new wz(p5VarD, g9VarC) : new wx(p5VarD, g9VarC), false);
                    gmVar.B7.B();
                    gmVar.BK.J++;
                    boolean z14 = false;
                    if (gmVar.BF() && gmVar.B8) {
                        gmVar.B6 = true;
                        z14 = true;
                    }
                    gmVar.C8(z14);
                }
                return b2Var;
            default:
                p69.g gVar = ((m3) this.receiver).K6;
                int iOrdinal = ((tf) obj).ordinal();
                int i39 = 2;
                if (iOrdinal != 0) {
                    i39 = 3;
                    if (iOrdinal != 1) {
                        i39 = 4;
                        if (iOrdinal != 2) {
                            i39 = 5;
                        }
                    }
                }
                gVar.invoke(new n2(i39, (byte) 19));
                return b2Var;
        }
    }
}
