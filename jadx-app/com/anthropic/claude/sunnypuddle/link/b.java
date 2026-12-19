package com.anthropic.claude.sunnypuddle.link;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import d09.sg;
import f04.f0;
import i52.f;
import j6.n;
import j82.g7;
import p70.q;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends c1.c {
    public final f B;

    public b(f fVar) {
        this.B = fVar;
    }

    @Override // c1.c
    public final Intent createIntent(Context context, Object obj) {
        sg sgVar = (sg) obj;
        String str = sgVar.B;
        try {
            Intent intentCreateIntent = this.B.createIntent(context, sgVar);
            ComponentName component = intentCreateIntent.getComponent();
            if (q.H(component != null ? component.getPackageName() : null, context.getPackageName()) && intentCreateIntent.getAction() == null) {
                return intentCreateIntent;
            }
            throw new NotSent(2, null);
        } catch (Throwable th) {
            throw new NotSent(3, th);
        }
    }

    @Override // c1.c
    public final c1.b getSynchronousResult(Context context, Object obj) {
        sg sgVar = (sg) obj;
        String str = sgVar.B;
        try {
            return this.B.getSynchronousResult(context, sgVar);
        } catch (Throwable th) {
            throw new NotSent(3, th);
        }
    }

    @Override // c1.c
    public final Object parseResult(int i, Intent intent) throws Throwable {
        try {
            return (g7) this.B.parseResult(i, intent);
        } catch (Throwable th) {
            throw f0.BW(th, new n((byte) 16));
        }
    }
}
