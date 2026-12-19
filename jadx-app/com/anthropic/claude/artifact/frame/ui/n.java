package com.anthropic.claude.artifact.frame.ui;

import d64.df;
import d69.fq;
import h14.h3;
import p51.b2;
import p93.b5;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ h3 CJ;
    public final /* synthetic */ q CK;
    public final /* synthetic */ df CL;
    public final /* synthetic */ fq CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(h3 h3Var, q qVar, df dfVar, fq fqVar) {
        super(2, null);
        this.CJ = h3Var;
        this.CK = qVar;
        this.CL = dfVar;
        this.CM = fqVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        df dfVar = this.CL;
        if (!z) {
            final h3 h3Var = this.CJ;
            boolean zQ = h3Var.Q();
            q qVar = this.CK;
            if (zQ) {
                h3Var.X(ArtifactCommentsDestination.ArtifactComments.CH);
                ArtifactCommentsDestination artifactCommentsDestination = qVar.CG;
                if (qVar.CF != dfVar) {
                    artifactCommentsDestination = null;
                }
                if (artifactCommentsDestination != null) {
                    h3Var.X(artifactCommentsDestination);
                }
                if (qVar.CF == dfVar) {
                    qVar.CH = true;
                }
            }
            b5 b5Var = new b5(h9.j.BX(new p69.b() { // from class: com.anthropic.claude.artifact.frame.ui.k
                @Override // p69.b
                public final Object invoke() {
                    return (ArtifactCommentsDestination) h3Var.G();
                }
            }), new l(2, null), (byte) 2);
            m mVar = new m(qVar, dfVar);
            this.CH = true;
            Object objB = b5Var.B(mVar, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        this.CM.P(dfVar);
        return b2.B;
    }
}
