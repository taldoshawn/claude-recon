package com.anthropic.claude.project.details.custominstructions;

import p70.n;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h extends n implements p69.g {
    public static final h CF = new h(1, null, "", "1087738ade43", 0);

    @Override // p69.g
    public final Object invoke(Object obj) {
        g gVar = (g) obj;
        int iOrdinal = gVar.NZ().ordinal();
        boolean z = true;
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
            z = false;
        }
        String string = gVar.CL.G().CH.toString();
        if (gVar.P0() && z && string.length() <= 20000) {
            return string;
        }
        return null;
    }
}
