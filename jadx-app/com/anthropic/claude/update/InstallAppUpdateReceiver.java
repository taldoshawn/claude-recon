package com.anthropic.claude.update;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import c68.b1;
import c68.m;
import c70.sz;
import g16.p;
import g64.k;
import io.sentry.android.core.ck;
import j77.f6;
import p51.h;
import p51.j;

/* JADX INFO: loaded from: classes6.dex */
public final class InstallAppUpdateReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CH = 0;
    public final h CF = j.C(1, new h45.h(this, (byte) 26));
    public final h CG = j.C(1, new h45.h(this, (byte) 27));

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        h hVar = this.CG;
        m.H((b1) hVar.getValue(), new sz((byte) 24));
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        Handler handler = new Handler(Looper.getMainLooper());
        pendingResultGoAsync.getClass();
        handler.postDelayed(new ck(pendingResultGoAsync, (byte) 15), 3000L);
        f6.BV((k) this.CF.getValue(), (b1) hVar.getValue());
    }
}
