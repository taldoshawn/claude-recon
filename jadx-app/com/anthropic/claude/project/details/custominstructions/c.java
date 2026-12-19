package com.anthropic.claude.project.details.custominstructions;

import p70.x;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c extends x {
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    @Override // p77.f
    public final Object get() {
        boolean zP0;
        g gVar = (g) this.receiver;
        int iOrdinal = gVar.NZ().ordinal();
        if (iOrdinal != 0) {
            zP0 = iOrdinal == 1 ? gVar.P0() : false;
        }
        return Boolean.valueOf(zP0);
    }
}
