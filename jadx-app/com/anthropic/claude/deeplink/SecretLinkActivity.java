package com.anthropic.claude.deeplink;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import c70.rg;
import com.anthropic.claude.mainactivity.MainActivity;
import d44.gj;
import f24.d;
import g28.c;
import g65.m;
import g81.p;
import g81.s;
import g81.w;
import h94.d4;
import h94.d9;
import h94.db;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import p51.h;
import p51.j;
import p52.b2;
import p70.q;
import p79.g;

/* JADX INFO: loaded from: classes5.dex */
public final class SecretLinkActivity extends DeepLinkActivity {
    public final h K2 = j.C(1, new d(this, (byte) 21));
    public boolean K3;

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    @Override // com.anthropic.claude.deeplink.DeepLinkActivity
    public final void B3(Intent intent, d4 d4Var) throws Exception {
        String str;
        if (!q.H(intent.getAction(), "android.intent.action.VIEW")) {
            super.B3(intent, d4Var);
            return;
        }
        w wVar = w.LINK;
        String dataString = intent.getDataString();
        if (dataString != null) {
            List list = d9.B;
            gj gjVarC = db.C(dataString, 13);
            String str2 = gjVarC.K0;
            if (gjVarC.JZ != rg.CLAUDE) {
                if (m.X(dataString, "https", true) || m.X(dataString, "http", true)) {
                    boolean zK = d9.K(dataString);
                    if (zK && q.H(str2, "magic-link")) {
                        wVar = w.SIGN_IN;
                    } else if (zK && q.H(str2, "sso-callback")) {
                        wVar = w.SSO;
                    } else if (zK && b2.BQ(d9.F(), str2)) {
                        wVar = w.CONNECT;
                    }
                } else {
                    wVar = null;
                }
            }
        } else {
            wVar = null;
        }
        if (wVar == null) {
            super.B3(intent, d4Var);
            return;
        }
        if (g16.q.C == null) {
            Intent component = new Intent().setComponent(new ComponentName(this, (Class<?>) MainActivity.class));
            component.getClass();
            component.setFlags(872415232);
            startActivity(component);
            return;
        }
        s sVar = (s) this.K2.getValue();
        long jB = sVar.B.B();
        Iterable iterableValues = sVar.C.values();
        iterableValues.getClass();
        Iterator it = iterableValues.iterator();
        while (it.hasNext()) {
            if (((p) it.next()).C() < jB - 60000) {
                it.remove();
            }
        }
        byte[] bArr = new byte[32];
        ((SecureRandom) s.D.getValue()).nextBytes(bArr);
        String strS = g.S(bArr);
        g28.g gVar = sVar.C;
        Intent intent2 = new Intent(intent);
        c.S(intent2);
        intent2.setClipData(null);
        intent2.removeExtra("com.anthropic.claude.intent.extra.SHARE_ATTACHMENT_DROPPED");
        h94.b.G(intent2, d4Var);
        gVar.put(strS, new p(intent2, sVar.B.B()));
        String dataString2 = intent.getDataString();
        gj gjVarC2 = null;
        if (dataString2 != null) {
            List list2 = d9.B;
            gjVarC2 = db.C(dataString2, 13);
        }
        Intent intentPutExtra = Intent.makeMainActivity(new ComponentName(getPackageName(), "com.anthropic.claude.mainactivity.AppOnlyMainActivity")).putExtra("com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID", strS).putExtra("com.anthropic.claude.intent.extra.LINK_HAND_OFF_KIND", wVar.CF);
        if (gjVarC2 != null) {
            intentPutExtra.putExtra("com.anthropic.claude.intent.extra.LINK_HAND_OFF_SCHEME", gjVarC2.JZ.name());
        }
        if (gjVarC2 != null && (str = gjVarC2.K0) != null) {
            intentPutExtra.putExtra("com.anthropic.claude.intent.extra.LINK_HAND_OFF_PATH_WORD", str);
        }
        intentPutExtra.getClass();
        intentPutExtra.setFlags(872415232);
        startActivity(intentPutExtra);
        this.K3 = true;
        if (Build.VERSION.SDK_INT < 31) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (!this.K3 || Build.VERSION.SDK_INT >= 31) {
            return;
        }
        overridePendingTransition(0, 0);
    }
}
