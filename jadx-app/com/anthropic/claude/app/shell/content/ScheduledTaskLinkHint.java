package com.anthropic.claude.app.shell.content;

import com.anthropic.claude.app.shell.WebPageHint;
import com.anthropic.router.model.SectionCheckHint;
import d54.cp;
import j77.w;
import p52.b9;
import p52.v;

/* JADX INFO: loaded from: classes3.dex */
final class ScheduledTaskLinkHint extends g51.c implements WebPageHint, SectionCheckHint {
    public final String B;

    public ScheduledTaskLinkHint(String str) {
        this.B = str;
    }

    @Override // com.anthropic.claude.app.shell.WebPageHint
    public final String R7(String str) {
        return w.C1(cp.B, str, v.T("scheduled-task", this.B), b9.CF);
    }
}
