package com.anthropic.claude.app.shell.content;

import com.anthropic.router.model.SectionCheckHint;
import d54.cp;
import j77.w;
import p52.b9;
import p52.v;

/* JADX INFO: loaded from: classes3.dex */
public final class CoworkSessionHint extends g51.c implements CodeSessionWebLink, SectionCheckHint {
    public final String B;

    public CoworkSessionHint(String str) {
        this.B = str;
    }

    @Override // com.anthropic.claude.app.shell.WebPageHint
    public final String R7(String str) {
        return w.C1(cp.B, str, v.T("cowork", this.B), b9.CF);
    }

    public /* synthetic */ CoworkSessionHint(String str, int i) {
        this(str);
    }
}
