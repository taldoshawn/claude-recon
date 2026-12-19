package e4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.verify.domain.DomainVerificationManager;
import android.content.pm.verify.domain.DomainVerificationUserState;
import android.os.Build;
import c61.cc0;
import c61.ch6;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import com.anthropic.claude.mainactivity.MainActivity;
import d2.fn;
import d54.ss;
import d68.l2;
import d98.cg8;
import d98.nv;
import e81.kn;
import e92.hb;
import h0.jh;
import h75.fl;
import h75.j2;
import h75.jd;
import h75.m3;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import k32.fm;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f7 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ f7(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0266 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0268 A[LOOP:4: B:99:0x0237->B:112:0x0268, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x02e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x02e3 A[Catch: all -> 0x02d7, LOOP:6: B:128:0x02a9->B:145:0x02e3, LOOP_END, TryCatch #0 {all -> 0x02d7, blocks: (B:122:0x0283, B:124:0x0294, B:126:0x029a, B:128:0x02a9, B:130:0x02b4, B:132:0x02be, B:134:0x02c4, B:136:0x02cd, B:141:0x02d9, B:142:0x02dc, B:145:0x02e3, B:154:0x0306, B:146:0x02e5, B:147:0x02eb, B:149:0x02f1, B:151:0x02f9, B:153:0x0302), top: B:306:0x0283 }] */
    /* JADX WARN: Code duplicated, block: B:326:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v217, types: [java.lang.Object[], java.util.Set[]] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Class, p58.f] */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v46 */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) throws IOException {
        cc0 cc0VarN;
        Object value;
        p90.q qVarB9;
        p92.b2 b2Var;
        boolean z;
        Object objCZ;
        ?? r6 = 0;
        ArrayList arrayList = null;
        int i = 0;
        int i24 = 0;
        switch (this.CF) {
            case 0:
                return new o6.m(((long) ((j6.f) this.CG).B(0, (int) (((o6.q) obj).B & 4294967295L))) & 4294967295L);
            case 1:
                return new o6.m(((j6.g) this.CG).B(0L, ((o6.q) obj).B, (o6.r) obj2));
            case 2:
                e48.c1 c1Var = (e48.c1) this.CG;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                j4.b1 b1Var = c1Var.Z;
                e48.bg bgVar = c1Var.B9;
                d08.bg bgVar2 = (d08.bg) b1Var.get(fm.B(((d08.bg) obj).WC()));
                if (bgVar2 != null) {
                    bgVar.C(bgVar2, zBooleanValue);
                    cg8 cg8Var = (cg8) c1Var.W.get(fm.B(bgVar2.WC()));
                    if (cg8Var != null && cg8Var.B39()) {
                        bgVar.N.F(bgVar2);
                    }
                    c1Var.K(bgVar2, true);
                }
                return p51.b2.B;
            case 3:
                com.anthropic.claude.chat.bottomsheet.bp.K((l08.j) this.CG, new ChatScreenModalBottomSheetDestination.ViewCode((String) obj, (String) obj2));
                return p51.b2.B;
            case 4:
                hb hbVar = (hb) this.CG;
                l2 l2Var = (l2) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                String strC = l2Var.C();
                String strM = l2Var.M();
                boolean zG = l2Var.G();
                LinkedHashMap linkedHashMap = hbVar.S;
                String strW = hbVar.W();
                if (strW == null) {
                    strW = hbVar.L();
                }
                if (strW != null ? k32.c2.C(strW, strC) : false) {
                    if (zG) {
                        hbVar.BC(hbVar.B9());
                    }
                    String strW2 = hbVar.W();
                    k32.c2 c2VarB = strW2 != null ? k32.c2.B(strW2) : null;
                    if (!zG) {
                        c2VarB = null;
                    }
                    hbVar.BB(c2VarB != null ? c2VarB.D() : null);
                    hbVar.BH(null);
                }
                hbVar.BW.put(k32.c2.B(strC), hbVar.Q.invoke());
                hbVar.C0.remove(k32.c2.B(strC));
                if (zBooleanValue2 && (strM.equals("named") || strM.equals("in_sight"))) {
                    hbVar.V.add(k32.c2.B(strC));
                }
                if (zBooleanValue2 && strM.equals("in_sight")) {
                    k32.c2 c2VarB2 = k32.c2.B(strC);
                    Integer num = (Integer) linkedHashMap.get(k32.c2.B(strC));
                    linkedHashMap.put(c2VarB2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
                return p51.b2.B;
            case 5:
                kn knVar = (kn) this.CG;
                c84.m mVar = (c84.m) obj2;
                boolean z8 = false;
                if (((c84.m) obj).D.compareTo(mVar.D) < 0 && !p70.q.H(ss.B6(mVar.B, (Map) knVar.H.B.get()), mVar.D)) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 6:
                e96.bq bqVar = (e96.bq) this.CG;
                h9.m mVar2 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar2;
                if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    g82.bz bzVar = bqVar.F;
                    boolean zBooleanValue3 = ((Boolean) bqVar.G.getValue()).booleanValue();
                    boolean zL = bfVar.L(bqVar);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == h9.l.B) {
                        objBV = new e92.bb(0, bqVar, r6, "", "5452a5969cb7", i24, (byte) 3);
                        bfVar.CQ(objBV);
                    }
                    g82.c4.B(bzVar, zBooleanValue3, null, null, (p69.b) ((p70.m) objBV), bfVar, 8, 12);
                } else {
                    bfVar.C4();
                }
                return p51.b2.B;
            case 7:
                p90.b9.BF((p90.b8) this.CG, null, 4, new b79.r((f4.cq) obj2, (g5.b7) obj, r6, (byte) 5), 1);
                return p51.b2.B;
            case 8:
                f62.dm dmVar = (f62.dm) this.CG;
                ch6 ch6Var = (ch6) obj;
                Throwable th = (Throwable) obj2;
                c61.h hVar = ch6Var.CK;
                if (hVar != null && (cc0VarN = hVar.N()) != null) {
                    long jF = cc0VarN.F();
                    p93.d1 d1Var = dmVar.MT;
                    do {
                        value = d1Var.getValue();
                    } while (!d1Var.P(value, p52.bs.B5((Set) value, Long.valueOf(jF))));
                }
                dmVar.LH.C(new d5.b2((Object) dmVar, (Object) ch6Var, ((Number) ((nv) dmVar.CN.CG).invoke()).longValue(), (Object) th, (byte) 5));
                return p51.b2.B;
            case 9:
                ((g78.z) this.CG).write((byte[]) obj, 0, ((Integer) obj2).intValue());
                return p51.b2.B;
            case 10:
                g82.p pVar = (g82.p) this.CG;
                h9.m mVar3 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar3;
                if (bfVar2.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    pVar.WP(bfVar2, 0);
                } else {
                    bfVar2.C4();
                }
                return p51.b2.B;
            case 11:
                g82.b6 b6Var = (g82.b6) this.CG;
                h9.m mVar4 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar4;
                if (bfVar3.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    g51.h.B(bfVar3, k67.d3.B(g82.d4.H(j6.s.CF, 2.0f), bfVar3), z.D(j6.c.CF, false));
                    p69.j jVar = b6Var != null ? b6Var.F : null;
                    if (jVar == null) {
                        bfVar3.CD(664864774);
                    } else {
                        fn.R(bfVar3, 298541915, 0, jVar, bfVar3);
                    }
                    bfVar3.Z(false);
                    bfVar3.Z(true);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            case 12:
                g82.l lVar = (g82.l) this.CG;
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    g82.q.B(lVar.JX, mVar5, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 13:
                ((m3.cf) this.CG).B = (p69.b) obj2;
                return p51.b2.B;
            case 14:
                jh jhVar = (jh) this.CG;
                h9.m mVar6 = (h9.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                h9.bf bfVar4 = (h9.bf) mVar6;
                if (bfVar4.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    h16.n.B(jhVar, null, null, null, null, false, bfVar4, 6, 62);
                } else {
                    bfVar4.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                m3 m3Var = (m3) this.CG;
                j2 j2VarC2 = (j2) obj;
                if (((jd) obj2).F()) {
                    j2VarC2 = h01.bz.C2(j2VarC2, true);
                }
                g21.t tVar = m3Var.K0.B;
                fl.C.getClass();
                if (g21.p.C(tVar, fl.B8())) {
                    return j2VarC2;
                }
                return null;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h9.bw bwVar = (h9.bw) this.CG;
                h9.m mVar7 = (h9.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                h9.bf bfVar5 = (h9.bf) mVar7;
                if (bfVar5.C1((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    bfVar5.BJ(bwVar, bfVar5.S(), null, false);
                } else {
                    bfVar5.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.d5 d5Var = (h9.d5) this.CG;
                Set set = (Set) obj;
                synchronized (d5Var.F) {
                    try {
                        qVarB9 = null;
                        if (((h9.d0) d5Var.B2.getValue()).compareTo(h9.d0.CK) >= 0) {
                            d0.bv bvVar = d5Var.L;
                            if (set instanceof i0.g) {
                                d0.bv bvVar2 = ((i0.g) set).CF;
                                Object[] objArr = bvVar2.C;
                                long[] jArr = bvVar2.B;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    while (true) {
                                        long j = jArr[r6];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i39 = 8 - ((~(r6 - length)) >>> 31);
                                            for (int i100 = 0; i100 < i39; i100++) {
                                                if ((j & 255) < 128) {
                                                    Object obj3 = objArr[(r6 << 3) + i100];
                                                    if (!(obj3 instanceof j4.bf) || ((j4.bf) obj3).K(1)) {
                                                        bvVar.B(obj3);
                                                    }
                                                }
                                                j >>= 8;
                                            }
                                            if (i39 == 8) {
                                                if (r6 != length) {
                                                    r6++;
                                                }
                                            }
                                        } else if (r6 != length) {
                                            r6++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof j4.bf) || ((j4.bf) obj4).K(1)) {
                                        bvVar.B(obj4);
                                    }
                                }
                            }
                            qVarB9 = d5Var.B9();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (qVarB9 != null) {
                    ((p90.s) qVarB9).resumeWith(p51.b2.B);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h9.dc dcVar = (h9.dc) this.CG;
                Set set2 = (Set) obj;
                synchronized (dcVar.C) {
                    try {
                        d0.bv bvVar3 = dcVar.G;
                        b2Var = null;
                        if (bvVar3 != null) {
                            Object[] objArr2 = bvVar3.C;
                            long[] jArr2 = bvVar3.B;
                            int length2 = jArr2.length - 2;
                            int i101 = 0;
                            if (length2 >= 0) {
                                while (true) {
                                    long j30 = jArr2[i101];
                                    if ((((~j30) << 7) & j30 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i102 = 8 - ((~(i101 - length2)) >>> 31);
                                        int i103 = 0;
                                        while (true) {
                                            if (i103 < i102) {
                                                if ((j30 & 255) >= 128 || !set2.contains(objArr2[(i101 << 3) + i103])) {
                                                    j30 >>= 8;
                                                    i103++;
                                                } else {
                                                    b2Var = dcVar.J;
                                                }
                                            } else if (i102 == 8) {
                                                if (i101 != length2) {
                                                    i101++;
                                                }
                                            }
                                        }
                                    } else if (i101 != length2) {
                                        i101++;
                                    }
                                }
                            }
                        } else if (p52.b2.BQ(set2, dcVar.D)) {
                            b2Var = dcVar.J;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (b2Var != null) {
                    b2Var.G(p51.b2.B);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((l98.b) this.CG).invoke(obj);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                MainActivity mainActivity = (MainActivity) this.CG;
                int i104 = MainActivity.LM;
                return b4.b.B4(mainActivity, mainActivity.B4(), new h85.bw((Object) mainActivity, obj, obj2, (byte) 12));
            case 21:
                p70.b7 b7Var = (p70.b7) this.CG;
                String str = (String) obj;
                String str2 = (String) obj2;
                i22.bk bkVar = (i22.bk) b7Var.CF;
                String[] strArr = bkVar.D;
                ArrayList arrayList2 = new ArrayList();
                int length3 = strArr.length;
                int i105 = 0;
                while (i < length3) {
                    String str3 = strArr[i];
                    int i106 = i105 + 1;
                    if (!strArr[(i105 / 2) * 2].equalsIgnoreCase(str)) {
                        arrayList2.add(str3);
                    }
                    i++;
                    i105 = i106;
                }
                b7Var.CF = i22.bk.C(bkVar, (String[]) arrayList2.toArray(new String[0])).G(str, str2);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                List list = (List) obj;
                String str4 = (String) obj2;
                m90.l2 l2Var2 = ((OkHttpClient) ((p51.p) this.CG).getValue()).B0;
                if (l2Var2 != null) {
                    List listL = l2Var2.L(list, str4);
                    arrayList = new ArrayList();
                    for (Object obj5 : listL) {
                        if (obj5 instanceof X509Certificate) {
                            arrayList.add(obj5);
                        }
                    }
                } else {
                    p99.d.Q("This client makes no TLS connections");
                }
                return arrayList;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Context context = (Context) this.CG;
                String str5 = (String) obj;
                String str6 = (String) obj2;
                if (Build.VERSION.SDK_INT >= 31) {
                    try {
                        DomainVerificationManager domainVerificationManagerG = b60.d.G(context.getSystemService(b60.d.K()));
                        DomainVerificationUserState domainVerificationUserState = domainVerificationManagerG != null ? domainVerificationManagerG.getDomainVerificationUserState(str5) : null;
                        if (domainVerificationUserState != null) {
                            boolean zIsLinkHandlingAllowed = domainVerificationUserState.isLinkHandlingAllowed();
                            Map hostToStateMap = domainVerificationUserState.getHostToStateMap();
                            hostToStateMap.getClass();
                            z = i94.b.B2(zIsLinkHandlingAllowed, hostToStateMap, str6);
                        }
                    } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                    }
                }
                return Boolean.valueOf(z);
            case 24:
                ((q20.bq) this.CG).C("X-Client-Request-Id", (String) obj2);
                return p51.b2.B;
            case 25:
                j3.m mVar8 = (j3.m) this.CG;
                j3.c cVar = (j3.c) obj;
                h9.c6 c6Var = (h9.c6) obj2;
                if (!(c6Var instanceof j4.v)) {
                    p99.d.B3("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                    return null;
                }
                j4.v vVar = (j4.v) c6Var;
                Object objC = mVar8.C(cVar, vVar.getValue());
                if (objC == null) {
                    return null;
                }
                h9.dk dkVarJ = vVar.J();
                dkVarJ.getClass();
                return new h9.cj(objC, dkVarJ);
            case 26:
                j4.b3 b3Var = (j4.b3) this.CG;
                Set set3 = (Set) obj;
                AtomicReference atomicReference = b3Var.C;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        objCZ = set3;
                    } else if (obj6 instanceof Set) {
                        objCZ = p52.v.T(new Set[]{obj6, set3});
                    } else {
                        if (!(obj6 instanceof List)) {
                            throw h0.ct.X("Unexpected notification");
                        }
                        objCZ = p52.b2.CZ((Collection) obj6, p52.v.S(set3));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, objCZ)) {
                            if (b3Var.D()) {
                                b3Var.B.invoke(new i46.br(b3Var, (byte) 11));
                            }
                            return p51.b2.B;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case 27:
                h9.m mVar9 = (h9.m) this.CG;
                j6.w wVar = (j6.w) obj;
                j6.w wVarC = (j6.t) obj2;
                if (wVarC instanceof j6.q) {
                    p69.k kVar = ((j6.q) wVarC).CJ;
                    p70.bb.F(kVar, 3);
                    wVarC = j6.b.C(mVar9, (j6.w) kVar.invoke(j6.s.CF, mVar9, 0));
                }
                return wVar.TS(wVarC);
            case 28:
                j77.bf bfVar6 = (j77.bf) this.CG;
                m1.bh bhVar = (m1.bh) obj;
                long j60 = ((k2.d) obj2).B;
                boolean z10 = true;
                if (Float.intBitsToFloat((int) (j60 & 4294967295L)) < ((int) (bhVar.P() & 4294967295L)) - ((Number) bfVar6.B.getValue()).intValue() && !bfVar6.B(1, bhVar, j60) && bfVar6.B(2, bhVar, j60)) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                k54.bc_ bc_Var = (k54.bc_) this.CG;
                String str7 = (String) obj;
                if (p70.q.H((Boolean) obj2, Boolean.FALSE)) {
                    bc_Var.C(str7);
                }
                return p51.b2.B;
        }
    }
}
