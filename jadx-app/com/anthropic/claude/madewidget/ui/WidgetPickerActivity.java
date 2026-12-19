package com.anthropic.claude.madewidget.ui;

import android.content.Intent;
import android.os.Bundle;
import com.anthropic.claude.ui.composeactivity.b;
import d54.ss;
import g16.p;
import g28.c;
import h82.cn;
import h82.f4;
import h88.bv;
import h9.cj;
import h93.cd;
import p51.h;
import p51.j;
import p52.bb;
import p90.b9;
import z9.c0;

/* JADX INFO: loaded from: classes5.dex */
public final class WidgetPickerActivity extends b implements p {
    public static final /* synthetic */ int KC = 0;
    public final h K5 = j.C(1, new h45.h(this, (byte) 4));
    public final h K6 = j.C(1, new h45.h(this, (byte) 5));
    public final h K7 = j.C(1, new h45.h(this, (byte) 6));
    public final cj K8 = h9.j.BH(null);
    public final cj K9 = h9.j.BH(bb.CF);
    public final cj KB = h9.j.BH(null);

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void K() {
    }

    public final void W(bv bvVar, String str) {
        f4 f4Var = (f4) ss.H(f4.class, null);
        f4Var.H.B(new cn(((h81.j) bvVar).B, str, false));
        f4Var.J.P(f4Var.G.B());
        f4Var.B();
        f4.F(this, null);
    }

    @Override // android.app.Activity
    public final boolean moveTaskToBack(boolean z) {
        finish();
        return true;
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setResult(0);
        Intent intent = getIntent();
        intent.getClass();
        b9.BF(c0.G(this), null, 0, new cd(this, c.H(intent, "appWidgetId", 0)), 3);
    }
}
