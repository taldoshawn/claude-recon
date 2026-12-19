package com.anthropic.claude.project.knowledge;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends g51.g implements p69.j {
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        ProjectKnowledgePreviewDestination projectKnowledgePreviewDestination = (ProjectKnowledgePreviewDestination) this.CH;
        p51.j.F(obj);
        return Boolean.valueOf(p70.q.H(projectKnowledgePreviewDestination, ProjectKnowledgePreviewDestination.Dismissed.INSTANCE));
    }
}
