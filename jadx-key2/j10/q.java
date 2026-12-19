package j10;

import d54.ss;

/* JADX INFO: loaded from: classes6.dex */
public final class q {
    public final String B;

    public /* synthetic */ q(String str) {
        this.B = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q) && p70.q.H(this.B, ((q) obj).B);
    }

    public final int hashCode() {
        return this.B.hashCode();
    }

    public final String toString() {
        return ss.N("BrowserAllowedSiteId(value=", this.B, ")");
    }
}
