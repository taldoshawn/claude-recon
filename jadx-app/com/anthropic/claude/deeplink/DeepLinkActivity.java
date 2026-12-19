package com.anthropic.claude.deeplink;

import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import b05.dr;
import b6.s;
import c48.m;
import c70.df;
import c70.kw;
import c70.nd;
import c70.pm;
import c70.x0;
import c70.x1;
import com.anthropic.claude.core.di.DiException;
import com.anthropic.claude.mainactivity.MainActivity;
import d54.bl8;
import d54.km;
import d54.ss;
import e37.c6;
import f04.dp;
import f04.fh;
import f04.fx;
import f07.bb;
import f07.bv;
import f24.d;
import f41.kp;
import f52.b4;
import f52.b9;
import f84.dm;
import f88.g6;
import f92.gt;
import g16.p;
import g28.c;
import g28.n;
import g31.l;
import g39.t;
import g59.z;
import g74.b1;
import g81.f;
import g81.g;
import h34.fn;
import h34.fp;
import h75.bs;
import h94.cv;
import h94.d4;
import h94.d9;
import i02.dl;
import i93.c4;
import j63.cf;
import j77.w;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import k32.bp;
import k32.cm;
import k54.bn;
import k56.c2;
import k56.n4;
import k64.k;
import org.chromium.net.R;
import p51.h;
import p51.j;
import p52.b2;
import p52.bh;
import p52.v;
import p70.q;
import p90.cx;
import p93.cl;
import z9.c0;

/* JADX INFO: loaded from: classes5.dex */
public class DeepLinkActivity extends s implements p {
    public static final /* synthetic */ int K1 = 0;
    public Intent CN;
    public cx CP;
    public dl JZ;
    public boolean K0;
    public final h CF = j.C(1, new d(this, 14));
    public final h CG = j.C(1, new d(this, 15));
    public final h CH = j.C(1, new d(this, 16));
    public final h CJ = j.C(1, new d(this, 17));
    public final h CK = j.C(1, new d(this, 18));
    public final h CL = j.C(1, new d(this, 19));
    public final h CM = j.C(1, new d(this, 20));
    public final p52.s JX = new p52.s();

    public static void B2(int i, Exception exc) {
        g31.j jVar = g31.j.CG;
        m mVar = l.B;
        if (mVar != null && mVar.H(jVar)) {
            mVar.J(jVar, "Claude", j7.b.V("Share forward failed (", g6.F(i), "): ", bb.BN(exc)));
        }
        boolean z = exc instanceof SecurityException;
        dp.C8(v.T("deeplink_share_forward", g6.F(i), z ? "denied" : "failed"), z.CG, z ? "Share dropped: no access to a shared URI" : "Share dropped: its forward failed: ".concat(i3.b.B4(exc)), null, false, null, null, 248);
    }

    public static String B5(Uri uri) {
        String str;
        cl clVar = b4.JX;
        b4 b4VarBZ = fh.BZ(uri);
        if (b4VarBZ != null && (str = b4VarBZ.C) != null) {
            return str;
        }
        String string = uri.toString();
        string.getClass();
        if (f08.b.BP(string)) {
            return g65.m.B5(string, "state");
        }
        return null;
    }

    public static boolean L(Intent intent) {
        if (c.R(intent, "android.intent.extra.STREAM")) {
            return true;
        }
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            Iterable iterableX = p76.v.X(0, clipData.getItemCount());
            if (!(iterableX instanceof Collection) || !((Collection) iterableX).isEmpty()) {
                Iterator it = iterableX.iterator();
                while (((p76.m) it).CH) {
                    if (clipData.getItemAt(((bh) it).nextInt()).getUri() != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void Q(Intent intent) {
        intent.setAction("android.intent.action.SEND");
        intent.removeExtra("android.intent.extra.STREAM");
        intent.removeExtra("android.intent.extra.SUBJECT");
        intent.setClipData(i93.m.T());
        Uri data = intent.getData();
        if (q.H(data != null ? data.getScheme() : null, "content")) {
            String type = intent.getType();
            if (type == null) {
                type = "*/*";
            }
            intent.setDataAndType(null, type);
        }
        intent.removeFlags(3);
        intent.putExtra("com.anthropic.claude.intent.extra.SHARE_ATTACHMENT_DROPPED", true);
    }

    public final String B0() {
        Set set = t.B;
        Intent intent = getIntent();
        intent.getClass();
        return t.C(c.Q(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"));
    }

    public final void B1(Intent intent) {
        g16.m mVar;
        bn bnVar;
        Uri data;
        String string;
        String strJ;
        if (c.V(intent) || !q.H(intent.getAction(), "android.intent.action.VIEW")) {
            return;
        }
        ComponentName component = intent.getComponent();
        if (q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity") || (mVar = g16.q.C) == null || (bnVar = (bn) mVar.J().J(bn.class, null)) == null || (data = intent.getData()) == null || (string = data.toString()) == null) {
            return;
        }
        if (g65.m.X(string, "claude", true)) {
            List list = d9.B;
            strJ = d9.J(string);
        } else {
            if ((!g65.m.X(string, "https", true) && !g65.m.X(string, "http", true)) || !fx.BV(string)) {
                return;
            }
            g65.m mVar2 = new g65.m(string);
            if (n.K(string) == null) {
                mVar2 = null;
            }
            strJ = null;
            if (mVar2 != null) {
                strJ = mVar2.B;
            }
        }
        if (strJ == null) {
            strJ = null;
        }
        bnVar.B(strJ, new gt(this, intent, (byte) 26));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    public void B3(Intent intent, d4 d4Var) throws Exception {
        boolean z;
        boolean z8;
        boolean z10;
        g16.m mVar;
        k64.n nVar;
        j63.bb bbVar;
        CharSequence charSequenceF;
        g16.m mVar2;
        bs bsVar;
        g21.t tVar;
        g21.t tVar2;
        String type;
        try {
            startActivity(intent);
        } catch (Exception e) {
            if (!b2.BQ(cv.B, intent.getAction())) {
                if (!(e instanceof SecurityException) || Build.VERSION.SDK_INT < 36) {
                    throw e;
                }
                dp.C8(v.T("deeplink_forward_refused", h94.b.D(intent) ? "from_app_only_entry" : "from_exported_entry"), z.CG, "Android refused to pass a link or tap on to MainActivity. Only its action and address go on, so the app may not open what was tapped", e, false, null, null, 232);
                Intent intent2 = new Intent(intent.getAction(), intent.getData(), this, MainActivity.class);
                intent2.setFlags(872415232);
                startActivity(h94.b.G(intent2, d4.CF));
                return;
            }
            B2(1, e);
            boolean z11 = e instanceof SecurityException;
            if (L(intent) && (type = intent.getType()) != null) {
                z = c4.BK(type);
            }
            int i = R.string._0_resource_name_obfuscated_res_0x7f1413db;
            if (z) {
                i = R.string._0_resource_name_obfuscated_res_0x7f1413d6;
            }
            if (!z11) {
                z8 = false;
            } else if (intent.getType() == null) {
                Uri data = intent.getData();
                if (!q.H(data != null ? data.getScheme() : null, "content")) {
                    z8 = false;
                } else if (i93.m.BZ(intent).isEmpty()) {
                    z8 = false;
                } else {
                    mVar2 = g16.q.C;
                    bsVar = null;
                    if (mVar2 != null && (tVar2 = (g21.t) mVar2.J().J(g21.t.class, null)) != null) {
                        bsVar = new bs(tVar2);
                    }
                    z8 = true;
                    if (bsVar != null) {
                        tVar = bsVar.B;
                        cf.C.getClass();
                        if (!g21.p.N(tVar, cf.P())) {
                            z8 = false;
                        }
                    }
                }
            } else if (i93.m.BZ(intent).isEmpty()) {
                mVar2 = g16.q.C;
                bsVar = null;
                if (mVar2 != null) {
                    bsVar = new bs(tVar2);
                }
                z8 = true;
                if (bsVar != null) {
                    tVar = bsVar.B;
                    cf.C.getClass();
                    if (!g21.p.N(tVar, cf.P())) {
                        z8 = false;
                    }
                }
            } else {
                z8 = false;
            }
            boolean zH = q.H(intent.getAction(), "android.intent.action.SEND");
            if (!L(intent) || (charSequenceF = c.F(intent, "android.intent.extra.TEXT")) == null || j63.j.C(charSequenceF.toString(), (2 & 2) == 0 ? df.PROCESS_TEXT : null, (2 & 4) == 0).JX.length() <= 0 || !(zH || z8)) {
                z10 = false;
            } else {
                try {
                    Q(intent);
                    startActivity(intent);
                    z10 = true;
                } catch (Exception e14) {
                    B2(2, e14);
                    z10 = false;
                    mVar = g16.q.C;
                    if (!z10) {
                        startActivity(P());
                    }
                    if (z10 || !zH) {
                        if (mVar != null || (nVar = (k64.n) mVar.J().J(k64.n.class, null)) == null) {
                        }
                        j78.cf.CK(nVar, i, null, k.CG, null, false, 26);
                        return;
                    }
                    if (!z8 || mVar == null || (bbVar = (j63.bb) mVar.J().J(j63.bb.class, null)) == null) {
                        return;
                    }
                    bbVar.H.G(z ? j63.p.CH : j63.v.CH);
                    return;
                }
            }
            mVar = g16.q.C;
            if (!z10) {
                startActivity(P());
            }
            if (z10) {
            }
            if (mVar != null) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    public final void B4() {
        d4 d4VarN;
        boolean zB;
        Intent intent = this.CN;
        if (intent == null) {
            return;
        }
        this.CN = null;
        if (h94.b.D(intent)) {
            d4VarN = d4.CF;
        } else {
            if (h94.b.D(intent)) {
                zB = cv.B(intent);
            } else {
                zB = true;
                if (h94.b.K(intent) == null) {
                    zB = false;
                }
            }
            if (zB) {
                d4VarN = h94.b.N(this);
            } else {
                d4VarN = d4.CF;
            }
        }
        B6(intent, d4VarN);
    }

    public final void B6(Intent intent, d4 d4Var) {
        b1 b1VarB;
        Object next;
        ActivityManager.AppTask appTask;
        Intent intentG = h94.b.G(intent, d4Var);
        if (Build.VERSION.SDK_INT >= 30 && h94.b.D(intentG) && g16.q.C != null) {
            try {
                h56.d dVarCB = f89.p.CB(intentG);
                if (dVarCB != null && (b1VarB = ((bl8) ((km) this.CG.getValue())).B(dVarCB)) != null) {
                    int i = b1VarB.B;
                    List listCB = p78.t.CB(c.B(this));
                    if (listCB.size() >= 2) {
                        Iterator it = listCB.iterator();
                        do {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            } else {
                                next = it.next();
                            }
                        } while (c.G((ActivityManager.RecentTaskInfo) ((p51.k) next).CG) != i);
                        p51.k kVar = (p51.k) next;
                        if (kVar != null && (appTask = (ActivityManager.AppTask) kVar.CF) != null) {
                            appTask.startActivity(this, intentG, null);
                            return;
                        }
                    }
                }
            } catch (RuntimeException e) {
                if ((e instanceof NullPointerException) && w.B9((NullPointerException) e)) {
                    return;
                }
            }
        }
        B3(intentG, d4Var);
    }

    public final Object B7(Uri uri, g36.q qVar) {
        Object objB = qVar.CG;
        boolean z = false;
        try {
            if (!qVar.CH) {
                j.F(objB);
                String strB5 = B5(uri);
                if (strB5 == null) {
                    strB5 = "";
                }
                if (strB5.length() > 0) {
                    b9 b9Var = (b9) this.CJ.getValue();
                    qVar.CH = true;
                    f52.bb bbVar = (f52.bb) b9Var;
                    bbVar.getClass();
                    objB = bbVar.B(strB5, new f44.dp(bbVar, qVar, (byte) 4));
                    p59.b bVar = p59.b.CF;
                    if (objB == bVar) {
                        return bVar;
                    }
                }
                return Boolean.valueOf(z);
            }
            j.F(objB);
            if (!((Boolean) objB).booleanValue()) {
                z = true;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            dp.C8(v.S("deeplink_connector_callback_check"), z.CG, ss.N("Connector or GitHub callback kept in the app: could not check who started the sign-in (", i3.b.B4(e14), ")"), e14, false, null, null, 232);
        }
        return Boolean.valueOf(z);
    }

    public final void B8() {
        Object next;
        Intent intent = getIntent();
        intent.getClass();
        String strQ = c.Q(intent, "com.anthropic.claude.intent.extra.QUICK_ACTION");
        if (strQ == null) {
            return;
        }
        p52.d dVar = new p52.d(x1.CM, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            } else {
                next = dVar.next();
            }
        } while (!q.H(((x1) next).name(), strQ));
        x1 x1Var = (x1) next;
        if (x1Var == null) {
            x1Var = x1.UNSPECIFIED;
        }
        c68.m.H(S(), new x0(x1Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (k54.g.M(r5, r1, "DeepLinkActivity", true, h94.d9.H(r0)) == true) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean H(android.net.Uri r6) {
        /*
            r5 = this;
            g16.m r0 = g16.q.C
            r2 = 0
            if (r0 == 0) goto L6c
            g16.b2 r0 = r0.J()
            java.lang.Class<k54.bc_> r1 = k54.bc_.class
            java.lang.Object r0 = r0.J(r1, r2)
            k54.bc_ r0 = (k54.bc_) r0
            if (r0 == 0) goto L6c
            java.lang.String r1 = r6.toString()
            r1.getClass()
            boolean r0 = k54.bd.B(r0, r1)
            r4 = 1
            if (r0 != 0) goto L25
            r5.R()
            return r4
        L25:
            java.lang.String r6 = r6.toString()
            r6.getClass()
            android.net.Uri r0 = android.net.Uri.parse(r6)
            r0.getClass()
            boolean r1 = h94.d9.H(r6)
            java.lang.String r3 = "DeepLinkActivity"
            boolean r0 = k54.g.M(r5, r0, r3, r4, r1)
            if (r0 != 0) goto L58
            java.util.List r0 = h94.d9.B
            java.lang.String r0 = h94.d9.N(r6)
            if (r0 == 0) goto L6c
            android.net.Uri r1 = android.net.Uri.parse(r0)
            r1.getClass()
            boolean r0 = h94.d9.H(r0)
            boolean r0 = k54.g.M(r5, r1, r3, r4, r0)
            if (r0 != r4) goto L6c
        L58:
            android.content.Intent r0 = r5.getIntent()
            r0.getClass()
            boolean r0 = r5.Z(r0)
            if (r0 != 0) goto L68
            r5.moveTaskToBack(r4)
        L68:
            r5.R()
            return r4
        L6c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.deeplink.DeepLinkActivity.H(android.net.Uri):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    public final void K(boolean z, p69.b bVar) throws IOException {
        boolean z8;
        if (!q.H(getIntent().getAction(), "android.intent.action.VIEW")) {
            bVar.invoke();
            return;
        }
        Uri data = getIntent().getData();
        if (data != null) {
            Uri uri = Uri.parse(data.toString());
            String string = uri.toString();
            string.getClass();
            if (n.K(string) == null) {
                uri = null;
            }
            if (uri != null) {
                String scheme = uri.getScheme();
                String lowerCase = null;
                if (scheme != null) {
                    lowerCase = scheme.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                if (!q.H(lowerCase, "http") && !q.H(lowerCase, "https")) {
                    bVar.invoke();
                    return;
                }
                String strB = null;
                if (uri.getUserInfo() == null) {
                    String encodedPath = uri.getEncodedPath();
                    if (encodedPath == null) {
                        encodedPath = "";
                    }
                    strB = n.B(encodedPath);
                }
                if (strB == null) {
                    bVar.invoke();
                    return;
                }
                byte b = 0;
                byte b44 = 29;
                if (q.H(uri.getFragment(), "no_universal_links")) {
                    if (H(uri)) {
                        return;
                    }
                    String strB5 = B5(uri);
                    if (strB5 != null) {
                        z8 = strB5.length() == 0;
                    }
                    if (z8) {
                        bVar.invoke();
                        return;
                    }
                    cx cxVarBF = p90.b9.BF(c0.G(this), null, 2, new kp(this, uri, new f(this, bVar, b), b44), 1);
                    this.CP = cxVarBF;
                    cxVarBF.C4();
                    return;
                }
                if (z && uri.getFragment() == null) {
                    String strB6 = B5(uri);
                    boolean z10 = true;
                    if (strB6 != null && strB6.length() != 0) {
                        z10 = false;
                    }
                    if (!z10) {
                        cx cxVarBF2 = p90.b9.BF(c0.G(this), null, 2, new kp(this, uri, new dm(bVar, this, uri, (byte) 28), b44), 1);
                        this.CP = cxVarBF2;
                        cxVarBF2.C4();
                        return;
                    }
                }
                bVar.invoke();
                return;
            }
        }
        bVar.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0093, please report this as an issue */
    public final Intent M() {
        g16.m mVar;
        boolean z;
        g21.t tVar;
        Intent intent = getIntent();
        intent.getClass();
        c.S(intent);
        Intent intent2 = getIntent();
        intent2.getClass();
        intent2.removeExtra("com.anthropic.claude.intent.extra.KEPT_TITLE");
        Intent intent3 = getIntent();
        intent3.getClass();
        Intent intent4 = getIntent();
        intent4.getClass();
        ComponentName component = intent4.getComponent();
        Intent intentBB = g04.b.BB(intent3, new ComponentName(this, q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity") ? "com.anthropic.claude.mainactivity.AppOnlyMainActivity" : MainActivity.class.getName()));
        dl dlVar = this.JZ;
        g16.m mVar2 = g16.q.C;
        bs bsVar = null;
        if (mVar2 != null && (tVar = (g21.t) mVar2.J().J(g21.t.class, null)) != null) {
            bsVar = new bs(tVar);
        }
        if (dlVar != null) {
            if (bsVar != null) {
                g21.t tVar2 = bsVar.B;
                cf.C.getClass();
                if (g21.p.N(tVar2, cf.N())) {
                    mVar = g16.q.C;
                    if (mVar != null) {
                        throw new DiException("No global Di: call startDi { } first", null);
                    }
                    if (mVar.J().J(j69.l.class, null) == null) {
                        o80.k.T();
                        return null;
                    }
                    j69.k kVar = (j69.k) this.CK.getValue();
                    if (bsVar != null) {
                        g21.t tVar3 = bsVar.B;
                        cf.C.getClass();
                        z = g21.p.N(tVar3, cf.L()) ? false : true;
                    }
                    i93.m.B6(intentBB, this, dlVar, kVar, "deeplink_share_refused", true, false, !z);
                    if (Build.VERSION.SDK_INT == 34 && c.R(intentBB, "com.anthropic.claude.intent.extra.WAITS_FOR_SEND")) {
                        intentBB.setComponent(new ComponentName(this, "com.anthropic.claude.mainactivity.AppOnlyCheckedShare"));
                        return intentBB;
                    }
                }
            } else {
                mVar = g16.q.C;
                if (mVar != null) {
                    throw new DiException("No global Di: call startDi { } first", null);
                }
                if (mVar.J().J(j69.l.class, null) == null) {
                    o80.k.T();
                    return null;
                }
                j69.k kVar2 = (j69.k) this.CK.getValue();
                if (bsVar != null) {
                    g21.t tVar4 = bsVar.B;
                    cf.C.getClass();
                    if (g21.p.N(tVar4, cf.L())) {
                    }
                }
                i93.m.B6(intentBB, this, dlVar, kVar2, "deeplink_share_refused", true, false, !z);
                if (Build.VERSION.SDK_INT == 34) {
                    intentBB.setComponent(new ComponentName(this, "com.anthropic.claude.mainactivity.AppOnlyCheckedShare"));
                    return intentBB;
                }
            }
        }
        return intentBB;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x023b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0063 A[Catch: Exception -> 0x00ec, TryCatch #0 {Exception -> 0x00ec, blocks: (B:10:0x004f, B:12:0x0055, B:14:0x0063, B:16:0x006b), top: B:143:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:16:0x006b A[Catch: Exception -> 0x00ec, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ec, blocks: (B:10:0x004f, B:12:0x0055, B:14:0x0063, B:16:0x006b), top: B:143:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:19:0x007b  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[Catch: Exception -> 0x0085, TRY_LEAVE, TryCatch #2 {Exception -> 0x0085, blocks: (B:17:0x0075, B:23:0x0082, B:27:0x0087, B:30:0x0095, B:34:0x00a0, B:39:0x00aa, B:41:0x00b9, B:44:0x00c3, B:48:0x00e2), top: B:145:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0095 A[Catch: Exception -> 0x0085, TryCatch #2 {Exception -> 0x0085, blocks: (B:17:0x0075, B:23:0x0082, B:27:0x0087, B:30:0x0095, B:34:0x00a0, B:39:0x00aa, B:41:0x00b9, B:44:0x00c3, B:48:0x00e2), top: B:145:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9 A[Catch: Exception -> 0x0085, TRY_ENTER, TryCatch #2 {Exception -> 0x0085, blocks: (B:17:0x0075, B:23:0x0082, B:27:0x0087, B:30:0x0095, B:34:0x00a0, B:39:0x00aa, B:41:0x00b9, B:44:0x00c3, B:48:0x00e2), top: B:145:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[Catch: Exception -> 0x0085, TryCatch #2 {Exception -> 0x0085, blocks: (B:17:0x0075, B:23:0x0082, B:27:0x0087, B:30:0x0095, B:34:0x00a0, B:39:0x00aa, B:41:0x00b9, B:44:0x00c3, B:48:0x00e2), top: B:145:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2 A[Catch: Exception -> 0x0085, TRY_LEAVE, TryCatch #2 {Exception -> 0x0085, blocks: (B:17:0x0075, B:23:0x0082, B:27:0x0087, B:30:0x0095, B:34:0x00a0, B:39:0x00aa, B:41:0x00b9, B:44:0x00c3, B:48:0x00e2), top: B:145:0x0075 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x007f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00c3, please report this as an issue */
    public final Intent N(dl dlVar) {
        String lowerCase;
        int i;
        Object next;
        g72.p pVarBS;
        boolean zC;
        ProviderInfo providerInfoResolveContentProvider;
        boolean z;
        Object obj;
        Object obj2 = g81.j.JX;
        Object obj3 = g81.j.JZ;
        Object obj4 = g81.j.K0;
        Object obj5 = g81.j.CP;
        Object obj6 = g81.j.CN;
        Object obj7 = g81.j.CM;
        Object obj8 = g81.j.CL;
        Object obj9 = g81.j.CK;
        Object obj10 = g81.j.CJ;
        Object obj11 = g81.j.CH;
        Object obj12 = g81.j.CG;
        Object obj13 = g81.j.CF;
        Intent intentP = P();
        Uri data = getIntent().getData();
        Object hVar = obj13;
        if (data != null) {
            hVar = obj12;
            if (Build.VERSION.SDK_INT >= 35) {
                hVar = obj11;
                if ((getIntent().getFlags() & 1) != 0) {
                    hVar = obj10;
                    if (q.H(data.getScheme(), "content")) {
                        try {
                            if (dlVar.BZ()) {
                                hVar = obj9;
                                if ((getIntent().getFlags() & 50331648) == 50331648) {
                                    pVarBS = bv.BS(data);
                                    hVar = obj8;
                                    if (pVarBS != null) {
                                        zC = pVarBS.C();
                                        try {
                                            providerInfoResolveContentProvider = getPackageManager().resolveContentProvider(pVarBS.B, 0);
                                            if (providerInfoResolveContentProvider == null) {
                                                hVar = obj7;
                                                if (zC) {
                                                    hVar = obj6;
                                                    if (!q.H(providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null, getPackageName())) {
                                                        if (providerInfoResolveContentProvider != null) {
                                                            hVar = obj5;
                                                            if (i93.m.B9(this, providerInfoResolveContentProvider, data)) {
                                                                if (zC && providerInfoResolveContentProvider != null) {
                                                                    z = providerInfoResolveContentProvider.forceUriPermissions;
                                                                }
                                                                try {
                                                                    obj = dlVar.CF;
                                                                    j.F(obj);
                                                                    if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                                        hVar = new g81.l(data);
                                                                    } else {
                                                                        hVar = obj4;
                                                                        if (z) {
                                                                            ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                                            if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                                                hVar = new g81.k(data);
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (IllegalArgumentException unused) {
                                                                    hVar = obj3;
                                                                } catch (SecurityException unused2) {
                                                                    hVar = obj2;
                                                                }
                                                            }
                                                        } else {
                                                            if (zC) {
                                                            }
                                                            obj = dlVar.CF;
                                                            j.F(obj);
                                                            if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                                hVar = new g81.l(data);
                                                            } else {
                                                                hVar = obj4;
                                                                if (z) {
                                                                    ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                                    if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                                        hVar = new g81.k(data);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                hVar = obj6;
                                                if (!q.H(providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null, getPackageName())) {
                                                    if (providerInfoResolveContentProvider != null) {
                                                        hVar = obj5;
                                                        if (i93.m.B9(this, providerInfoResolveContentProvider, data)) {
                                                            if (zC) {
                                                            }
                                                            obj = dlVar.CF;
                                                            j.F(obj);
                                                            if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                                hVar = new g81.l(data);
                                                            } else {
                                                                hVar = obj4;
                                                                if (z) {
                                                                    ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                                    if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                                        hVar = new g81.k(data);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (zC) {
                                                        }
                                                        obj = dlVar.CF;
                                                        j.F(obj);
                                                        if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                            hVar = new g81.l(data);
                                                        } else {
                                                            hVar = obj4;
                                                            if (z) {
                                                                ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                                if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                                    hVar = new g81.k(data);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            hVar = new g81.h(e);
                                        }
                                    }
                                }
                            } else {
                                pVarBS = bv.BS(data);
                                hVar = obj8;
                                if (pVarBS != null) {
                                    zC = pVarBS.C();
                                    providerInfoResolveContentProvider = getPackageManager().resolveContentProvider(pVarBS.B, 0);
                                    if (providerInfoResolveContentProvider == null) {
                                        hVar = obj7;
                                        if (zC) {
                                            hVar = obj6;
                                            if (!q.H(providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null, getPackageName())) {
                                                if (providerInfoResolveContentProvider != null) {
                                                    hVar = obj5;
                                                    if (i93.m.B9(this, providerInfoResolveContentProvider, data)) {
                                                        if (zC) {
                                                        }
                                                        obj = dlVar.CF;
                                                        j.F(obj);
                                                        if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                            hVar = new g81.l(data);
                                                        } else {
                                                            hVar = obj4;
                                                            if (z) {
                                                                ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                                if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                                    hVar = new g81.k(data);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (zC) {
                                                    }
                                                    obj = dlVar.CF;
                                                    j.F(obj);
                                                    if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                        hVar = new g81.l(data);
                                                    } else {
                                                        hVar = obj4;
                                                        if (z) {
                                                            ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                            if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                                hVar = new g81.k(data);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        hVar = obj6;
                                        if (!q.H(providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null, getPackageName())) {
                                            if (providerInfoResolveContentProvider != null) {
                                                hVar = obj5;
                                                if (i93.m.B9(this, providerInfoResolveContentProvider, data)) {
                                                    if (zC) {
                                                    }
                                                    obj = dlVar.CF;
                                                    j.F(obj);
                                                    if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                        hVar = new g81.l(data);
                                                    } else {
                                                        hVar = obj4;
                                                        if (z) {
                                                            ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                            if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                                hVar = new g81.k(data);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (zC) {
                                                }
                                                obj = dlVar.CF;
                                                j.F(obj);
                                                if (j32.p.F(obj).checkContentUriPermission(data, 1) == 0) {
                                                    hVar = new g81.l(data);
                                                } else {
                                                    hVar = obj4;
                                                    if (z) {
                                                        ((j69.b) ((j69.k) this.CK.getValue())).getClass();
                                                        if (checkUriPermission(data, Process.myPid(), Process.myUid(), 1) == 0) {
                                                            hVar = new g81.k(data);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Exception e14) {
                            e = e14;
                        }
                    }
                }
            }
        }
        if (hVar instanceof g81.l) {
            lowerCase = "passed";
        } else if (hVar instanceof g81.k) {
            lowerCase = "passed_by_held_grant";
        } else if (hVar instanceof g81.j) {
            lowerCase = ((g81.j) hVar).name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = "check_threw";
        }
        boolean z8 = hVar instanceof g81.h;
        g81.h hVar2 = z8 ? (g81.h) hVar : null;
        Exception exc = hVar2 != null ? hVar2.B : null;
        String strN = lowerCase;
        if (exc != null) {
            strN = ss.N(lowerCase, "; ", i3.b.B4(exc));
        }
        g31.d dVar = g31.d.CG;
        m mVar = l.B;
        if (mVar != null && mVar.H(dVar)) {
            mVar.J(dVar, "Claude", "Open with: ".concat(strN));
        }
        boolean z10 = hVar instanceof g81.m;
        g81.m mVar2 = z10 ? (g81.m) hVar : null;
        Uri uri = mVar2 != null ? mVar2.B : null;
        if (uri != null) {
            Intent intentPutExtra = intentP.setAction("android.intent.action.SEND").setType("*/*").putExtra("android.intent.extra.STREAM", uri).putExtra("android.intent.extra.shortcut.ID", "quick_action_new_chat").putExtra("com.anthropic.claude.intent.extra.ARRIVED_THROUGH_OPEN_WITH", true);
            intentPutExtra.setClipData(ClipData.newRawUri(null, uri));
            Intent intentAddFlags = intentPutExtra.addFlags(1);
            intentAddFlags.getClass();
            return intentAddFlags;
        }
        if (hVar == obj9) {
            Intent intent = getIntent();
            intent.getClass();
            String strQ = c.Q(intent, "com.anthropic.claude.intent.extra.FILE_EXTENSION_GROUP");
            Iterator it = pm.JZ.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!q.H(((pm) next).name(), strQ));
            pm pmVar = (pm) next;
            c70.n nVar = pmVar != null ? new c70.n(pmVar, (byte) 7) : null;
            if (nVar != null) {
                c68.m.H(S(), nVar);
            }
            fp fpVar = (fp) this.CM.getValue();
            Intent intent2 = getIntent();
            intent2.getClass();
            String strQ2 = c.Q(intent2, "com.anthropic.claude.intent.extra.HAND_OFF_ID");
            AtomicReference atomicReference = fpVar.B;
            fn fnVar = (fn) atomicReference.get();
            if (fnVar != null) {
                if (!fnVar.B.equals(strQ2)) {
                    fnVar = null;
                }
                if (fnVar != null) {
                    do {
                        if (atomicReference.compareAndSet(fnVar, null)) {
                            fnVar.C.invoke();
                            return intentP;
                        }
                    } while (atomicReference.get() == fnVar);
                }
            }
            i = R.string._0_resource_name_obfuscated_res_0x7f14184c;
        } else {
            dp.C8(v.T("deeplink_open_with_refused", lowerCase), z.CG, ss.N("Open with Claude refused a file (check: ", strN, ")"), exc, false, null, null, 232);
            if (hVar == obj13 || hVar == obj10 || hVar == obj8 || hVar == obj6 || hVar == obj9 || z10) {
                i = R.string._0_resource_name_obfuscated_res_0x7f1413db;
            } else {
                if (hVar != obj12 && hVar != obj11 && hVar != obj7 && hVar != obj5 && hVar != obj2 && hVar != obj3 && hVar != obj4 && !z8) {
                    o80.k.X();
                    return null;
                }
                String type = getIntent().getType();
                i = R.string._0_resource_name_obfuscated_res_0x7f1413d6;
                if (type != null && !c4.BK(type)) {
                    i = R.string._0_resource_name_obfuscated_res_0x7f1413db;
                }
            }
        }
        j78.cf.CK((k64.n) this.CL.getValue(), i, null, k.CG, null, false, 26);
        return intentP;
    }

    public final Intent P() {
        Intent intent = new Intent();
        Intent intent2 = getIntent();
        intent2.getClass();
        ComponentName component = intent2.getComponent();
        Intent component2 = intent.setComponent(new ComponentName(this, q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity") ? "com.anthropic.claude.mainactivity.AppOnlyMainActivity" : MainActivity.class.getName()));
        component2.getClass();
        component2.setFlags(872415232);
        return component2;
    }

    public final void R() {
        if (this.JX.isEmpty()) {
            finish();
        }
    }

    public final c68.b1 S() {
        return (c68.b1) this.CF.getValue();
    }

    public final Intent T(int i) {
        Intent intent = getIntent();
        intent.getClass();
        h56.d dVarCB = f89.p.CB(intent);
        c68.m.H(S(), new kw(i, 28, (Boolean) null, dVarCB != null ? dVarCB.CF : null, (String) null, (String) null, B0()));
        Intent intentP = P();
        if (dVarCB != null) {
            String str = dVarCB.CF;
            String str2 = dVarCB.CG;
            String str3 = dVarCB.CH;
            String str4 = dVarCB.CJ;
            String str5 = dVarCB.CL;
            String str6 = dVarCB.CM;
            String str7 = dVarCB.CN;
            intentP.putExtra("com.anthropic.claude.intent.extra.CHAT_ID", str);
            if (str2 != null) {
                intentP.putExtra("com.anthropic.claude.intent.extra.ACCOUNT_ID", str2);
            }
            if (str3 != null) {
                intentP.putExtra("com.anthropic.claude.intent.extra.ORGANIZATION_ID", str3);
            }
            if (str4 != null) {
                intentP.putExtra("com.anthropic.claude.intent.extra.PROJECT_ID", str4);
            }
            intentP.putExtra("com.anthropic.claude.intent.extra.SOURCE", "Shortcut");
            if (str5 != null) {
                intentP.putExtra("com.anthropic.claude.intent.extra.ARTIFACT_IDENTIFIER", str5);
            }
            if (str6 != null) {
                intentP.putExtra("com.anthropic.claude.intent.extra.FEATURE_CATEGORY", str6);
            }
            if (str7 != null) {
                intentP.putExtra("com.anthropic.claude.intent.extra.MESSAGE_ID", str7);
            }
        }
        return intentP;
    }

    public final void V(g gVar) throws IOException {
        B4();
        setIntent(gVar.B);
        dl dlVar = gVar.D;
        Intent intent = getIntent();
        intent.getClass();
        if (!g04.b.B5(intent)) {
            dlVar = null;
        }
        this.JZ = dlVar;
        Intent intent2 = getIntent();
        intent2.getClass();
        c.C(intent2);
        Intent intent3 = getIntent();
        intent3.getClass();
        if (c.V(intent3)) {
            startActivity(P());
            finish();
        } else {
            boolean zW = W();
            X();
            B8();
            K(zW, new gt(this, gVar, (byte) 25));
        }
    }

    public final boolean W() {
        if (!getIntent().hasCategory("android.intent.category.BROWSABLE")) {
            return false;
        }
        setIntent(new Intent(getIntent().getAction(), getIntent().getData()));
        return true;
    }

    public final void X() {
        c68.b1 b1Var;
        if (getIntent().getAction() == null && getIntent().getData() == null) {
            Intent intent = getIntent();
            intent.getClass();
            String strQ = c.Q(intent, "com.anthropic.claude.intent.extra.HAND_OFF_CHAT_ID");
            String strConcat = null;
            if (strQ != null) {
                cm cmVar = cm.B;
                String strH = cm.H(strQ);
                if (strH == null) {
                    strH = null;
                }
                bp bpVar = strH != null ? new bp(strH) : null;
                String str = bpVar != null ? bpVar.B : null;
                if (str != null) {
                    strConcat = "claude://claude.ai/chat/".concat(str);
                }
            }
            if (strConcat != null) {
                setIntent(new Intent("android.intent.action.VIEW", Uri.parse(strConcat)));
                g16.m mVar = g16.q.C;
                if (mVar == null || (b1Var = (c68.b1) mVar.J().J(c68.b1.class, null)) == null) {
                    return;
                }
                c68.m.H(b1Var, new nd((byte) 23));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean Z(Intent intent) {
        Uri referrer = (Uri) c.M(intent, "android.intent.extra.REFERRER", Uri.class);
        if (referrer == null) {
            String strQ = c.Q(intent, "android.intent.extra.REFERRER_NAME");
            referrer = null;
            if (strQ != null) {
                referrer = Uri.parse(strQ);
            }
        }
        if (referrer == null) {
            if (intent != getIntent()) {
                Intent intent2 = getIntent();
                intent2.getClass();
                Uri uri = (Uri) c.M(intent2, "android.intent.extra.REFERRER", Uri.class);
                if (uri == null) {
                    String strQ2 = c.Q(intent2, "android.intent.extra.REFERRER_NAME");
                    uri = null;
                    if (strQ2 != null) {
                        uri = Uri.parse(strQ2);
                    }
                }
                if (uri != null) {
                    referrer = null;
                } else {
                    try {
                        referrer = getReferrer();
                    } catch (Throwable unused) {
                        referrer = null;
                    }
                }
            } else {
                referrer = getReferrer();
            }
        }
        return q.H(referrer != null ? referrer.getScheme() : null, "android-app") && q.H(referrer.getHost(), getPackageName());
    }

    @Override // b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) throws IOException {
        Intent intent = getIntent();
        intent.getClass();
        c.C(intent);
        c.Z(this);
        if (Build.VERSION.SDK_INT >= 31) {
            long jUptimeMillis = SystemClock.uptimeMillis() + 1000;
            c6 jVar = Build.VERSION.SDK_INT >= 31 ? new q4.j(this) : new c6(this);
            jVar.W();
            jVar.BP(new dr(jUptimeMillis));
        }
        super.onCreate(bundle);
        c2 c2Var = n4.P;
        c2.K(this);
        if (getLastNonConfigurationInstance() == null) {
            Intent intent2 = getIntent();
            intent2.getClass();
            boolean zV = c.V(intent2);
            this.K0 = zV;
            if (zV) {
                return;
            }
            Intent intent3 = getIntent();
            intent3.getClass();
            B1(intent3);
            boolean zW = W();
            X();
            B8();
            K(zW, new g0.d(this, (byte) 18));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    @Override // b6.s, android.app.Activity
    public final void onNewIntent(Intent intent) throws IOException {
        dl dlVarB;
        super.onNewIntent(intent);
        B1(intent);
        d4 d4VarP = h94.b.P(this);
        ComponentName component = intent.getComponent();
        if (q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.deeplink.OpenWithClaude")) {
            dlVarB = ((j69.b) ((j69.k) this.CK.getValue())).B(this, true);
        } else {
            dlVarB = null;
            if (g04.b.B5(intent) && g16.q.C != null) {
                dlVarB = ((j69.b) ((j69.k) this.CK.getValue())).B(this, true);
            }
        }
        g gVar = new g(intent, d4VarP, dlVarB);
        cx cxVar = this.CP;
        if (cxVar == null || !cxVar.F()) {
            V(gVar);
        } else {
            this.JX.addLast(gVar);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        cx cxVar = this.CP;
        if (cxVar == null || !cxVar.F()) {
            if (this.K0 && !isFinishing()) {
                Intent intent = getIntent();
                intent.getClass();
                if (c.V(intent)) {
                    startActivity(P());
                    finish();
                    return;
                }
            }
            B4();
            finish();
        }
    }
}
