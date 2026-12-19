package com.anthropic.claude.artifact.frame.ui;

import d64.df;
import p51.b2;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements p93.q {
    public final /* synthetic */ q CF;
    public final /* synthetic */ df CG;

    public m(q qVar, df dfVar) {
        this.CF = qVar;
        this.CG = dfVar;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        ArtifactCommentsDestination artifactCommentsDestination = (ArtifactCommentsDestination) obj;
        q qVar = this.CF;
        df dfVar = qVar.CF;
        df dfVar2 = this.CG;
        if (dfVar != dfVar2) {
            qVar.CH = false;
        }
        qVar.CF = dfVar2;
        if (artifactCommentsDestination.equals(ArtifactCommentsDestination.ArtifactComments.CH)) {
            artifactCommentsDestination = null;
        }
        qVar.CG = artifactCommentsDestination;
        return b2.B;
    }
}
