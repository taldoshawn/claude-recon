package com.anthropic.claude.chat.bottomsheet.model;

import h14.h3;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final void B(h3 h3Var, boolean z, p69.b bVar) {
        if (h3Var.Q()) {
            h3Var.X(new ModelSelectorBottomSheetDestination.SelectModel(z));
            bVar.invoke();
        }
    }
}
