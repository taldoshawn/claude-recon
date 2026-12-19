package com.anthropic.claude.artifact.frame.ui;

import d71.dt;
import h14.b4;
import p51.b2;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements p69.b {
    public final /* synthetic */ b4 CF;
    public final /* synthetic */ l08.j CG;

    public j(b4 b4Var, l08.j jVar) {
        this.CF = b4Var;
        this.CG = jVar;
    }

    @Override // p69.b
    public final Object invoke() {
        this.CF.D();
        this.CG.H(new dt(), new c08.g(new ArtifactCommentsDestination[]{ArtifactCommentsDestination.Dismissed.CH}, (byte) 23));
        return b2.B;
    }
}
