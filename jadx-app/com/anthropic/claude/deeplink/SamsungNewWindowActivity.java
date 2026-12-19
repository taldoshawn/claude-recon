package com.anthropic.claude.deeplink;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import f07.bv;
import j77.w;

/* JADX INFO: loaded from: classes5.dex */
public final class SamsungNewWindowActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intentAddFlags = bv.R(this).addFlags(134217728);
        intentAddFlags.getClass();
        w.BS(this, intentAddFlags);
        finish();
    }
}
