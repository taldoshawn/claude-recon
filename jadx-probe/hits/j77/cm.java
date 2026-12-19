package j77;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import com.anthropic.claude.api.errors.ClaudeApiError$AuthError;
import com.anthropic.claude.api.errors.ClaudeApiError$CloudflareChallengeError;
import com.anthropic.claude.api.errors.ClaudeApiError$CloudflareWaitingRoomError;
import com.anthropic.claude.api.errors.ClaudeApiError$InvalidRequestError;
import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import com.anthropic.claude.api.errors.ClaudeApiError$OverloadedApiError;
import com.anthropic.claude.api.errors.ClaudeApiError$RateLimitApiError;
import com.anthropic.claude.api.errors.ClaudeApiError$ServerError;
import com.anthropic.claude.api.errors.ClaudeApiError$UnknownPermissionError;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.router.model.Destination;
import d09.gg;
import d09.gh;
import d09.gk;
import d09.gm;
import d09.gq;
import d09.gt;
import d09.h0;
import d09.hb;
import d09.jb;
import d09.lw;
import d09.vh;
import d54.ss;
import d54.v7;
import e32.k0;
import f36.bh9;
import f36.v6;
import f44.kg;
import h0.kt;
import h34.km;
import j49.h2;
import j78.fl;
import j81.fn;
import j81.fq;
import j81.fr;
import j81.fs;
import j81.ft;
import j81.fv;
import j81.fw;
import j81.fx;
import j81.fz;
import j81.g0;
import j81.g1;
import j81.g2;
import j81.g3;
import j81.g4;
import j81.g5;
import j81.g6;
import j81.g7;
import j81.gd;
import j81.gf;
import j81.kh;
import j81.kj;
import j81.kk;
import j83.n4;
import j84.c16;
import j84.cx2;
import j84.k9;
import j84.v2;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import k07.fk;
import k09.n2;
import k09.n3;
import k09.n6;
import k59.gj;
import k67.fp;
import l04.fh;
import m90.kb;
import m90.l2;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class cm {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;

    /* JADX WARN: Code duplicated, block: B:100:0x0324  */
    /* JADX WARN: Code duplicated, block: B:108:0x0372  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ef  */
    public static final void B(k87.h hVar, k87.d2 d2Var, v7 v7Var, e53.d dVar, j6.w wVar, j6.w wVar2, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        j6.k kVar = j6.c.K1;
        k0 k0Var = dVar.CF;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1878798236);
        int iD5 = g51.d.D5(bfVar, wVar2, i, 0, g51.d.CB(bfVar, wVar, i, g51.d.BT(bfVar, dVar, i, g51.d.HB(bfVar, v7Var, i, g51.d.V(bfVar, d2Var, i, g51.d.F(bfVar, hVar, i, i))))));
        if (g51.d.J5(bfVar, iD5)) {
            k1.p pVar = (k1.p) bfVar.Q(m4.cm.J);
            String string = k0Var.N3.G().CH.toString();
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            g51.h.B(bfVar, wVar2, e4.b5.B(e4.q.D, kVar, bfVar, 0));
            boolean zD = g51.r.D(iD5, 4) | bfVar.L(string);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                List listB = k87.j.B(string);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (((String) obj).length() >= 3) {
                        arrayList.add(obj);
                    }
                }
                List<String> listBS = p52.b2.BS(arrayList);
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(listBS, 10));
                for (String str : listBS) {
                    Map map = hVar.J;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        List list = (List) ((k87.t) entry.getValue()).JX.getValue();
                        if (list == null || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (p79.b5.C5((String) it.next(), str, false)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                    break;
                                }
                            }
                        }
                    }
                    arrayList2.add(linkedHashMap.keySet());
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj2 = arrayList2.get(i24);
                    i24++;
                    if (((Set) obj2).size() <= 3) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it2 = hVar.J.keySet().iterator();
                Object next = null;
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        String str2 = (String) next;
                        int i39 = 0;
                        if (!arrayList3.isEmpty()) {
                            int size2 = arrayList3.size();
                            int i100 = 0;
                            while (i100 < size2) {
                                Object obj3 = arrayList3.get(i100);
                                i100++;
                                if (((Set) obj3).contains(str2) && (i39 = i39 + 1) < 0) {
                                    p52.v.B2();
                                    throw null;
                                }
                            }
                        }
                        do {
                            Object next2 = it2.next();
                            String str3 = (String) next2;
                            int i101 = 0;
                            if (!arrayList3.isEmpty()) {
                                int size3 = arrayList3.size();
                                int i102 = 0;
                                while (i102 < size3) {
                                    Object obj4 = arrayList3.get(i102);
                                    i102++;
                                    if (((Set) obj4).contains(str3) && (i101 = i101 + 1) < 0) {
                                        p52.v.B2();
                                        throw null;
                                    }
                                }
                            }
                            if (i39 >= i101) {
                                i101 = i39;
                                next2 = next;
                            }
                            next = next2;
                            i39 = i101;
                        } while (it2.hasNext());
                    }
                }
                String str4 = (String) next;
                if (str4 != null) {
                    int i103 = 0;
                    if (!arrayList3.isEmpty()) {
                        int size4 = arrayList3.size();
                        int i104 = 0;
                        while (i104 < size4) {
                            Object obj5 = arrayList3.get(i104);
                            i104++;
                            if (((Set) obj5).contains(str4) && (i103 = i103 + 1) < 0) {
                                p52.v.B2();
                                throw null;
                            }
                        }
                    }
                    if (i103 * 2 <= arrayList3.size()) {
                        str4 = null;
                    }
                } else {
                    str4 = null;
                }
                objBV2 = (k87.v) p52.b2.C3(hVar.B44(p52.v.V(str4)));
                bfVar.CQ(objBV2);
            }
            k87.v vVar = (k87.v) objBV2;
            if (vVar == null || k0Var.XM()) {
                vVar = null;
            }
            j6.w wVar3 = j6.s.CF;
            h9.bf bfVar2 = bfVar;
            if (vVar == null) {
                bfVar2.CD(-2040670462);
                bfVar2.Z(false);
            } else {
                bfVar2.CD(-2040670461);
                h9.c6 c6Var2 = (h9.c6) j3.b.H(new Object[]{vVar.B}, (p69.b) g51.r.C(bfVar2, false, new k81.s((byte) 20)), bfVar2, 48);
                Object objBV3 = bfVar.BV();
                if (objBV3 == bsVar) {
                    objBV3 = h0.ct.B0(bfVar);
                }
                m3.cf cfVar = (m3.cf) objBV3;
                bfVar2.C8(1628350976, string);
                g94.b1.B(ss.N(hVar.B47("j"), ", ", vVar.C.B), c6Var2, (p69.b) g51.r.C(bfVar2, bfVar2.N(cfVar), new j84.br(cfVar, (byte) 8)), bfVar2, 0, 0);
                bfVar2.Z(false);
                g51.h.B(bfVar2, e4.q.B6(g87.h.C(e4.q.B8(m1.x.T(wVar3, (p69.g) g51.r.C(bfVar2, bfVar2.N(cfVar), new kg(cfVar, (byte) 14))), 12.0f, 0.0f, 2), ((k47.bs) bfVar2.Q(k47.bt.B)).CG, null, null, null, bfVar2, 14), 12.0f), e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), kVar, bfVar2, 6));
                String strB47 = hVar.B47("j");
                j93.b3 b3Var = j93.b4.B;
                kt.C(strB47, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.R, bfVar, 0, 0, 131066);
                boolean zN = bfVar2.N(pVar);
                if ((iD5 & 896) != 256) {
                    z = false;
                    if ((iD5 & 512) != 0 && bfVar2.N(v7Var)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                k87.bw.H(vVar, hVar, d2Var, (p69.b) g51.r.C(bfVar2, bfVar2.L(vVar) | z | zN, new k73.j((Object) pVar, (Object) v7Var, (Object) vVar, (byte) 14)), bfVar2, (iD5 << 3) & 1008);
                bfVar2 = bfVar2;
                bfVar2.Z(true);
                bfVar.Z(false);
            }
            g51.h.B(bfVar2, wVar, e4.z.D(j6.c.CF, false));
            String strB48 = hVar.B47("b");
            boolean zD2 = g51.r.D(iD5, 2048);
            if ((iD5 & 896) != 256) {
                z8 = false;
                if ((iD5 & 512) != 0 && bfVar2.N(v7Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            dVar.B(strB48, (p69.b) g51.r.C(bfVar2, z8 | zD2, new k87.b(dVar, v7Var, c6Var)), (p69.b) g51.r.C(bfVar2, false, new gj(c6Var, (byte) 24)), wVar3, bfVar, ((iD5 << 3) & 57344) | 3456);
            h03.bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, false, new gj(c6Var, (byte) 25)), new k47.v((Object) v7Var, (Object) dVar, (Object) c6Var, (byte) 14), null, (((long) Float.floatToRawIntBits(12.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), null, null, null, null, 0.0f, false, false, false, null, null, bfVar, 24624, 0, 131048);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k16.w((byte) 3, i, hVar, d2Var, v7Var, dVar, wVar, wVar2);
        }
    }

    public static final String B0(int i) {
        int i24 = i / 3600;
        int i39 = (i % 3600) / 60;
        String strDB = p79.x.DB(String.valueOf(i % 60), 2, '0');
        if (i24 <= 0) {
            return i39 + ":" + strDB;
        }
        return i24 + ":" + p79.x.DB(String.valueOf(i39), 2, '0') + ":" + strDB;
    }

    public static final fn B1(d09.dp dpVar) {
        j78.bz bzVarD;
        lw lwVar = dpVar.P;
        if (lwVar == null || (bzVarD = lwVar.D()) == null) {
            return null;
        }
        if (l60.f.S(dpVar)) {
            bzVarD = null;
        }
        if (bzVarD == null) {
            return null;
        }
        lw lwVar2 = dpVar.N;
        return new fn(lwVar2 != null ? lwVar2.D() : null, bzVarD);
    }

    public static final Set B2(d09.ct ctVar) {
        Object next;
        lw lwVar;
        ArrayList arrayListG;
        Iterator it = ctVar.B1.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!p70.q.H(((d09.dp) next).B, "goals"));
        d09.dp dpVar = (d09.dp) next;
        if (dpVar == null || (lwVar = dpVar.B2) == null || (arrayListG = lwVar.G()) == null) {
            return null;
        }
        return p52.b2.DZ(arrayListG);
    }

    public static final f56.bb B3(n4 n4Var) {
        int iOrdinal = n4Var.ordinal();
        if (iOrdinal == 0) {
            return f56.bb.EndedNotFinished;
        }
        if (iOrdinal == 1) {
            return f56.bb.EndedProblem;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? f56.bb.EndedDidNotLink : f56.bb.EndedTooLong;
        }
        return f56.bb.EndedBankLimit;
    }

    public static final g1 B4(d09.dp dpVar) {
        String str;
        if (dpVar.L) {
            return fz.CH;
        }
        d09.dt dtVar = dpVar.K;
        if (dtVar == null || (str = dtVar.C) == null) {
            str = dpVar.J;
        }
        if (str != null) {
            return new g0(str, dtVar != null ? dtVar.B : null);
        }
        return null;
    }

    public static final gf B5(d09.ct ctVar) {
        Object next;
        Iterator it = ctVar.B1.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            d09.dp dpVar = (d09.dp) next;
            if (p70.q.H(dpVar.B, "goals") && dpVar.D == d09.dw.CG && !dpVar.F.isEmpty()) {
                break;
            }
        }
        d09.dp dpVar2 = (d09.dp) next;
        if (dpVar2 == null) {
            return null;
        }
        List<d09.dv> list = dpVar2.F;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        for (d09.dv dvVar : list) {
            arrayList.add(new gd(dvVar.B, dvVar.C, dvVar.D, dvVar.F));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((gd) obj).B)) {
                arrayList2.add(obj);
            }
        }
        return new gf(arrayList2);
    }

    public static final Boolean B6(k05.bb bbVar, String str, String str2, int i) {
        Object lVar;
        boolean z = i == 1;
        String strC = str;
        if (z) {
            strC = k16.m.C(str);
        }
        String str3 = null;
        if (z) {
            try {
                lVar = k16.m.B(str);
            } catch (Throwable th) {
                lVar = new p51.l(th);
            }
            if (lVar instanceof p51.l) {
                lVar = null;
            }
            str3 = (String) lVar;
        }
        return Boolean.valueOf(k28.b.BT(((k05.b) bbVar).B, strC, str2, null, str3, 4));
    }

    public static final l10.l B7(String str, Set set, List list, String str2, fk fkVar) {
        BJ(str, "path");
        if (str2 != null) {
            BJ(str2, "subject");
        }
        Set setDZ = p52.b2.DZ(set);
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                o80.k.T();
                return null;
            }
            arrayList.add(new l10.m());
        }
        return new l10.l(str, setDZ, arrayList, str2, fkVar);
    }

    public static final fp B8(c98.d dVar, h9.m mVar) {
        switch (dVar.ordinal()) {
            case 0:
            case 8:
                h9.bf bfVar = (h9.bf) mVar;
                fp fpVarM = c16.M(bfVar, -509050270, R.string._0_resource_name_obfuscated_res_0x7f14122f, bfVar, 0);
                bfVar.Z(false);
                return fpVarM;
            case 1:
                h9.bf bfVar2 = (h9.bf) mVar;
                fp fpVarM2 = c16.M(bfVar2, -509111057, R.string._0_resource_name_obfuscated_res_0x7f141202, bfVar2, 0);
                bfVar2.Z(false);
                return fpVarM2;
            case 2:
                h9.bf bfVar3 = (h9.bf) mVar;
                fp fpVarM3 = c16.M(bfVar3, -509101389, R.string._0_resource_name_obfuscated_res_0x7f141230, bfVar3, 0);
                bfVar3.Z(false);
                return fpVarM3;
            case 3:
                h9.bf bfVar4 = (h9.bf) mVar;
                fp fpVarM4 = c16.M(bfVar4, -509106348, R.string._0_resource_name_obfuscated_res_0x7f14121d, bfVar4, 0);
                bfVar4.Z(false);
                return fpVarM4;
            case 4:
                h9.bf bfVar5 = (h9.bf) mVar;
                fp fpVarM5 = c16.M(bfVar5, -509096721, R.string._0_resource_name_obfuscated_res_0x7f1411fd, bfVar5, 0);
                bfVar5.Z(false);
                return fpVarM5;
            case 5:
                h9.bf bfVar6 = (h9.bf) mVar;
                fp fpVarM6 = c16.M(bfVar6, -509092210, R.string._0_resource_name_obfuscated_res_0x7f141231, bfVar6, 0);
                bfVar6.Z(false);
                return fpVarM6;
            case 6:
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
            case 21:
                h9.bf bfVar7 = (h9.bf) mVar;
                fp fpVarM7 = c16.M(bfVar7, -509006238, R.string._0_resource_name_obfuscated_res_0x7f14122f, bfVar7, 0);
                bfVar7.Z(false);
                return fpVarM7;
            case 7:
                h9.bf bfVar8 = (h9.bf) mVar;
                fp fpVarM8 = c16.M(bfVar8, -509087948, R.string._0_resource_name_obfuscated_res_0x7f14121c, bfVar8, 0);
                bfVar8.Z(false);
                return fpVarM8;
            case 9:
                h9.bf bfVar9 = (h9.bf) mVar;
                fp fpVarM9 = c16.M(bfVar9, -509083513, R.string._0_resource_name_obfuscated_res_0x7f141218, bfVar9, 0);
                bfVar9.Z(false);
                return fpVarM9;
            case 10:
                h9.bf bfVar10 = (h9.bf) mVar;
                fp fpVarM10 = c16.M(bfVar10, -509079481, R.string._0_resource_name_obfuscated_res_0x7f141200, bfVar10, 0);
                bfVar10.Z(false);
                return fpVarM10;
            case 11:
                h9.bf bfVar11 = (h9.bf) mVar;
                fp fpVarM11 = c16.M(bfVar11, -509066520, R.string._0_resource_name_obfuscated_res_0x7f141201, bfVar11, 0);
                bfVar11.Z(false);
                return fpVarM11;
            case 12:
                h9.bf bfVar12 = (h9.bf) mVar;
                fp fpVarM12 = c16.M(bfVar12, -509062061, R.string._0_resource_name_obfuscated_res_0x7f1411fb, bfVar12, 0);
                bfVar12.Z(false);
                return fpVarM12;
            case 13:
                h9.bf bfVar13 = (h9.bf) mVar;
                fp fpVarM13 = c16.M(bfVar13, -509046291, R.string._0_resource_name_obfuscated_res_0x7f14121f, bfVar13, 0);
                bfVar13.Z(false);
                return fpVarM13;
            case 14:
                h9.bf bfVar14 = (h9.bf) mVar;
                fp fpVarM14 = c16.M(bfVar14, -509057170, R.string._0_resource_name_obfuscated_res_0x7f141221, bfVar14, 0);
                bfVar14.Z(false);
                return fpVarM14;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                h9.bf bfVar15 = (h9.bf) mVar;
                fp fpVarM15 = c16.M(bfVar15, -509075094, R.string._0_resource_name_obfuscated_res_0x7f141205, bfVar15, 0);
                bfVar15.Z(false);
                return fpVarM15;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h9.bf bfVar16 = (h9.bf) mVar;
                fp fpVarM16 = c16.M(bfVar16, -509070771, R.string._0_resource_name_obfuscated_res_0x7f141204, bfVar16, 0);
                bfVar16.Z(false);
                return fpVarM16;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.bf bfVar17 = (h9.bf) mVar;
                fp fpVarM17 = c16.M(bfVar17, -509041389, R.string._0_resource_name_obfuscated_res_0x7f1411f4, bfVar17, 0);
                bfVar17.Z(false);
                return fpVarM17;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h9.bf bfVar18 = (h9.bf) mVar;
                fp fpVarM18 = c16.M(bfVar18, -509036628, R.string._0_resource_name_obfuscated_res_0x7f1411f6, bfVar18, 0);
                bfVar18.Z(false);
                return fpVarM18;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                h9.bf bfVar19 = (h9.bf) mVar;
                bfVar19.CD(-509031927);
                fp fpVar = new fp(g35.f.S(b0.B9((k34.b) bfVar19.Q(k34.c.B)), bfVar19));
                bfVar19.Z(false);
                return fpVar;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
            case 24:
                h9.bf bfVar20 = (h9.bf) mVar;
                fp fpVarM19 = c16.M(bfVar20, -508996030, R.string._0_resource_name_obfuscated_res_0x7f14122f, bfVar20, 0);
                bfVar20.Z(false);
                return fpVarM19;
            case 25:
                h9.bf bfVar21 = (h9.bf) mVar;
                fp fpVarM20 = c16.M(bfVar21, -509026191, R.string._0_resource_name_obfuscated_res_0x7f1411f5, bfVar21, 0);
                bfVar21.Z(false);
                return fpVarM20;
            default:
                h9.bf bfVar22 = (h9.bf) mVar;
                fp fpVarM21 = c16.M(bfVar22, -508991691, R.string._0_resource_name_obfuscated_res_0x7f141217, bfVar22, 0);
                bfVar22.Z(false);
                return fpVarM21;
        }
    }

    public static t5.d B9(String str) {
        return new t5.d(str);
    }

    public static final kk BB(fv fvVar, j81.bd bdVar) {
        return p70.q.H(fvVar.H, fz.CH) ? new kh(bdVar) : kj.CH;
    }

    public static final l28.z BC(Throwable th) {
        if (th instanceof SocketTimeoutException) {
            return l28.z.CF;
        }
        if (th instanceof InterruptedIOException) {
            return l28.z.CG;
        }
        if (th instanceof NoRouteToHostException) {
            return l28.z.CH;
        }
        if (th instanceof ConnectException) {
            return l28.z.CJ;
        }
        if (th instanceof SocketException) {
            return l28.z.CK;
        }
        if (th instanceof UnknownHostException) {
            return l28.z.CL;
        }
        if (th instanceof SSLPeerUnverifiedException) {
            return l28.z.CM;
        }
        if (th instanceof SSLHandshakeException) {
            return l28.z.CN;
        }
        if (th instanceof SSLException) {
            return l28.z.CP;
        }
        if (th instanceof ProtocolException) {
            return l28.z.JX;
        }
        if (th instanceof EOFException) {
            return l28.z.JZ;
        }
        if (th instanceof CertificateException) {
            return l28.z.K0;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    public static fl BD(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!p70.q.H((h0) obj, gm.INSTANCE)) {
                arrayList.add(obj);
            }
        }
        p76.n nVar = j78.dh.B;
        if (arrayList.isEmpty()) {
            arrayList = null;
            break;
        }
        Iterable iterableF1 = p52.b2.F1(arrayList);
        if (!(iterableF1 instanceof Collection) || !((Collection) iterableF1).isEmpty()) {
            Iterator it = iterableF1.iterator();
            while (true) {
                p52.bg bgVar = (p52.bg) it;
                if (!bgVar.CH.hasNext()) {
                    break;
                }
                p52.bf bfVar = (p52.bf) bgVar.next();
                int i = bfVar.B;
                h0 h0Var = (h0) bfVar.C;
                boolean z = true;
                if (!(h0Var instanceof gh) && !p70.q.H(h0Var, gq.INSTANCE)) {
                    if (h0Var instanceof d09.gf) {
                        if (j78.dh.K(((d09.gf) h0Var).B) == null) {
                            z = false;
                        }
                    } else if (h0Var instanceof gk) {
                        if (j78.dh.K(((gk) h0Var).B) == null) {
                            z = false;
                        }
                    } else if (h0Var instanceof gt) {
                        gt gtVar = (gt) h0Var;
                        Integer num = gtVar.B;
                        boolean z8 = gtVar.C;
                        boolean z10 = gtVar.D;
                        Boolean boolValueOf = Boolean.valueOf(gtVar.F);
                        hb hbVar = gtVar.H;
                        j78.dd ddVar = null;
                        if (hbVar != null) {
                            int iOrdinal = hbVar.ordinal();
                            if (iOrdinal == 0) {
                                ddVar = j78.dd.CF;
                            } else if (iOrdinal == 1) {
                                ddVar = j78.dd.CG;
                            } else if (iOrdinal == 2) {
                                ddVar = j78.dd.CH;
                            }
                        }
                        if (j78.dh.BJ(num, z8, z10, boolValueOf, ddVar, 32) == null) {
                            z = false;
                        }
                    } else if (h0Var instanceof gg) {
                        z = p52.b2.C4(arrayList, i + 1) instanceof gt;
                    } else {
                        z = false;
                    }
                }
                if (!z) {
                    arrayList = null;
                    break;
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj2 = arrayList.get(i24);
            i24++;
            Object gtVar2 = (h0) obj2;
            if (gtVar2 != null) {
                if (gtVar2 instanceof gg) {
                    gtVar2 = new gg();
                } else if (gtVar2 instanceof gt) {
                    gt gtVar3 = (gt) gtVar2;
                    hb hbVar2 = gtVar3.H;
                    if (hbVar2 == hb.CJ) {
                        hbVar2 = null;
                    }
                    gtVar2 = new gt(gtVar3.B, gtVar3.C, gtVar3.D, gtVar3.F, gtVar3.G, hbVar2);
                }
            }
            arrayList2.add(gtVar2);
        }
        return new fl(arrayList2);
    }

    public static k73.b0 BF(int i, c92.v vVar) {
        return new k73.b0(p76.v.K(i, 0, 100), f6.C6(vVar));
    }

    public static final Object BG(l09.f fVar, Object obj) {
        if (fVar == null) {
            return obj;
        }
        try {
            return fVar.get();
        } catch (Throwable th) {
            f5.C5(th, "A value that a dictation asks of the app threw", 0, null, null, 124);
            return obj;
        }
    }

    public static final char BH(h9.m mVar) {
        g30.d dVarK = g30.g.K(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(dVarK);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = Character.valueOf(DecimalFormatSymbols.getInstance(dVarK.B).getDecimalSeparator());
            bfVar.CQ(objBV);
        }
        return ((Character) objBV).charValue();
    }

    public static final void BJ(String str, String str2) {
        if (str.length() <= 0) {
            p99.d.B5(ss.N("HostedAgent's ", str2, " is empty."));
            return;
        }
        Iterable iterableCP = p79.x.CP(str);
        if ((iterableCP instanceof Collection) && ((Collection) iterableCP).isEmpty()) {
            return;
        }
        Iterator it = iterableCP.iterator();
        while (((p76.m) it).CH) {
            int iNextInt = ((p52.bh) it).nextInt();
            if (l2.B3(str.charAt(iNextInt))) {
                if (Character.isHighSurrogate(str.charAt(iNextInt))) {
                    Character chCR = p79.x.CR(str, iNextInt + 1);
                    if (chCR == null || !Character.isLowSurrogate(chCR.charValue())) {
                        p99.d.B5(ss.N("HostedAgent's ", str2, " holds half of a surrogate pair, which no address can carry."));
                        return;
                    }
                } else {
                    Character chCR2 = p79.x.CR(str, iNextInt - 1);
                    if (chCR2 == null || !Character.isHighSurrogate(chCR2.charValue())) {
                        p99.d.B5(ss.N("HostedAgent's ", str2, " holds half of a surrogate pair, which no address can carry."));
                        return;
                    }
                }
            }
        }
    }

    public static g51.n BK() {
        return g51.p.B(k00.cp.class);
    }

    public static g51.n BL() {
        return g51.p.B(k23.c.class);
    }

    public static final String BM(Context context, p80.n nVar, p80.n nVar2, Locale locale) {
        k55.b0 b0VarCN = ck.CN(k55.b1.CP, nVar, nVar2);
        if (b0VarCN instanceof k55.w) {
            k55.w wVar = (k55.w) b0VarCN;
            return g35.f.J(context, wVar.JX, Long.valueOf(wVar.JZ));
        }
        if (b0VarCN instanceof k55.z) {
            return g35.f.F(context, ((k55.z) b0VarCN).B);
        }
        int i = 0;
        Class cls = null;
        int i24 = 1;
        if (b0VarCN.equals(k55.v.CH)) {
            k55.c cVar = new k55.c(locale, new k55.q(i, k55.p.B, cls, "", "35e81bd46663", i24, (byte) 1));
            q02.b3 b3VarB = cVar.B();
            k55.d dVar = (k55.d) cVar.G.CF;
            return k55.c.J(cVar, nVar, dVar.C(k55.k.C(kb.BD(nVar, b3VarB))).equals(dVar.C(k55.k.C(kb.BD(nVar2, b3VarB)))) ? 4 : 6, false, b3VarB, 4);
        }
        if (b0VarCN.equals(k55.x.CH)) {
            return k55.c.J(new k55.c(locale, new k55.q(i, k55.p.B, cls, "", "35e81bd46663", i24, (byte) 2)), nVar, 4, false, null, 12);
        }
        o80.k.X();
        return null;
    }

    public static final j93.cm BN(d3.bf bfVar) {
        return new j93.cm(bfVar, (byte) 1);
    }

    public static final g7 BP(d09.dp dpVar, d09.bj bjVar, lw lwVar, List list, List list2, String str, String str2, jb jbVar, d09.dj djVar) {
        String strF;
        lw lwVarC;
        ArrayList arrayListG;
        lw lwVarC2;
        j78.bz bzVarD;
        lw lwVarC3;
        Boolean boolB;
        String string;
        ArrayList arrayListBG;
        lw lwVarC4;
        LinkedHashMap linkedHashMapC;
        boolean z;
        lw lwVarC5;
        String str3;
        boolean z8 = dpVar.B5;
        List<d09.dv> list3 = dpVar.F;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list3, 10));
        for (d09.dv dvVar : list3) {
            arrayList.add(new fw(dvVar.B, dvVar.C, dvVar.G, dvVar.F, dvVar.J, dvVar.K, dvVar.P, dvVar.L, dvVar.M, dvVar.N, dvVar.Q));
        }
        if (dpVar.W != null) {
            ArrayList arrayListG2 = dpVar.H.G();
            ArrayList arrayList2 = null;
            if (arrayListG2 != null) {
                arrayList2 = new ArrayList();
                int size = arrayListG2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListG2.get(i);
                    i++;
                    String str4 = (String) obj;
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i24 = 0;
                        while (i24 < size2) {
                            Object obj2 = arrayList.get(i24);
                            i24++;
                            if (p70.q.H(((fw) obj2).B, str4)) {
                                arrayList2.add(obj);
                                break;
                            }
                        }
                    }
                }
            }
            if (l60.f.Q(dpVar) && (str3 = dpVar.X) != null && arrayList2 != null) {
                return new g6(dpVar.B, dpVar.C, arrayList, arrayList2, str3, dpVar.W, dpVar.Z, list, list2, z8, str2, str, dpVar.B0, dpVar.BD);
            }
        } else {
            int iOrdinal = dpVar.D.ordinal();
            p52.b9 b9Var = p52.b9.CF;
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        if (bjVar == null || (lwVarC3 = bjVar.C(dpVar.B)) == null || (bzVarD = lwVarC3.D()) == null) {
                            bzVarD = lwVar.D();
                        }
                        if (bzVarD != null) {
                            String str5 = dpVar.B;
                            String str6 = dpVar.C;
                            boolean z10 = dpVar.Q;
                            j78.bz bzVarD2 = dpVar.H.D();
                            g1 g1VarB4 = B4(dpVar);
                            fn fnVarB1 = B1(dpVar);
                            lw lwVar2 = dpVar.M;
                            return new fv(str5, str6, z10, bzVarD, bzVarD2, g1VarB4, list, fnVarB1, list2, z8, str2, str, null, lwVar2 != null ? lwVar2.D() : null, 4096);
                        }
                    } else if (iOrdinal == 3) {
                        if (bjVar == null || (lwVarC4 = bjVar.C(dpVar.B)) == null || (boolB = lwVarC4.B()) == null) {
                            boolB = lwVar.B();
                        }
                        if (boolB != null) {
                            boolean zBooleanValue = boolB.booleanValue();
                            String str7 = dpVar.B;
                            String str8 = dpVar.C;
                            boolean z11 = dpVar.Q;
                            String str9 = dpVar.B1;
                            g4 g4Var = null;
                            if (str9 != null && (string = p79.x.FG(str9).toString()) != null && (arrayListBG = l60.f.BG(dpVar)) != null) {
                                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayListBG, 10));
                                int size3 = arrayListBG.size();
                                int i39 = 0;
                                while (i39 < size3) {
                                    Object obj3 = arrayListBG.get(i39);
                                    i39++;
                                    d09.dv dvVar2 = (d09.dv) obj3;
                                    String str10 = dvVar2.B;
                                    boolean z12 = true;
                                    if (!str10.equals("true")) {
                                        z12 = false;
                                        if (!str10.equals("false")) {
                                            p99.d.B3("The string doesn't represent a boolean value: ".concat(str10));
                                            return null;
                                        }
                                    }
                                    arrayList3.add(new g3(z12, dvVar2.C));
                                }
                                g4Var = new g4(string, arrayList3);
                            }
                            return new g2(str7, str8, z11, zBooleanValue, list, g4Var, list2, z8, str2, str, dpVar.B8, dpVar.B9);
                        }
                    } else if (iOrdinal == 4 && !arrayList.isEmpty()) {
                        if (bjVar == null || (lwVarC5 = bjVar.C(dpVar.B)) == null || (linkedHashMapC = lwVarC5.C()) == null) {
                            linkedHashMapC = lwVar.C();
                        }
                        if (linkedHashMapC != null) {
                            fr frVar = null;
                            if (djVar != null) {
                                String str11 = djVar.B;
                                Map map = djVar.C;
                                ArrayList arrayList4 = new ArrayList();
                                for (Map.Entry entry : map.entrySet()) {
                                    String str12 = (String) entry.getKey();
                                    LinkedHashMap linkedHashMapC2 = ((lw) entry.getValue()).C();
                                    p51.k kVar = linkedHashMapC2 != null ? new p51.k(str12, BQ(arrayList, linkedHashMapC2)) : null;
                                    if (kVar != null) {
                                        arrayList4.add(kVar);
                                    }
                                }
                                frVar = new fr(str11, p52.bk.BQ(arrayList4));
                            }
                            String str13 = dpVar.B;
                            String str14 = dpVar.C;
                            boolean z13 = dpVar.Q;
                            ArrayList arrayListBQ = BQ(arrayList, linkedHashMapC);
                            fn fnVarB2 = B1(dpVar);
                            if (dpVar.T) {
                                Set setKeySet = linkedHashMapC.keySet();
                                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                    Iterator it = setKeySet.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            String str15 = (String) it.next();
                                            if (!arrayList.isEmpty()) {
                                                int size4 = arrayList.size();
                                                int i100 = 0;
                                                while (true) {
                                                    if (i100 < size4) {
                                                        Object obj4 = arrayList.get(i100);
                                                        i100++;
                                                        if (p70.q.H(((fw) obj4).B, str15)) {
                                                        }
                                                    }
                                                }
                                            }
                                            z = false;
                                        }
                                    }
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            return new ft(str13, str14, z13, arrayList, arrayListBQ, b9Var, p52.bb.CF, list, fnVarB2, z, list2, z8, str2, str, frVar);
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    if (bjVar == null || (lwVarC2 = bjVar.C(dpVar.B)) == null || (arrayListG = lwVarC2.G()) == null) {
                        arrayListG = lwVar.G();
                    }
                    if (arrayListG != null) {
                        return new fq(dpVar.B, dpVar.C, dpVar.Q, arrayList, dpVar.G, arrayListG, b9Var, b9Var, list, dpVar.V, list2, z8, str2, str);
                    }
                }
            } else if (!arrayList.isEmpty()) {
                if (bjVar == null || (lwVarC = bjVar.C(dpVar.B)) == null || (strF = lwVarC.F()) == null) {
                    strF = lwVar.F();
                }
                if (strF != null) {
                    String str16 = dpVar.B;
                    String str17 = dpVar.C;
                    boolean z14 = dpVar.Q;
                    boolean z15 = dpVar.T;
                    String strF2 = dpVar.H.F();
                    if (strF2 == null) {
                        strF2 = "";
                    }
                    fr frVar2 = null;
                    if (jbVar != null) {
                        String str18 = dpVar.B;
                        if (jbVar.D && !p70.q.H(jbVar.B, str18)) {
                            ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList, 10));
                            int size5 = arrayList.size();
                            int i101 = 0;
                            while (i101 < size5) {
                                Object obj5 = arrayList.get(i101);
                                i101++;
                                arrayList5.add(((fw) obj5).B);
                            }
                            Set setDZ = p52.b2.DZ(arrayList5);
                            Map map2 = jbVar.C;
                            ArrayList arrayList6 = new ArrayList();
                            for (Map.Entry entry2 : map2.entrySet()) {
                                String str19 = (String) entry2.getKey();
                                String str20 = (String) entry2.getValue();
                                p51.k kVar2 = null;
                                if (str20 != null) {
                                    if (!setDZ.contains(str20)) {
                                        str20 = null;
                                    }
                                    if (str20 != null) {
                                        kVar2 = new p51.k(str19, str20);
                                    }
                                }
                                if (kVar2 != null) {
                                    arrayList6.add(kVar2);
                                }
                            }
                            Map mapBQ = p52.bk.BQ(arrayList6);
                            if (!mapBQ.isEmpty()) {
                                frVar2 = new fr(jbVar.B, mapBQ);
                            }
                        }
                    }
                    return new j81.fp(str16, str17, z14, arrayList, strF, z15, b9Var, strF2, list, false, frVar2, z15, list2, z8, str2, str, false, false, null);
                }
            }
        }
        return null;
    }

    public static final ArrayList BQ(ArrayList arrayList, Map map) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fw fwVar = (fw) obj;
            j78.bz bzVar = (j78.bz) map.get(fwVar.B);
            fs fsVar = bzVar != null ? new fs(fwVar, bzVar) : null;
            if (fsVar != null) {
                arrayList2.add(fsVar);
            }
        }
        return arrayList2;
    }

    public static final fp BR(com.anthropic.claude.api.errors.b bVar, h9.m mVar) {
        fp fpVarM;
        String strQ;
        String str;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(319968294);
        if (c98.n.M(bVar)) {
            fp fpVarM2 = c16.M(bfVar, 1643270591, R.string._0_resource_name_obfuscated_res_0x7f1411f6, bfVar, 0);
            bfVar.Z(false);
            bfVar.Z(false);
            return fpVarM2;
        }
        bfVar.CD(1643329212);
        bfVar.Z(false);
        if (bVar instanceof ClaudeApiError$AuthError) {
            bfVar.CD(-1748102439);
            ClaudeApiError$AuthError claudeApiError$AuthError = (ClaudeApiError$AuthError) bVar;
            String strB7 = claudeApiError$AuthError.B7();
            c98.b bVar2 = claudeApiError$AuthError.D;
            if (bVar2 != c98.b.DEFAULT_UNKNOWN_ERROR && !bVar2.B()) {
                strB7 = null;
            }
            if (!bVar2.B() && (str = claudeApiError$AuthError.F) != null) {
                strB7 = str;
            }
            if (strB7 == null) {
                bfVar.CD(1140699135);
                switch (bVar2.ordinal()) {
                    case 1:
                        fpVarM = c16.M(bfVar, -794845221, R.string._0_resource_name_obfuscated_res_0x7f14122e, bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 2:
                        bfVar.CD(-794841575);
                        fpVarM = k67.fq.C9(new g35.l(R.string._0_resource_name_obfuscated_res_0x7f141225), bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 3:
                        bfVar.CD(-794837603);
                        fpVarM = k67.fq.C9(new g35.l(R.string._0_resource_name_obfuscated_res_0x7f141226), bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 4:
                        fpVarM = c16.M(bfVar, -794833466, R.string._0_resource_name_obfuscated_res_0x7f14122d, bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 5:
                        fpVarM = c16.M(bfVar, -794829083, R.string._0_resource_name_obfuscated_res_0x7f1411ed, bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 6:
                        bfVar.CD(-794824758);
                        fpVarM = k67.f0.Q(R.string._0_resource_name_obfuscated_res_0x7f1411ec, new CharSequence[0], (CharSequence[]) p52.v.T("https://www.anthropic.com/legal/consumer-terms", "https://claude.ai/legal/aup", f88.g6.B(2)).toArray(new String[0]), bfVar);
                        bfVar.Z(false);
                        break;
                    case 7:
                        fpVarM = c16.M(bfVar, -794809504, R.string._0_resource_name_obfuscated_res_0x7f1411ff, bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 8:
                        fpVarM = c16.M(bfVar, -794805406, R.string._0_resource_name_obfuscated_res_0x7f1411ee, bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 9:
                        fpVarM = c16.M(bfVar, -794801378, R.string._0_resource_name_obfuscated_res_0x7f1411fc, bfVar, 0);
                        bfVar.Z(false);
                        break;
                    case 10:
                        fpVarM = c16.M(bfVar, -794797408, R.string._0_resource_name_obfuscated_res_0x7f14122c, bfVar, 0);
                        bfVar.Z(false);
                        break;
                    default:
                        fpVarM = c16.M(bfVar, -794787534, R.string._0_resource_name_obfuscated_res_0x7f14122f, bfVar, 0);
                        bfVar.Z(false);
                        break;
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(1140700315);
                fpVarM = new fp(f07.t.BR(strB7, null, bfVar, 1));
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            if (bVar instanceof ClaudeApiError$InvalidRequestError) {
                bfVar.CD(-1748100071);
                ClaudeApiError$InvalidRequestError claudeApiError$InvalidRequestError = (ClaudeApiError$InvalidRequestError) bVar;
                String strB8 = claudeApiError$InvalidRequestError.F;
                c98.d dVar = claudeApiError$InvalidRequestError.D;
                if (strB8 == null) {
                    strB8 = claudeApiError$InvalidRequestError.B7();
                }
                dVar.getClass();
                if (dVar == c98.d.CONVERSATION_UPGRADED || dVar == c98.d.PROJECT_UPGRADED || dVar == c98.d.MISSING_CLIENT_ATTESTATION) {
                    bfVar.CD(794319331);
                    String strD = c98.n.D(claudeApiError$InvalidRequestError);
                    fpVarM = strD != null ? new fp(strD) : null;
                    if (fpVarM == null) {
                        bfVar.CD(-1221301297);
                        fpVarM = B8(dVar, bfVar);
                    } else {
                        bfVar.CD(-1221302785);
                    }
                    bfVar.Z(false);
                    bfVar.Z(false);
                } else if (dVar != c98.d.DEFAULT_UNKNOWN_ERROR) {
                    bfVar.CD(-1221288785);
                    fpVarM = B8(dVar, bfVar);
                    bfVar.Z(false);
                } else if (strB8 != null) {
                    bfVar.CD(-1221287125);
                    fpVarM = new fp(f07.t.BR(strB8, null, bfVar, 1));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1221284945);
                    fpVarM = B8(dVar, bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else if (bVar instanceof ClaudeApiError$OtherApiError) {
                bfVar.CD(-1748097895);
                String strD2 = c98.n.D((ClaudeApiError$OtherApiError) bVar);
                if (strD2 == null) {
                    strD2 = d37.b5.Q(bfVar, -11872494, R.string._0_resource_name_obfuscated_res_0x7f14122f, bfVar, false);
                }
                fpVarM = new fp(strD2);
                bfVar.Z(false);
            } else if (bVar instanceof ClaudeApiError$RateLimitApiError) {
                bfVar.CD(-1748095591);
                ClaudeApiError$RateLimitApiError claudeApiError$RateLimitApiError = (ClaudeApiError$RateLimitApiError) bVar;
                c92.b9 b9Var = claudeApiError$RateLimitApiError.F;
                if (b9Var == null) {
                    bfVar.CD(-1082467686);
                    strQ = claudeApiError$RateLimitApiError.B3();
                    if (strQ == null) {
                        strQ = claudeApiError$RateLimitApiError.B7();
                    }
                    if (strQ == null) {
                        strQ = d37.b5.Q(bfVar, 519272256, R.string._0_resource_name_obfuscated_res_0x7f141222, bfVar, false);
                    } else {
                        bfVar.CD(519271016);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                } else if ((b9Var instanceof c92.b8) || (b9Var instanceof c92.b5)) {
                    strQ = d37.b5.Q(bfVar, 519252256, R.string._0_resource_name_obfuscated_res_0x7f141222, bfVar, false);
                } else {
                    bfVar.CD(-1082954975);
                    boolean zH = p70.q.H(((c92.b6) b9Var).C, Boolean.TRUE);
                    int i = R.string._0_resource_name_obfuscated_res_0x7f141223;
                    int i24 = -1082736301;
                    if (zH) {
                        i = R.string._0_resource_name_obfuscated_res_0x7f141224;
                        i24 = -1082834416;
                    }
                    strQ = d37.b5.Q(bfVar, i24, i, bfVar, false);
                    bfVar.Z(false);
                }
                fpVarM = new fp(strQ);
                bfVar.Z(false);
            } else if (bVar instanceof ClaudeApiError$ServerError) {
                bfVar.CD(-1748093479);
                ClaudeApiError$ServerError claudeApiError$ServerError = (ClaudeApiError$ServerError) bVar;
                String strD3 = c98.n.D(claudeApiError$ServerError);
                if (strD3 == null) {
                    bfVar.CD(1024727740);
                    boolean z = claudeApiError$ServerError.N;
                    int i39 = R.string._0_resource_name_obfuscated_res_0x7f141229;
                    if (z) {
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f14122a;
                    }
                    strD3 = g35.f.S(i39, bfVar);
                } else {
                    bfVar.CD(1024726903);
                }
                bfVar.Z(false);
                fpVarM = new fp(strD3);
                bfVar.Z(false);
            } else if (bVar instanceof ClaudeApiError$OverloadedApiError) {
                bfVar.CD(-1748091143);
                String strB = ((ClaudeApiError$OverloadedApiError) bVar).B();
                fpVarM = strB != null ? new fp(strB) : null;
                if (fpVarM == null) {
                    fpVarM = c16.M(bfVar, -53549026, R.string._0_resource_name_obfuscated_res_0x7f14121b, bfVar, 0);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-53550390);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else if (bVar instanceof ClaudeApiError$CloudflareWaitingRoomError) {
                fpVarM = c16.M(bfVar, -1748088551, R.string._0_resource_name_obfuscated_res_0x7f14121e, bfVar, 0);
                bfVar.Z(false);
            } else if (bVar instanceof ClaudeApiError$CloudflareChallengeError) {
                fpVarM = c16.M(bfVar, -1748086147, R.string._0_resource_name_obfuscated_res_0x7f141219, bfVar, 0);
                bfVar.Z(false);
            } else if (bVar instanceof ClaudeApiError$UnknownPermissionError) {
                fpVarM = c16.M(bfVar, -1748082567, R.string._0_resource_name_obfuscated_res_0x7f14122f, bfVar, 0);
                bfVar.Z(false);
            } else {
                fpVarM = c16.M(bfVar, -1748076750, R.string._0_resource_name_obfuscated_res_0x7f14122f, bfVar, 0);
                bfVar.Z(false);
            }
        }
        bfVar.Z(false);
        return fpVarM;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    public static final l04.cp BS(l04.cp cpVar, List list, boolean z) {
        Object next;
        List list2 = cpVar.B;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((l04.fq) it.next()).F != null) {
                    int i = cpVar.H;
                    Iterator it2 = cpVar.B.iterator();
                    if (!it2.hasNext()) {
                        o80.k.B1();
                        return null;
                    }
                    Iterator it3 = ((l04.fq) it2.next()).H.iterator();
                    if (!it3.hasNext()) {
                        o80.k.B1();
                        return null;
                    }
                    int i24 = ((l04.bb) it3.next()).B;
                    while (it3.hasNext()) {
                        int i39 = ((l04.bb) it3.next()).B;
                        if (i24 < i39) {
                            i24 = i39;
                        }
                    }
                    while (it2.hasNext()) {
                        Iterator it4 = ((l04.fq) it2.next()).H.iterator();
                        if (!it4.hasNext()) {
                            o80.k.B1();
                            return null;
                        }
                        int i100 = ((l04.bb) it4.next()).B;
                        while (it4.hasNext()) {
                            int i101 = ((l04.bb) it4.next()).B;
                            if (i100 < i101) {
                                i100 = i101;
                            }
                        }
                        if (i24 < i100) {
                            i24 = i100;
                        }
                    }
                    int iMax = Math.max(i, i24 + 1);
                    List<l04.fq> list3 = cpVar.B;
                    ArrayList arrayList = new ArrayList(p52.b3.B5(list3, 10));
                    for (l04.fq fqVarC : list3) {
                        Integer num = fqVarC.F;
                        if (num != null) {
                            int iK = p76.v.K(num.intValue(), 0, fqVarC.D.size());
                            Iterator it5 = list.iterator();
                            do {
                                next = null;
                                if (!it5.hasNext()) {
                                    break;
                                }
                                next = it5.next();
                            } while (!p70.q.H(((fh) next).JX, fqVarC.B));
                            fh fhVar = (fh) next;
                            if (fhVar == null) {
                                fqVarC = l04.fq.C(fqVarC, null, null, null, 7);
                            } else {
                                if (!l04.b7.BF(fhVar.JZ, fqVarC.C.C)) {
                                    fhVar = null;
                                }
                                if (fhVar != null) {
                                    List listBT = p52.b2.BT(fhVar.B39(z).L(cpVar), iK);
                                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(listBT, 10));
                                    Iterator it6 = listBT.iterator();
                                    while (it6.hasNext()) {
                                        arrayList2.add(new l04.bb(iMax, (Destination) it6.next(), null, 1020));
                                        iMax++;
                                    }
                                    fqVarC = l04.fq.C(fqVarC, null, p52.b2.CZ(p52.b2.CZ(p52.b2.DJ(fqVarC.D, iK), arrayList2), p52.b2.BT(fqVarC.D, iK)), null, 3);
                                } else {
                                    fqVarC = l04.fq.C(fqVarC, null, null, null, 7);
                                }
                            }
                        }
                        arrayList.add(fqVarC);
                    }
                    return l04.cp.D(cpVar, arrayList, null, null, null, null, iMax, 0, null, null, null, null, null, 4062);
                }
            }
        }
        return cpVar;
    }

    public static final void C(v7 v7Var, e53.d dVar, h9.c6 c6Var, boolean z, h70.p pVar) {
        c6Var.setValue(Boolean.FALSE);
        if (((Boolean) ((p69.k) v7Var.CL).invoke(d55.fc.L(dVar.CF.N3.G().CH), Boolean.valueOf(z), pVar)).booleanValue()) {
            dVar.C();
        }
    }

    public static final void D(j6.w wVar, String str, h9.m mVar, int i) {
        j6.w wVarD;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1359476929);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            j6.k kVar = j6.c.K2;
            e4.m mVar2 = new e4.m(8.0f, true, new f62.bs((byte) 9));
            j6.w wVarC = n1.x.C(e4.dn.H(wVar, 1.0f), true, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19)));
            boolean zBooleanValue = ((Boolean) ((p69.b) bfVar.Q(g87.l.B)).invoke()).booleanValue();
            j6.s sVar = j6.s.CF;
            if (zBooleanValue) {
                bfVar.CD(-787258411);
                wVarD = g99.h.M(sVar, null, 0L, 0L, bfVar, 6, 7);
                bfVar.Z(false);
            } else {
                bfVar.CD(-787257217);
                wVarD = g87.f.D(sVar, null, false, null, 0L, 0.0f, bfVar, 390, 29);
                bfVar.Z(false);
            }
            g51.h.B(bfVar, e4.q.B7(wVarC.TS(wVarD), 16.0f, 24.0f), e4.b5.B(mVar2, kVar, bfVar, 54));
            if (str == null || p79.x.D1(str)) {
                bfVar.CD(1283733625);
                bfVar.Z(false);
            } else {
                bfVar.CD(1283515168);
                j93.b3 b3Var = j93.b4.B;
                kt.C(str, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.L, bfVar, iB5 & 14, 0, 130042);
                bfVar.Z(false);
            }
            g98.d dVar = g98.d.F.BW;
            j93.b3 b3Var2 = j93.b4.B;
            g98.j.D(dVar, null, null, g98.l.CM, j93.b4.B(bfVar).D4, bfVar, 3120, 4);
            kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140acb, bfVar), null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, 0, 0, 130042);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bh9(str, wVar, i, (byte) 26);
        }
    }

    public static final void F(j86.b4 b4Var, ArrayList arrayList, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(473752479);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, arrayList, i, g51.d.F(bfVar, b4Var, i, i))))) {
            bfVar.CD(9602459);
            k56.q.G(bfVar, 0);
            bfVar.Z(false);
            h12.r.G(0, 2, bfVar, null, b4Var.B38("s7", new Object[0]));
            h12.r.C(384, 3, bfVar, i9.k.G(-1915736515, new i93.bz(b4Var, arrayList, bVar, (byte) 26), bfVar), null, false);
            h12.r.D(0, 0, 6, bfVar, null, b4Var.B38("s9", new Object[0]));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v2(b4Var, arrayList, bVar, i, (byte) 17);
        }
    }

    public static final void G(j86.b4 b4Var, String str, Integer num, p69.j jVar, j6.w wVar, h9.m mVar, int i) {
        String strB38;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1303044780);
        int iCN = g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, jVar, i, g51.d.BB(bfVar, num, i, g51.d.V(bfVar, str, i, g51.d.F(bfVar, b4Var, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            g51.h.B(bfVar, wVar, e4.z.D(j6.c.CP, false));
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            List listD8 = p79.x.D8(b4Var.B38("s2", new Object[0]));
            j6.s sVar = j6.s.CF;
            j6.w wVarB6 = e4.dn.B6(k56.cr.N(e4.dn.M(sVar, 48.0f, 0.0f, 2), false, null, new n1.r(0), null, (p69.b) g51.r.C(bfVar, false, new cx2(c6Var, (byte) 8)), 11), j6.c.K0, 2);
            if (num == null || (strB38 = (String) p52.b2.C4(listD8, num.intValue())) == null) {
                strB38 = b4Var.B38("s1", new Object[0]);
            }
            f6.R(wVarB6, (iCN >> 3) & 14, str, strB38, bfVar, 0);
            g51.h.B(bfVar, sVar, e4.z.D(j6.c.CF, false));
            h03.bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, false, new cx2(c6Var, (byte) 9)), new i70.d2((Object) listD8, (Object) num, (Object) jVar, (Object) b4Var, (Object) c6Var, (byte) 27), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar, 48, 0, 131064);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h2((g51.c) b4Var, str, (Object) num, (Object) jVar, wVar, i, (byte) 17);
        }
    }

    public static final void H(i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1463168485);
        int iG5 = g51.d.G5(bfVar, dVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            h9.b7 b7Var = b00.b1.B;
            z9.x lifecycle = ((z9.b4) bfVar.Q(b7Var)).getLifecycle();
            boolean zL = bfVar.L(lifecycle);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new k07.ff(lifecycle);
                bfVar.CQ(objBV);
            }
            h9.j.C(b7Var.B((k07.ff) objBV), dVar, bfVar, (iG5 << 3) & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j84.dh(dVar, i, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ed  */
    public static final void J(final g12.s sVar, final j6.w wVar, final g62.c cVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(633165930);
        int iHC = g51.d.HC(bfVar, cVar, i, 4, g51.d.B5(bfVar, wVar, i, 4, g51.d.H4(bfVar, sVar, i, i)));
        if (g51.d.JF(bfVar, iHC)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                cVar = (g62.c) g17.b.C(g62.c.class, bfVar);
            } else {
                bfVar.C4();
            }
            int i24 = iHC & (-897);
            bfVar.B0();
            j93.b3 b3Var = j93.b4.B;
            long jDR = j93.b4.B(bfVar).B.DR();
            long jBQ = j93.b4.B(bfVar).B.BQ();
            if (com.anthropic.claude.ui.utils.motion.c.B(bfVar)) {
                bfVar.CD(-849707044);
                h9.c6 c6VarV = h9.j.V((p93.d1) sVar.CK, bfVar, 0, 3);
                j6.w wVarF = k0.l.F(wVar);
                boolean zL = bfVar.L(c6VarV);
                if ((i24 & 14) != 4) {
                    int i39 = i24 & 8;
                    z8 = false;
                    if (i39 != 0 && bfVar.N(sVar)) {
                        z8 = true;
                    }
                } else {
                    z8 = true;
                }
                d5.t.D(0, bfVar, wVarF, (p69.g) g51.r.C(bfVar, bfVar.K(jDR) | z8 | zL | bfVar.K(jBQ), new d5.b0((Object) sVar, jDR, jBQ, (Object) c6VarV, (byte) 5)));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: j77.cl
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i100 = i;
                        g62.c cVar2 = cVar;
                        j6.w wVar2 = wVar;
                        g12.s sVar2 = sVar;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                cm.J(sVar2, wVar2, cVar2, mVar2, h9.j.C2(i100 | 1));
                                break;
                            default:
                                cm.J(sVar2, wVar2, cVar2, mVar2, h9.j.C2(i100 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                Object objM = e8.l.M(-849403368, false, bfVar);
                if (objM == h9.l.B) {
                    objM = new h9.cg(cVar.B());
                    bfVar.CQ(objM);
                }
                h9.cg cgVar = (h9.cg) objM;
                int i100 = i24 & 14;
                h9.j.L(bfVar, sVar, (p69.j) g51.r.C(bfVar, bfVar.N(cVar), new km(cVar, cgVar, (byte) 26)));
                j6.w wVarF2 = k0.l.F(wVar);
                if (i100 != 4) {
                    int i101 = i24 & 8;
                    z = false;
                    if (i101 != 0 && bfVar.N(sVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                d5.t.D(0, bfVar, wVarF2, (p69.g) g51.r.C(bfVar, bfVar.K(jDR) | z | bfVar.K(jBQ), new d5.b0((Object) sVar, jDR, jBQ, (Object) cgVar, (byte) 6)));
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: j77.cl
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i102 = i;
                    g62.c cVar2 = cVar;
                    j6.w wVar2 = wVar;
                    g12.s sVar2 = sVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            cm.J(sVar2, wVar2, cVar2, mVar2, h9.j.C2(i102 | 1));
                            break;
                        default:
                            cm.J(sVar2, wVar2, cVar2, mVar2, h9.j.C2(i102 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void K(e6.b1 b1Var, List list, p69.g gVar, p69.g gVar2, k9 k9Var, e4.cz czVar) {
        b1Var.F(list.size(), k9Var != null ? new i82.bk(k9Var, list, (byte) 25) : null, new j62.b1(list, (byte) 7), new i9.d(2039820996, new h71.d(list, gVar, gVar2, czVar, list, (byte) 1), true));
    }

    public static final void L(k76.f fVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-478889700);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, fVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            e4.m mVar2 = new e4.m(8.0f, true, new f62.bs((byte) 9));
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.dn.H(sVar, 1.0f), e4.b5.B(mVar2, j6.c.K1, bfVar, 6));
            String str = fVar.C;
            if (str == null) {
                bfVar.CD(1607734779);
                bfVar.Z(false);
            } else {
                bfVar.CD(1607734780);
                j93.b3 b3Var = j93.b4.B;
                n4.bs bsVar = j93.b4.D(bfVar).W.B.K;
                kt.C(str, n1.x.C(e4.q.B8(sVar, h12.c.F, 0.0f, 2), false, (p69.g) g51.r.C(bfVar, false, new k69.h((byte) 15))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
                bfVar.Z(false);
            }
            String str2 = fVar.D;
            if (str2 == null) {
                bfVar.CD(1608061240);
                bfVar.Z(false);
            } else {
                bfVar.CD(1608061241);
                j93.b3 b3Var2 = j93.b4.B;
                n4.bs bsVar2 = j93.b4.D(bfVar).W.B.N;
                kt.C(str2, e4.q.B8(sVar, h12.c.F, 0.0f, 2), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar2, bfVar, 0, 0, 131064);
                bfVar.Z(false);
            }
            if (fVar.F != null) {
                bfVar.CD(1608397436);
                g86.w.C(fVar.F, e4.q.B8(e4.dn.H(sVar, 1.0f), h12.c.B, 0.0f, 2), false, null, g86.bp.CH, null, null, null, null, 0, null, null, null, bVar, bfVar, 24576, (iG7 << 6) & 7168, 8172);
                bfVar.Z(false);
            } else {
                bfVar.CD(1608703344);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(fVar, bVar, i, (byte) 28);
        }
    }

    public static final String M() {
        String name = Thread.currentThread().getName();
        name.getClass();
        return name;
    }

    public static final float N(float f) {
        return f * 57.29578f;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105 A[Catch: all -> 0x011e, TryCatch #3 {all -> 0x011e, blocks: (B:72:0x00ff, B:74:0x0105, B:78:0x0119, B:81:0x0120), top: B:106:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0119 A[Catch: all -> 0x011e, TryCatch #3 {all -> 0x011e, blocks: (B:72:0x00ff, B:74:0x0105, B:78:0x0119, B:81:0x0120), top: B:106:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0120 A[Catch: all -> 0x011e, TRY_LEAVE, TryCatch #3 {all -> 0x011e, blocks: (B:72:0x00ff, B:74:0x0105, B:78:0x0119, B:81:0x0120), top: B:106:0x00ff }] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x0105, please report this as an issue */
    public static final void P(g72.b bVar, Context context, String str, p69.g gVar) {
        g72.h hVarB;
        Object lVar;
        String authority;
        Object lVar2;
        String str2;
        g72.q qVar;
        Object lVar3;
        Long l = bVar.CJ;
        if (l != null) {
            long jLongValue = l.longValue();
            Uri uriB = g72.l.B(bVar.CF, context);
            if (uriB == null) {
                hVarB = g72.f.CH;
            } else {
                try {
                    lVar = DocumentsContract.getDocumentId(uriB);
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                String str3 = (String) lVar;
                if (str3 == null || (authority = uriB.getAuthority()) == null) {
                    hVarB = g72.f.CH;
                } else {
                    int iHashCode = authority.hashCode();
                    if (iHashCode != 320699453) {
                        if (iHashCode == 596745902 && authority.equals("com.android.externalstorage.documents") && p79.b5.C5(str3, "primary:", false) && g72.l.J(p79.x.DF(str3, "primary:"))) {
                            try {
                                lVar3 = Boolean.valueOf(Environment.isExternalStorageEmulated());
                            } catch (Throwable th2) {
                                lVar3 = new p51.l(th2);
                            }
                            Boolean bool = Boolean.FALSE;
                            boolean z = lVar3 instanceof p51.l;
                            Object obj = lVar3;
                            if (z) {
                                obj = bool;
                            }
                            if (((Boolean) obj).booleanValue()) {
                                synchronized (bVar.CH) {
                                    try {
                                        qVar = bVar.CH;
                                        if (qVar.B) {
                                            hVarB = g72.f.CH;
                                        } else {
                                            if (qVar.D.get() > (!bVar.CK.get() ? 1 : 0)) {
                                                hVarB = g72.f.CH;
                                            } else {
                                                hVarB = bVar.B(context, uriB, jLongValue);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                        }
                        hVarB = g72.f.CH;
                    } else {
                        if (authority.equals("com.android.providers.downloads.documents")) {
                            int i = 0;
                            if (str3.length() > 0) {
                                while (true) {
                                    if (i < str3.length()) {
                                        char cCharAt = str3.charAt(i);
                                        if ('0' <= cCharAt && cCharAt < ':') {
                                            i++;
                                        } else if (p79.b5.C5(str3, "raw:", false)) {
                                            String strDF = p79.x.DF(str3, "raw:");
                                            try {
                                                String path = Environment.getExternalStorageDirectory().getPath();
                                                path.getClass();
                                                lVar2 = p79.x.FL(path, '/') + "/";
                                            } catch (Throwable th4) {
                                                lVar2 = new p51.l(th4);
                                            }
                                            if (lVar2 instanceof p51.l) {
                                                lVar2 = null;
                                            }
                                            str2 = (String) lVar2;
                                            if (str2 != null || !p79.b5.C5(str2, "/storage/emulated/", false) || str2.equals("/storage/emulated/") || !p79.b5.C5(strDF, str2, false) || !g72.l.J(p79.x.DF(strDF, str2))) {
                                            }
                                        }
                                    }
                                    synchronized (bVar.CH) {
                                        qVar = bVar.CH;
                                        if (qVar.B) {
                                            if (qVar.D.get() > (!bVar.CK.get() ? 1 : 0)) {
                                                hVarB = bVar.B(context, uriB, jLongValue);
                                            } else {
                                                hVarB = g72.f.CH;
                                            }
                                        } else {
                                            hVarB = g72.f.CH;
                                        }
                                    }
                                }
                            } else if (p79.b5.C5(str3, "raw:", false)) {
                                String strDF2 = p79.x.DF(str3, "raw:");
                                String path2 = Environment.getExternalStorageDirectory().getPath();
                                path2.getClass();
                                lVar2 = p79.x.FL(path2, '/') + "/";
                                if (lVar2 instanceof p51.l) {
                                    lVar2 = null;
                                }
                                str2 = (String) lVar2;
                                if (str2 != null) {
                                }
                            }
                        }
                        hVarB = g72.f.CH;
                    }
                }
            }
        } else {
            hVarB = g72.f.CH;
        }
        if (hVarB.equals(g72.c.CH) || hVarB.equals(g72.f.CH)) {
            return;
        }
        if (hVarB.equals(g72.g.CH)) {
            gVar.invoke(new SilentException(ss.N("Did not delete the document left by a failed ", str, ", because its provider reports no size or time, or its file has no size to read")));
        } else if (hVarB instanceof g72.d) {
            gVar.invoke(new SilentException(d98.fq.B5("Could not check or delete the document left by a failed ", str, " (", i3.b.B4(((g72.d) hVarB).CF), ")")));
        } else {
            o80.k.X();
        }
    }

    public static final Object Q(Context context, g72.b bVar, g12.j jVar, p69.b bVar2, String str, g51.f fVar) {
        Object objV = f07.l.V(jVar.C(), new v6((Object) bVar2, (Object) bVar, (Object) context, str, (byte) 25), fVar);
        return objV == p59.b.CF ? objV : p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a1  */
    public static final void R(k6.h hVar, long j, boolean z, g12.s sVar, long j30, long j60) {
        float f;
        float f22;
        long j68;
        float fD9 = hVar.D9(3.0f);
        float fD10 = hVar.D9(3.0f) + fD9;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (hVar.J() & 4294967295L));
        long j90 = j % 60;
        long j100 = j - j90;
        float f59 = (j90 * fD10) / 60.0f;
        int iG = (int) p72.c.G((Float.intBitsToFloat((int) (hVar.J() >> 32)) - fD9) / fD10);
        if (iG > 0) {
            float f83 = (iG * fD10) + fD9;
            float fC = d37.b5.C(f83, 2.0f, (int) (hVar.J() >> 32));
            float f100 = 3.0f * fD10;
            for (int i = 0; i < iG; i++) {
                float fB2 = z ? 0.0f : sVar.B2(j100 - (((long) i) * 60));
                if (!Float.isNaN(fB2)) {
                    float f101 = (i * fD10) + f59;
                    float f102 = f101 + fD9;
                    if (f101 < f100) {
                        f22 = f101 / f100;
                    } else {
                        f = 0.0f;
                        if (f102 > f83 - f100) {
                            f22 = (f83 - f102) / f100;
                        }
                        float fJ = p76.v.J(f, 0.0f, 1.0f);
                        float fSqrt = ((float) Math.sqrt(1.0f - (fJ * fJ))) * (((fIntBitsToFloat - fD9) * p76.v.J(fB2, 0.0f, 1.0f)) + fD9);
                        j68 = j60;
                        if (fB2 != 0.0f) {
                            j68 = j30;
                        }
                        float f103 = fD9 / 2.0f;
                        k6.h.BZ(hVar, j68, (((long) Float.floatToRawIntBits((f83 - f101) + fC)) << 32) | (((long) Float.floatToRawIntBits(d37.b5.C(fSqrt, 2.0f, (int) (hVar.J() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(fD9)) << 32) | (((long) Float.floatToRawIntBits(fSqrt)) & 4294967295L), (((long) Float.floatToRawIntBits(f103)) & 4294967295L) | (((long) Float.floatToRawIntBits(f103)) << 32), null, 0.0f, 240);
                    }
                    f = 1.0f - f22;
                    float fJ2 = p76.v.J(f, 0.0f, 1.0f);
                    float fSqrt2 = ((float) Math.sqrt(1.0f - (fJ2 * fJ2))) * (((fIntBitsToFloat - fD9) * p76.v.J(fB2, 0.0f, 1.0f)) + fD9);
                    j68 = j60;
                    if (fB2 != 0.0f) {
                        j68 = j30;
                    }
                    float f104 = fD9 / 2.0f;
                    k6.h.BZ(hVar, j68, (((long) Float.floatToRawIntBits((f83 - f101) + fC)) << 32) | (((long) Float.floatToRawIntBits(d37.b5.C(fSqrt2, 2.0f, (int) (hVar.J() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(fD9)) << 32) | (((long) Float.floatToRawIntBits(fSqrt2)) & 4294967295L), (((long) Float.floatToRawIntBits(f104)) & 4294967295L) | (((long) Float.floatToRawIntBits(f104)) << 32), null, 0.0f, 240);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    public static final j81.ch S(d09.ct ctVar, boolean z) {
        Map linkedHashMap;
        fr frVar;
        Object obj;
        if (ctVar.Z.isEmpty()) {
            return null;
        }
        if (!z || ctVar.B0 == null) {
            List list = ctVar.Z;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((d09.dp) obj2).B5) {
                    arrayList.add(obj2);
                }
            }
            int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
            if (iB7 < 16) {
                iB7 = 16;
            }
            linkedHashMap = new LinkedHashMap(iB7);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                d09.dp dpVar = (d09.dp) obj3;
                linkedHashMap.put(dpVar.B, dpVar.B7);
            }
        } else {
            linkedHashMap = p52.bb.CF;
        }
        List<d09.dp> list2 = ctVar.Z;
        ArrayList arrayList2 = new ArrayList();
        for (d09.dp dpVar2 : list2) {
            d09.bj bjVar = ctVar.X;
            lw lwVar = dpVar2.H;
            String str = (String) linkedHashMap.get(dpVar2.B);
            String str2 = (String) linkedHashMap.get(dpVar2.B);
            d09.dj djVarN = l60.f.N(dpVar2, ctVar.Z, ctVar.X);
            if (z) {
                djVarN = null;
            }
            p52.b9 b9Var = p52.b9.CF;
            g7 g7VarBP = BP(dpVar2, bjVar, lwVar, b9Var, b9Var, str, str2, null, djVarN);
            if (g7VarBP != null) {
                arrayList2.add(g7VarBP);
            }
        }
        if (ctVar.B0 != null && !arrayList2.isEmpty()) {
            List<d09.dp> list3 = ctVar.B0;
            arrayList2 = new ArrayList();
            for (d09.dp dpVar3 : list3) {
                lw lwVar2 = dpVar3.B2;
                g7 g7VarBP2 = null;
                if (lwVar2 != null) {
                    d09.bj bjVar2 = ctVar.X;
                    ArrayList arrayListW = l60.f.W(dpVar3);
                    ArrayList arrayListR = l60.f.R(dpVar3);
                    String str3 = (String) linkedHashMap.get(dpVar3.B);
                    String str4 = dpVar3.B7;
                    jb jbVar = dpVar3.B4;
                    d09.dj djVarN2 = l60.f.N(dpVar3, ctVar.B0, ctVar.X);
                    if (z) {
                        djVarN2 = null;
                    }
                    g7VarBP2 = BP(dpVar3, bjVar2, lwVar2, arrayListW, arrayListR, str3, str4, jbVar, djVarN2);
                }
                if (g7VarBP2 != null) {
                    arrayList2.add(g7VarBP2);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj4 = arrayList2.get(i24);
            i24++;
            Object objB38 = (g7) obj4;
            j81.fp fpVar = objB38 instanceof j81.fp ? (j81.fp) objB38 : null;
            if (fpVar != null && (frVar = fpVar.N) != null) {
                int size3 = arrayList2.size();
                int i39 = 0;
                do {
                    obj = null;
                    if (i39 >= size3) {
                        break;
                    }
                    obj = arrayList2.get(i39);
                    i39++;
                } while (!p70.q.H(((g7) obj).getKey(), frVar.B));
                g7 g7Var = (g7) obj;
                if (g7Var instanceof j81.fp) {
                    j81.fp fpVar2 = (j81.fp) g7Var;
                    if (fpVar2.L.isEmpty() && fpVar2.Q.isEmpty() && !fpVar2.R) {
                        objB38 = (j81.fp) objB38;
                    } else {
                        objB38 = j81.fp.B38((j81.fp) objB38, null, false, null, false, null, false, null, 523263);
                    }
                } else {
                    objB38 = j81.fp.B38((j81.fp) objB38, null, false, null, false, null, false, null, 523263);
                }
            }
            arrayList3.add(objB38);
        }
        return new j81.ch(arrayList3);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    public static final j81.ch T(vh vhVar) {
        List listDD;
        List list;
        List list2;
        g7 fvVar;
        if (!p70.q.H(vhVar.G.B, "apply_correction")) {
            return null;
        }
        q14.n nVar = (q14.n) vhVar.G.C.B.get("value");
        if (nVar != null && !(nVar instanceof q14.b4)) {
            return null;
        }
        List<d09.dp> list3 = vhVar.F.C;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list3, 10));
        for (d09.dp dpVar : list3) {
            if (dpVar.B5 || dpVar.Q || (list = dpVar.B3) == null || !list.isEmpty() || (list2 = dpVar.B6) == null || !list2.isEmpty()) {
                return null;
            }
            int iOrdinal = dpVar.D.ordinal();
            if (iOrdinal == 2) {
                String str = dpVar.B;
                String str2 = dpVar.C;
                boolean z = dpVar.Q;
                j78.bz bzVarD = dpVar.H.D();
                g1 g1VarB4 = B4(dpVar);
                fn fnVarB1 = B1(dpVar);
                String str3 = dpVar.BL;
                fvVar = new fv(str, str2, z, bzVarD, null, g1VarB4, null, fnVarB1, null, false, null, null, str3, null, 12096);
                if (dpVar.L && str3 == null) {
                    fvVar = null;
                }
            } else if (iOrdinal != 5) {
                lw lwVar = dpVar.H;
                p52.b9 b9Var = p52.b9.CF;
                g7 g7VarBP = BP(dpVar, null, lwVar, b9Var, b9Var, null, null, null, null);
                if (g7VarBP == null) {
                    fvVar = null;
                } else if (g7VarBP instanceof j81.fp) {
                    j81.fp fpVar = (j81.fp) g7VarBP;
                    List list4 = fpVar.F;
                    boolean z8 = false;
                    if (list4 == null || !list4.isEmpty()) {
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            if (p70.q.H(((fw) it.next()).B, fpVar.G)) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    if (dpVar.BG == d09.dr.CF) {
                        fvVar = j81.fp.B38(fpVar, null, false, null, false, null, false, dpVar.BH, 262143);
                        if (!z8 && fpVar.G.length() != 0) {
                            fvVar = null;
                        }
                    } else {
                        fvVar = j81.fp.B38(fpVar, null, false, null, false, null, dpVar.BB, null, 327679);
                        if (!z8) {
                            fvVar = null;
                        }
                    }
                } else if (g7VarBP instanceof g2) {
                    if (((g2) g7VarBP).H != null) {
                        g7VarBP = null;
                    }
                    fvVar = (fx) g7VarBP;
                } else {
                    fvVar = null;
                }
            } else {
                String str4 = dpVar.B;
                String str5 = dpVar.C;
                String strF = dpVar.H.F();
                if (strF == null) {
                    strF = "";
                }
                Integer num = dpVar.BJ;
                if (num == null || num.intValue() <= 0) {
                    num = null;
                }
                fvVar = new g5(str4, str5, strF, num, dpVar.BH, dpVar.BK);
            }
            if (fvVar == null) {
                return null;
            }
            arrayList.add(fvVar);
        }
        if (arrayList.isEmpty()) {
            listDD = p52.b2.DD(arrayList, new j81.cj((byte) 0));
            break;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                listDD = p52.b2.DD(arrayList, new j81.cj((byte) 0));
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            g7 g7Var = (g7) obj;
            if (!(g7Var instanceof g2)) {
                listDD = arrayList;
                if (!(g7Var instanceof j81.fp) || !((j81.fp) g7Var).V) {
                    break;
                }
            }
        }
        j81.ch chVar = new j81.ch(listDD);
        if (arrayList.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            if (hashSet.add(((g7) obj2).getKey())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() == arrayList.size()) {
            return chVar;
        }
        return null;
    }

    public static j81.ch V(d09.ct ctVar) {
        return S(ctVar, ctVar.JX);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    public static final String W(n2 n2Var, float f, k11.f fVar, final char c) {
        Double d;
        String strValueOf;
        String str;
        Double d42;
        p51.k kVar = null;
        if (fVar.ordinal() != 0) {
            n3 n3Var = n2Var.D;
            if (n3Var != null && (d42 = n3Var.B) != null) {
                kVar = new p51.k(Double.valueOf(d42.doubleValue()), n3Var.C);
            }
        } else {
            k09.n4 n4Var = n2Var.H;
            if (n4Var != null && (d = n4Var.B) != null) {
                kVar = new p51.k(Double.valueOf(d.doubleValue()), n4Var.C);
            }
        }
        if (kVar == null) {
            Double d80 = n2Var.B;
            kVar = null;
            if (d80 != null) {
                kVar = new p51.k(Double.valueOf(d80.doubleValue()), n2Var.G);
            }
        }
        if (kVar == null) {
            return null;
        }
        double dDoubleValue = ((Number) kVar.CF).doubleValue();
        String str2 = (String) kVar.CG;
        p69.g gVar = new p69.g() { // from class: k11.b7
            @Override // p69.g
            public final Object invoke(Object obj) {
                String strValueOf2;
                double dDoubleValue2 = ((Double) obj).doubleValue();
                if (Math.abs(dDoubleValue2) <= Double.MAX_VALUE) {
                    BigDecimal bigDecimalValueOf = BigDecimal.valueOf(dDoubleValue2);
                    BigDecimal bigDecimalRound = dDoubleValue2 < 10.0d ? bigDecimalValueOf.round(new MathContext(2, RoundingMode.HALF_UP)) : bigDecimalValueOf.setScale(1, RoundingMode.HALF_UP);
                    strValueOf2 = (bigDecimalRound.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalRound.stripTrailingZeros()).toPlainString();
                    strValueOf2.getClass();
                } else {
                    strValueOf2 = String.valueOf(dDoubleValue2);
                }
                return p79.b5.C2(strValueOf2, '.', c);
            }
        };
        Integer numB = n6.B(dDoubleValue, 0.01d);
        double d86 = f;
        Integer numB2 = n6.B((numB != null ? ((double) numB.intValue()) / 24.0d : dDoubleValue) * d86, 0.001d);
        if (numB2 == null) {
            str = (String) gVar.invoke(Double.valueOf(dDoubleValue * d86));
        } else {
            int iIntValue = numB2.intValue();
            if (1 <= iIntValue) {
                strValueOf = iIntValue >= 24 ? String.valueOf(numB2.intValue() / 24) : "";
            }
            str = strValueOf + p52.bk.B9(n6.B, Integer.valueOf(numB2.intValue() % 24));
        }
        if (str2 == null) {
            str2 = null;
        } else {
            int iHashCode = str2.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 97511428) {
                    if (iHashCode == 106662638 && str2.equals("piece")) {
                        str2 = null;
                    }
                } else if (str2.equals("fl_oz")) {
                    str2 = "fl oz";
                }
            } else if (str2.equals("")) {
                str2 = null;
            }
        }
        return p52.b2.C9(p52.t.C0(new String[]{str, str2}), " ", null, null, null, 62);
    }

    public static final String X(n2 n2Var, float f, k11.f fVar, char c) {
        String strW = W(n2Var, f, fVar, c);
        String str = n2Var.F;
        if (str == null || str.length() <= 0) {
            str = null;
        }
        return p52.b2.C9(p52.t.C0(new String[]{strW, str}), " ", null, null, null, 62);
    }

    public static final String Z(String str, List list, float f, k11.f fVar, char c) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((n2) obj).C != null) {
                arrayList.add(obj);
            }
        }
        int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = ((n2) obj2).C;
            str2.getClass();
            linkedHashMap.put(str2, obj2);
        }
        k11.b8 b8Var = new k11.b8(linkedHashMap, f, fVar, c);
        Map map = n6.B;
        int iD3 = p79.x.D3(str, '}', 0, 6) + 1;
        p70.b5 b5Var = new p70.b5();
        b5Var.CF = 2000;
        return k33.b1.B9(n6.C, p79.x.F8(str, iD3), new j96.bf(b8Var, b5Var, (byte) 14)).concat(p79.x.CH(str, iD3));
    }
}
