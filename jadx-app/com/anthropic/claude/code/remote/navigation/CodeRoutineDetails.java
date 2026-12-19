package com.anthropic.claude.code.remote.navigation;

import c70.ld;
import g51.c;
import k32.fq;

/* JADX INFO: loaded from: classes.dex */
public final class CodeRoutineDetails extends c implements OpensBesideProjectChat {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeRoutineDetails\ntriggerId\nentryPoint\nbesideItsChat\nc:Vîïk0MzZ";
    public final String B;
    public final ld C;
    public final boolean D;

    public CodeRoutineDetails(String str, ld ldVar, boolean z) {
        this.B = str;
        this.C = ldVar;
        this.D = z;
    }

    public static CodeRoutineDetails B38(CodeRoutineDetails codeRoutineDetails, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            str = codeRoutineDetails.B;
        }
        ld ldVar = codeRoutineDetails.C;
        if ((i & 4) != 0) {
            z = codeRoutineDetails.D;
        }
        return new CodeRoutineDetails(str, ldVar, z);
    }

    public static Object a(int i, Object obj) {
        return ld.UNSPECIFIED;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.router.model.Destination
    public final int SD() {
        return 3;
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final OpensBesideProjectChat T7(boolean z) {
        return B38(this, null, z, 3);
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final boolean VT() {
        return this.D;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return fq.B(this.B);
    }
}
