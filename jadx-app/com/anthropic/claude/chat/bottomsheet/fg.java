package com.anthropic.claude.chat.bottomsheet;

import e00.h1;

/* JADX INFO: loaded from: classes4.dex */
public final class fg extends g51.f implements p69.j {
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ l08.j CJ;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.PreviewSentAttachment CK;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(boolean z, l08.j jVar, ChatScreenModalBottomSheetDestination.PreviewSentAttachment previewSentAttachment, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        super(2, null);
        this.CH = z;
        this.CJ = jVar;
        this.CK = previewSentAttachment;
        this.CL = chatScreenModalBottomSheetDestination;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            l08.j jVar = this.CJ;
            if (p70.q.H(l01.b.K(jVar), this.CK)) {
                jVar.H(new h1((byte) 22), new k84.b5((g51.c) this.CL, (byte) 23));
            }
        }
        return p51.b2.B;
    }
}
