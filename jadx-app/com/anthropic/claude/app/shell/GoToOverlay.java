package com.anthropic.claude.app.shell;

import com.anthropic.router.model.Overlay;

/* JADX INFO: loaded from: classes.dex */
public interface GoToOverlay extends Overlay {
    @Override // g32.j
    default int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Overlay
    default boolean BH() {
        return false;
    }

    @Override // com.anthropic.router.model.Overlay
    default boolean C4() {
        return false;
    }

    boolean J3();
}
