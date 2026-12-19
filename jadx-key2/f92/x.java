package f92;

/* JADX INFO: loaded from: classes5.dex */
public abstract class x {
    public static final boolean B(String str) {
        if (str.length() <= 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && !(('0' <= cCharAt && cCharAt < ':') || cCharAt == '_' || cCharAt == '-'))) {
                return false;
            }
        }
        return true;
    }
}
