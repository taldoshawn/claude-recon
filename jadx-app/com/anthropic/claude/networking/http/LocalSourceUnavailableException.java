package com.anthropic.claude.networking.http;

import g59.n;
import h75.kt;
import i22.bp;
import java.io.FileNotFoundException;
import java.nio.file.AccessDeniedException;
import java.nio.file.NoSuchFileException;
import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
final class LocalSourceUnavailableException extends FileNotFoundException implements n {
    public final boolean CF;
    public final boolean CG;
    public final boolean CH;
    public final String CJ;

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    /* JADX WARN: Illegal instructions before constructor call */
    public LocalSourceUnavailableException(int i, Exception exc) {
        boolean z = exc instanceof SecurityException;
        bp bpVar = bp.PermissionDenied;
        if (!z) {
            boolean z8 = exc instanceof NoSuchFileException;
            bp bpVar2 = bp.Missing;
            if (z8) {
                bpVar = bpVar2;
            } else if (!(exc instanceof AccessDeniedException)) {
                if (exc instanceof FileNotFoundException) {
                    String message = exc.getMessage();
                    if (b5.C5(message == null ? "" : message, "No content provider", false)) {
                        bpVar = bp.NoProvider;
                    } else {
                        String message2 = exc.getMessage();
                        if (x.CF(message2 == null ? "" : message2, "ENOENT", false)) {
                            bpVar = bpVar2;
                        } else {
                            String message3 = exc.getMessage();
                            if (!x.CF(message3 == null ? "" : message3, "EACCES", false)) {
                                String message4 = exc.getMessage();
                                bpVar = b5.C5(message4 != null ? message4 : "", "No item at", false) ? bp.NoMediaItem : bp.NotFound;
                            }
                        }
                    }
                } else if (exc instanceof IllegalArgumentException) {
                    bpVar = bp.UnknownUri;
                } else {
                    boolean z10 = exc instanceof IllegalStateException;
                    bpVar = bp.Other;
                    if (z10) {
                        String message5 = exc.getMessage();
                        if (b5.C5(message5 != null ? message5 : "", "Only owner is able to interact with", false)) {
                            bpVar = bp.PendingOrTrashed;
                        }
                    }
                }
            }
        }
        this(i, bpVar, i3.b.B4(exc));
    }

    @Override // g59.n
    public final String G() {
        return this.CJ;
    }

    @Override // g59.n
    public final boolean H() {
        return this.CG;
    }

    @Override // g59.n
    public final boolean J() {
        return this.CH;
    }

    @Override // g59.n
    public final boolean K() {
        return this.CF;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocalSourceUnavailableException(int i, bp bpVar, String str) {
        String str2;
        if (str == null) {
            str2 = kt.V(i) + "/" + bpVar;
        } else {
            str2 = kt.V(i) + "/" + bpVar + " (" + str + ")";
        }
        super(str2);
        this.CF = bpVar == bp.Missing;
        this.CG = bpVar == bp.Changed;
        this.CH = bpVar.CF;
        this.CJ = kt.V(i) + "." + bpVar;
    }
}
