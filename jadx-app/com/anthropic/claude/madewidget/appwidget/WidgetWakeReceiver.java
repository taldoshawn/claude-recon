package com.anthropic.claude.madewidget.appwidget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import d27.w;
import d54.ss;
import g16.p;
import h82.f;

/* JADX INFO: loaded from: classes5.dex */
public final class WidgetWakeReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CF = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ((f) ss.H(f.class, null)).J(goAsync(), f.J, new w(this, (byte) 13));
    }
}
