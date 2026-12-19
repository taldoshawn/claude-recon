package com.anthropic.claude.widget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import d37.dp;
import d54.ss;
import g12.b;
import g12.j;
import g16.p;
import i48.d;
import k88.ch;
import p90.b9;
import u6.bv;
import u6.cf;

/* JADX INFO: loaded from: classes2.dex */
public final class CodeShortcutsWidgetReceiver extends cf implements p {
    public final ch CG = new ch();

    @Override // u6.cf
    public final bv D() {
        return this.CG;
    }

    public final void G(Context context) {
        b9.BF((b) ss.H(b.class, null), ((j) ss.H(j.class, null)).C(), 0, new dp(context, this), 2);
    }

    @Override // u6.cf, android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i, bundle);
        G(context);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        super.onEnabled(context);
        b9.BF((b) ss.H(b.class, null), null, 0, new d(context, this, (byte) 1), 3);
        G(context);
    }
}
