package com.anthropic.claude.connector.auth;

import d27.d;
import f52.f;
import o80.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class McpAuthException extends Exception {
    public final d CF;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Denied extends McpAuthException {
        public final String CG;

        public Denied(String str) {
            super(6, "Authentication failed: the authorization server returned an error", (Throwable) null);
            this.CG = str;
        }

        public final String C() {
            return this.CG;
        }
    }

    public static final class ExchangeFailed extends McpAuthException {
        public final f52.d CG;
        public final d CH;
        public final boolean CJ;

        /* JADX WARN: Illegal instructions before constructor call */
        public ExchangeFailed(f52.d dVar, Throwable th, d dVar2, boolean z, int i) {
            th = (i & 2) != 0 ? null : th;
            dVar2 = (i & 4) != 0 ? null : dVar2;
            z = (i & 8) != 0 ? false : z;
            super(4, "Token exchange failed", th);
            this.CG = dVar;
            this.CH = dVar2;
            this.CJ = z;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class HandedToABrowser extends McpAuthException {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class MissingCallbackParameters extends McpAuthException {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class StartFailed extends McpAuthException {
        public StartFailed(Throwable th, d dVar) {
            super("Unable to start authentication", th, dVar);
        }
    }

    public /* synthetic */ McpAuthException(int i, String str, Throwable th) {
        this(str, (i & 2) != 0 ? null : th, (d) null);
    }

    public final boolean B() {
        int iW = f.W(this);
        if (iW == -1) {
            k.X();
            return false;
        }
        if (iW == 0 || iW == 1) {
            return true;
        }
        if (iW != 2) {
            return false;
        }
        return getCause() instanceof ConnectorSignInPageRefused;
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Cancelled extends McpAuthException {
        public final boolean CG;

        public Cancelled(boolean z) {
            super(6, "Authentication cancelled", (Throwable) null);
            this.CG = z;
        }

        public final boolean C() {
            return this.CG;
        }

        public /* synthetic */ Cancelled() {
            this(false);
        }
    }

    public McpAuthException(String str, Throwable th, d dVar) {
        super(str, th);
        this.CF = dVar;
    }
}
