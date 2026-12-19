package com.anthropic.claude.app.main;

import java.util.Set;
import p52.b2;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends g51.g implements p69.j {
    public final /* synthetic */ MainAppScreens CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(MainAppScreens mainAppScreens) {
        super(2, null);
        this.CJ = mainAppScreens;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.CH;
        p51.j.F(obj);
        Set set2 = set;
        String str = ((MainAppScreens.AddAccount) this.CJ).D;
        return Boolean.valueOf(!b2.BQ(set2, str != null ? new k32.c(str) : null));
    }
}
