package com.anthropic.claude.media.player;

import b14.bc_;
import c48.m;
import g31.l;
import g51.f;
import h9.c6;
import i05.ct;
import i05.d6;
import p51.b2;
import p69.g;
import p69.j;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends f implements j {
    public final /* synthetic */ d6 CH;
    public final /* synthetic */ bc_ CJ;
    public final /* synthetic */ c6 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d6 d6Var, bc_ bc_Var, c6 c6Var) {
        super(2, null);
        this.CH = d6Var;
        this.CJ = bc_Var;
        this.CK = c6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (((Boolean) this.CH.H.getValue()).booleanValue()) {
            g31.j jVar = g31.j.CG;
            m mVar = l.B;
            if (mVar != null && mVar.H(jVar)) {
                mVar.J(jVar, "LoopingVideo", "no playable video track");
            }
            Object noVideoTrackException = this.CH.B() == ct.CG ? new NoVideoTrackException("the clip has no video track") : new UndecodableVideoException("the device can decode none of the clip's tracks");
            this.CJ.stop();
            ((g) this.CK.getValue()).invoke(noVideoTrackException);
        }
        return b2.B;
    }
}
