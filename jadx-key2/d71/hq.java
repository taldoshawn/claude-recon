package d71;

import android.webkit.PermissionRequest;
import android.webkit.WebResourceRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hq implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ hq(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x0450  */
    /* JADX WARN: Code duplicated, block: B:218:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:249:0x0659  */
    /* JADX WARN: Code duplicated, block: B:263:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:266:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:295:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:297:0x0702  */
    /* JADX WARN: Code duplicated, block: B:299:0x0705 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:300:0x0707  */
    /* JADX WARN: Code duplicated, block: B:301:0x070a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:302:0x070c  */
    /* JADX WARN: Code duplicated, block: B:303:0x070f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:304:0x0711  */
    /* JADX WARN: Code duplicated, block: B:305:0x0714  */
    /* JADX WARN: Code duplicated, block: B:307:0x0718  */
    /* JADX WARN: Code duplicated, block: B:308:0x071b  */
    /* JADX WARN: Code duplicated, block: B:309:0x071e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:310:0x0720  */
    /* JADX WARN: Code duplicated, block: B:311:0x0723 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x0725  */
    /* JADX WARN: Code duplicated, block: B:313:0x0728  */
    /* JADX WARN: Code duplicated, block: B:315:0x072c  */
    /* JADX WARN: Code duplicated, block: B:316:0x072f  */
    /* JADX WARN: Instruction removed from duplicated block: B:295:0x06f5, please report this as an issue */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean zContains;
        boolean z;
        d70.bs bsVar;
        d70.bt btVar;
        boolean z8;
        boolean z10;
        String str;
        int i;
        Object lVar;
        d70.bz bzVar;
        q14.n nVar;
        boolean z11;
        boolean z12;
        byte b = 0;
        byte b44 = 3;
        byte b56 = 0;
        switch (this.CF) {
            case 0:
                l88.cr crVar = (l88.cr) this.CG;
                d69.f7 f7Var = (d69.f7) this.CH;
                crVar.getClass();
                d68.dt dtVar = f7Var != null ? f7Var.B : null;
                if (!p70.q.H(dtVar, (d68.dt) crVar.CM)) {
                    crVar.CM = dtVar;
                    if (dtVar != null) {
                        ((d70.h) crVar.CJ).invoke(dtVar);
                    }
                }
                return new hv();
            case 1:
                jg jgVar = (jg) this.CG;
                Object obj2 = this.CH;
                jgVar.L.add(obj2);
                return new b61.x(jgVar, obj2, (byte) 24);
            case 2:
                return new b61.x((l0) this.CG, (d69.cx) this.CH, (byte) 25);
            case 3:
                k85.m mVar = (k85.m) this.CG;
                fc fcVar = new fc((d69.f0) this.CH, (byte) 1);
                mVar.H = fcVar;
                return new b61.x(mVar, fcVar, (byte) 27);
            case 4:
                d69.g1 g1Var = (d69.g1) this.CG;
                q qVar = (q) this.CH;
                WebResourceRequest webResourceRequest = (WebResourceRequest) obj;
                d69.gc gcVar = g1Var.L9;
                d70.bv bvVar = qVar.B4;
                qVar.B4 = null;
                if (bvVar != null) {
                    String string = webResourceRequest.getUrl().toString();
                    string.getClass();
                    Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                    if (requestHeaders == null) {
                        requestHeaders = p52.bb.CF;
                    }
                    j1 j1Var = new j1(0, qVar, null, "", "bc7f77a28be1", b, (byte) 7);
                    d54.q1 q1Var = bvVar.G;
                    c72.f fVar = bvVar.H;
                    List listDQ = p79.x.DQ(p79.x.DX(string, '?', string), new char[]{'&'}, 0, 6);
                    boolean z13 = bvVar.J;
                    if (z13) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : listDQ) {
                            String str2 = (String) obj3;
                            if (p79.x.F2(str2, '=', str2).equals("incard")) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.equals(p52.v.S("incard=plain"))) {
                            if (!listDQ.isEmpty()) {
                                Iterator it = listDQ.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        if (p79.x.F2(str3, '=', str3).equals("hold")) {
                                            zContains = false;
                                        }
                                    }
                                }
                            }
                            zContains = true;
                        } else {
                            zContains = false;
                        }
                    } else {
                        zContains = listDQ.contains("hold=1");
                    }
                    if (z13 && !zContains) {
                        Map mapSingletonMap = Collections.singletonMap("outcome", "plain_asked_for_a_hold");
                        mapSingletonMap.getClass();
                        fVar.B("artifact_viewer.page_ahead", mapSingletonMap);
                    }
                    if (p79.b5.C5(string, bvVar.C, false) && listDQ.contains("bk=initial") && zContains) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : listDQ) {
                            if (p79.b5.C5((String) obj4, "via=", false)) {
                                arrayList2.add(obj4);
                            }
                        }
                        if (arrayList2.equals(p52.v.S("via=preload"))) {
                            if (!listDQ.isEmpty()) {
                                Iterator it2 = listDQ.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        String str4 = (String) it2.next();
                                        if (p79.x.CG(p79.x.F2(str4, '=', str4), '%')) {
                                            z = false;
                                        }
                                    }
                                }
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                        String key = entry.getKey();
                        Set set = d70.f.C;
                        if (p79.b5.BX(key, "User-Agent") || p79.b5.BX(key, "Accept-Language") || p79.b5.C5(key, "X-Frame-", true)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (z && d70.f.B(requestHeaders, bvVar.F)) {
                        Collection<String> collectionValues = linkedHashMap.values();
                        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                            for (String str5 : collectionValues) {
                                for (int i24 = 0; i24 < str5.length(); i24++) {
                                    char cCharAt = str5.charAt(i24);
                                    if (' ' <= cCharAt && cCharAt < 127) {
                                    }
                                }
                            }
                            if (!((Boolean) q1Var.invoke()).booleanValue()) {
                                bsVar = new d70.bs();
                                bsVar.D(bvVar.B, d70.f.C(string, linkedHashMap, bvVar.D));
                                try {
                                    btVar = (d70.bt) bsVar.CF.get(p80.j.P(d70.bv.K), TimeUnit.MILLISECONDS);
                                } catch (TimeoutException unused) {
                                    bsVar.B();
                                    btVar = null;
                                }
                                z8 = false;
                                if (btVar != null && btVar.B == 200) {
                                    try {
                                        q14.w wVar = d70.bz.H;
                                        String strBQ = p79.b5.BQ(btVar.G);
                                        b64.q qVar2 = wVar.C;
                                        lVar = (d70.bz) wVar.B(g51.p.B(d70.bx.class), strBQ);
                                    } catch (Throwable th) {
                                        lVar = new p51.l(th);
                                    }
                                    if (lVar instanceof p51.l) {
                                        lVar = null;
                                    }
                                    bzVar = (d70.bz) lVar;
                                    if (bzVar != null) {
                                        boolean z14 = bzVar.B;
                                        if (z13 ? !(!z14 || !bzVar.D || !bzVar.F) : !(!z14 || !bzVar.C || bzVar.D || bzVar.F || ((nVar = bzVar.G) != null && !(nVar instanceof q14.b1)))) {
                                            z8 = true;
                                        }
                                    }
                                }
                                if (btVar != null && !z8 && (i = btVar.B) < 500 && !d70.bv.L.contains(Integer.valueOf(i)) && gcVar != null) {
                                    gcVar.G.R(null, Boolean.TRUE);
                                }
                                if (z8) {
                                    z10 = ((Boolean) j1Var.invoke()).booleanValue();
                                }
                                if (z13) {
                                    if (z10) {
                                        str = "plain_served";
                                    } else if (z8) {
                                        str = "plain_cache_on";
                                    } else if (btVar == null) {
                                        str = "plain_no_answer";
                                    } else if (btVar.B == 200) {
                                        str = "plain_wrong_kind";
                                    } else {
                                        str = "plain_refused";
                                    }
                                } else if (z8) {
                                    str = "held";
                                } else if (btVar == null) {
                                    str = "no_answer";
                                } else if (btVar.B == 200) {
                                    str = "not_held";
                                } else {
                                    str = "refused";
                                }
                                Map mapSingletonMap2 = Collections.singletonMap("outcome", str);
                                mapSingletonMap2.getClass();
                                fVar.B("artifact_viewer.page_ahead", mapSingletonMap2);
                                if (btVar == null && z10 && !((Boolean) q1Var.invoke()).booleanValue()) {
                                    return btVar;
                                }
                            }
                            break;
                        } else if (!((Boolean) q1Var.invoke()).booleanValue()) {
                            bsVar = new d70.bs();
                            bsVar.D(bvVar.B, d70.f.C(string, linkedHashMap, bvVar.D));
                            btVar = (d70.bt) bsVar.CF.get(p80.j.P(d70.bv.K), TimeUnit.MILLISECONDS);
                            z8 = false;
                            if (btVar != null) {
                                q14.w wVar2 = d70.bz.H;
                                String strBQ2 = p79.b5.BQ(btVar.G);
                                b64.q qVar3 = wVar2.C;
                                lVar = (d70.bz) wVar2.B(g51.p.B(d70.bx.class), strBQ2);
                                if (lVar instanceof p51.l) {
                                    lVar = null;
                                }
                                bzVar = (d70.bz) lVar;
                                if (bzVar != null) {
                                    boolean z15 = bzVar.B;
                                    if (z13) {
                                    }
                                }
                            }
                            if (btVar != null) {
                                gcVar.G.R(null, Boolean.TRUE);
                            }
                            if (z8) {
                                if (((Boolean) j1Var.invoke()).booleanValue()) {
                                }
                            }
                            if (z13) {
                                if (z10) {
                                    str = "plain_served";
                                } else if (z8) {
                                    str = "plain_cache_on";
                                } else if (btVar == null) {
                                    str = "plain_no_answer";
                                } else if (btVar.B == 200) {
                                    str = "plain_wrong_kind";
                                } else {
                                    str = "plain_refused";
                                }
                            } else if (z8) {
                                str = "held";
                            } else if (btVar == null) {
                                str = "no_answer";
                            } else if (btVar.B == 200) {
                                str = "not_held";
                            } else {
                                str = "refused";
                            }
                            Map mapSingletonMap3 = Collections.singletonMap("outcome", str);
                            mapSingletonMap3.getClass();
                            fVar.B("artifact_viewer.page_ahead", mapSingletonMap3);
                            if (btVar == null) {
                            }
                        }
                    }
                }
                return null;
            case 5:
                d69.g1 g1Var2 = (d69.g1) this.CG;
                k84.b9 b9Var = (k84.b9) this.CH;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                if (g1Var2.K3.getValue() == b9Var) {
                    g1Var2.MN.setValue(bool);
                }
                return p51.b2.B;
            case 6:
                d69.g1 g1Var3 = (d69.g1) this.CG;
                b19.f fVar2 = (b19.f) this.CH;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                g1Var3.MS.setValue(Boolean.TRUE);
                if (fVar2.CF) {
                    fVar2.CG = zBooleanValue;
                }
                return p51.b2.B;
            case 7:
                h14.fw fwVar = (h14.fw) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                if (((int) (((o6.q) obj).B & 4294967295L)) > 0) {
                    z11 = o6.h.D(fwVar.C, 0.0f) > 0;
                }
                c6Var.setValue(Boolean.valueOf(z11));
                return p51.b2.B;
            case 8:
                return new b61.x((d68.hb) this.CG, (d68.l1) this.CH, (byte) 29);
            case 9:
                p69.g gVar = (p69.g) this.CG;
                d68.hb hbVar = (d68.hb) this.CH;
                c70.hm hmVar = (c70.hm) obj;
                gVar.invoke(hbVar.K1.B.B39());
                b63.q qVar4 = hbVar.K5;
                if (qVar4 != null) {
                    qVar4.N(3, hmVar);
                }
                return p51.b2.B;
            case 10:
                k6.h hVar = (k6.h) obj;
                k6.h.DJ(hVar, ((k3.b1) ((h9.dq) this.CH).getValue()).B, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar.J() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hVar.J() & 4294967295L)) + ((e4.f2) this.CG).B(hVar))) & 4294967295L), 0.0f, null, null, 0, 122);
                return p51.b2.B;
            case 11:
                n6 n6Var = (n6) this.CG;
                m4.dt dtVar2 = (m4.dt) this.CH;
                d69.g1 g1Var4 = n6Var.D.B;
                g1Var4.M8.setValue(dtVar2);
                return new n4(g1Var4, dtVar2, b);
            case 12:
                m1.d2 d2Var = (m1.d2) this.CG;
                pp ppVar = (pp) this.CH;
                m1.d1 d1Var = (m1.d1) obj;
                m1.bh bhVarD = d1Var.D();
                if (bhVarD != null) {
                    int iD = p72.c.D(Float.intBitsToFloat((int) (m1.x.W(bhVarD) & 4294967295L)));
                    if (iD < 0) {
                        iD = 0;
                    }
                    ppVar.K4.P(iD);
                }
                d1Var.K(d2Var, 0, 0, 0.0f);
                return p51.b2.B;
            case 13:
                PermissionRequest permissionRequest = (PermissionRequest) this.CG;
                String[] strArr = (String[]) this.CH;
                if (((Boolean) obj).booleanValue()) {
                    permissionRequest.grant(strArr);
                } else {
                    permissionRequest.deny();
                }
                return p51.b2.B;
            case 14:
                k6.h.DJ((k6.h) obj, ((k3.b1) ((mz) this.CG).C.invoke()).B, 0L, 0L, ((Number) ((h9.dq) this.CH).getValue()).floatValue(), null, null, 0, 118);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                k68.bb bbVar = (k68.bb) this.CG;
                h9.dq dqVar = (h9.dq) this.CH;
                k3.bx bxVar = (k3.bx) obj;
                float fB = d3.bb.D.B(1.0f - Math.abs((((((Number) bbVar.B.invoke()).floatValue() * 3.0f) % 1.0f) * 2.0f) - 1.0f));
                bxVar.X(m90.jk.C4(1.0f, 1.04f, (dqVar != null ? ((Number) dqVar.getValue()).floatValue() : 1.0f) * fB));
                bxVar.Z(bxVar.CG);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                e6.b1.D((e6.b1) obj, null, null, new i9.d(1753476235, new d47.d6((d72.m1) this.CG, (j6.w) this.CH, (byte) 17), true), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                d72.mc mcVar = (d72.mc) this.CG;
                d72.np npVar = (d72.np) this.CH;
                d72.c0 c0Var = (d72.c0) obj;
                d72.q8 q8Var = c0Var.B;
                byte b78 = -1;
                if (q8Var != null) {
                    b78 = 0;
                    if (!(q8Var instanceof d72.q4)) {
                        b78 = 1;
                        if (!(q8Var instanceof d72.q5)) {
                            b78 = -2;
                            if (q8Var instanceof d72.q7) {
                                b78 = 2;
                            }
                        }
                    }
                }
                if (b78 == -1) {
                    o80.k.X();
                    return null;
                }
                if (b78 == 0) {
                    String str6 = ((d72.q4) q8Var).B;
                    d72.nd ndVar = c0Var.F;
                    j4.b1 b1Var = mcVar.B1;
                    k32.c2 c2VarB = k32.c2.B(str6);
                    long j = mcVar.B6 + 1;
                    mcVar.B6 = j;
                    b1Var.put(c2VarB, new d72.m5(j, ndVar));
                    d72.nd ndVar2 = c0Var.D;
                    String str7 = ndVar2 != null ? ndVar2.B : null;
                    int i39 = 3;
                    if (c0Var.F.B != null) {
                        i39 = 2;
                        if (str7 != null) {
                            i39 = 4;
                        }
                    }
                    npVar.C(new c70.c(i39, (byte) 4));
                } else if (b78 == 1) {
                    d72.nd ndVar3 = c0Var.D;
                    String str8 = ndVar3 != null ? ndVar3.B : null;
                    int i100 = 3;
                    if (c0Var.F.B != null) {
                        i100 = 2;
                        if (str8 != null) {
                            i100 = 4;
                        }
                    }
                    npVar.C(new c70.c(i100, (byte) 5));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d72.jg jgVar2 = (d72.jg) this.CG;
                d72.bg bgVar = (d72.bg) this.CH;
                d72.g8 g8Var = (d72.g8) obj;
                if (g8Var.KC) {
                    jgVar2.N7.setValue(g8Var);
                } else {
                    p90.b9.BF(jgVar2.CF, null, 0, new d72.hx(bgVar, g8Var, jgVar2, jgVar2.N9), 3);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                d72.jg jgVar3 = (d72.jg) this.CG;
                p69.g gVar2 = (p69.g) this.CH;
                c79.w wVar3 = (c79.w) obj;
                jgVar3.M0.B(wVar3);
                gVar2.invoke(wVar3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((d72.jg) this.CG).QQ((d72.g8) obj, (d72.dn) this.CH, false);
                return p51.b2.B;
            case 21:
                p69.k kVar = (p69.k) this.CG;
                p69.g gVar3 = (p69.g) this.CH;
                d72.nc ncVar = (d72.nc) obj;
                c70.c8 c8Var = c70.c8.MESSAGE_BOX;
                if (ncVar instanceof d72.nb) {
                    d72.nb nbVar = (d72.nb) ncVar;
                    d72.r4 r4VarB38 = nbVar.B.B38(c8Var);
                    d72.r8 r8Var = nbVar.B;
                    kVar.invoke(r4VarB38, r8Var.K3 != null ? c70.c7.WIDGET : r8Var.JX.CF, c8Var);
                } else {
                    d72.n9 n9Var = (d72.n9) ncVar;
                    c79.c9.j jVarB38 = n9Var.B38();
                    c79.c9 c9Var = n9Var.B;
                    if (jVarB38 == null) {
                        gVar3.invoke(c9Var);
                    } else {
                        kVar.invoke(new d72.r4(null, null, c9Var.B, null, g98.d.F.D5, null, R.string._0_resource_name_obfuscated_res_0x7f140212, R.string._0_resource_name_obfuscated_res_0x7f140218, null, new d72.fg((byte) 20), n9Var.B38(), n9Var.B.G), c70.c7.OTHER, c8Var);
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                h74.c cVar = (h74.c) this.CG;
                l3.b bVar = (l3.b) this.CH;
                if (cVar.L((String) obj)) {
                    bVar.B(0);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d72.jg jgVar4 = (d72.jg) this.CG;
                h9.cj cjVar = jgVar4.LD;
                d72.g8 g8Var2 = (d72.g8) this.CH;
                String str9 = (String) obj;
                h74.c cVar2 = jgVar4.L7;
                jgVar4.N5.setValue(null);
                d72.mc mcVar2 = jgVar4.CH;
                String str10 = g8Var2.JZ;
                j4.b1 b1Var2 = mcVar2.Z;
                if (!(b1Var2.get(k32.c2.B(str10)) instanceof d72.m6)) {
                    d72.m7 m7Var = (d72.m7) d55.fc.H(str10, b1Var2);
                    b1Var2.put(new k32.c2(str10), new d72.m6(str9));
                    p90.b9.BF(mcVar2.B, null, 0, new d40.l((Object) mcVar2, (Object) str10, (Object) str9, (Object) m7Var, (byte) 19), 3);
                }
                if (((Boolean) cjVar.getValue()).booleanValue()) {
                    cjVar.setValue(Boolean.FALSE);
                    cVar2.B(c70.r9.RENAME, 1);
                    cVar2.F();
                }
                return p51.b2.B;
            case 24:
                d72.cz czVar = (d72.cz) this.CG;
                d72.jg jgVar5 = (d72.jg) this.CH;
                d72.d5 d5Var = (d72.d5) obj;
                String str11 = d5Var.JX;
                d37.jr jrVar = new d37.jr(1, jgVar5, "4d8235120b24", 0, (byte) 5);
                p53.d dVarP = p52.v.P();
                if (czVar.C.R(d5Var)) {
                    z12 = czVar.F.invoke(new k32.w(str11)) != null;
                }
                d72.cn cnVar = czVar.C;
                if (z12) {
                    Boolean bool2 = d5Var.K6;
                    if (bool2 != null) {
                        boolean zBooleanValue2 = bool2.booleanValue();
                        int i101 = R.string._0_resource_name_obfuscated_res_0x7f140cde;
                        if (zBooleanValue2) {
                            i101 = R.string._0_resource_name_obfuscated_res_0x7f140d1b;
                        }
                        g98.c cVar3 = g98.d.F;
                        dVarP.add(new d72.nj(i101, zBooleanValue2 ? cVar3.HP : cVar3.HM, !cnVar.B().contains(new k32.w(str11)), null, null, new d38.x((Object) czVar, (Object) d5Var, zBooleanValue2, (byte) 13), 56));
                    }
                    dVarP.addAll(d72.kx.W(czVar, d5Var, jrVar));
                    dVarP.add(new d72.nj(R.string._0_resource_name_obfuscated_res_0x7f1412ba, g98.d.F.KV, !cnVar.C().contains(new k32.w(str11)), null, null, new d72.k7(czVar, d5Var, b56), 48));
                }
                return p52.v.J(dVarP);
            case 25:
                return new n4((d72.jg) this.CG, (d72.hb) this.CH, b44);
            case 26:
                d72.l0 l0Var = (d72.l0) this.CG;
                p69.g gVar4 = (p69.g) this.CH;
                d72.kz kzVar = (d72.kz) obj;
                if (kzVar != null && kzVar != l0Var.JX) {
                    gVar4.invoke(kzVar);
                }
                return p51.b2.B;
            case 27:
                ((d72.mc) this.CG).H.invoke(new k32.c2((String) this.CH));
                return p51.b2.B;
            case 28:
                return new n4(this.CG, this.CH, (byte) 4);
            default:
                d72.pd pdVar = (d72.pd) this.CG;
                String str12 = (String) this.CH;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                pdVar.C.setValue(null);
                if (zBooleanValue3) {
                    d72.g8 g8VarRF = pdVar.B.RF(str12);
                    pdVar.F.setValue(g8VarRF != null ? g8VarRF.KV : null);
                }
                return p51.b2.B;
        }
    }
}
