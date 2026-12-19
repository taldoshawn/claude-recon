package k07;

import android.app.Activity;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import d54.m9;
import io.sentry.SentryOptions;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import k51.gd;
import k51.hp;
import k51.jl;
import k56.kh;
import k56.pn;
import k59.gm;
import k59.hs;
import k59.j5;
import k59.k1;
import k73.gn;
import k84.h6;
import k84.h8;
import k84.hg;
import m90.kq;
import m90.l9;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dn implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ dn(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = obj2;
        this.CJ = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0316  */
    /* JADX WARN: Code duplicated, block: B:225:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:245:0x061f  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        boolean z10;
        int i;
        k2.f fVarB;
        k2.f fVarB2;
        l9 l9VarC;
        byte b = 10;
        switch (this.CF) {
            case 0:
                return Boolean.valueOf(c68.m.B((c68.b1) this.CH, (String) this.CG, (String) this.CJ));
            case 1:
                h9.cf cfVar = (h9.cf) this.CH;
                Activity activity = (Activity) this.CJ;
                String str = (String) this.CG;
                cfVar.N();
                return kq.P(activity, str) == 0 ? n33.l.B : new n33.k(kq.BH(activity, str));
            case 2:
                k56.br brVar = (k56.br) this.CH;
                l3.b bVar = (l3.b) this.CG;
                k47.br brVar2 = (k47.br) this.CJ;
                if (k56.bs.G(brVar)) {
                    bVar.B(0);
                    brVar2.C.invoke();
                }
                return p51.b2.B;
            case 3:
                p70.b2 b2Var = (p70.b2) this.CH;
                k51.df dfVar = (k51.df) this.CG;
                p70.b2 b2Var2 = (p70.b2) this.CJ;
                b2Var.CF = k51.cx.B(dfVar.K3.CF.C);
                b2Var2.CF = dfVar.K3.CF.B.BD();
                return p51.b2.B;
            case 4:
                p69.b bVar2 = (p69.b) this.CH;
                k61.cc ccVar = (k61.cc) this.CG;
                p69.b bVar3 = (p69.b) this.CJ;
                if (((Boolean) bVar2.invoke()).booleanValue() && !ccVar.BD()) {
                    z = ((Boolean) bVar3.invoke()).booleanValue();
                }
                return Boolean.valueOf(z);
            case 5:
                gd gdVar = (gd) this.CH;
                k61.h hVar = (k61.h) this.CG;
                hp hpVar = (hp) this.CJ;
                boolean z11 = true;
                if (gdVar != null ? hVar.BF() != null || !hVar.M() : hVar.D(hpVar.H)) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 6:
                k61.cc ccVar2 = (k61.cc) this.CH;
                h9.c6 c6Var = (h9.c6) this.CG;
                h9.c6 c6Var2 = (h9.c6) this.CJ;
                if (((Boolean) c6Var.getValue()).booleanValue() && ((jl) c6Var2.getValue()).G()) {
                    z8 = ccVar2.BD() ? false : true;
                }
                return Boolean.valueOf(z8);
            case 7:
                List list = (List) this.CH;
                Object obj = this.CG;
                p69.b bVar4 = (p69.b) this.CJ;
                if (!p70.q.H(p52.b2.D7(list), obj)) {
                    list.set(0, obj);
                    bVar4.invoke();
                }
                return p51.b2.B;
            case 8:
                return Boolean.valueOf(k58.b5.C((l04.b6) this.CH, (l56.f) this.CG, (l04.t) this.CJ));
            case 9:
                p69.b bVar5 = (p69.b) this.CH;
                String str2 = (String) this.CG;
                p69.b bVar6 = (p69.b) this.CJ;
                k32.b1 b1Var = (k32.b1) bVar5.invoke();
                String str3 = b1Var != null ? b1Var.B : null;
                if (str3 != null) {
                    return new k58.dk(str2, str3, ((Boolean) bVar6.invoke()).booleanValue());
                }
                return null;
            case 10:
                return Boolean.valueOf(k58.dm.S((l04.cp) ((h9.dq) this.CH).getValue(), (l04.bf) this.CG, (p69.b) this.CJ));
            case 11:
                m9 m9Var = (m9) this.CH;
                k1 k1Var = (k1) this.CG;
                l04.bf bfVar = (l04.bf) this.CJ;
                if (m9Var != null) {
                    k1Var.C = bfVar;
                } else {
                    k1Var.B = false;
                }
                return p51.b2.B;
            case 12:
                return ((l04.ct) this.CH).C((l04.cp) this.CJ, (String) this.CG);
            case 13:
                k59.dr drVar = (k59.dr) this.CH;
                l51.b bVar7 = (l51.b) this.CG;
                l51.b bVar8 = (l51.b) this.CJ;
                drVar.D = bVar7;
                drVar.B.C(bVar7.equals(bVar8));
                return p51.b2.B;
            case 14:
                l04.ds dsVar = (l04.ds) this.CH;
                l04.c7 c7Var = (l04.c7) this.CG;
                hs hsVar = (hs) this.CJ;
                l04.cp cpVar = l04.cp.Q;
                String strD = hsVar.J.B().D();
                k59.fv fvVar = hsVar.T;
                j5 j5Var = new j5(cpVar, dsVar, c7Var, strD, fvVar.B, fvVar.C, (Set) null, 192);
                hsVar.W.B(strD);
                return j5Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                l04.b6 b6Var = (l04.b6) this.CH;
                k59.fq fqVar = (k59.fq) this.CG;
                h9.c6 c6Var3 = (h9.c6) this.CJ;
                l04.cp cpVar2 = (l04.cp) b6Var.D.getValue();
                List list2 = (List) c6Var3.getValue();
                List list3 = p52.b9.CF;
                if (!cpVar2.D.isEmpty()) {
                    return new kh(fqVar.C(list3), list3);
                }
                l04.fq fqVarG = cpVar2.G();
                ArrayList arrayList = fqVarG != null ? fqVarG.H : null;
                if (arrayList != null) {
                    list3 = arrayList;
                }
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    d37.b5.B2(arrayList2, ((l04.bb) it.next()).B);
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list2) {
                    l04.bf bfVar2 = (l04.bf) obj2;
                    int i24 = bfVar2.CF;
                    if (arrayList2.contains(bfVar2)) {
                        arrayList3.add(obj2);
                    }
                }
                List listDD = p52.b2.DD(arrayList3, new h23.b(arrayList2, (byte) 2));
                pn pnVarC = fqVar.C(listDD);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : listDD) {
                    if (!l04.bf.C(((l04.bf) obj3).CF, pnVarC.getPage())) {
                        arrayList4.add(obj3);
                    }
                }
                return new kh(pnVarC, arrayList4);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var3 = (g16.b2) this.CH;
                return l09.fx.B((Context) b2Var3.G(Context.class, null), new gn(b2Var3, (OkHttpClient) ((k78.d) this.CG).B.getValue(), k78.d.F, (p69.g) this.CJ, (byte) 3));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h8 h8Var = (h8) this.CH;
                p69.b bVar9 = (p69.b) this.CG;
                h6 h6Var = (h6) this.CJ;
                long jG = h8Var.D.G();
                try {
                    if (((Boolean) bVar9.invoke()).booleanValue()) {
                        hg hgVar = hg.B;
                        hg.D = true;
                        if (b06.l.B3("MULTI_PROFILE")) {
                            z10 = h6Var.B() ? false : true;
                        }
                    }
                    if (!z10 && (i = h6Var.B) != 1) {
                        throw new IllegalStateException(("a profile for " + k84.b8.K(i) + " pages cannot be opened (the profiles flag is off, this WebView has none, or two tries to make it each ended the app's process), and such a profile never falls back to the shared store").toString());
                    }
                    if (h6Var.B == 1) {
                        g59.b1 b1Var2 = g59.b1.B;
                        g59.bg.B("webview_store");
                        g59.b1.S("webview_store", z10 ? "profile" : "shared");
                    }
                    k84.h hVar2 = null;
                    if (z10) {
                        List listBJ = j81.bf.BP().BJ();
                        listBJ.getClass();
                        boolean zContains = listBJ.contains(h6Var.F());
                        h6Var.K = !zContains;
                        if (!zContains && h8Var.B.getDataDir().getUsableSpace() < SentryOptions.MAX_EVENT_SIZE_BYTES) {
                            throw new IllegalStateException("the phone is too full for WebView to make a profile");
                        }
                        k73.j jVar = new k73.j(h8Var, h6Var, h6Var.C(h6Var.K), b);
                        String str4 = "open_unfinished:" + h6Var.F();
                        hVar2 = (h6Var.K || h8Var.K().B.contains(str4)) ? (k84.h) h8Var.B5(str4, jVar) : (k84.h) jVar.invoke();
                        int i39 = 3;
                        if (h6Var.K) {
                            i39 = 2;
                            if (!h6Var.L) {
                                i39 = 1;
                            }
                        }
                        h6Var.K(i39, jG);
                    }
                    return hVar2;
                } catch (LinkageError e) {
                    h6Var.K(4, jG);
                    throw e;
                } catch (RuntimeException e14) {
                    h6Var.K(4, jG);
                    throw e14;
                }
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                Context context = (Context) this.CH;
                ComponentName componentName = (ComponentName) this.CG;
                p69.g gVar = (p69.g) this.CJ;
                AppWidgetProviderInfo appWidgetProviderInfoB2 = k88.c4.B2(context, componentName);
                if (appWidgetProviderInfoB2 != null) {
                    return (k88.cs) gVar.invoke(appWidgetProviderInfoB2);
                }
                return null;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((l01.bc_) this.CH).B(this.CG, (p69.g) this.CJ);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                j3.h hVar3 = (j3.h) this.CH;
                l01.j jVar2 = (l01.j) this.CG;
                h9.c6 c6Var4 = (h9.c6) this.CJ;
                Map mapG = hVar3.G();
                if (((Boolean) ((p69.b) c6Var4.getValue()).invoke()).booleanValue()) {
                    jVar2.CF = mapG;
                    return null;
                }
                jVar2.CF = null;
                return mapG;
            case 21:
                l51.b bVar10 = (l51.b) this.CH;
                Set set = (Set) this.CG;
                j3.d dVar = (j3.d) this.CJ;
                j06.j jVar3 = bVar10.D;
                HashSet hashSet = new HashSet();
                Iterator it2 = jVar3.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((l39.b) it2.next()).D);
                }
                for (String str5 : p52.bs.B6(set, hashSet)) {
                    for (int i100 = 0; i100 < 2; i100++) {
                        dVar.C(str5);
                    }
                }
                set.clear();
                p52.b7.BB(set, hashSet);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                l43.b bVar11 = (l43.b) this.CH;
                String str6 = (String) this.CG;
                h9.c6 c6Var5 = (h9.c6) this.CJ;
                if (k30.b.Z(bVar11.C)) {
                    c6Var5.setValue(p52.bk.BF((Map) c6Var5.getValue(), str6));
                } else {
                    c6Var5.setValue(p52.bk.BL((Map) c6Var5.getValue(), new p51.k(str6, new l43.b(bVar11.B, bVar11.C, bVar11.D, null))));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                m00.k kVar = (m00.k) this.CH;
                String str7 = (String) this.CG;
                p69.g gVar2 = (p69.g) this.CJ;
                p51.b2 b2Var4 = p51.b2.B;
                m00.w wVar = (m00.w) kVar.J.get(str7);
                if (wVar != null) {
                    Lock lockWriteLock = wVar.Q.writeLock();
                    lockWriteLock.getClass();
                    k26.b4.BR(lockWriteLock, kVar.P, new gm(wVar, gVar2, kVar, str7, (byte) 7));
                }
                return b2Var4;
            case 24:
                m03.c cVar = (m03.c) this.CH;
                l93.b bVar12 = (l93.b) this.CG;
                l91.b bVar13 = (l91.b) this.CJ;
                l90.d dVar2 = l90.d.CF;
                try {
                    return cVar.B(bVar12);
                } catch (UnknownHostException e97) {
                    l90.c.C(cVar.CG, 5, dVar2, new k71.c((Object) bVar13, (byte) 17), e97, false, null, 48);
                    return new m03.p(true, 0, e97, 2);
                } catch (IOException e100) {
                    l90.c.C(cVar.CG, 5, dVar2, new m03.b((byte) 1), e100, false, null, 48);
                    return new m03.v(true, 0, e100, 2);
                } catch (Throwable th) {
                    l90.c.C(cVar.CG, 5, dVar2, new m03.b((byte) 2), th, false, null, 48);
                    return new m03.z(th);
                }
            case 25:
                p69.g gVar3 = (p69.g) this.CH;
                m3.c3 c3Var = (m3.c3) this.CG;
                p70.b2 b2Var5 = (p70.b2) this.CJ;
                k2.f fVarB3 = k2.f.G;
                k3.bx bxVar = m3.c3.LB;
                gVar3.invoke(bxVar);
                boolean zH = p70.q.H(c3Var.KV, bxVar.K2);
                boolean z12 = c3Var.KZ != bxVar.K3;
                k3.bq bqVarK3 = bxVar.K2.K3(bxVar.K5, bxVar.K8, bxVar.K7);
                bxVar.KD = bqVarK3;
                boolean zH2 = p70.q.H(c3Var.KX, bqVarK3 != null ? bqVarK3.B() : null);
                b2Var5.CF = !zH2;
                if (!zH || z12 || !zH2) {
                    c3Var.KV = bxVar.K2;
                    c3Var.KZ = bxVar.K3;
                    k3.bq bqVar = bxVar.KD;
                    if (bqVar == null || (fVarB = bqVar.B()) == null) {
                        fVarB = fVarB3;
                    }
                    c3Var.KX = fVarB;
                    k3.bq bqVar2 = bxVar.KD;
                    if (bqVar2 != null && (fVarB2 = bqVar2.B()) != null) {
                        fVarB3 = o6.p.B3(o6.p.B0(fVarB2));
                    }
                    c3Var.KW = fVarB3;
                    if (c3Var.L0 && (z12 || (c3Var.KZ && !zH))) {
                        c3Var.K9.BT();
                    }
                }
                c3Var.L0 = true;
                return p51.b2.B;
            case 26:
                return new m81.j((m67.b0) this.CH, (l96.b) this.CG, (d3.bk) this.CJ);
            case 27:
                m67.q qVar = (m67.q) this.CH;
                l96.b bVar14 = qVar.D;
                l9 l9Var = (l9) this.CG;
                p70.b7 b7Var = (p70.b7) this.CJ;
                l90.d dVar3 = l90.d.CF;
                try {
                    l9VarC = qVar.C.C(l9Var);
                    break;
                } catch (Exception e101) {
                    l90.c.C(bVar14.Z(), 4, dVar3, new m66.j((byte) 3), e101, false, null, 48);
                    l9VarC = l9Var;
                }
                if (l9VarC != l9Var) {
                    l90.c.C(bVar14.Z(), 5, dVar3, new m66.j((byte) 4), null, false, null, 56);
                } else {
                    l9Var = l9VarC;
                }
                b7Var.CF = l9Var;
                l9 l9Var2 = qVar.F;
                m58.c cVar2 = qVar.B;
                if (cVar2.equals(m58.c.B)) {
                    return new m67.d(l9Var);
                }
                if (!cVar2.equals(m58.c.C)) {
                    o80.k.X();
                    return null;
                }
                if (l9Var2 == null) {
                    return new m67.d(l9Var);
                }
                return (l9Var.Z.G % 4 == 0 || p70.q.H(l9Var.M.B7, Boolean.FALSE)) ? new m67.b(l54.j.N(l9Var2, l9Var), l9Var) : new m67.z(l54.j.N(l9Var2, l9Var), l9Var);
            case 28:
                return new m67.q((m58.c) this.CH, (m59.b) this.CG, (l96.b) this.CJ);
            default:
                m73.j jVar4 = (m73.j) this.CH;
                String str8 = (String) this.CG;
                l9 l9Var3 = (l9) this.CJ;
                jVar4.getClass();
                String str9 = l9Var3.M.D;
                return j7.b.V("Failed to track ", p70.q.H(str9, "com/datadog/application-launch/view") ? "AppLaunch" : p70.q.H(str9, "com/datadog/background/view") ? "Background" : "Custom", " view in session with different UUID ", str8);
        }
    }

    public /* synthetic */ dn(Object obj, Object obj2, String str, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = str;
    }
}
