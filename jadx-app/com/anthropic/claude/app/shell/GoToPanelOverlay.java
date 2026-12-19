package com.anthropic.claude.app.shell;

import c70.gq;
import g51.c;

/* JADX INFO: loaded from: classes.dex */
public final class GoToPanelOverlay extends c implements GoToOverlay {
    public static final String a = "com.anthropic.claude.app.shell.GoToPanelOverlay\nsearchFrom\nneedsRoom\nc:?MtZ";
    public final gq B;
    public final boolean C;

    public GoToPanelOverlay(gq gqVar, boolean z) {
        this.B = gqVar;
        this.C = z;
    }

    @Override // com.anthropic.claude.app.shell.GoToOverlay
    public final boolean J3() {
        return this.C;
    }
}
