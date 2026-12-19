package com.anthropic.claude.project.navigation;

import i74.bf;
import k32.dn;

/* JADX INFO: loaded from: classes2.dex */
public final class TemplateUploadMaterialScreen extends g51.c implements ProjectPage {
    public static final String a = "com.anthropic.claude.project.navigation.TemplateUploadMaterialScreen\nparams\nc:M";
    public final bf B;

    public TemplateUploadMaterialScreen(bf bfVar) {
        this.B = bfVar;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return new dn(this.B.N1());
    }
}
