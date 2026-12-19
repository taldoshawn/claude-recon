package i00;

import android.net.http.X509TrustManagerExtensions;
import d54.v7;
import e4.dc;
import e4.dn;
import f04.ds;
import h0.kt;
import h14.g1;
import i05.ct;
import i05.dz;
import i05.f1;
import i05.f4;
import i05.fb;
import i54.cs;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import k56.mn;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b7 implements p69.j {
    public final /* synthetic */ byte CF;

    public /* synthetic */ b7(i38.c cVar) {
        this.CF = (byte) 6;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        h39.b0 b0Var = null;
        switch (b) {
            case 0:
                return Boolean.FALSE;
            case 1:
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    g98.j.D(g98.d.F.BQ, null, null, null, 0L, mVar, 48, 28);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 2:
                dz dzVar = (dz) obj2;
                v7 v7Var = dzVar.B;
                if (v7Var == null && (v7Var = dzVar.D) == null) {
                    b0Var = dzVar.F;
                } else {
                    f4 f4Var = (f4) p52.b2.CF((ArrayList) v7Var.CJ);
                    f1 f1VarC = f4Var != null ? f4Var.C() : (f1) v7Var.CN;
                    if (f1VarC != null) {
                        b0Var = new h39.b0((String) v7Var.CM, f1VarC);
                    }
                }
                if (b0Var == null) {
                    return null;
                }
                f1 f1Var = (f1) b0Var.CG;
                return p52.v.B((String) b0Var.CF, Boolean.valueOf(f1Var.B), Long.valueOf(f1Var.C), Boolean.valueOf(f1Var.D));
            case 3:
                Map map = (Map) obj2;
                ArrayList arrayList = null;
                if (!map.isEmpty()) {
                    arrayList = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        Boolean bool = (Boolean) entry.getValue();
                        bool.booleanValue();
                        arrayList.add(str);
                        arrayList.add(bool);
                    }
                }
                return arrayList;
            case 4:
                fb fbVar = ((i05.b5) obj2).J;
                if (fbVar == null) {
                    return null;
                }
                String str2 = fbVar.B;
                Long l = fbVar.C;
                Long l52 = fbVar.D;
                ct ctVar = fbVar.F;
                return p52.v.B(str2, l, l52, ctVar != null ? ctVar.name() : null, Boolean.valueOf(fbVar.G));
            case 5:
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    k51.b4.B(0, null, mVar2, 1);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 6:
                List list = (List) obj;
                String str3 = (String) obj2;
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (TrustManager trustManager : trustManagers) {
                    if (trustManager instanceof X509TrustManager) {
                        arrayList2.add(trustManager);
                    }
                }
                List<X509Certificate> listCheckServerTrusted = new X509TrustManagerExtensions((X509TrustManager) p52.b2.D7(arrayList2)).checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str3);
                listCheckServerTrusted.getClass();
                return listCheckServerTrusted;
            case 7:
                return d3.h.B5();
            case 8:
                h9.m mVar3 = (h9.m) obj;
                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 9:
                h9.m mVar4 = (h9.m) obj;
                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 10:
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    cs.D(g98.d.F.D5, mVar5, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 11:
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    cs.D(g98.d.F.C7, mVar6, 0);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 12:
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    cs.D(g98.d.F.DD, mVar7, 0);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 13:
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    h02.m.B(null, h02.s.CN, 0L, false, false, mVar8, 48, 29);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 14:
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    g98.j.D(g98.d.F.LR, null, null, g98.l.CH, 0L, mVar9, 3120, 20);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                h9.m mVar10 = (h9.m) obj;
                if (!g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    ds.G(g98.d.F.G3, null, mVar11, 0, 2);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    g86.r.C(n1.x.C(sVar, false, (p69.g) g51.r.C(mVar12, false, new i55.n((byte) 16))), 0, mVar12, 0);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1419e7, mVar13), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar13, 0, 0, 262142);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h9.m mVar14 = (h9.m) obj;
                if (!g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar14).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                h9.m mVar15 = (h9.m) obj;
                if (g51.d.J9(mVar15, ((Integer) obj2).intValue())) {
                    ds.G(g98.d.F.L4, null, mVar15, 0, 2);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return b2Var;
            case 21:
                h9.m mVar16 = (h9.m) obj;
                if (g51.d.J9(mVar16, ((Integer) obj2).intValue())) {
                    kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a70, mVar16), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, null, mVar16, 0, 384, 258046);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                h9.m mVar17 = (h9.m) obj;
                if (g51.d.J9(mVar17, ((Integer) obj2).intValue())) {
                    kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a72, mVar17), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar17, 0, 0, 262142);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h9.m mVar18 = (h9.m) obj;
                if (g51.d.J9(mVar18, ((Integer) obj2).intValue())) {
                    g98.d dVar = g98.d.F.DZ;
                    j93.b3 b3Var = j93.b4.B;
                    g98.j.D(dVar, null, e4.q.B6(sVar, 6.0f), g98.l.CJ, j93.b4.B(mVar18).B.BW(), mVar18, 3504, 0);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return b2Var;
            case 24:
                h9.m mVar19 = (h9.m) obj;
                if (g51.d.J9(mVar19, ((Integer) obj2).intValue())) {
                    g98.d dVar2 = g98.d.F.J9;
                    j93.b3 b3Var2 = j93.b4.B;
                    g98.j.D(dVar2, null, e4.q.B6(sVar, 6.0f), g98.l.CJ, j93.b4.B(mVar19).B.BW(), mVar19, 3504, 0);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return b2Var;
            case 25:
                h9.m mVar20 = (h9.m) obj;
                if (!g51.d.J9(mVar20, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var;
            case 26:
                h9.m mVar21 = (h9.m) obj;
                if (g51.d.J9(mVar21, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar21, sVar, dc.B(e4.q.B, j6.c.JZ, mVar21, 48));
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141afc, mVar21);
                    j93.b3 b3Var3 = j93.b4.B;
                    kt.C(strS, new e4.cj(1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar21).W.B.S, mVar21, 0, 0, 131068);
                    e4.q.F(dn.B2(sVar, 8.0f), mVar21);
                    f08.b.K(0, 7, 0L, mVar21, null);
                    ((h9.bf) mVar21).Z(true);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return b2Var;
            case 27:
                h9.m mVar22 = (h9.m) obj;
                if (g51.d.J9(mVar22, ((Integer) obj2).intValue())) {
                    ds.G(g98.d.F.Z, null, mVar22, 0, 2);
                } else {
                    ((h9.bf) mVar22).C4();
                }
                return b2Var;
            case 28:
                ((Integer) obj2).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj);
                bfVar.CD(310744475);
                boolean z = bfVar.Q(mn.B) != null;
                bfVar.Z(false);
                return Boolean.valueOf(z);
            default:
                h9.m mVar23 = (h9.m) obj;
                if (g51.d.J9(mVar23, ((Integer) obj2).intValue())) {
                    g1.B.B(0, 3072, 6, mVar23, null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141aaa, mVar23));
                } else {
                    ((h9.bf) mVar23).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ b7(byte b) {
        this.CF = b;
    }
}
