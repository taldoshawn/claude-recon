package com.anthropic.claude.madewidget.appwidget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import c55.k;
import d54.kj;
import d54.ss;
import g16.p;
import g28.c;
import h82.f;
import p70.q;
import p79.b5;

/* JADX INFO: loaded from: classes4.dex */
public final class WidgetTapReceiver extends BroadcastReceiver implements p {
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        k kVar;
        String authority;
        Integer numC7;
        Uri data = intent.getData();
        if (data == null) {
            kVar = null;
        } else {
            if (!q.H(data.getScheme(), "made-widget")) {
                data = null;
            }
            if (data == null || (authority = data.getAuthority()) == null || (numC7 = b5.C7(authority, 10)) == null) {
                kVar = null;
            } else {
                int iIntValue = numC7.intValue();
                String lastPathSegment = data.getLastPathSegment();
                if (q.H(lastPathSegment, "row") && (lastPathSegment = c.Q(intent, "key")) == null) {
                    kVar = null;
                } else {
                    kVar = new k(iIntValue, lastPathSegment, (byte) 7);
                }
            }
        }
        if (kVar == null) {
            return;
        }
        ((f) ss.H(f.class, null)).J(goAsync(), f.H, new kj(this, kVar, context));
    }
}
