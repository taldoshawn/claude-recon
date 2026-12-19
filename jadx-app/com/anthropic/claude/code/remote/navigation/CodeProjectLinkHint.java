package com.anthropic.claude.code.remote.navigation;

import c70.jt;
import f16.c43;
import g51.c;
import l04.d0;

/* JADX INFO: loaded from: classes4.dex */
public final class CodeProjectLinkHint extends c implements d0 {
    public final c43 JX;
    public final jt JZ;

    public CodeProjectLinkHint(c43 c43Var, jt jtVar) {
        this.JX = c43Var;
        this.JZ = jtVar;
    }

    @Override // g51.c
    public final Object B37() {
        jt jtVar = this.JZ;
        return new Object[]{this.JX, jtVar != null ? Integer.valueOf(jtVar.ordinal() + 1) : null};
    }
}
