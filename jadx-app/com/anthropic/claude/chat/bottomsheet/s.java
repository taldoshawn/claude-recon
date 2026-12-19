package com.anthropic.claude.chat.bottomsheet;

import d98.b75;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s {
    public static final void B(l08.j jVar) {
        jVar.H(new e00.bl((byte) 2), new b75(new ChatScreenArtifactSheetDestination[]{ChatScreenArtifactSheetDestination.Closed.INSTANCE}, (byte) 17));
    }

    public static final boolean C(d77.m mVar, d77.m mVar2) {
        return ((mVar instanceof d77.m.b) && (mVar2 instanceof d77.m.b)) ? p70.q.H(new d98.df(((d77.m.b) mVar).F(), null, null, 6).getKey(), new d98.df(((d77.m.b) mVar2).F(), null, null, 6).getKey()) : p70.q.H(mVar, mVar2);
    }
}
