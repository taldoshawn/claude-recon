package com.anthropic.claude.code.remote.navigation;

import f23.bj;
import f23.bm;
import g51.c;
import k32.f2;

/* JADX INFO: loaded from: classes.dex */
public final class CodeProjectLink extends c implements CodePage {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeProjectLink\nprojectId\nC:Vàá";
    public final String B;
    public bm JX;
    public boolean JZ;

    public /* synthetic */ CodeProjectLink(String str, bm bmVar, int i) {
        this(str, (i & 2) != 0 ? new bj(null) : bmVar, false);
    }

    public static Object a(int i, Object obj) {
        CodeProjectLink codeProjectLink = (CodeProjectLink) obj;
        codeProjectLink.JX = new bj(null);
        codeProjectLink.JZ = false;
        return null;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{new f2(this.B), this.JX, Boolean.valueOf(this.JZ)};
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    public CodeProjectLink(String str, bm bmVar, boolean z) {
        this.B = str;
        this.JX = bmVar;
        this.JZ = z;
    }
}
