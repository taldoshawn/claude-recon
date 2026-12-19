package com.anthropic.claude.code.remote.navigation;

import com.anthropic.router.model.Destination;
import f16.bq2;
import f16.c43;
import f16.dg0;
import f16.w6;
import g51.c;
import j18.dq0;
import j77.z;
import k32.f5;
import k58.m;

/* JADX INFO: loaded from: classes.dex */
public final class CodeSessionOverview extends c implements OpensBesideProjectChat, m {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeSessionOverview\nparams\nbesideItsChat\nc:MzZ";
    public final dg0 B;
    public final boolean C;

    public CodeSessionOverview(dg0 dg0Var, boolean z) {
        this.B = dg0Var;
        this.C = z;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean JD(Destination destination) {
        if (!(destination instanceof CodeRemoteSession)) {
            return false;
        }
        String strW2 = ((CodeRemoteSession) destination).B.W2();
        String strC0 = strW2 != null ? z.C0(strW2) : null;
        return strC0 != null ? strC0.equals(z.C0(this.B.B38())) : false;
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final OpensBesideProjectChat T7(boolean z) {
        return new CodeSessionOverview(this.B, z);
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final boolean VT() {
        return this.C;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return new f5(z.C0(this.B.B38()));
    }

    @Override // com.anthropic.router.model.Destination
    public final Destination getParent() {
        return new CodeRemoteSession(new w6(this.B.B38(), false, (bq2) null, (String) null, (dq0) null, (c43) null, (String) null, false, 510).B47(this.B.B21()), false);
    }
}
