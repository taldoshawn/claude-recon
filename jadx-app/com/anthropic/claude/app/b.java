package com.anthropic.claude.app;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements p69.j {
    public final /* synthetic */ k54.k CF;
    public final /* synthetic */ Context CG;

    public b(k54.k kVar, Context context) {
        this.CF = kVar;
        this.CG = context;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        String str = ((g65.m) obj).B;
        p69.b bVar = (p69.b) obj2;
        p79.v vVar = g.B;
        if (g28.n.L(str) == null) {
            this.CF.B(str, "AuthenticatedWebScreen");
        } else if (!p70.q.H(g65.m.Q(str), "no_universal_links")) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addCategory("android.intent.category.BROWSABLE");
            Context context = this.CG;
            intent.setPackage(context.getPackageName());
            intent.setFlags(268435456);
            try {
                context.startActivity(intent);
                bVar.invoke();
            } catch (ActivityNotFoundException unused) {
            }
        }
        return p51.b2.B;
    }
}
