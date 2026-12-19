package com.anthropic.claude.widget;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import g12.b;
import g16.p;
import g59.b1;
import g59.b2;
import g59.z;
import j25.dk;
import k88.b3;
import k88.b4;
import k88.c3;
import k88.d8;
import k88.fm;
import k88.fv;
import k88.gc;
import k88.jv;
import k88.kq;
import k88.t;
import k88.w;
import p58.f;
import p90.b9;
import u6.bv;
import u6.cf;

/* JADX INFO: loaded from: classes2.dex */
public final class ClaudeAppWidgetReceiver extends cf implements p {
    public final w CG = new w();

    @Override // u6.cf
    public final bv D() {
        return this.CG;
    }

    @Override // u6.cf, android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        b bVar;
        b1 b1Var = b1.B;
        byte b = 0;
        b1.C("widget_draw: Android says a widget's options changed (usually a resize)", new b2[0], "Log");
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i, bundle);
        c3 c3Var = (c3) p.J().J().J(c3.class, null);
        if (c3Var == null || gc.B(c3Var.C) != d8.CF || (bVar = (b) p.J().J().J(b.class, null)) == null) {
            return;
        }
        b9.BF(bVar, null, 0, new b3(c3Var, context, i, b), 3);
    }

    @Override // u6.cf, android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        b bVar;
        super.onDeleted(context, iArr);
        f fVar = null;
        kq kqVar = (kq) p.J().J().J(kq.class, null);
        if (kqVar == null || (bVar = (b) p.J().J().J(b.class, null)) == null) {
            return;
        }
        b9.BF(bVar, null, 0, new t(kqVar, iArr, fVar, (byte) 1), 3);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        super.onDisabled(context);
        fv fvVar = (fv) p.J().J().J(fv.class, null);
        if (fvVar != null) {
            ((fm) fvVar).B(false);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onRestored(Context context, int[] iArr, int[] iArr2) {
        super.onRestored(context, iArr, iArr2);
        if (Build.VERSION.SDK_INT >= 30) {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            Bundle bundle = new Bundle();
            bundle.putBoolean("appWidgetRestoreCompleted", true);
            for (int i : iArr2) {
                appWidgetManager.updateAppWidgetOptions(i, bundle);
            }
        }
        try {
            b1 b1Var = b1.B;
            b1.C("widget_draw: a restore is drawing its widgets", new b2[]{new b2("widgets", Integer.valueOf(iArr2.length))}, "Log");
            kq kqVar = (kq) p.J().J().J(kq.class, null);
            if (kqVar != null) {
                jv jvVar = (jv) p.J().J().J(jv.class, null);
                b bVar = (b) p.J().J().J(b.class, null);
                if (bVar != null) {
                    b9.BF(bVar, null, 0, new dk((Object) kqVar, (Object) context, (Object) iArr, (Object) iArr2, (Object) jvVar, (byte) 22), 3);
                }
            }
        } catch (Exception e) {
            b1 b1Var2 = b1.B;
            b1.L(e, "Couldn't start restoring widgets' settings from backup", z.CG, 8);
        }
    }

    @Override // u6.cf, android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        b bVar;
        b1 b1Var = b1.B;
        b1.C("widget_draw: the widgets' update ran (Android's update broadcast, a language change, or straight after a restore)", new b2[]{new b2("widgets", Integer.valueOf(iArr.length))}, "Log");
        super.onUpdate(context, appWidgetManager, iArr);
        kq kqVar = (kq) p.J().J().J(kq.class, null);
        if (kqVar == null || (bVar = (b) p.J().J().J(b.class, null)) == null) {
            return;
        }
        b9.BF(bVar, null, 0, new b4(iArr, kqVar, context, (f) null), 3);
    }
}
