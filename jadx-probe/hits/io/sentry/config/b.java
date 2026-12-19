package io.sentry.config;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.view.View;
import android.view.Window;
import b76.r;
import c70.bx;
import c78.db;
import c79.d1;
import c84.dl;
import c89.dx;
import c91.b8;
import c92.b9;
import c92.j;
import c92.k;
import com.anthropic.claude.api.errors.ClaudeApiError$RateLimitApiError;
import com.anthropic.claude.artifact.navigation.ArtifactGallery;
import com.anthropic.claude.chat.navigation.AllChatsList;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.router.model.Destination;
import d08.c6;
import d08.ck;
import d2.fn;
import d21.b0;
import d37.bg;
import d37.jf;
import d44.dj;
import d47.d6;
import d48.c4;
import d48.c5;
import d5.t;
import d51.bq;
import d54.nt;
import d54.xt;
import d55.hz;
import d55.kn;
import d55.m6;
import d55.m7;
import d64.bl;
import d64.c9;
import d64.cd;
import d64.cf;
import d64.cg;
import d64.ch;
import d64.cj;
import d64.cl;
import d64.cn;
import d64.cq;
import d64.cs;
import d64.cv;
import d72.p3;
import d72.p4;
import d72.p5;
import d72.p6;
import d72.p7;
import d72.p8;
import d72.qs;
import d72.qt;
import d72.qv;
import d72.qw;
import d72.qx;
import e4.dc;
import e4.df;
import e4.dn;
import e4.z;
import f3.n;
import g51.p;
import g86.bj;
import g86.cb;
import g86.ds;
import g90.d2;
import h0.jh;
import h0.kt;
import h01.bk;
import h03.bw;
import h14.dv;
import h14.g1;
import h14.g6;
import h14.h9;
import h75.bm;
import h75.kb;
import h9.bf;
import h9.ct;
import h9.l;
import h9.m;
import i22.bh;
import i22.cc;
import j6.s;
import j6.w;
import j83.h0;
import j93.b3;
import j93.b4;
import j93.br;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import k26.b5;
import k3.c0;
import k32.b7;
import k32.bp;
import k32.f5;
import k56.cr;
import k56.k8;
import k63.d0;
import kotlinx.serialization.json.JsonDecodingException;
import l04.fd;
import m4.cm;
import n4.bs;
import org.chromium.net.R;
import p52.b2;
import p52.v;
import p70.q;
import p79.x;
import q15.b1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static Boolean B;

    public static final void B(String str, String str2, boolean z, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1095437880);
        int iBV = g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, str2, i, g51.d.V(bfVar, str, i, i)));
        if (bfVar.C1((iBV & 1169) != 1168, iBV & 1)) {
            if (str != null) {
                bfVar.CD(-1028232755);
                b3 b3Var = b4.B;
                bs bsVar = b4.D(bfVar).W.B.R;
                long jD = k8.D(b4.B(bfVar).D4, ((Boolean) bfVar.Q(k8.B)).booleanValue(), bfVar);
                boolean z8 = false;
                if (z) {
                    bfVar.CD(-448803961);
                    z8 = ((o6.d) bfVar.Q(cm.H)).D7() <= 1.3f;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1028019666);
                    bfVar.Z(false);
                }
                kt.C(str, null, jD, null, 0L, null, null, 0L, null, null, 0L, 2, false, z8 ? 1 : Integer.MAX_VALUE, 0, null, bsVar, bfVar, (iBV >> 3) & 14, 384, 110586);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1027876038);
                bfVar.Z(false);
            }
            if (str2 != null) {
                bfVar.CD(-1027822966);
                e4.m mVar2 = new e4.m(8.0f, true, new f62.bs((byte) 9));
                s sVar = s.CF;
                g51.h.B(bfVar, e4.h.K(sVar, 1), dc.B(mVar2, j6.c.JX, bfVar, 6));
                w wVarD = dn.D(dn.B2(sVar, 2.0f), 1.0f);
                b3 b3Var2 = b4.B;
                z.B(t.K(wVarD, b4.B(bfVar).DJ, n.B), bfVar, 0);
                bs bsVar2 = b4.D(bfVar).W.B.N;
                long jD2 = k8.D(b4.B(bfVar).D4, ((Boolean) bfVar.Q(k8.B)).booleanValue(), bfVar);
                boolean z10 = false;
                if (z) {
                    bfVar.CD(721455069);
                    z10 = ((o6.d) bfVar.Q(cm.H)).D7() <= 1.3f;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(890271896);
                    bfVar.Z(false);
                }
                kt.C(str2, null, jD2, null, 0L, null, null, 0L, null, null, 0L, 2, false, z10 ? 3 : Integer.MAX_VALUE, 0, null, bsVar2, bfVar, (iBV >> 6) & 14, 384, 110586);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1027217350);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cg(str, str2, z, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    public static ClaudeApiError$RateLimitApiError B0(String str, q14.n nVar, q14.c cVar, String str2, Integer num, String str3, Boolean bool, String str4, String str5) throws Throwable {
        b9 b9Var = null;
        if (nVar != null) {
            try {
                try {
                    b9Var = (b9) b1.B0(cVar, nVar, p.C(b9.class), null);
                } catch (JsonDecodingException e) {
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw e;
                    return new ClaudeApiError$RateLimitApiError(nVar == null ? str : null, b9Var, null, str2, str, num, str3, bool, str4, str5, 60);
                }
            } catch (Exception e14) {
                c92.h hVar = k.B;
                z7.d.B1(e14, j.CJ, "RateLimitApiError.rateLimit");
                b9Var = null;
            }
        }
        return new ClaudeApiError$RateLimitApiError(nVar == null ? str : null, b9Var, null, str2, str, num, str3, bool, str4, str5, 60);
    }

    public static final String B1(c6 c6Var) {
        String str;
        String str2 = c6Var.V;
        if (str2 != null) {
            return str2;
        }
        if (B4(c6Var) && ((str = c6Var.B2) == null || x.D1(str))) {
            return c6Var.C;
        }
        return c6Var.T == d08.s.CJ ? "anthropic" : "third_party";
    }

    public static final String B2(c6 c6Var) {
        String str = c6Var.D;
        if (str != null) {
            return ck.B(str);
        }
        return null;
    }

    public static long B3(View view) {
        long j = b64.j.F;
        if (j >= 0) {
            return j;
        }
        Window window = null;
        if ((view != null ? view.getContext() : null) instanceof Activity) {
            Context context = view.getContext();
            context.getClass();
            window = ((Activity) context).getWindow();
        }
        float refreshRate = window != null ? window.getWindowManager().getDefaultDisplay().getRefreshRate() : 60.0f;
        float f = 60.0f;
        if (refreshRate >= 30.0f && refreshRate <= 200.0f) {
            f = refreshRate;
        }
        long j30 = (long) ((1000.0f / f) * 1000000.0f);
        b64.j.F = j30;
        return j30;
    }

    public static final boolean B4(c6 c6Var) {
        Set set = c6Var.R;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((d08.k) it.next()) != d08.k.CF) {
                return true;
            }
        }
        return false;
    }

    public static final boolean B5(fd fdVar) {
        if (fdVar.D != null) {
            return false;
        }
        Destination destination = (Destination) b2.D9(fdVar.C);
        return q.H(destination, AllChatsList.INSTANCE) || q.H(destination, ArtifactGallery.INSTANCE);
    }

    public static final boolean B6(int i) {
        int iX = fn.X(i);
        return iX == 0 || iX == 1;
    }

    public static final qx B7(p8 p8Var) {
        if (p8Var.equals(p3.CH) || p8Var.equals(p6.CH)) {
            return null;
        }
        if (p8Var instanceof p4) {
            p4 p4Var = (p4) p8Var;
            int i = p4Var.B;
            qv qvVar = new qv(i);
            if (i <= 0 || !p4Var.C || p4Var.D) {
                return null;
            }
            return qvVar;
        }
        boolean z = p8Var instanceof p5;
        qs qsVar = qs.CH;
        if (z) {
            p5 p5Var = (p5) p8Var;
            if (p5Var.C) {
                return p5Var.CL() == 0 ? qsVar : new qt(p5Var.CL());
            }
            return null;
        }
        if (!(p8Var instanceof p7)) {
            o80.k.X();
            return null;
        }
        p7 p7Var = (p7) p8Var;
        if (p7Var.K0) {
            return p7Var.CL() == 0 ? qsVar : new qt(p7Var.CL());
        }
        int i24 = p7Var.JX;
        return i24 == 0 ? qw.CH : new qv(i24);
    }

    public static final Bitmap.Config B8(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        return config == null ? Bitmap.Config.ARGB_8888 : config;
    }

    public static final boolean B9(Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }

    public static final boolean BB(r rVar, int i, int i24) {
        if (i <= i24 || !rVar.J) {
            return rVar.H && !rVar.K.contains(Integer.valueOf(i));
        }
        return false;
    }

    public static final boolean BC(c6 c6Var) {
        return !c6Var.R.isEmpty() || c6Var.T == d08.s.CJ;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public static final b5 BD(c6 c6Var, h0 h0Var) {
        String str;
        boolean zEquals;
        boolean z = (h0Var != null ? (dx) h0Var.CJ : null) == dx.CF;
        if (c6Var != null) {
            str = c6Var.B;
        } else {
            str = null;
            if (h0Var != null) {
                str = (String) h0Var.CG;
            }
        }
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            zEquals = lowerCase.equals("6f616b42-0ed8-571e-823f-ee4aca6b7ce9");
        } else if (z) {
            String str2 = (String) h0Var.CH;
            String lowerCase2 = null;
            if (str2 != null) {
                lowerCase2 = str2.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
            }
            zEquals = true;
            if (!q.H(lowerCase2, "visualize")) {
                zEquals = false;
            }
        } else {
            zEquals = false;
        }
        if (zEquals) {
            return b5.CJ;
        }
        b5 b5Var = b5.CK;
        if (z || (c6Var != null && BC(c6Var))) {
            return b5Var;
        }
        d08.s sVar = c6Var != null ? c6Var.T : null;
        if (sVar != null) {
            int iOrdinal = sVar.ordinal();
            if (iOrdinal == 1) {
                return b5.CF;
            }
            if (iOrdinal == 2) {
                return b5.CG;
            }
            if (iOrdinal == 3) {
                return b5Var;
            }
        }
        return b5.CH;
    }

    public static g51.n BF() {
        return p.B(db.class);
    }

    public static g51.n BG() {
        return p.B(d1.class);
    }

    public static g51.n BH() {
        return p.B(c84.h.class);
    }

    public static g51.n BJ() {
        return p.B(dl.class);
    }

    public static g51.n BK() {
        return p.B(b8.class);
    }

    public static g51.n BL() {
        return p.B(d10.b2.class);
    }

    public static g51.n BM() {
        return p.B(d15.b3.class);
    }

    public static g51.n BN() {
        return p.B(b0.class);
    }

    public static g51.n BP() {
        return p.B(d26.s.class);
    }

    public static g51.n BQ() {
        return p.B(d32.q.class);
    }

    public static final Object BR(d02.b bVar, String str, String str2, d02.f fVar, String str3, String str4, String str5, String str6, List list, String str7, String str8, boolean z, p58.f fVar2) {
        p53.d dVarP = v.P();
        dVarP.add(bk.BL("type", "bug_report"));
        dVarP.add(bk.BL("message", str2));
        q14.b bVar2 = q14.c.F;
        b64.q qVar = bVar2.C;
        dVarP.add(bk.BL("device_info", bVar2.C(p.B(d02.f.class), fVar)));
        if (str3 != null) {
            dVarP.add(bk.BL("conversation_uuid", new bp(str3).B));
        }
        if (str4 != null) {
            dVarP.add(bk.BL("code_session_id", j77.z.C0(new f5(str4).B)));
        }
        if (str5 != null) {
            dVarP.add(bk.BL("screen_name", str5));
        }
        if (str6 != null) {
            dVarP.add(bk.BL("rum_session_id", str6));
        }
        if (str7 != null) {
            dVarP.add(bk.BL("thread", str7));
        }
        if (str8 != null) {
            dVarP.add(bk.BL("report_id", new k32.f(str8).B));
        }
        if (z) {
            dVarP.add(bk.BL("pictures_chosen", "true"));
        }
        int i = 0;
        for (Object obj : list) {
            int i24 = i + 1;
            if (i < 0) {
                v.B3();
                throw null;
            }
            d02.g gVar = (d02.g) obj;
            dVarP.add(new cc("screenshots", h0.ct.Q(i, "screenshot_", ".", gVar.B), gVar.C));
            i = i24;
        }
        p53.d dVarJ = v.J(dVarP);
        i22.k kVar = ((d02.c) bVar).B;
        i22.m mVar = new i22.m(bh.CG, "organizations/{organization}/app_feedback");
        mVar.N("organization", str);
        mVar.L(dVarJ);
        mVar.B1 = true;
        return kVar.C(mVar.C(), p.B(d02.d.class), fVar2);
    }

    public static final String BS(d64.j jVar, m mVar) {
        if (jVar.equals(d64.d.CH)) {
            bf bfVar = (bf) mVar;
            return d37.b5.Q(bfVar, -1085437620, R.string._0_resource_name_obfuscated_res_0x7f1400cf, bfVar, false);
        }
        if (jVar.equals(d64.h.CH)) {
            bf bfVar2 = (bf) mVar;
            return d37.b5.Q(bfVar2, -1085434775, R.string._0_resource_name_obfuscated_res_0x7f1400f5, bfVar2, false);
        }
        if (jVar instanceof d64.f) {
            bf bfVar3 = (bf) mVar;
            bfVar3.CD(-1085431907);
            bfVar3.Z(false);
            return ((d64.f) jVar).B;
        }
        if (!jVar.equals(d64.g.CH)) {
            throw d37.b5.W(-1085439065, false, (bf) mVar);
        }
        bf bfVar4 = (bf) mVar;
        return d37.b5.Q(bfVar4, -1085430387, R.string._0_resource_name_obfuscated_res_0x7f1400f2, bfVar4, false);
    }

    public static final void BT(c68.b1 b1Var, int i, boolean z) {
        c68.m.H(b1Var, new bx(i, z ? 2 : 3, (byte) 9));
    }

    public static Enum BV(d59.b3 b3Var, Activity activity, String str, String str2, String str3, xt xtVar) {
        Object objC = xtVar.CG;
        p51.j.F(objC);
        if (xtVar.CH) {
            b3Var = (d59.b3) xtVar.CJ;
        } else {
            xtVar.CJ = b3Var;
            xtVar.CH = true;
            objC = b3Var.C(activity, str, str2, str3, xtVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d59.b2 b2Var = (d59.b2) objC;
        if (b2Var == d59.b2.CF) {
            return d59.bf.CF;
        }
        if (B6(b3Var.B())) {
            return b2Var == d59.b2.CH ? d59.bf.CJ : d59.bf.CH;
        }
        return d59.bf.CG;
    }

    public static final Enum BW(d59.b3 b3Var, Activity activity, String str, String str2, String str3, p58.f fVar) {
        return BV(b3Var, activity, str, str2, str3, new xt(fVar));
    }

    public static /* synthetic */ Enum BX(d59.b3 b3Var, Activity activity, String str, String str2, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return BW(b3Var, activity, str, str2, null, fVar);
    }

    public static final void C(d64.b bVar, cv cvVar, d64.c cVar, p80.n nVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1481014561);
        int iGF = g51.d.GF(bfVar, nVar, i, g51.d.BB(bfVar, cVar, i, g51.d.V(bfVar, cvVar, i, g51.d.F(bfVar, bVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            byte b = 9;
            g51.h.B(bfVar, s.CF, e4.b5.B(new e4.m(2.0f, true, new f62.bs(b)), j6.c.K1, bfVar, 6));
            e4.h.B(null, new e4.m(4.0f, true, new f62.bs(b)), null, j6.c.JZ, 0, 0, i9.k.G(-385125466, new c27.b2(cvVar, bVar, cVar, b), bfVar), bfVar, 1575984, 53);
            G(bVar, nVar, bfVar, (iGF & 14) | ((iGF >> 6) & 112));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg((Object) bVar, (Object) cvVar, (Object) cVar, (Object) nVar, i, (byte) 16);
        }
    }

    public static final void D(float f, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-817131250);
        byte b = 0;
        if (g51.d.J9(bfVar, g51.d.B(bfVar, f, i, i))) {
            l1.bg bgVarG = l1.c.G((l1.h) k37.b.B.getValue(), bfVar);
            b3 b3Var = b4.B;
            t.F(bgVarG, null, e4.q.B6(t.K(dn.W(s.CF, f), b4.B(bfVar).B.DT(), n.C((f / 6.0f) + 0.0f)), (f / 8.0f) + 0.0f), null, null, 0.0f, new k3.s(b4.B(bfVar).B.C8(), 5), bfVar, 56, 56);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs(b, f, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167  */
    /* JADX WARN: Code duplicated, block: B:79:0x0198  */
    public static final void F(final d64.b bVar, final cf cfVar, final Map map, final d64.c cVar, final boolean z, final p69.b bVar2, final p69.b bVar3, final p69.b bVar4, final p69.b bVar5, final p69.b bVar6, m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z8;
        c9 c9Var;
        boolean z10;
        long jDR;
        bf bfVar = (bf) mVar;
        bfVar.CG(1093807606);
        int iH1 = g51.d.H1(bfVar, bVar6, i, g51.d.GX(bfVar, bVar5, i, g51.d.GT(bfVar, bVar4, i, g51.d.GQ(bfVar, bVar3, i, g51.d.GM(bfVar, bVar2, i, g51.d.CC(bfVar, z, i, g51.d.BT(bfVar, cVar, i, g51.d.HB(bfVar, map, i, g51.d.V(bfVar, cfVar, i, g51.d.F(bfVar, bVar, i, i))))))))));
        if (g51.d.J4(bfVar, iH1)) {
            boolean zD = g51.r.D(iH1, 2052) | g51.r.D(iH1, 32);
            if ((iH1 & 896) != 256) {
                z8 = false;
                if ((iH1 & 512) != 0 && bfVar.L(map)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z11 = zD | z8;
            Object objBV = bfVar.BV();
            h9.bs bsVar = l.B;
            k3.b1 b1Var = null;
            int i24 = 2;
            if (z11 || objBV == bsVar) {
                String str = bVar.JZ;
                boolean z12 = bVar.K6;
                boolean zBF = i45.c.BF(cfVar, bVar);
                String str2 = bVar.K1;
                if (bVar.K0 == 1 && !z12 && cVar.B38(str)) {
                    p79.v vVar = cd.C;
                    if (vVar.B(str2)) {
                        if (cVar.D.G != null) {
                            bl blVarD = cd.D(str2, map);
                            if (!vVar.B(blVarD.B)) {
                                List list = blVarD.C;
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : list) {
                                    if (hashSet.add(((d64.c6) obj).C)) {
                                        arrayList.add(obj);
                                    }
                                }
                                int size = arrayList.size();
                                List list2 = blVarD.C;
                                HashSet hashSet2 = new HashSet();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj2 : list2) {
                                    if (hashSet2.add(new b7(((d64.c6) obj2).B))) {
                                        arrayList2.add(obj2);
                                    }
                                }
                                if (size == arrayList2.size()) {
                                }
                            }
                        }
                        c9Var = null;
                    }
                    c9Var = c9.CF;
                } else {
                    c9Var = null;
                }
                c9 c9Var2 = null;
                if (zBF && cVar.D.C && cfVar.F && !cfVar.G) {
                    c9Var2 = c9.CG;
                }
                c9 c9Var3 = null;
                if (cVar.B != null && !z12 && !cVar.B38(str)) {
                    c9Var3 = c9.CH;
                }
                List listC0 = p52.t.C0(new c9[]{c9Var, c9Var2, c9Var3});
                if (((ArrayList) listC0).isEmpty()) {
                    listC0 = null;
                }
                List listS = v.S(c9.CJ);
                if (zBF) {
                    d64.b bVar7 = (d64.b) b2.C3(cfVar.H);
                    if (!cVar.B38(bVar7 != null ? bVar7.JZ : null) && !cVar.D.K) {
                        listS = null;
                    }
                } else {
                    listS = null;
                }
                objBV = p52.t.C0(new List[]{listC0, listS});
                bfVar.CQ(objBV);
            }
            List list3 = (List) objBV;
            if (i45.c.BF(cfVar, bVar)) {
                d64.b bVar8 = (d64.b) b2.C3(cfVar.H);
                z10 = true;
                if (!cVar.B38(bVar8 != null ? bVar8.JZ : null) && !cVar.D.J) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (z10 || !list3.isEmpty()) {
                df dfVarB = dc.B(e4.q.B, j6.c.JX, bfVar, 0);
                s sVar = s.CF;
                g51.h.B(bfVar, sVar, dfVarB);
                if (z10) {
                    bfVar.CD(-1903626953);
                    g98.d dVar = cfVar.G ? g98.d.F.CB : g98.d.F.C9;
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400e8, bfVar);
                    g86.b3 b3Var = g86.b3.H;
                    if (cfVar.G) {
                        bfVar.CD(77151172);
                        b3 b3Var2 = b4.B;
                        jDR = b4.B(bfVar).B.BW();
                    } else {
                        bfVar.CD(77152293);
                        b3 b3Var3 = b4.B;
                        jDR = b4.B(bfVar).B.DR();
                    }
                    bfVar.Z(false);
                    int i39 = iH1 >> 3;
                    cb.B(dVar, strS, n1.x.C(cr.C4(sVar, cfVar.G, null, bfVar, 2), false, (p69.g) g51.r.C(bfVar, g51.r.D(iH1, 32), new nt(cfVar, (byte) 15))), z, false, b3Var, new g86.bf(new k3.b1(jDR), b1Var, i24), null, null, null, null, null, false, null, bVar2, bfVar, (i39 & 7168) | 196608, i39 & 57344, 16272);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1902954904);
                    bfVar.Z(false);
                }
                if (list3.isEmpty()) {
                    bfVar.CD(-1902162296);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1902896500);
                    Object objBV2 = bfVar.BV();
                    if (objBV2 == bsVar) {
                        objBV2 = h9.j.BH(Boolean.FALSE);
                        bfVar.CQ(objBV2);
                    }
                    h9.c6 c6Var = (h9.c6) objBV2;
                    g51.h.B(bfVar, sVar, z.D(j6.c.CF, false));
                    g98.d dVar2 = g98.d.F.DL;
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412bf, bfVar);
                    g86.b3 b3Var4 = g86.b3.H;
                    b3 b3Var5 = b4.B;
                    cb.B(dVar2, strS2, null, z, false, b3Var4, new g86.bf(new k3.b1(b4.B(bfVar).B.DR()), b1Var, i24), null, null, null, null, null, false, null, (p69.b) g51.r.C(bfVar, false, new d56.k(c6Var, (byte) 6)), bfVar, ((iH1 >> 3) & 7168) | 196608, 24576, 16276);
                    bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, false, new d56.k(c6Var, (byte) 7)), new d48.c((Object) list3, bVar3, (Object) bVar4, (p51.d) bVar5, (Object) bVar6, (byte) 7), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar, 48, 0, 131064);
                    bfVar.Z(true);
                    bfVar.Z(false);
                }
                bfVar.Z(true);
            } else {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: d64.cm
                    @Override // p69.j
                    public final Object invoke(Object obj3, Object obj4) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i100 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                io.sentry.config.b.F(bVar, cfVar, map, cVar, z, bVar2, bVar3, bVar4, bVar5, bVar6, (h9.m) obj3, iC2);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iC3 = h9.j.C2(i100 | 1);
                                io.sentry.config.b.F(bVar, cfVar, map, cVar, z, bVar2, bVar3, bVar4, bVar5, bVar6, (h9.m) obj3, iC3);
                                break;
                        }
                        return b2Var;
                    }
                };
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: d64.cm
                @Override // p69.j
                public final Object invoke(Object obj3, Object obj4) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            io.sentry.config.b.F(bVar, cfVar, map, cVar, z, bVar2, bVar3, bVar4, bVar5, bVar6, (h9.m) obj3, iC2);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iC3 = h9.j.C2(i100 | 1);
                            io.sentry.config.b.F(bVar, cfVar, map, cVar, z, bVar2, bVar3, bVar4, bVar5, bVar6, (h9.m) obj3, iC3);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void G(d64.b bVar, p80.n nVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-84871968);
        int iG7 = g51.d.G7(bfVar, nVar, i, g51.d.F(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            int i24 = iG7 & 112;
            String strD7 = j77.ck.D7(bVar.K3, nVar, k55.b1.CL, bfVar, i24 | 384);
            String strD8 = j77.ck.D8(bVar.K3, nVar, bfVar, i24);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400d5, bfVar);
            if (!bVar.K4 || bVar.K6) {
                strS = null;
            }
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1400f0, bfVar);
            if (!bVar.K5) {
                strS2 = null;
            }
            b3 b3Var = b4.B;
            long j = b4.B(bfVar).D;
            String strC9 = b2.C9(p52.t.C0(new String[]{strD8, strS, strS2}), null, null, null, null, 63);
            n4.h hVar = new n4.h();
            hVar.K(b2.C9(p52.t.C0(new String[]{strD7, strS}), " · ", null, null, null, 62));
            if (strS2 != null) {
                hVar.K(" · ");
                int iS = hVar.S(new n4.bh(j, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (c0) null, 65534));
                try {
                    hVar.K(strS2);
                    hVar.P(iS);
                } catch (Throwable th) {
                    hVar.P(iS);
                    throw th;
                }
            }
            n4.l lVarT = hVar.T();
            bs bsVar = b4.D(bfVar).W.B.R;
            kt.D(lVarT, n1.x.C(s.CF, false, (p69.g) g51.r.C(bfVar, bfVar.L(strC9), new hz(strC9, (byte) 6))), k8.D(b4.B(bfVar).D4, ((Boolean) bfVar.Q(k8.B)).booleanValue(), bfVar), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bsVar, bfVar, 0, 0, 262136);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bq((Object) bVar, (Object) nVar, i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x006c  */
    public static final void H(d64.b bVar, d64.cb cbVar, p24.b0 b0Var, cf cfVar, cv cvVar, d64.c cVar, boolean z, p80.n nVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, p69.b bVar5, p69.b bVar6, m mVar, int i, int i24) {
        boolean z8;
        bf bfVar = (bf) mVar;
        bfVar.CG(994643656);
        int iH1 = g51.d.H1(bfVar, bVar3, i, g51.d.GX(bfVar, bVar2, i, g51.d.GT(bfVar, nVar, i, g51.d.DC(bfVar, z, i, g51.d.CT(bfVar, cVar, i, g51.d.CB(bfVar, cvVar, i, g51.d.BT(bfVar, cfVar, i, g51.d.BB(bfVar, b0Var, i, g51.d.V(bfVar, cbVar, i, g51.d.F(bfVar, bVar, i, i))))))))));
        int iGB = g51.d.GB(bfVar, bVar6, i24, g51.d.G7(bfVar, bVar5, i24, g51.d.G5(bfVar, bVar4, i24, i24)));
        if ((306783379 & iH1) == 306783378) {
            z8 = (iGB & 147) != 146;
        }
        if (bfVar.C1(z8, iH1 & 1)) {
            boolean zBF = i45.c.BF(cfVar, bVar);
            int i39 = zBF ? 4 : 3;
            e4.m mVar2 = new e4.m(zBF ? 16.0f : 12.0f, true, new f62.bs((byte) 9));
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, s.CF, e4.b5.B(mVar2, kVar, bfVar, 0));
            bfVar.CD(1754711912);
            o6.d dVar = (o6.d) bfVar.Q(cm.H);
            b3 b3Var = b4.B;
            float fC = d26.g.C(dVar, b4.D(bfVar).W.B.P.B.D, 8.0f, 0.0f);
            bfVar.Z(false);
            f07.x.F(i9.k.G(-1209081199, new d64.ck(bVar, cfVar, cvVar, cVar, z, bVar2, bVar3, bVar4, bVar5, bVar6), bfVar), null, 0, fC, 12.0f, 12.0f, j6.c.JZ, null, null, kVar, false, i9.k.G(798849337, new d52.r(bVar, i39, cvVar, zBF), bfVar), null, i9.k.G(1941308023, new jf((Object) bVar, (Object) cvVar, (Object) cVar, (Object) nVar, (byte) 9), bfVar), bfVar, 807100422, 3120, 5510);
            String str = cfVar.C;
            if (!zBF) {
                str = null;
            }
            String str2 = cfVar.D;
            if (!zBF) {
                str2 = null;
            }
            L(str, str2, cbVar, b0Var, bVar.K6, null, bfVar, (iH1 << 3) & 8064, 32);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cl(bVar, cbVar, b0Var, cfVar, cvVar, cVar, z, nVar, bVar2, bVar3, bVar4, bVar5, bVar6, i, i24);
        }
    }

    public static final void J(w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-768483545);
        if (g51.d.J9(bfVar, g51.d.P(bfVar, wVar, i, 1, i))) {
            byte b = 9;
            e4.m mVar2 = new e4.m(16.0f, true, new f62.bs(b));
            wVar = s.CF;
            w wVarV = V(wVar, bfVar);
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarV, e4.b5.B(mVar2, kVar, bfVar, 6));
            g51.h.B(bfVar, wVar, dc.B(new e4.m(12.0f, true, new f62.bs(b)), j6.c.JZ, bfVar, 54));
            f07.b5.C("", null, null, 40.0f, null, null, bfVar, 6, 54);
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(2.0f, true, new f62.bs(b)), kVar, bfVar, 6));
            b3 b3Var = b4.B;
            S(b4.D(bfVar).W.B.P, 0.4f, bfVar, 48);
            S(b4.D(bfVar).W.B.R, 0.2f, bfVar, 48);
            bfVar.Z(true);
            bfVar.Z(true);
            S(b4.D(bfVar).W.B.N, 0.9f, bfVar, 48);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d51.cc(wVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    public static final void K(final cf cfVar, final cv cvVar, final d64.c cVar, final boolean z, final p80.n nVar, final p69.b bVar, final p69.b bVar2, final p69.g gVar, final p69.b bVar3, final p69.g gVar2, final p69.b bVar4, final boolean z8, final w wVar, final boolean z10, m mVar, final int i, final int i24) {
        boolean z11;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1578482275);
        int iH1 = g51.d.H1(bfVar, gVar2, i, g51.d.GX(bfVar, bVar3, i, g51.d.GT(bfVar, gVar, i, g51.d.GQ(bfVar, bVar2, i, g51.d.GM(bfVar, bVar, i, g51.d.GJ(bfVar, nVar, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, cVar, i, g51.d.V(bfVar, cvVar, i, g51.d.F(bfVar, cfVar, i, i))))))))));
        int iW = g51.d.W(bfVar, z8, i24, g51.d.G5(bfVar, bVar4, i24, i24));
        if ((i24 & 384) == 0) {
            iW |= bfVar.L(wVar) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            iW |= bfVar.M(z10) ? 2048 : 1024;
        }
        if ((306783379 & iH1) == 306783378) {
            z11 = (iW & 1171) != 1170;
        }
        if (bfVar.C1(z11, iH1 & 1)) {
            h9.j.C(k8.B.B(Boolean.valueOf(z10)), i9.k.G(-1934820771, new cq(cfVar, cvVar, z8, wVar, bVar4, cVar, z, bVar2, nVar, bVar, gVar, bVar3, gVar2), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: d64.cr
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    io.sentry.config.b.K(cfVar, cvVar, cVar, z, nVar, bVar, bVar2, gVar, bVar3, gVar2, bVar4, z8, wVar, z10, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void L(String str, String str2, d64.cb cbVar, p24.b0 b0Var, boolean z, w wVar, m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(698591556);
        w wVar2 = wVar;
        int iD5 = g51.d.D5(bfVar, wVar2, i, i24, g51.d.CC(bfVar, z, i, g51.d.BT(bfVar, b0Var, i, g51.d.BB(bfVar, cbVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))));
        if (g51.d.J5(bfVar, iD5)) {
            if ((i24 & 32) != 0) {
                wVar2 = s.CF;
            }
            b3 b3Var = b4.B;
            n8.b2 b2VarC = b4.D(bfVar).C();
            bs bsVar = b4.D(bfVar).W.B.N;
            g51.h.B(bfVar, wVar2, e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            B(str2, str, true, bfVar, ((iD5 << 6) & 896) | (iD5 & 112) | 3078);
            d0.F(null, null, null, null, null, false, null, false, false, null, false, null, null, false, i9.k.G(-1406227887, new dj((Object) b0Var, (Object) cbVar, (Object) b2VarC, z, (Object) bsVar, (byte) 1), bfVar), bfVar, 0, 24576, 16383);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        w wVar3 = wVar2;
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((Object) str, (Object) str2, (Object) cbVar, (Object) b0Var, z, (Object) wVar3, i, i24, (byte) 0);
        }
    }

    public static final void M(d67.m mVar, p69.j jVar, p69.b bVar, p69.b bVar2, p69.b bVar3, m mVar2, int i) {
        bf bfVar = (bf) mVar2;
        bfVar.CG(1421143564);
        int iGJ = g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, mVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            c68.b1 b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
            l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(b1Var), new d51.cq(b1Var, (byte) 2)), bfVar, 0);
            boolean z = jVar != null;
            g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
            boolean zN = bfVar.N(b2Var);
            boolean z8 = true;
            if ((((iGJ & 14) ^ 6) <= 4 || !bfVar.L(mVar)) && (iGJ & 6) != 4) {
                z8 = false;
            }
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.M(z) | z8 | zN, new d03.b0((Object) b2Var, (Object) mVar, z, (byte) 6));
            byte b = 0;
            d67.b0 b0Var = (d67.b0) l01.b.Q(p70.b8.B(d67.b0.class), l01.b.L(p70.b8.B(d67.b0.class)), null, gVar, bfVar, 4);
            d67.h hVarP8 = b0Var.P8();
            int i24 = b0Var.KX;
            if (hVarP8 instanceof d67.g) {
                bfVar.CD(-80614973);
                h9.j.L(bfVar, hVarP8, (p69.j) g51.r.C(bfVar, g51.r.D(iGJ, 32) | bfVar.L(hVarP8), new c67.t(jVar, (d67.g) hVarP8, (byte) 21)));
            } else {
                bfVar.CD(1795986742);
            }
            bfVar.Z(false);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14020e, bfVar);
            g6 g6VarC4 = f93.h.C4(h9.CG, null, null, false, null, false, (p69.b) g51.r.C(bfVar, bfVar.L(b0Var), new d67.j(b0Var, b)), null, null, null, null, bVar3, bfVar, 6, (iGJ >> 6) & 896, 4030);
            Object objBV = bfVar.BV();
            if (objBV == l.B) {
                objBV = d37.b5.F(bfVar);
            }
            jh jhVar = (jh) objBV;
            int iX = fn.X(i24);
            int i39 = R.string._0_resource_name_obfuscated_res_0x7f140251;
            if (iX != 0) {
                i39 = R.string._0_resource_name_obfuscated_res_0x7f140250;
            }
            String strS2 = g35.f.S(i39, bfVar);
            g1 g1Var = g1.B;
            dv.B(g6VarC4, strS2, null, g1.B0(bfVar), false, null, null, 0, null, null, null, null, null, null, jhVar, null, false, false, false, false, 0.0f, i9.k.G(256516494, new d51.cg((Object) hVarP8, (Object) b0Var, (Object) g6VarC4, (Object) bVar2, (Object) bVar, (Object) bVar3, (Object) strS, (Object) mVar, (byte) 1), bfVar), bfVar, 8, 24576, 48, 2080756);
            if (((Boolean) b0Var.KV.getValue()).booleanValue()) {
                bfVar.CD(1800203858);
                boolean z10 = b0Var.PL() == 2;
                int i100 = R.string._0_resource_name_obfuscated_res_0x7f14027b;
                if (z10) {
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f140278;
                }
                String strS3 = g35.f.S(i100, bfVar);
                int i101 = R.string._0_resource_name_obfuscated_res_0x7f14027a;
                if (z10) {
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f140277;
                    if (i24 == 1) {
                        i101 = R.string._0_resource_name_obfuscated_res_0x7f14106a;
                    }
                }
                String strS4 = g35.f.S(i101, bfVar);
                int i102 = R.string._0_resource_name_obfuscated_res_0x7f140279;
                if (z10) {
                    i102 = R.string._0_resource_name_obfuscated_res_0x7f140276;
                }
                d2.R(strS3, strS4, g35.f.S(i102, bfVar), bj.CH, (p69.b) g51.r.C(bfVar, bfVar.L(b0Var) | bfVar.L(strS), new kn(b0Var, strS, (byte) 23)), (p69.b) g51.r.C(bfVar, bfVar.L(b0Var) | bfVar.L(strS), new d67.j(b0Var, strS)), null, null, null, false, false, null, null, null, false, null, null, false, null, false, false, bfVar, 3072, 0, 0, 4194240);
                bfVar.Z(false);
            } else {
                bfVar.CD(1801161014);
                bfVar.Z(false);
            }
            f89.p.D(b0Var.K4, jhVar, bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d48.d((Object) mVar, (Object) jVar, bVar, (Object) bVar2, (Object) bVar3, i, (byte) 8);
        }
    }

    public static final void N(int i, d67.f fVar, boolean z, p69.b bVar, i9.d dVar, w wVar, m mVar, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-605755872);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(fn.X(i)) ? 4 : 2) | i24;
        }
        int iD5 = g51.d.D5(bfVar, wVar, i24, 0, g51.d.GJ(bfVar, dVar, i24, g51.d.GF(bfVar, bVar, i24, g51.d.BC(bfVar, z, i24, g51.d.V(bfVar, fVar, i24, i39)))));
        if (g51.d.J5(bfVar, iD5)) {
            g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(8.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 6));
            dVar.invoke(bfVar, Integer.valueOf((iD5 >> 12) & 14));
            int iX = fn.X(i);
            int i100 = R.string._0_resource_name_obfuscated_res_0x7f14024a;
            if (iX != 0) {
                i100 = R.string._0_resource_name_obfuscated_res_0x7f140249;
            }
            String strS = g35.f.S(i100, bfVar);
            b3 b3Var = b4.B;
            long jDR = b4.B(bfVar).B.DR();
            bs bsVar = b4.D(bfVar).W.B.P;
            s sVar = s.CF;
            kt.C(strS, n1.x.C(e4.q.BB(sVar, 0.0f, 12.0f, 0.0f, 0.0f, 13), false, (p69.g) g51.r.C(bfVar, false, new m6((byte) 26))), jDR, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, 0, 0, 131064);
            kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140247, bfVar), null, b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, b4.D(bfVar).W.B.N, bfVar, 0, 0, 131066);
            if (z) {
                bfVar.CD(-2104982368);
                kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14024b, bfVar), null, b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, b4.D(bfVar).W.B.N, bfVar, 0, 0, 131066);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2104817076);
                bfVar.Z(false);
            }
            d67.b1 b1Var = fVar.JZ;
            int i101 = R.string._0_resource_name_obfuscated_res_0x7f141301;
            if (b1Var == null) {
                i101 = R.string._0_resource_name_obfuscated_res_0x7f140245;
            }
            ds.B(g35.f.S(i101, bfVar), fVar.JX, dn.H(e4.q.BB(sVar, 0.0f, 16.0f, 0.0f, 0.0f, 13), 1.0f), false, null, null, null, null, null, null, 0, null, null, false, bVar, bfVar, 384, (iD5 << 6) & 458752, 32760);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d67.k(i, (g51.c) fVar, z, bVar, (p51.d) dVar, (Object) wVar, i24, (byte) 0);
        }
    }

    public static final void P(String str, p69.b bVar, List list, p69.b bVar2, g94.t tVar, p69.b bVar3, i9.d dVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1244839600);
        int iF4 = g51.d.F4(bfVar, wVar, i, 0, g51.d.GQ(bfVar, dVar, i, g51.d.GM(bfVar, bVar3, i, g51.d.HJ(bfVar, tVar, i, g51.d.GF(bfVar, bVar2, i, g51.d.HB(bfVar, list, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))))));
        if (g51.d.JB(bfVar, iF4)) {
            g51.h.B(bfVar, dn.H(wVar, 1.0f), e4.b5.B(new e4.m(16.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar, 54));
            dVar.invoke(bfVar, Integer.valueOf((iF4 >> 18) & 14));
            s sVar = s.CF;
            if (tVar != null) {
                bfVar.CD(-1983978372);
                int i24 = iF4 >> 12;
                g94.r.B(tVar, bVar3, dn.H(sVar, 1.0f), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141301, bfVar), bfVar, (i24 & 14) | 392 | (i24 & 112), 0);
                bfVar.Z(false);
            } else if (str == null) {
                bfVar.CD(-1983973304);
                h02.m.B(null, h02.s.JX, 0L, false, false, bfVar, 48, 29);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1373532287);
                b3 b3Var = b4.B;
                kt.C(str, n1.x.C(dn.H(sVar, 1.0f), false, (p69.g) g51.r.C(bfVar, false, new m6((byte) 25))), b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, b4.D(bfVar).W.B.N, bfVar, iF4 & 14, 0, 130040);
                if (bVar != null) {
                    bfVar.CD(-1983956510);
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412d1, bfVar), null, false, null, g86.bp.CH, null, null, null, null, 0, null, null, null, bVar, bfVar, 24576, (iF4 << 6) & 7168, 8174);
                } else {
                    bfVar.CD(-1373009720);
                }
                bfVar.Z(false);
                if (list.isEmpty()) {
                    bfVar.CD(-1372524632);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1372950355);
                    g86.cl.F(null, 0.0f, false, false, null, 0, 0.0f, true, null, i9.k.G(362270389, new b63.k(list, bVar2, (byte) 12), bfVar), bfVar, 12582912, 6, 895);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new m7(str, bVar, list, bVar2, tVar, bVar3, dVar, wVar, i);
        }
    }

    public static final void Q(p69.b bVar, g53.m mVar, i9.d dVar, m mVar2, int i) {
        bf bfVar = (bf) mVar2;
        bfVar.CG(729243289);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(1) ? 4 : 2) | i;
        }
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.HC(bfVar, mVar, i, 4, g51.d.G7(bfVar, bVar, i, i24)));
        if (g51.d.JC(bfVar, iGF)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                mVar = (g53.m) g17.b.C(g53.m.class, bfVar);
            } else {
                bfVar.C4();
            }
            int i39 = iGF & (-897);
            bfVar.B0();
            bm.P(kb.CJ, bVar, mVar, i9.k.G(1012621084, new d6((d47.cs) l01.b.Q(p70.b8.B(d47.cs.class), l01.b.L(p70.b8.B(d47.cs.class)), null, (p69.g) g51.r.C(bfVar, false, new d2.w((byte) 18)), bfVar, 4), dVar, (byte) 0), bfVar), bfVar, (i39 & 14) | 3072 | (i39 & 112) | 512, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.q(bVar, mVar, dVar, i);
        }
    }

    public static final void R(i9.d dVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1705657192);
        byte b = 2;
        if (g51.d.J9(bfVar, g51.d.G5(bfVar, dVar, i, i))) {
            byte b44 = 26;
            h9.j.D(new h9.cs[]{br.B.B((p69.b) g51.r.C(bfVar, false, new d37.db(b44))), g87.l.B.B((p69.b) g51.r.C(bfVar, false, new d37.db(b44)))}, i9.k.G(-965618008, new c5(dVar, b), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c4(dVar, i, b);
        }
    }

    public static final void S(bs bsVar, float f, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1885789247);
        byte b = 0;
        if (g51.d.J6(bfVar, g51.d.R(bfVar, f, i, g51.d.F(bfVar, bsVar, i, i)))) {
            b3 b3Var = b4.B;
            long jP = b4.B(bfVar).B.P();
            w wVarH = dn.H(s.CF, f);
            b4.B.getClass();
            h02.bk.X(3078, 0, jP, bfVar, i9.k.G(2036777491, new ch(bsVar, b), bfVar), k0.l.D(wVarH, b3.D), false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cj(b, f, i, bsVar);
        }
    }

    public static c09.b3 T(ConnectivityManager connectivityManager, NetworkRequest networkRequest, p69.g gVar) {
        c13.f fVar = new c13.f(gVar);
        p70.b2 b2Var = new p70.b2();
        byte b = 1;
        try {
            c08.b1 b1VarD = c08.b1.D();
            String str = c13.s.B;
            b1VarD.getClass();
            connectivityManager.registerNetworkCallback(networkRequest, fVar);
            b2Var.CF = true;
        } catch (SecurityException e) {
            c08.b1.D().C(c13.s.B, "NetworkRequestConstraintController couldn't register callback", e);
            ((b7.b2) gVar).invoke(new c13.c(7));
        } catch (RuntimeException e14) {
            if (!p79.b5.BW(e14.getClass().getName(), "TooManyRequestsException", false)) {
                throw e14;
            }
            c08.b1 b1VarD2 = c08.b1.D();
            String str2 = c13.s.B;
            b1VarD2.getClass();
            ((b7.b2) gVar).invoke(new c13.c(7));
        }
        return new c09.b3(b2Var, connectivityManager, fVar, b);
    }

    public static final w V(w wVar, m mVar) {
        long j;
        w wVarH = dn.H(wVar, 1.0f);
        b3 b3Var = b4.B;
        b4.B.getClass();
        f3.l lVar = b3.N;
        long jD = h12.c.D(mVar, 6);
        h9.b7 b7Var = k8.B;
        bf bfVar = (bf) mVar;
        if (((Boolean) bfVar.Q(b7Var)).booleanValue()) {
            bfVar.CD(-2065350751);
            j = b4.B(bfVar).DJ;
        } else {
            bfVar.CD(-2065349511);
            j = b4.B(bfVar).DG;
        }
        bfVar.Z(false);
        return e4.q.B6(k8.B(g87.f.C(wVarH, lVar, false, jD, j, 0.0f, bfVar, 384, 16), ((Boolean) bfVar.Q(b7Var)).booleanValue(), null, bfVar, 0, 2), 16.0f);
    }

    public static final void W(q41.w wVar, String str, Map map, p69.b bVar) {
        try {
            wVar.B5((q41.bf) bVar.invoke());
        } catch (Exception e) {
            g59.b1.M(g59.b1.B, new SilentException(j7.b.V(str, " (", i3.b.B4(e), ")")), null, g59.z.CG, map, null, 50);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0019  */
    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0082 A[EDGE_INSN: B:45:0x0082->B:35:0x0082 BREAK  A[LOOP:1: B:24:0x0054->B:52:0x0054], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0068 A[SYNTHETIC] */
    public static final List X(b02.g gVar, int i, int i24) {
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        p51.k kVar;
        Iterator it;
        int iIntValue;
        boolean z;
        TreeMap treeMap2;
        if (i == i24) {
            return p52.b9.CF;
        }
        boolean z8 = i24 > i;
        ArrayList arrayList = new ArrayList();
        do {
            if (z8) {
                if (i >= i24) {
                    return arrayList;
                }
                linkedHashMap = gVar.CF;
                if (z8) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap2 == null) {
                        kVar = null;
                    } else {
                        kVar = new p51.k(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap != null) {
                        kVar = new p51.k(treeMap, treeMap.keySet());
                    } else {
                        kVar = null;
                    }
                }
                if (kVar != null) {
                    return null;
                }
                Map map = (Map) kVar.CF;
                it = ((Iterable) kVar.CG).iterator();
                while (true) {
                    iIntValue = i;
                    z = false;
                    if (it.hasNext()) {
                        break;
                    }
                    iIntValue = ((Number) it.next()).intValue();
                    if (!z8) {
                        if (i24 <= iIntValue && iIntValue < i) {
                            Object obj = map.get(Integer.valueOf(iIntValue));
                            obj.getClass();
                            arrayList.add(obj);
                            z = true;
                            break;
                        }
                    } else if (i + 1 <= iIntValue && iIntValue <= i24) {
                        Object obj2 = map.get(Integer.valueOf(iIntValue));
                        obj2.getClass();
                        arrayList.add(obj2);
                        z = true;
                        break;
                    }
                }
                i = iIntValue;
            } else {
                if (i <= i24) {
                    return arrayList;
                }
                linkedHashMap = gVar.CF;
                if (z8) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap2 == null) {
                        kVar = null;
                    } else {
                        kVar = new p51.k(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                    if (treeMap != null) {
                        kVar = new p51.k(treeMap, treeMap.keySet());
                    } else {
                        kVar = null;
                    }
                }
                if (kVar != null) {
                    return null;
                }
                Map map2 = (Map) kVar.CF;
                it = ((Iterable) kVar.CG).iterator();
                while (true) {
                    iIntValue = i;
                    z = false;
                    if (it.hasNext()) {
                        break;
                        break;
                    }
                    iIntValue = ((Number) it.next()).intValue();
                    if (!z8) {
                        if (i + 1 <= iIntValue) {
                            continue;
                        }
                    } else if (i24 <= iIntValue) {
                        continue;
                    }
                }
                i = iIntValue;
            }
        } while (z);
        return null;
    }

    public static final bs Z(bs bsVar) {
        return bs.B(bsVar, 0L, 0L, null, null, null, null, 0L, new o1.c(b2.CZ(v.S(new o1.b("zxx")), o1.d.B.N())), null, 0, 0, 0L, null, null, null, 0, 2, 12581887);
    }
}
