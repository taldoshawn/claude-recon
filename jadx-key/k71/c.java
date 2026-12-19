package k71;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Process;
import android.system.OsConstants;
import android.view.View;
import c02.r;
import com.datadog.android.rum.DdRumContentProvider;
import com.datadog.android.rum.internal.domain.scope.RumRawEvent;
import d0.bt;
import d2.fn;
import d98.fq;
import g12.j;
import g16.m;
import g37.b1;
import g56.b9;
import g56.bg;
import j4.b5;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import k07.fk;
import k84.g9;
import k84.gb;
import k88.c4;
import k88.gd;
import k88.k2;
import k88.kl;
import l09.fx;
import l39.p;
import l7.l;
import m00.k;
import m00.w;
import m1.c0;
import m1.dc;
import m4.bj;
import m4.bm;
import m4.cc;
import m4.ck;
import m4.cp;
import m4.d2;
import m4.d6;
import okhttp3.OkHttpClient;
import p51.b2;
import p52.bl;
import p70.q;
import p79.x;
import q20.bh;
import q20.bn;
import q20.bq;
import q20.br;
import q20.bx;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ c(m40.d dVar, m43.b bVar) {
        this.CF = (byte) 25;
        this.CG = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0398  */
    /* JADX WARN: Code duplicated, block: B:171:0x0400  */
    /* JADX WARN: Code duplicated, block: B:176:0x0409  */
    /* JADX WARN: Code duplicated, block: B:188:0x0403 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0351 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f3 A[LOOP:1: B:69:0x01ba->B:80:0x01f3, LOOP_END] */
    @Override // p69.b
    public final Object invoke() {
        g9 g9Var;
        Integer num;
        int i;
        Object next;
        h59.c cVar;
        Iterator it;
        Object next2;
        h59.b bVar;
        Context context;
        byte b = this.CF;
        b2 b2Var = b2.B;
        Object obj = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(((b9) ((bg) obj)).B8());
            case 1:
                bn bnVarC = ((OkHttpClient) ((k78.d) obj).B.getValue()).C();
                bnVarC.D.add(0, new bh() { // from class: k78.p
                    @Override // q20.bh
                    public final bx intercept(q20.bg bgVar) {
                        q27.j jVar = (q27.j) bgVar;
                        bq bqVarB = jVar.G.B();
                        bqVarB.G(b1.class, b1.B);
                        return jVar.C(new br(bqVarB));
                    }
                });
                return fx.M(new fk(new OkHttpClient(bnVarC)), k78.d.F);
            case 2:
                return ((k80.d) obj).B.B("waiting_link");
            case 3:
                return ((k10.g) ((k81.f) obj).C).C(j99.f.LocationAccess);
            case 4:
                gb gbVar = (gb) obj;
                List listB = p52.b9.CF;
                try {
                    listB = gbVar.B();
                    break;
                } catch (Exception e) {
                    gb.C(e);
                } catch (LinkageError e14) {
                    gb.C(e14);
                }
                Iterator it2 = listB.iterator();
                do {
                    Object next3 = null;
                    if (it2.hasNext()) {
                        next3 = it2.next();
                        num = ((g9) next3).D;
                        i = OsConstants.ENOENT;
                        if (num != null) {
                        }
                    }
                    g9Var = (g9) next3;
                    if (g9Var != null || !p52.b2.BQ(gbVar.F, g9Var.D)) {
                        g9Var = null;
                    }
                    if (g9Var != null) {
                        try {
                            gb.G(g9Var, listB);
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                    return Boolean.valueOf(g9Var != null);
                } while (num.intValue() == i);
                g9Var = (g9) next3;
                if (g9Var != null) {
                    g9Var = null;
                } else {
                    g9Var = null;
                }
                if (g9Var != null) {
                    gb.G(g9Var, listB);
                    break;
                }
                return Boolean.valueOf(g9Var != null);
            case 5:
                gd gdVar = gd.F;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = ((k2) obj).B;
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    Iterator it3 = h59.c.CN.iterator();
                    do {
                        next = null;
                        if (it3.hasNext()) {
                            next = it3.next();
                        }
                        cVar = (h59.c) next;
                        if (cVar != null) {
                            it = h59.b.CJ.iterator();
                            do {
                                next2 = null;
                                if (it.hasNext()) {
                                    next2 = it.next();
                                }
                                bVar = (h59.b) next2;
                                if (bVar != null) {
                                    linkedHashMap.put(cVar, bVar);
                                }
                            } while (!q.H(((h59.b) next2).name(), str2));
                            bVar = (h59.b) next2;
                            if (bVar != null) {
                                linkedHashMap.put(cVar, bVar);
                            }
                        }
                    } while (!q.H(((h59.c) next).name(), str));
                    cVar = (h59.c) next;
                    if (cVar != null) {
                        it = h59.b.CJ.iterator();
                        do {
                            next2 = null;
                            if (it.hasNext()) {
                                next2 = it.next();
                            }
                            bVar = (h59.b) next2;
                            if (bVar != null) {
                                linkedHashMap.put(cVar, bVar);
                            }
                        } while (!q.H(((h59.b) next2).name(), str2));
                        bVar = (h59.b) next2;
                        if (bVar != null) {
                            linkedHashMap.put(cVar, bVar);
                        }
                    }
                }
                return c4.H(bl.B5(linkedHashMap), linkedHashMap2.containsKey("USAGE_PAGE"));
            case 6:
                m mVar = ((kl) obj).B;
                return new g29.m((j) mVar.J().G(j.class, null), (g29.d) mVar.J().G(g29.d.class, null));
            case 7:
                HashMap map = (HashMap) ((b5) obj).F;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(bl.B7(map.size()));
                for (Map.Entry entry2 : map.entrySet()) {
                    linkedHashMap3.put(entry2.getKey(), ((l01.b2) entry2.getValue()).H());
                }
                return linkedHashMap3;
            case 8:
                ((l1.bg) obj).CP.setValue(b2Var);
                return b2Var;
            case 9:
                ((p) obj).B(l49.q.B);
                return b2Var;
            case 10:
                return new l51.d(p52.b2.BV(((l51.d) obj).CF, 1));
            case 11:
                return ((l7.f) obj).F;
            case 12:
                return ((l) obj).FP();
            case 13:
                return String.format(Locale.US, "SDK core already has \"%s\" listener registered.", Arrays.copyOf(new Object[]{(l92.c) obj}, 1));
            case 14:
                return ((k) obj).B().P;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return String.format(Locale.US, "Feature \"%s\" has no event receiver registered, ignoring event.", Arrays.copyOf(new Object[]{((w) obj).D.getName()}, 1));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                m03.c cVar2 = (m03.c) obj;
                String property = System.getProperty("http.agent");
                m19.b bVar2 = cVar2.CK;
                String string = null;
                if (property != null) {
                    StringBuilder sb = new StringBuilder();
                    int length = property.length();
                    for (int i24 = 0; i24 < length; i24++) {
                        char cCharAt = property.charAt(i24);
                        if (cCharAt == '\t' || (' ' <= cCharAt && cCharAt < 127)) {
                            sb.append(cCharAt);
                        }
                    }
                    string = sb.toString();
                }
                if (string == null) {
                    string = "";
                }
                if (x.D1(string)) {
                    return fq.N(fn.P("Datadog/", cVar2.CJ, " (Linux; U; Android ", bVar2.H(), "; "), bVar2.G(), " Build/", bVar2.D(), ")");
                }
                return string;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return "Unable to find host for site " + ((l91.b) obj).B + "; we will retry later.";
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                c0 c0VarB = ((dc) obj).B();
                m3.b9 b9Var = c0VarB.CF;
                if (c0VarB.K2 != ((i0.c) ((d0.bl) b9Var.X()).CG).CH) {
                    bt btVar = c0VarB.CL;
                    Object[] objArr = btVar.D;
                    long[] jArr = btVar.B;
                    int length2 = jArr.length - 2;
                    int i39 = 0;
                    if (length2 >= 0) {
                        while (true) {
                            long j = jArr[i39];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i100 = 8 - ((~(i39 - length2)) >>> 31);
                                for (int i101 = 0; i101 < i100; i101++) {
                                    if ((255 & j) < 128) {
                                        ((m1.br) objArr[(i39 << 3) + i101]).F = true;
                                    }
                                    j >>= 8;
                                }
                                if (i100 == 8) {
                                    if (i39 != length2) {
                                        i39++;
                                    }
                                }
                            } else if (i39 != length2) {
                                i39++;
                            }
                        }
                    }
                    if (b9Var.JX != null) {
                        if (!b9Var.B4()) {
                            m3.b9.CM(b9Var, false, false, 7);
                        }
                    } else if (!b9Var.B7()) {
                        m3.b9.CQ(b9Var, false, false, 7);
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                m12.g gVar = (m12.g) obj;
                return Boolean.valueOf(gVar.CG.B(gVar.CF));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p90.b9.Q(((bj) obj).CH, null);
                return b2Var;
            case 21:
                ((bm) obj).C = null;
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (d6) ((cc) obj).C.getValue();
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                boolean zC = o6.q.C(0L, 0L);
                View view = ((ck) obj).B;
                if (!zC) {
                    return new cp(0L, o6.p.B(view.getContext()).S(o6.p.B4(0L)));
                }
                Context context2 = view.getContext();
                Context baseContext = context2;
                while (true) {
                    context = null;
                    if (baseContext instanceof ContextWrapper) {
                        if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                            context = baseContext;
                        } else {
                            ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                            if (contextWrapper.getBaseContext() != null) {
                                baseContext = contextWrapper.getBaseContext();
                            }
                        }
                    }
                }
                if (context == null) {
                    Configuration configuration = context2.getResources().getConfiguration();
                    o6.g gVarB = o6.p.B(context2);
                    long jD = o6.p.D(configuration.screenWidthDp, configuration.screenHeightDp);
                    return new cp(o6.p.B2(gVarB.DS(jD)), jD);
                }
                c02.q.B.getClass();
                r rVar = c02.p.C;
                int i102 = Build.VERSION.SDK_INT;
                c00.c cVar3 = (i102 >= 34 ? c06.h.D : i102 >= 30 ? c06.f.D : c06.d.J).G(context, rVar.C).B;
                long jWidth = (((long) cVar3.D().width()) << 32) | (((long) cVar3.D().height()) & 4294967295L);
                return new cp(jWidth, o6.p.B(context).S(o6.p.B4(jWidth)));
            case 24:
                j1.d dVar = (j1.d) ((d2) obj).B.CG;
                if (!dVar.CG) {
                    if (dVar.CH) {
                        j2.b.B("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    dVar.B();
                    dVar.CH = true;
                }
                return b2Var;
            case 25:
                m43.d dVar2 = (m43.d) ((m43.b) obj).B.invoke();
                long jC = dVar2.C() - TimeUnit.MILLISECONDS.toNanos(dVar2.H() - Process.getStartUptimeMillis());
                long j30 = DdRumContentProvider.CG;
                boolean z = jC > j30;
                boolean z8 = j30 - jC > m43.b.D;
                if (z || z8) {
                    jC = j30;
                }
                return Long.valueOf(jC);
            case 26:
                return String.format(Locale.US, "No RumMonitor for the SDK instance with name %s found, returning no-op implementation.", Arrays.copyOf(new Object[]{((l96.b) obj).getName()}, 1));
            case 27:
                return String.format(Locale.US, "The computed duration for your resource: %s was 0 or negative. In order to keep the resource event we forced it to 1ns.", Arrays.copyOf(new Object[]{((com.datadog.android.rum.internal.domain.scope.d) obj).D}, 1));
            case 28:
                com.datadog.android.rum.internal.domain.scope.g gVar2 = (com.datadog.android.rum.internal.domain.scope.g) obj;
                return new m67.q(gVar2.Z, gVar2.X, gVar2.C);
            default:
                RumRawEvent.StartAction startAction = (RumRawEvent.StartAction) obj;
                return String.format(Locale.US, "RUM Action (%s on %s) was dropped, because another action is still active for the same view", Arrays.copyOf(new Object[]{startAction.B, startAction.C}, 2));
        }
    }

    public /* synthetic */ c(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }
}
