package com.anthropic.claude.api.mcp.institutions;

import c92.n;
import d09.md;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends n {
    public static final d F = new d(md.F, (byte) 1);

    @Override // c92.n
    public final void C(Exception exc, String str) {
        if (exc instanceof NoText) {
            return;
        }
        c92.h hVar = c92.k.B;
        z7.d.B1(exc, c92.j.CJ, "DashboardInsight.follow_up");
    }
}
