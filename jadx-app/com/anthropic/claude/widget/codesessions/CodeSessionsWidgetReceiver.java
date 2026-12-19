package com.anthropic.claude.widget.codesessions;

import android.content.Context;
import d27.w;
import d54.ss;
import k89.z;
import p90.b9;
import u6.bv;
import u6.cf;

/* JADX INFO: loaded from: classes2.dex */
public final class CodeSessionsWidgetReceiver extends cf implements g16.p {
    public final k89.c CG = new k89.c();

    @Override // u6.cf
    public final bv D() {
        return this.CG;
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        super.onDisabled(context);
        b9.BF((g12.b) ss.H(g12.b.class, null), null, 0, new w(this, (byte) 29), 3);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        super.onEnabled(context);
        b9.BF((g12.b) ss.H(g12.b.class, null), null, 0, new z((cf) this, (byte) 0), 3);
    }
}
