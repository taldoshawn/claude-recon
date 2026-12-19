package com.anthropic.claude.code.remote.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import d79.v;
import f24.d;
import g16.p;
import p51.h;
import p51.j;
import p70.q;
import p90.b9;

/* JADX INFO: loaded from: classes4.dex */
public final class CodeProjectGroupDismissReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CJ = 0;
    public final h CF = j.C(1, new d(this, (byte) 4));
    public final h CG = j.C(1, new d(this, (byte) 5));
    public final h CH = j.C(1, new d(this, (byte) 6));

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (q.H(intent.getAction(), "com.anthropic.claude.action.CCR_GROUP_CHILD_DISMISSED")) {
            b9.BF((g12.b) this.CG.getValue(), ((g12.j) this.CH.getValue()).C(), 0, new e37.b9(this, context, intent, (byte) 24), 2).BM(new v(goAsync(), (byte) 1));
        }
    }
}
