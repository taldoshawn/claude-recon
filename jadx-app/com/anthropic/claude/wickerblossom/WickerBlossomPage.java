package com.anthropic.claude.wickerblossom;

import com.anthropic.router.model.Destination;
import g51.c;
import k58.bn;

/* JADX INFO: loaded from: classes.dex */
public final class WickerBlossomPage extends c implements Destination, bn {
    public static final String a = "com.anthropic.claude.wickerblossom.WickerBlossomPage\ns\ni\ncn?In?T";
    public final Integer B;
    public final String C;

    public WickerBlossomPage(int i, Integer num, String str) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        this.B = num;
        this.C = str;
    }

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.router.model.Destination
    public final int SD() {
        return this.C == null ? 1 : 3;
    }
}
