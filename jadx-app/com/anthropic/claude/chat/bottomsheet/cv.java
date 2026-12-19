package com.anthropic.claude.chat.bottomsheet;

import e92.jc;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cv extends p70.n implements p69.j {
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        e65.c6 c6Var = (e65.c6) obj;
        String str = (String) obj2;
        jc jcVar = (jc) this.receiver;
        return (e65.bm) (str != null ? jcVar.C().C.get(new p51.k(str, Integer.valueOf(c6Var.D))) : jcVar.C().B.get(c6Var));
    }
}
