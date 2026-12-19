package d37;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d4 {
    public static final p79.v B = new p79.v("mailto:([^?#]+)(?:\\?(?:subject=([^&#]*)(?:&|\\z))?(?:body=([^&#]*))?)?");

    public static final String B(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!p79.x.CG("\u061c\u200e\u200f", cCharAt) && ((8234 > cCharAt || cCharAt >= 8239) && (8294 > cCharAt || cCharAt >= 8298))) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
