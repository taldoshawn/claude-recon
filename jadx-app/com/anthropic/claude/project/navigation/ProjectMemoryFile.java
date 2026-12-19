package com.anthropic.claude.project.navigation;

import com.anthropic.claude.ui.navigation.PickedFromList;
import com.anthropic.router.model.Destination;
import i77.g;
import k32.dn;
import p51.k;

/* JADX INFO: loaded from: classes2.dex */
public final class ProjectMemoryFile extends g51.c implements ProjectPage, PickedFromList {
    public static final String a = "com.anthropic.claude.project.navigation.ProjectMemoryFile\nprojectId\npath\nc:VÏÐ:T";
    public final String B;
    public final String C;

    public ProjectMemoryFile(String str, String str2) {
        this.B = str;
        this.C = str2;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 3;
    }

    @Override // com.anthropic.claude.ui.navigation.PickedFromList
    public final Object CJ() {
        return new dn(this.B);
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return new k(new dn(this.B), this.C);
    }

    @Override // com.anthropic.router.model.Destination
    public final Destination getParent() {
        return new ProjectMemory(new g(this.B));
    }
}
