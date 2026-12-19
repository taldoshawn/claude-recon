package com.anthropic.claude.app.shell.content;

import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public final class CoworkScheduledTasks extends g51.c implements CoworkScheduled {
    public static final String a = "cowork/ClaudeAppDestination.List.CoworkScheduledTasks\nentryPoint\nck0M";
    public final c75.h B;

    public static Object a(int i, Object obj) {
        return c75.h.CF;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return b8.B(CoworkScheduledTasks.class);
    }
}
