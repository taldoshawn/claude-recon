package k73;

import android.content.Context;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityManager;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.anthropic.claude.widget.codesessions.CodeSessionsWidgetRefreshWorker;
import com.anthropic.claude.widget.usage.UsageWidgetRefreshWorker;
import d54.v7;
import d71.hx;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import k56.h5;
import k84.h6;
import k84.h8;
import l19.j9;
import l19.lb;
import l19.tj;
import l19.tl;
import l19.tp;
import l19.xd;
import m90.kb;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ j(String str, h8 h8Var, p69.b bVar) {
        this.CF = (byte) 9;
        this.CH = str;
        this.CJ = h8Var;
        this.CG = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:95:0x0217  */
    @Override // p69.b
    public final Object invoke() throws IOException {
        String strValueOf;
        String strValueOf2;
        boolean z;
        i98.g gVar;
        Boolean bool;
        tj tjVar;
        byte b = 2;
        boolean z8 = false;
        byte b44 = 1;
        switch (this.CF) {
            case 0:
                d33.l lVar = (d33.l) this.CJ;
                k kVar = (k) this.CG;
                String str = (String) this.CH;
                String str2 = kVar.C;
                Boolean bool2 = lVar.B;
                if (bool2 == null || (strValueOf = String.valueOf(bool2.booleanValue())) == null) {
                    strValueOf = "absent";
                }
                Locale locale = Locale.ROOT;
                String lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = str.toLowerCase(locale);
                lowerCase2.getClass();
                StringBuilder sbP = d2.fn.P("extra_usage_limit_change/v1:", lowerCase, ":", lowerCase2, ":");
                sbP.append(strValueOf);
                sbP.append(":absent");
                return g18.g.B(sbP.toString());
            case 1:
                d33.bd bdVar = (d33.bd) this.CJ;
                k kVar2 = (k) this.CG;
                String str3 = (String) this.CH;
                String str4 = kVar2.C;
                Long l = bdVar.B;
                if (l == null || (strValueOf2 = String.valueOf(l.longValue())) == null) {
                    strValueOf2 = "null";
                }
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str4.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = str3.toLowerCase(locale2);
                lowerCase4.getClass();
                StringBuilder sbP2 = d2.fn.P("extra_usage_limit_change/v1:", lowerCase3, ":", lowerCase4, ":absent:");
                sbP2.append(strValueOf2);
                return g18.g.B(sbP2.toString());
            case 2:
                fz fzVar = (fz) this.CJ;
                p70.b2 b2Var = (p70.b2) this.CG;
                p70.b5 b5Var = (p70.b5) this.CH;
                b70.w wVar = fzVar.KD.D;
                int i = wVar.CG;
                boolean z10 = false;
                if (b2Var.CF && (i == b5Var.CF || ((cq) ((j4.b1) wVar.CH).get(Integer.valueOf(i))) != cq.CF)) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 3:
                k76.s sVar = (k76.s) this.CJ;
                p69.b bVar = (p69.b) this.CG;
                p69.j jVar = (p69.j) this.CH;
                if (sVar == null) {
                    bVar.invoke();
                } else {
                    String str5 = sVar.C;
                    if (str5 != null) {
                        jVar.invoke(sVar.B.B, str5);
                    }
                }
                return p51.b2.B;
            case 4:
                ((p69.g) this.CJ).invoke(Boolean.valueOf(!((k76.d) this.CG).B().contains((k76.q) this.CH)));
                return p51.b2.B;
            case 5:
                g16.b2 b2Var2 = (g16.b2) this.CJ;
                return l09.fx.B((Context) b2Var2.G(Context.class, null), new gn(b2Var2, (OkHttpClient) ((p51.p) this.CG).getValue(), new k69.h((byte) 20), new k39.b6(this.CH, (Object) b2Var2, (Object) k78.q.CG, (byte) 29), (byte) 3));
            case 6:
                return new p51.q(((g53.b) this.CJ).D(), ((g56.b9) ((g56.g) this.CG)).BT(), Boolean.valueOf(((d59.h) this.CH).C()));
            case 7:
                k84.d dVar = (k84.d) this.CJ;
                p70.b7 b7Var = (p70.b7) this.CG;
                p69.g gVar2 = (p69.g) this.CH;
                File fileCreateTempFile = File.createTempFile("print", null, dVar.B.getCacheDir());
                ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(fileCreateTempFile, 805306368);
                b7Var.CF = parcelFileDescriptorOpen;
                fileCreateTempFile.delete();
                q41.bh bhVar = new q41.bh(kb.B7(new FileOutputStream(parcelFileDescriptorOpen.getFileDescriptor())));
                gVar2.invoke(bhVar);
                bhVar.flush();
                return parcelFileDescriptorOpen;
            case 8:
                k84.bd bdVar2 = (k84.bd) this.CJ;
                Object obj = this.CG;
                p69.b bVar2 = (p69.b) this.CH;
                if (bdVar2.F == obj) {
                    bVar2.invoke();
                }
                return p51.b2.B;
            case 9:
                String str6 = (String) this.CH;
                return j7.b.V("acc_", str6, "_webview_", ((h8) this.CJ).B1(str6, !((Boolean) ((p69.b) this.CG).invoke()).booleanValue()));
            case 10:
                h8 h8Var = (h8) this.CJ;
                h6 h6Var = (h6) this.CG;
                io.sentry.config.f fVar = (io.sentry.config.f) this.CH;
                k84.j jVar2 = h8Var.F;
                b98.j jVarBR = j81.bf.BP().BR(h6Var.F());
                jVarBR.getClass();
                k84.h hVar = new k84.h(jVarBR);
                if (fVar != null) {
                    CookieManager cookieManagerB = hVar.B();
                    WebStorage webStorageD = hVar.B.D();
                    webStorageD.getClass();
                    k07.fk fkVar = new k07.fk(webStorageD);
                    h6 h6Var2 = (h6) fVar.CJ;
                    h8 h8Var2 = h6Var2.Q;
                    hx hxVar = new hx(h8Var2, fVar, (byte) 3);
                    if (fVar.CG) {
                        h8Var2.getClass();
                        cookieManagerB.removeAllCookies(hxVar);
                        fkVar.B0();
                    } else {
                        h8Var2.getClass();
                        cookieManagerB.removeAllCookies(hxVar);
                        fkVar.B0();
                        fkVar.B1();
                    }
                    h8Var2.Z.add(h6Var2.F());
                }
                return hVar;
            case 11:
                k85.f fVar2 = (k85.f) this.CJ;
                WebView webView = (WebView) this.CG;
                k07.fk fkVar2 = (k07.fk) this.CH;
                if (!fVar2.F && webView.getContentHeight() > 0) {
                    ((k84.dd) fkVar2.CF).postVisualStateCallback(0L, new h40.c4(new k85.b(fVar2, b44), b44));
                }
                return p51.b2.B;
            case 12:
                k84.dd ddVar = (k84.dd) this.CJ;
                k61.c0 c0Var = (k61.c0) this.CG;
                gb gbVar = (gb) this.CH;
                ddVar.setOnScrollChangeListener(null);
                ddVar.removeOnLayoutChangeListener(c0Var);
                if (ddVar.L6 == gbVar) {
                    ddVar.L6 = null;
                }
                return p51.b2.B;
            case 13:
                k86.bb.H((k86.bb) this.CJ, (WebView) this.CG, (KeyEvent) this.CH);
                return p51.b2.B;
            case 14:
                k1.p pVar = (k1.p) this.CJ;
                v7 v7Var = (v7) this.CG;
                k87.v vVar = (k87.v) this.CH;
                pVar.C(false);
                ((p69.g) v7Var.CG).invoke(vVar);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                l4.c cVar = (l4.c) this.CJ;
                k56.dx dxVar = (k56.dx) this.CG;
                h5 h5Var = (h5) this.CH;
                boolean z11 = false;
                if (cVar.B() == 2 && (dxVar == null || (h5Var.B(dxVar.B) && !h5Var.D()))) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k87.f fVar3 = (k87.f) this.CJ;
                h9.c6 c6Var = (h9.c6) this.CG;
                h9.c6 c6Var2 = (h9.c6) this.CH;
                if (p70.q.H(fVar3, (k87.f) c6Var.getValue())) {
                    c6Var2.setValue(Boolean.TRUE);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.CJ;
                k87.cl clVar = (k87.cl) this.CG;
                h9.c6 c6Var3 = (h9.c6) this.CH;
                c6Var3.setValue(linkedHashSet.contains(clVar) ? p52.b2.CW((List) c6Var3.getValue(), clVar.B) : p52.b2.D0((List) c6Var3.getValue(), clVar.B));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                k87.d2 d2Var = (k87.d2) this.CJ;
                k87.f fVar4 = (k87.f) this.CG;
                h9.c6 c6Var4 = (h9.c6) this.CH;
                k3.b3 b3Var = k87.bw.B;
                if (!((Boolean) c6Var4.getValue()).booleanValue()) {
                    z = p70.q.H((String) d2Var.C.Z.get(fVar4.C), "");
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                CodeSessionsWidgetRefreshWorker codeSessionsWidgetRefreshWorker = (CodeSessionsWidgetRefreshWorker) this.CJ;
                k89.b4 b4Var = (k89.b4) this.CG;
                k92.b6 b6Var = (k92.b6) this.CH;
                Set set = CodeSessionsWidgetRefreshWorker.K4;
                boolean z12 = false;
                if (!codeSessionsWidgetRefreshWorker.F() && p70.q.H(b4Var.C.B(), Boolean.TRUE) && codeSessionsWidgetRefreshWorker.CN.B(b6Var)) {
                    z12 = true;
                }
                return Boolean.valueOf(z12);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                UsageWidgetRefreshWorker usageWidgetRefreshWorker = (UsageWidgetRefreshWorker) this.CJ;
                k92.bz bzVar = (k92.bz) this.CG;
                k92.b6 b6Var2 = (k92.b6) this.CH;
                Set set2 = UsageWidgetRefreshWorker.K4;
                boolean z13 = false;
                if (!usageWidgetRefreshWorker.F() && p70.q.H(bzVar.C.B(), Boolean.TRUE) && usageWidgetRefreshWorker.CN.B(b6Var2)) {
                    z13 = true;
                }
                return Boolean.valueOf(z13);
            case 21:
                l02.bt btVar = (l02.bt) this.CJ;
                l02.dl dlVar = (l02.dl) this.CG;
                l02.dl.B8(dlVar, ((l02.c3) this.CH).K, l02.bp.CG, new k87.cg((Object) new k87.bj(btVar, (byte) 11), (Object) dlVar, (byte) 16), null, null, 16);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                String[] strArr = (String[]) this.CJ;
                String str7 = (String) this.CH;
                l02.cz czVar = (l02.cz) this.CG;
                if (!p70.q.H(strArr[0], str7)) {
                    String str8 = strArr[0];
                    l02.cx cxVar = null;
                    if (str8 != null) {
                        h2.k kVar3 = l02.cd.B;
                        if (str7 != null && !str8.equals(str7)) {
                            cxVar = new l02.cx(str8, (l02.cv) czVar.J.invoke());
                        }
                    }
                    czVar.G = cxVar;
                    strArr[0] = str7;
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                l02.d8 d8Var = (l02.d8) this.CJ;
                m4.dj djVar = (m4.dj) this.CG;
                h9.dq dqVar = (h9.dq) this.CH;
                if (d8Var.C || ((g35.h) dqVar.getValue()) != null) {
                    djVar.B();
                }
                d8Var.B.invoke(l02.x.CF);
                return p51.b2.B;
            case 24:
                l02.dl dlVar2 = (l02.dl) this.CJ;
                h6.b bVar3 = (h6.b) this.CG;
                Float f = (Float) this.CH;
                if (dlVar2.H.D() != null) {
                    h2.bc_ bc_Var = dlVar2.B;
                    float f22 = bVar3.B;
                    float f59 = bVar3.C;
                    bc_Var.R(dlVar2.V(f22, f59));
                    if (f != null) {
                        float fFloatValue = f.floatValue();
                        l02.c4 c4Var = dlVar2.D;
                        if (c4Var.B != o6.r.CF) {
                            fFloatValue = f59 - fFloatValue;
                        }
                        c4Var.G = fFloatValue;
                    }
                }
                return p51.b2.B;
            case 25:
                ((p69.j) this.CJ).invoke((l02.s) this.CG, ((l02.cv) this.CH).C);
                return p51.b2.B;
            case 26:
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.CJ;
                k67.f fVar5 = (k67.f) this.CG;
                k57.b bVar4 = (k57.b) this.CH;
                accessibilityManager.removeAccessibilityStateChangeListener(fVar5);
                if (Build.VERSION.SDK_INT >= 33 && (gVar = (i98.g) bVar4.CH) != null) {
                    bVar4.CH = null;
                    ((AccessibilityManager) bVar4.CG).removeAccessibilityServicesStateChangeListener(gVar);
                }
                return p51.b2.B;
            case 27:
                j9 j9Var = (j9) this.CJ;
                tp tpVar = (tp) this.CG;
                lb lbVar = (lb) this.CH;
                String strHV = j9Var.HV();
                try {
                    lbVar.getClass();
                    bool = Boolean.FALSE;
                    break;
                } catch (Throwable th) {
                    bool = null;
                    j77.f5.C5(th, "SendHold.limit threw", 2, null, null, 120);
                }
                Boolean bool3 = Boolean.FALSE;
                if (p70.q.H(bool, bool3) && bool3.booleanValue()) {
                    l20.f6 f6Var = l20.f6.INSTANCE;
                    f6Var.getClass();
                    tpVar.H8(f6Var, strHV);
                }
                return Boolean.valueOf(bool != null);
            case 28:
                l28.n nVar = (l28.n) this.CJ;
                tl tlVar = (tl) this.CG;
                p70.b7 b7Var2 = (p70.b7) this.CH;
                if (tlVar != null && (tjVar = tlVar.D) != null && tjVar.B == 1) {
                    z8 = true;
                }
                return new d44.w(null, null, nVar, z8, (l19.gn) b7Var2.CF, 3);
            default:
                tl tlVar2 = (tl) this.CJ;
                p93.d1 d1Var = (p93.d1) this.CG;
                xd xdVar = (xd) this.CH;
                return tlVar2 != null ? new l07.c(tlVar2.D, new l19.dm(d1Var, xdVar, b), (byte) 18) : new l07.c(d1Var, xdVar, (byte) 9);
        }
    }

    public /* synthetic */ j(j9 j9Var, l10.f fVar, tp tpVar, lb lbVar) {
        this.CF = (byte) 27;
        this.CJ = j9Var;
        this.CG = tpVar;
        this.CH = lbVar;
    }

    public /* synthetic */ j(String[] strArr, String str, l02.cz czVar) {
        this.CF = (byte) 22;
        this.CJ = strArr;
        this.CH = str;
        this.CG = czVar;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CG = obj2;
        this.CH = obj3;
    }
}
