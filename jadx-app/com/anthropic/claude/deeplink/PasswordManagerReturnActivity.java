package com.anthropic.claude.deeplink;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.anthropic.claude.core.telemetry.SilentException;
import com.anthropic.claude.mainactivity.MainActivity;
import d54.ss;
import g16.p;
import g33.m;
import g56.b9;
import g59.z;
import g70.c;
import h80.b1;
import i50.l;
import i94.bb;
import i94.cf;
import i94.cg;
import i94.ck;
import k54.bc_;
import k54.bd;
import k54.bn;
import k56.c2;
import k56.n4;
import p92.s;

/* JADX INFO: loaded from: classes5.dex */
public final class PasswordManagerReturnActivity extends Activity implements p {
    public static final /* synthetic */ int CF = 0;

    public final void B(Uri uri) {
        bc_ bc_Var = (bc_) ss.H(bc_.class, null);
        String string = uri.toString();
        string.getClass();
        if (bd.B(bc_Var, string)) {
            ((bn) ss.H(bn.class, null)).B(uri.toString(), new g54.b((byte) 20));
            String string2 = uri.toString();
            string2.getClass();
            c cVar = new c((byte) 12);
            String strR = ((b9) ss.H(b9.class, null)).R();
            if (strR == null || ((b1) ((m) ss.H(m.class, null))).D(strR).C) {
                p90.b9.BF((g12.b) ss.H(g12.b.class, null), null, 0, new l((bb) ss.H(bb.class, null), ((g62.c) ss.H(g62.c.class, null)).F(), cVar, (byte) 21), 3);
                ((g81.b) ((cg) p.J().J().G(cg.class, null))).B(string2);
                return;
            }
            ck ckVar = (ck) ss.H(ck.class, null);
            boolean z = ckVar.B.G(string2) instanceof s;
            if (z) {
                ckVar.G = true;
            }
            if (!z) {
                startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(268435456));
                return;
            }
            ((g81.b) ((cg) ss.H(cg.class, null))).B(string2);
            if (!ckVar.G || ckVar.H) {
                return;
            }
            ckVar.H = true;
            SilentException.B(new SilentException("PasswordManagerReturnActivity: the queue of returns was full, so a new one went on to a browser"), z.CG, null, 6);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Uri uriB;
        super.onCreate(bundle);
        try {
            c2 c2Var = n4.P;
            c2.K(this);
            Intent intent = getIntent();
            intent.getClass();
            g28.c.S(intent);
            Intent intent2 = getIntent();
            intent2.getClass();
            if (!g28.c.V(intent2) && (uriB = cf.B(getIntent().getData(), cf.B)) != null) {
                B(uriB);
            }
        } catch (Exception e) {
            SilentException.B(new SilentException("PasswordManagerReturnActivity: taking a return threw: ".concat(i3.b.B4(e))), z.CG, null, 6);
        } finally {
            finish();
        }
    }
}
