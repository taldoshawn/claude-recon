package f94;

/* JADX INFO: loaded from: classes5.dex */
public final class cn extends g51.c {
    public final String B;
    public final int C;

    public cn(String str, int i) {
        this.B = str;
        this.C = i;
    }

    public static cn B38(cn cnVar, String str, int i, int i24) {
        if ((i24 & 1) != 0) {
            str = cnVar.B;
        }
        if ((i24 & 2) != 0) {
            i = cnVar.C;
        }
        return new cn(str, i);
    }
}
