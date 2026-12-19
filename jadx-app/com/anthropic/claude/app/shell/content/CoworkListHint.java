package com.anthropic.claude.app.shell.content;

import com.anthropic.claude.app.shell.WebPageHint;
import com.anthropic.router.model.SectionCheckHint;
import d54.cp;

/* JADX INFO: loaded from: classes3.dex */
public final class CoworkListHint extends g51.c implements WebPageHint, SectionCheckHint {
    public final String B;

    public CoworkListHint(String str) {
        this.B = str;
    }

    @Override // com.anthropic.claude.app.shell.WebPageHint
    public final String R7(String str) {
        return cp.J(this.B);
    }
}
