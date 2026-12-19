package com.anthropic.claude.project.navigation;

import com.anthropic.router.model.Destination;
import i75.cg;
import i79.cl;
import k32.dn;

/* JADX INFO: loaded from: classes2.dex */
public final class ProjectKnowledge extends g51.c implements ProjectPage {
    public static final String a = "com.anthropic.claude.project.navigation.ProjectKnowledge\nparams\nc:M";
    public final cl B;

    public ProjectKnowledge(cl clVar) {
        this.B = clVar;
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
