package com.anthropic.claude.code.remote.navigation;

import com.anthropic.router.model.Destination;
import f16.w6;
import g51.c;
import j77.z;
import k32.d9;
import k32.f5;
import k58.c5;
import k58.cv;
import k58.dn;
import k58.m;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public final class CodeRemoteSession extends c implements OpensBesideProjectChat, m, cv, dn, c5 {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeRemoteSession\nparams\nbesideItsChat\nc:MzZ";
    public final w6 B;
    public final boolean C;

    public CodeRemoteSession(w6 w6Var, boolean z) {
        this.B = w6Var;
        this.C = z;
    }

    public static CodeRemoteSession B38(CodeRemoteSession codeRemoteSession, w6 w6Var, boolean z, int i) {
        if ((i & 1) != 0) {
            w6Var = codeRemoteSession.B;
        }
        if ((i & 2) != 0) {
            z = codeRemoteSession.C;
        }
        return new CodeRemoteSession(w6Var, z);
    }

    @Override // k58.dn
    public final String B35() {
        return this.B.W2();
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.router.model.Destination
    public final int K2() {
        return SD();
    }

    @Override // com.anthropic.router.model.Destination
    public final int SD() {
        return (this.B.W2() != null || this.B.B40() == null) ? 3 : 1;
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final OpensBesideProjectChat T7(boolean z) {
        return B38(this, null, z, 1);
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return this.B.VM();
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final boolean VT() {
        return this.C;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    @Override // com.anthropic.router.model.Destination
    public final boolean VX(Destination destination) {
        boolean zEquals;
        if (this.B.W2() == null || this.B.B41() || !(destination instanceof CodeRemoteSession)) {
            return false;
        }
        CodeRemoteSession codeRemoteSession = (CodeRemoteSession) destination;
        if (codeRemoteSession.B.VM() || !q.H(codeRemoteSession.B.B44(), this.B.B44())) {
            return false;
        }
        String strB43 = codeRemoteSession.B.B43();
        String strB44 = this.B.B43();
        if (strB43 == null) {
            zEquals = true;
            if (strB44 != null) {
                zEquals = false;
            }
        } else if (strB44 != null) {
            zEquals = strB43.equals(strB44);
        } else {
            zEquals = false;
        }
        return zEquals;
    }

    @Override // k58.cv
    public final boolean XM(Destination destination) {
        return (destination instanceof CodeRemoteSession) && this.B.B45(((CodeRemoteSession) destination).B);
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        String strW2 = this.B.W2();
        if (strW2 != null) {
            return new f5(z.C0(strW2));
        }
        String strB40 = this.B.B40();
        return strB40 != null ? new d9(strB40) : this.B;
    }
}
