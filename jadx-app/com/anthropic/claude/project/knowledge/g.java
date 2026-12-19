package com.anthropic.claude.project.knowledge;

import i88.ck;
import p51.b2;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ ck CJ;
    public final /* synthetic */ String CK;
    public final /* synthetic */ ProjectKnowledgePreviewDestination.Preview CL;
    public final /* synthetic */ p69.g CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ck ckVar, String str, ProjectKnowledgePreviewDestination.Preview preview, p69.g gVar) {
        super(2, null);
        this.CJ = ckVar;
        this.CK = str;
        this.CL = preview;
        this.CM = gVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            String str = this.CL.B;
            this.CH = true;
            Object objCC = this.CJ.CC(this.CK, str, this);
            p59.b bVar = p59.b.CF;
            if (objCC == bVar) {
                return bVar;
            }
        }
        this.CM.invoke(Boolean.FALSE);
        return b2.B;
    }
}
