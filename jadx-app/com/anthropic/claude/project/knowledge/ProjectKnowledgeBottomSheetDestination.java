package com.anthropic.claude.project.knowledge;

import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes5.dex */
public interface ProjectKnowledgeBottomSheetDestination extends g32.j {
    public static final AddContent B = null;
    public static final Closed C = null;
    public static final CreateDoc D = null;
    public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgeBottomSheetDestination\nsm0m1m2";

    /* JADX INFO: loaded from: classes4.dex */
    public static final class AddContent extends g51.b implements ProjectKnowledgeBottomSheetDestination {
        public static final AddContent INSTANCE = new AddContent(-1984087647, "AddContent");
        public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgeBottomSheetDestination.AddContent\no";
    }

    public static final class Closed extends g51.b implements ProjectKnowledgeBottomSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-1010271499, "Closed");
        public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgeBottomSheetDestination.Closed\no";
    }

    public static final class CreateDoc extends g51.b implements ProjectKnowledgeBottomSheetDestination {
        public static final CreateDoc INSTANCE = new CreateDoc(-1081931661, "CreateDoc");
        public static final String a = "com.anthropic.claude.project.knowledge.ProjectKnowledgeBottomSheetDestination.CreateDoc\no";
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
