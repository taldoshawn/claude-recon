package i00;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import c70.nd;
import c70.v7;
import c70.v8;
import d54.ss;
import d98.fq;
import i02.cx;
import i02.cz;
import i02.d0;
import i02.d2;
import i02.d3;
import i02.d5;
import i02.dm;
import i02.dr;
import i02.g1;
import i02.hh;
import i02.hj;
import i02.hk;
import i02.hm;
import i02.hn;
import i05.dq;
import i05.dz;
import i50.d6;
import i50.d7;
import i50.d8;
import i50.fs;
import java.io.EOFException;
import java.net.HttpURLConnection;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.OkHttpClient;
import org.chromium.net.CronetEngine;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ v(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0405 A[PHI: r0
      0x0405: PHI (r0v69 java.lang.String) = (r0v68 java.lang.String), (r0v70 java.lang.String) binds: [B:127:0x0403, B:125:0x03fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x0474  */
    @Override // p69.b
    public final Object invoke() throws EOFException, SSLPeerUnverifiedException {
        ViewParent parent;
        boolean z;
        String strB;
        Object lVar;
        byte b = this.CF;
        Object obj = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                return new int[((c2[]) ((p51.h) ((b13.bj) obj).CJ).getValue()).length + 1];
            case 1:
                return new bd(((bg) obj).G);
            case 2:
                d3 d3Var = (d3) obj;
                Object czVar = null;
                if (d3Var != null) {
                    e62.f fVar = d3Var.X;
                    g1 g1Var = d3Var.H;
                    if (!d3Var.T && !((hm) fVar.W).equals(hh.CH)) {
                        d3Var.B.registerComponentCallbacks((d5) d3Var.S.getValue());
                        d3Var.T = true;
                    }
                    hm hmVar = (hm) fVar.W;
                    hk hkVar = hmVar instanceof hk ? (hk) hmVar : null;
                    Object obj2 = null;
                    if (hkVar != null) {
                        obj2 = hkVar.CF;
                        fVar.W = hj.CH;
                        hkVar.CG.J(null);
                        ((h95.b5) fVar.J).invoke(obj2);
                    }
                    d2 d2Var = (d2) obj2;
                    czVar = d2Var == null ? new cz(g1Var.C()) : d2Var.B.B3() ? new d0(d2Var) : new cx(d2Var, g1Var.C());
                    p90.b9.BF((p96.f) fVar.B, null, 0, new hn(fVar, b44), 3);
                    i02.bj.T(d2Var == null ? "take.miss" : "take.hit");
                }
                return czVar;
            case 3:
                ((h99.c) obj).invoke(Boolean.FALSE);
                return p51.b2.B;
            case 4:
                dm dmVar = (dm) obj;
                dmVar.CN = true;
                dr drVar = dmVar.CF.CG.F;
                if (drVar != null) {
                    i02.bh bhVar = drVar.B;
                    String str = drVar.C;
                    if (p70.q.H(bhVar.D(), str)) {
                        bhVar.H.setValue(null);
                    }
                    i02.bg bgVarC = bhVar.C();
                    if (p70.q.H(bgVarC != null ? bgVarC.B : null, str)) {
                        bhVar.C = true;
                    }
                }
                return p51.b2.B;
            case 5:
                return (String) ((h98.v) obj).invoke();
            case 6:
                ((i02.n) obj).K4.invoke();
                return p51.b2.B;
            case 7:
                i04.k kVar = (i04.k) obj;
                boolean zC = kVar.C(0);
                View view = kVar.CG;
                if (zC && (parent = view.getParent()) != null) {
                    parent.onDescendantInvalidated(view, view);
                }
                return p51.b2.B;
            case 8:
                return (dz) obj;
            case 9:
                i05.bx bxVar = (i05.bx) obj;
                if (Build.VERSION.SDK_INT >= 33) {
                    z = (bxVar != null ? bxVar.N() : null) != null;
                }
                return Boolean.valueOf(z);
            case 10:
                ((i05.c9) obj).F(false, true);
                return p51.b2.B;
            case 11:
                return Integer.valueOf(((dq) obj).C.N());
            case 12:
                q20.bn bnVarC = ((OkHttpClient) obj).C();
                bnVarC.D.clear();
                return new OkHttpClient(bnVarC);
            case 13:
                return ((i20.b4) obj).K;
            case 14:
                Object objInvoke = ((v) obj).invoke();
                if (objInvoke != null) {
                    return (CronetEngine) objInvoke;
                }
                p99.d.Q("Cronet-direct engine used before Cronet started");
                return null;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return ((i22.c4) obj).B();
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d94.w wVar = (d94.w) obj;
                wVar.CF = true;
                q20.l lVar2 = (q20.l) wVar.CJ;
                if (lVar2 != null) {
                    lVar2.cancel();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                q20.br brVar = (q20.br) obj;
                i22.n nVar = (i22.n) brVar.C(i22.n.class);
                if (nVar == null || (strB6 = nVar.C) == null) {
                    String strB6 = f93.h.B6(brVar);
                    strB = strB6 != null ? i25.d.B(strB6) : null;
                }
                return strB == null ? "/{undeclared}" : strB;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                i31.j jVar = (i31.j) obj;
                long jB = jVar.C.B();
                p51.k kVarB = jVar.B();
                v7 v7Var = null;
                if (kVarB != null) {
                    List<p51.k> list = (List) kVarB.CF;
                    X509Certificate x509Certificate = (X509Certificate) kVarB.CG;
                    int i = i31.d.CF;
                    g64.b bVar = new g64.b();
                    ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                    for (p51.k kVar2 : list) {
                        String str2 = (String) kVar2.CF;
                        X509Certificate x509Certificate2 = (X509Certificate) kVar2.CG;
                        arrayList.add(new p51.q(str2, x509Certificate2.getPublicKey(), i31.j.F(bVar, p70.q.H(x509Certificate2.getIssuerX500Principal(), x509Certificate.getSubjectX500Principal()) ? new X509Certificate[]{x509Certificate2, x509Certificate} : new X509Certificate[]{x509Certificate2})));
                    }
                    int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
                    if (iB7 < 16) {
                        iB7 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                    int size = arrayList.size();
                    int i24 = 0;
                    while (i24 < size) {
                        Object obj3 = arrayList.get(i24);
                        i24++;
                        p51.q qVar = (p51.q) obj3;
                        linkedHashMap.put((String) qVar.CF, ((i31.h) qVar.CH).B);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    int size2 = arrayList.size();
                    int i39 = 0;
                    while (i39 < size2) {
                        Object obj4 = arrayList.get(i39);
                        i39++;
                        p51.q qVar2 = (p51.q) obj4;
                        PublicKey publicKey = (PublicKey) qVar2.CG;
                        Object arrayList2 = linkedHashMap2.get(publicKey);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap2.put(publicKey, arrayList2);
                        }
                        ((List) arrayList2).add(((i31.h) qVar2.CH).B);
                    }
                    int i100 = 0;
                    if (!linkedHashMap2.isEmpty()) {
                        Iterator it = linkedHashMap2.entrySet().iterator();
                        while (it.hasNext()) {
                            if (((List) ((Map.Entry) it.next()).getValue()).contains(v8.REFUSED_BLOCKLIST)) {
                                i100++;
                            }
                        }
                    }
                    int i101 = 0;
                    if (!linkedHashMap2.isEmpty()) {
                        Iterator it2 = linkedHashMap2.entrySet().iterator();
                        while (it2.hasNext()) {
                            if (((List) ((Map.Entry) it2.next()).getValue()).contains(v8.ACCEPTED)) {
                                i101++;
                            }
                        }
                    }
                    v8 v8Var = (v8) p52.bk.B9(linkedHashMap, "dv_tls_g3b_by_aaa");
                    v8 v8Var2 = (v8) p52.bk.B9(linkedHashMap, "dv_tls_g3b_by_emsign");
                    v8 v8Var3 = (v8) p52.bk.B9(linkedHashMap, "dv_tls_g3c_by_aaa");
                    v8 v8Var4 = (v8) p52.bk.B9(linkedHashMap, "dv_tls_g3c_by_emsign");
                    v8 v8Var5 = (v8) p52.bk.B9(linkedHashMap, "ev_tls_g3b_by_aaa");
                    v8 v8Var6 = (v8) p52.bk.B9(linkedHashMap, "ev_tls_g3b_by_emsign");
                    v8 v8Var7 = (v8) p52.bk.B9(linkedHashMap, "ev_tls_g3c_by_aaa");
                    v8 v8Var8 = (v8) p52.bk.B9(linkedHashMap, "ev_tls_g3c_by_emsign");
                    v8 v8Var9 = (v8) p52.bk.B9(linkedHashMap, "ov_cs_g3b_by_aaa");
                    v8 v8Var10 = (v8) p52.bk.B9(linkedHashMap, "ov_cs_g3b_by_emsign");
                    v8 v8Var11 = (v8) p52.bk.B9(linkedHashMap, "ov_cs_g3c_by_aaa");
                    v8 v8Var12 = (v8) p52.bk.B9(linkedHashMap, "ov_cs_g3c_by_emsign");
                    v8 v8Var13 = (v8) p52.bk.B9(linkedHashMap, "ov_tls_g3b_by_aaa");
                    v8 v8Var14 = (v8) p52.bk.B9(linkedHashMap, "ov_tls_g3b_by_emsign");
                    v8 v8Var15 = (v8) p52.bk.B9(linkedHashMap, "ov_tls_g3c_by_aaa");
                    v8 v8Var16 = (v8) p52.bk.B9(linkedHashMap, "ov_tls_g3c_by_emsign");
                    boolean z8 = i100 == linkedHashMap2.size();
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayList.size();
                    int i102 = 0;
                    while (i102 < size3) {
                        Object obj5 = arrayList.get(i102);
                        i102++;
                        String str3 = ((i31.h) ((p51.q) obj5).CH).C;
                        if (str3 != null) {
                            arrayList3.add(str3);
                        }
                    }
                    String strC9 = p52.b2.C9(p52.b2.BS(arrayList3), "|", null, null, null, 62);
                    if (strC9.length() == 0) {
                        strC9 = null;
                    }
                    try {
                        lVar = bVar.B();
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    if (lVar instanceof p51.l) {
                        lVar = "unknown";
                    }
                    v7Var = new v7(v8Var, v8Var2, v8Var3, v8Var4, v8Var5, v8Var6, v8Var7, v8Var8, v8Var9, v8Var10, v8Var11, v8Var12, v8Var13, v8Var14, v8Var15, v8Var16, i100, i101, z8, strC9, (String) lVar, Build.VERSION.SDK_INT, g14.p.B, null, null);
                    long jB2 = jVar.C.B() - jB;
                    int size4 = linkedHashMap2.size();
                    String strC10 = p52.b2.C9(arrayList, ", ", null, null, new i13.cg((byte) 17), 30);
                    StringBuilder sb = new StringBuilder("TLS blocklist probe took ");
                    sb.append(jB2);
                    sb.append(" ms: ");
                    sb.append(i100);
                    fq.V(size4, i101, " of ", " keys blocklisted, ", sb);
                    String strP = ss.P(sb, " reachable; ", strC10);
                    g59.b1 b1Var = g59.b1.B;
                    g59.b2 b2Var = new g59.b2("took_ms", Long.valueOf(jB2));
                    g59.b2 b2Var2 = new g59.b2("keys_blocklisted", Integer.valueOf(i100));
                    g59.b2 b2Var3 = new g59.b2("keys", Integer.valueOf(linkedHashMap2.size()));
                    g59.b2 b2Var4 = new g59.b2("keys_reachable", Integer.valueOf(i101));
                    ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList, 10));
                    int size5 = arrayList.size();
                    int i103 = 0;
                    while (i103 < size5) {
                        Object obj6 = arrayList.get(i103);
                        i103++;
                        arrayList4.add(g04.b.B1(((i31.h) ((p51.q) obj6).CH).B));
                    }
                    g59.b1.C("TLS blocklist probe ran", new g59.b2[]{b2Var, b2Var2, b2Var3, b2Var4, g04.b.BC("verdicts", g04.b.B8(arrayList4))}, "Log");
                    g31.d dVar = g31.d.CG;
                    c48.m mVar = g31.l.B;
                    if (mVar != null && mVar.H(dVar)) {
                        mVar.J(dVar, "TlsBlocklistProbe", strP);
                    }
                    break;
                }
                return v7Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                l05.b bVar2 = (l05.b) ((l06.b) obj).CG.getValue();
                l39.b bVar3 = (l39.b) p52.b2.CF(bVar2.JX);
                g32.j jVar2 = bVar3 != null ? (g32.j) bVar3.B : null;
                l39.b bVar4 = (l39.b) p52.b2.CF(bVar2.JZ);
                return new p51.k(jVar2, bVar4 != null ? (g32.j) bVar4.B : null);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g36.p pVar = ((i38.c) obj).K4;
                if (pVar == null) {
                    return null;
                }
                if (!pVar.F) {
                    pVar = null;
                }
                if (pVar != null) {
                    return pVar.C;
                }
                return null;
            case 21:
                Certificate[] serverCertificates = ((HttpsURLConnection) ((HttpURLConnection) obj)).getServerCertificates();
                serverCertificates.getClass();
                return serverCertificates;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return ((i40.d) obj).C("stat");
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new i41.b(((i42.bd) ((f80.m) obj).CG).B, "sessions.s0", 3600000L, 300000L);
            case 24:
                i42.b0 b0Var = (i42.b0) obj;
                if (b0Var.J()) {
                    b0Var.B3(i42.l.DEVICE_NOW, b0Var.B.D.B9());
                }
                return p51.b2.B;
            case 25:
                ((i46.bp) obj).D(new nd((byte) 17));
                return p51.b2.B;
            case 26:
                i44.x xVar = (i44.x) obj;
                boolean z10 = true;
                if (!((Boolean) xVar.H.invoke()).booleanValue() && !k41.d.B(xVar.B.C)) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 27:
                return Long.valueOf(((i50.t) obj).C.B());
            case 28:
                i50.b0 b0Var2 = (i50.b0) obj;
                return b0Var2.N().N(b0Var2.C);
            default:
                d8 d8Var = (d8) ((i50.bd) ((i50.bj) obj).C.getValue()).H.getValue();
                if (d8Var instanceof i50.d5) {
                    List list2 = ((i50.d5) d8Var).B;
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        p52.b7.BB(arrayList5, i50.bf.B((fs) it3.next()));
                    }
                    return new i50.d5(arrayList5);
                }
                d6 d6Var = d6.CH;
                if (p70.q.H(d8Var, d6Var)) {
                    return d6Var;
                }
                d7 d7Var = d7.CH;
                if (p70.q.H(d8Var, d7Var)) {
                    return d7Var;
                }
                o80.k.X();
                return null;
        }
    }
}
