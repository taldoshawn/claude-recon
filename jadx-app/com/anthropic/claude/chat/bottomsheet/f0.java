package com.anthropic.claude.chat.bottomsheet;

import c70.hm;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements p69.k {
    public final /* synthetic */ p69.l CF;
    public final /* synthetic */ hm CG;

    public f0(p69.l lVar, hm hmVar) {
        this.CF = lVar;
        this.CG = hmVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = ((k32.c2) obj).B;
        Boolean bool = (Boolean) obj3;
        bool.getClass();
        k32.c2 c2Var = new k32.c2(str);
        hm hmVar = this.CG;
        this.CF.invoke(c2Var, (String) obj2, bool, hmVar);
        return p51.b2.B;
    }
}
