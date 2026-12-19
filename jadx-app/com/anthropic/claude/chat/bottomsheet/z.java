package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements p93.q {
    public final /* synthetic */ p69.j CF;
    public final /* synthetic */ ChatScreenArtifactSheetDestination.ViewArtifact CG;

    public z(p69.j jVar, ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact) {
        this.CF = jVar;
        this.CG = viewArtifact;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        this.CF.invoke(this.CG, bool);
        return p51.b2.B;
    }
}
