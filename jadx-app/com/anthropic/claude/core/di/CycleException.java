package com.anthropic.claude.core.di;

import g16.b4;
import g16.d;
import java.util.ArrayList;
import p52.b2;
import p52.bn;

/* JADX INFO: loaded from: classes.dex */
public final class CycleException extends DiException {
    public final b4 CF;
    public final d CG;
    public final ArrayList CH;

    public CycleException(d dVar, b4 b4Var) {
        super("", null);
        this.CF = b4Var;
        this.CG = dVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.B());
        this.CH = arrayList;
    }

    public final void B(d dVar, b4 b4Var) {
        this.CH.add(dVar.B() + " in " + b4Var.M.C);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Dependency cycle: ".concat(b2.C9(new bn(this.CH), " → ", null, null, null, 62));
    }
}
