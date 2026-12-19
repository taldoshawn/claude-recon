package com.anthropic.claude.coil;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class PictureTooLarge extends IOException {
    public final String CF;
    public final boolean CG;

    public PictureTooLarge(String str, boolean z) {
        super("A picture's download passed the size limit for ".concat(str));
        this.CF = str;
        this.CG = z;
    }

    public /* synthetic */ PictureTooLarge() {
        this("one", false);
    }
}
