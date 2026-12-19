package com.anthropic.claude.project.knowledge;

import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes5.dex */
public interface ProjectDocMenuDialogDestination extends g32.j {
    public static final Delete B = null;
    public static final Dismissed C = null;
    public static final String a = "com.anthropic.claude.project.knowledge.ProjectDocMenuDialogDestination\nsm0m1";

    public static final class Delete extends g51.b implements ProjectDocMenuDialogDestination {
        public static final Delete INSTANCE = new Delete(541560311, "Delete");
        public static final String a = "com.anthropic.claude.project.knowledge.ProjectDocMenuDialogDestination.Delete\no";
    }

    public static final class Dismissed extends g51.b implements ProjectDocMenuDialogDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-2050635555, "Dismissed");
        public static final String a = "com.anthropic.claude.project.knowledge.ProjectDocMenuDialogDestination.Dismissed\no";
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
