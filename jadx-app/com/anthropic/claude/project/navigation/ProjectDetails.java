package com.anthropic.claude.project.navigation;

import i75.cg;
import k32.dn;
import k58.l;

/* JADX INFO: loaded from: classes2.dex */
public final class ProjectDetails extends g51.c implements ProjectPage, l {
    public static final String a = "com.anthropic.claude.project.navigation.ProjectDetails\nparams\nc:M";
    public final cg B;

    public ProjectDetails(cg cgVar) {
        this.B = cgVar;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final int SD() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return this.B.VM();
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return new dn(this.B.N1());
    }
}
