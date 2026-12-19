package com.anthropic.claude.policy;

import android.content.Intent;
import android.os.Bundle;
import b6.s;
import d54.ss;
import g16.b1;
import g16.p;
import g28.c;
import k54.bc_;
import k56.c2;
import k56.n4;
import m4.br;

/* JADX INFO: loaded from: classes5.dex */
public final class PermissionsRationaleActivity extends s implements p {
    @Override // b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        intent.getClass();
        c.C(intent);
        super.onCreate(bundle);
        c2 c2Var = n4.P;
        c2.K(this);
        new k54.p(new br(this), (bc_) ss.H(bc_.class, null)).D((String) ss.H(String.class, b1.V), false, false, false);
        finish();
    }
}
