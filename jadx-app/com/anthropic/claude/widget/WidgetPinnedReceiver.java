package com.anthropic.claude.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import c70.wz;
import g12.b;
import g16.p;
import g28.c;
import java.util.Iterator;
import k51.f8;
import k88.v;
import p51.h;
import p51.j;
import p70.q;
import p90.b9;

/* JADX INFO: loaded from: classes6.dex */
public final class WidgetPinnedReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CH = 0;
    public final h CF = j.C(1, new v(this, 18));
    public final h CG = j.C(1, new v(this, 19));

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object next;
        Iterator it = wz.CK.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!q.H(intent.getAction(), "com.anthropic.claude.widget.action.ADD_PROMPT_PINNED." + ((wz) next).name()));
        wz wzVar = (wz) next;
        if (wzVar == null) {
            return;
        }
        int iH = c.H(intent, "appWidgetId", 0);
        Integer numValueOf = Integer.valueOf(iH);
        if (iH == 0) {
            numValueOf = null;
        }
        b9.BF((b) this.CG.getValue(), null, 0, new f8((Object) this, (Object) wzVar, (Object) numValueOf, (byte) 20), 3).BM(new d79.v(goAsync(), (byte) 4));
    }
}
