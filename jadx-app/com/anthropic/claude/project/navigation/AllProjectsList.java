package com.anthropic.claude.project.navigation;

import k58.d0;
import k58.l;

/* JADX INFO: loaded from: classes2.dex */
public final class AllProjectsList extends g51.b implements ProjectPage, l, d0 {
    public static final AllProjectsList INSTANCE = new AllProjectsList(-1157319467, null);
    public static final String a = "com.anthropic.claude.project.navigation.AllProjectsList\no";

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return true;
    }

    @Override // g51.b
    public final String toString() {
        return "AllProjectsList";
    }
}
