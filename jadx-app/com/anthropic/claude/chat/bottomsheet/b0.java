package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ d77.h CJ;
    public final /* synthetic */ p69.j CK;
    public final /* synthetic */ ChatScreenArtifactSheetDestination.ViewArtifact CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d77.h hVar, p69.j jVar, ChatScreenArtifactSheetDestination.ViewArtifact viewArtifact) {
        super(2, null);
        this.CJ = hVar;
        this.CK = jVar;
        this.CL = viewArtifact;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            p93.cg cgVarBX = h9.j.BX(new d77.f(this.CJ, (byte) 20));
            z zVar = new z(this.CK, this.CL);
            this.CH = true;
            Object objB = cgVarBX.B(zVar, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
