package com.anthropic.claude.filedownload;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g {
    public static /* synthetic */ int B(Exception exc) {
        if (exc instanceof SharedFileShare$Superseded) {
            return 0;
        }
        if (exc instanceof SharedFileShare$CameBackTooLate) {
            return 1;
        }
        return exc instanceof IOException ? 2 : -2;
    }
}
