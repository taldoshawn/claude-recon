package com.anthropic.claude.app;

import android.content.Context;
import android.net.Uri;
import k54.bc_;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements p69.j {
    public final /* synthetic */ Context CF;
    public final /* synthetic */ bc_ CG;

    public c(Context context, bc_ bc_Var) {
        this.CF = context;
        this.CG = bc_Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        Uri uriNormalizeScheme = Uri.parse(((g65.m) obj).B).normalizeScheme();
        uriNormalizeScheme.getClass();
        bc_ bc_Var = this.CG;
        d.C(this.CF, uriNormalizeScheme, bc_Var, (p69.b) obj2);
        return p51.b2.B;
    }
}
