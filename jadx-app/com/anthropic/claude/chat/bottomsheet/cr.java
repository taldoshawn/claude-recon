package com.anthropic.claude.chat.bottomsheet;

import d98.mm;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class cr implements p69.g {
    public final /* synthetic */ mm CF;

    public cr(mm mmVar) {
        this.CF = mmVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        Set set = (Set) this.CF.B75.B().get(new f88.dl(((f88.dl) obj).B));
        return set == null ? p52.bc_.CF : set;
    }
}
