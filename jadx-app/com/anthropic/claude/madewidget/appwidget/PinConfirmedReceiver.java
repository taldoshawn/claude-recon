package com.anthropic.claude.madewidget.appwidget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import d54.ss;
import g16.p;
import h80.b7;
import h82.f;

/* JADX INFO: loaded from: classes5.dex */
public final class PinConfirmedReceiver extends BroadcastReceiver implements p {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ((f) ss.H(f.class, null)).J(goAsync(), f.H, new b7(this, intent, (byte) 6));
    }
}
