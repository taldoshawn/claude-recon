package com.anthropic.claude.project.navigation;

import com.anthropic.router.model.Destination;
import i75.cg;
import i77.g;
import k32.dn;

/* JADX INFO: loaded from: classes2.dex */
public final class ProjectMemory extends g51.c implements ProjectPage {
    public static final String a = "com.anthropic.claude.project.navigation.ProjectMemory\nparams\nc:M";
    public final g B;

    public ProjectMemory(g gVar) {
        this.B = gVar;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return new dn(this.B.N1());
    }

    @Override // com.anthropic.router.model.Destination
    public final Destination getParent() {
        return new ProjectDetails(new cg(this.B.N1()));
    }
}
