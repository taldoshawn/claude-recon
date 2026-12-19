package k67;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z {
    public static final p79.v B = k33.b1.BF("(?<=[\\p{L}\\p{M}\\p{N}])(?<![\\u0590-\\u05FF\\uFB1D-\\uFB4F])-(?=\\p{L})", p52.bc_.CF);

    public static final String B(String str) {
        return B.K(str, "-\u200b");
    }
}
