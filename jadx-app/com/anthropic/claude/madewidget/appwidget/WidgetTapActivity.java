package com.anthropic.claude.madewidget.appwidget;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import b6.bq;
import b6.br;
import b6.z;
import c55.k;
import com.anthropic.claude.ui.composeactivity.b;
import d54.ss;
import d59.h;
import e81.dm;
import g16.p;
import h02.c;
import h34.gf;
import h39.l;
import h40.c2;
import h48.cd;
import h82.cs;
import h88.bw;
import i9.d;
import p51.b2;
import p70.q;
import p79.b5;
import p90.b0;
import p90.b9;
import z9.c0;

/* JADX INFO: loaded from: classes5.dex */
public final class WidgetTapActivity extends b implements p {
    public static final cd K6 = new cd((byte) 23);
    public gf K5;

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void K() {
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void S() {
        if (q.H(getIntent().getAction(), "com.anthropic.claude.madewidget.ASK")) {
            super.S();
        } else {
            z.C(this, new br(0, 0, new bq((byte) 0), 2), null, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        k kVar;
        String authority;
        Integer numC7;
        super.onCreate(bundle);
        if (q.H(getIntent().getAction(), "com.anthropic.claude.madewidget.ASK")) {
            gf gfVar = ((cs) ((bw) ss.H(bw.class, null))).G;
            if (bundle != null) {
                gfVar = null;
            }
            if (gfVar == null) {
                finish();
                return;
            }
            ((b0) gfVar.D).C5(b2.B);
            this.K5 = gfVar;
            c.C3(this, new d(562894729, new c2(gfVar, (byte) 8), true));
            ((b0) gfVar.F).BM(new l(this, (byte) 28));
            return;
        }
        Intent intent = getIntent();
        intent.getClass();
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
                if (q.H(lastPathSegment, "row") && (lastPathSegment = g28.c.Q(intent, "key")) == null) {
                    kVar = null;
                } else {
                    kVar = new k(iIntValue, lastPathSegment, (byte) 7);
                }
            }
        }
        if (bundle != null) {
            kVar = null;
        }
        if (kVar == null) {
            finish();
        } else {
            b9.BF(c0.G(this), null, 0, new dm(this, kVar), 3);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        gf gfVar = this.K5;
        if (gfVar != null) {
            ((b0) gfVar.F).C5(Boolean.FALSE);
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onPause() {
        gf gfVar;
        super.onPause();
        if (!((h) ss.H(h.class, null)).H() || (gfVar = this.K5) == null) {
            return;
        }
        ((b0) gfVar.F).C5(Boolean.FALSE);
    }
}
