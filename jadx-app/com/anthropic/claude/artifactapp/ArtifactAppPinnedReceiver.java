package com.anthropic.claude.artifactapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import d54.kh;
import d72.rf;
import d79.r;
import g12.b;
import g16.p;
import p51.h;
import p51.j;
import p90.b9;
import p93.cd;
import p93.cl;
import p93.v;

/* JADX INFO: loaded from: classes3.dex */
public final class ArtifactAppPinnedReceiver extends BroadcastReceiver implements p {
    public static final cl CM;
    public static final cd CN;
    public final h CF = j.C(1, new d79.j(this, 8));
    public final h CG = j.C(1, new d79.j(this, 9));
    public final h CH = j.C(1, new d79.j(this, 10));
    public final h CJ = j.C(1, new d79.j(this, 11));
    public final h CK = j.C(1, new d79.j(this, 12));
    public final h CL = j.C(1, new d79.j(this, 13));

    static {
        cl clVarC = v.C(0, 1, 0, 5);
        CM = clVarC;
        CN = v.F(clVarC);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        r rVarBF = rf.BF(intent.getData());
        if (rVarBF == null) {
            return;
        }
        CM.C(rVarBF);
        b9.BF((b) this.CF.getValue(), ((g12.j) this.CG.getValue()).C(), 0, new kh((Object) this, (Object) rVarBF, (Object) context, (byte) 4), 2).BM(new d79.v(goAsync(), (byte) 0));
    }
}
