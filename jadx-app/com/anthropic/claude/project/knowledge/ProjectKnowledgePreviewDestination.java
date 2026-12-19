package com.anthropic.claude.project.knowledge;

import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes5.dex */
public interface ProjectKnowledgePreviewDestination extends g32.j {
    public static final Dismissed B = null;
    public static final Preview C = null;
    public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgePreviewDestination\nsm0m1";

    public static final class Dismissed extends g51.b implements ProjectKnowledgePreviewDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-245563732, "Dismissed");
        public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgePreviewDestination.Dismissed\no";
    }

    public static final class Preview extends g51.c implements ProjectKnowledgePreviewDestination, l07.f {
        public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgePreviewDestination.Preview\nfileId\nkind\nc:T:M";
        public final String B;
        public final s C;

        public Preview(String str, s sVar) {
            this.B = str;
            this.C = sVar;
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
