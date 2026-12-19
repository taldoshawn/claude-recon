package i22;

/* JADX INFO: loaded from: classes5.dex */
public final class cc {
    public final String B;
    public final String C;
    public final cb D;

    public cc(String str, String str2, cb cbVar) {
        this.B = str;
        this.C = str2;
        this.D = cbVar;
        if (str.length() > 0) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (' ' <= cCharAt && cCharAt < 127 && cCharAt != '\"' && cCharAt != '\\') {
                }
            }
            return;
        }
        p99.d.B3("An upload part's name must be non-empty printable ASCII with no double quote or backslash");
        throw null;
    }

    public final cb B() {
        return this.D;
    }

    public final String C() {
        return this.B;
    }
}
