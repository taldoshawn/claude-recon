package com.anthropic.claude.filedownload;

import f44.kb;
import h34.j1;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class PublicDownloadsException extends IOException {
    public final int CF;
    public final Boolean CG;
    public final kb CH;

    public PublicDownloadsException(int i, Throwable th, Boolean bool, boolean z, kb kbVar) {
        super(j1.C(i, bool, z, kbVar != null), th);
        this.CF = i;
        this.CG = bool;
        this.CH = kbVar;
    }

    public PublicDownloadsException(int i, Exception exc) {
        this(i, exc, (Boolean) null, (kb) null, 24);
    }

    public /* synthetic */ PublicDownloadsException(int i, Throwable th, Boolean bool, kb kbVar, int i24) {
        this(i, th, bool, false, (i24 & 16) != 0 ? null : kbVar);
    }
}
