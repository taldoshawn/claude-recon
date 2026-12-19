package com.anthropic.claude.code.remote.devices;

import h14.h3;
import p51.b2;
import p69.j;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends g51.f implements j {
    public final /* synthetic */ h3 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h3 h3Var) {
        super(2, null);
        this.CH = h3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        h3 h3Var = this.CH;
        if (h3Var.Q()) {
            h3Var.X(DeviceSessionsSheetDestination.DeviceSessions.INSTANCE);
        }
        return b2.B;
    }
}
