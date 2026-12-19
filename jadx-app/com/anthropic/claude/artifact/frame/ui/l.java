package com.anthropic.claude.artifact.frame.ui;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends g51.g implements p69.j {
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        ArtifactCommentsDestination artifactCommentsDestination = (ArtifactCommentsDestination) this.CH;
        p51.j.F(obj);
        return Boolean.valueOf(!p70.q.H(artifactCommentsDestination, ArtifactCommentsDestination.Dismissed.CH));
    }
}
