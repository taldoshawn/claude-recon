package com.anthropic.claude.widget.usage;

import android.content.Context;
import d54.ss;
import g12.b;
import g16.p;
import i48.d;
import k89.z;
import k92.bs;
import k92.c0;
import k92.k;
import p90.b9;
import u6.bv;
import u6.cf;

/* JADX INFO: loaded from: classes2.dex */
public final class UsageWidgetReceiver extends cf implements p {
    public final k CG = new k();

    @Override // u6.cf
    public final bv D() {
        return this.CG;
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        super.onDisabled(context);
        b9.BF((b) ss.H(b.class, null), null, 0, new z((cf) this, (byte) 1), 3);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        super.onEnabled(context);
        bs bsVar = (bs) ((c0) ss.H(c0.class, null));
        bsVar.C(true);
        bsVar.F();
        byte b = 2;
        b9.BF((b) p.J().J().G(b.class, null), null, 0, new z(this, b), 3);
        b9.BF((b) p.J().J().G(b.class, null), null, 0, new d(context, this, b), 3);
    }
}
