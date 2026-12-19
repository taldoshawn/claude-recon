package com.anthropic.claude.madewidget.ui;

import android.content.Intent;
import android.os.Bundle;
import com.anthropic.claude.ui.composeactivity.b;
import d54.ss;
import d59.h;
import f94.b5;
import g16.p;
import g28.c;
import p70.q;
import p90.b9;
import z9.c0;

/* JADX INFO: loaded from: classes5.dex */
public final class WidgetShareActivity extends b implements p {
    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void K() {
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        intent.getClass();
        c.C(intent);
        super.onCreate(bundle);
        if (bundle != null) {
            finish();
            return;
        }
        Intent intent2 = getIntent();
        intent2.getClass();
        CharSequence charSequenceF = c.F(intent2, q.H(getIntent().getAction(), "android.intent.action.PROCESS_TEXT") ? "android.intent.extra.PROCESS_TEXT" : "android.intent.extra.TEXT");
        Intent intent3 = getIntent();
        intent3.getClass();
        String strQ = c.Q(intent3, "android.intent.extra.shortcut.ID");
        if (charSequenceF == null && getIntent().getType() != null) {
            finish();
        } else if (getCallingActivity() == null && isTaskRoot()) {
            b9.BF(c0.G(this), null, 0, new b5((Object) this, (Object) charSequenceF, strQ, (byte) 10), 3);
        } else {
            startActivity(new Intent(this, (Class<?>) WidgetShareActivity.class).addFlags(268435456).putExtra("android.intent.extra.TEXT", charSequenceF != null ? charSequenceF.toString() : null).putExtra("android.intent.extra.shortcut.ID", strQ));
            finish();
        }
    }

    @Override // b6.s, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        finish();
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (((h) ss.H(h.class, null)).H()) {
            finish();
        }
    }
}
