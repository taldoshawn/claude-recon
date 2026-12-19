package com.anthropic.claude.app.shell.content;

import k32.fq;

/* JADX INFO: loaded from: classes.dex */
public final class CoworkScheduledTaskRuns extends g51.c implements CoworkScheduled {
    public static final String a = "cowork/ClaudeAppDestination.List.CoworkScheduledTaskRuns\ntriggerId\ntaskName\nc:Vîï:T";
    public final String B;
    public final String C;

    public CoworkScheduledTaskRuns(String str, String str2) {
        this.B = str;
        this.C = str2;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return fq.B(this.B);
    }
}
