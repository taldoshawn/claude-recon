package com.anthropic.claude.chat.bottomsheet;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dz extends p70.n implements p69.g {
    @Override // p69.g
    public final Object invoke(Object obj) {
        d73.n nVar = (d73.n) obj;
        e64.w wVar = (e64.w) this.receiver;
        List list = (List) ((Map) wVar.KT.getValue()).get(new k32.b1(nVar.D()));
        if (list != null) {
            return (d73.b) p52.b2.C4(list, wVar.BB(nVar));
        }
        return null;
    }
}
