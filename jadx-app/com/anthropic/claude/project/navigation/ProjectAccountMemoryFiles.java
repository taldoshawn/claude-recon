package com.anthropic.claude.project.navigation;

import com.anthropic.router.model.Destination;
import i77.g;
import k32.dn;

/* JADX INFO: loaded from: classes2.dex */
public final class ProjectAccountMemoryFiles extends g51.c implements ProjectPage {
    public static final String a = "com.anthropic.claude.project.navigation.ProjectAccountMemoryFiles\nprojectId\nc:VÏÐ";
    public final String B;

    public ProjectAccountMemoryFiles(String str) {
        this.B = str;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return new dn(this.B);
    }

    @Override // com.anthropic.router.model.Destination
    public final Destination getParent() {
        return new ProjectMemory(new g(this.B));
    }
}
