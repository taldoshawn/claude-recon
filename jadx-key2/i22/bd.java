package i22;

/* JADX INFO: loaded from: classes2.dex */
public final class bd extends b9 {
    public final String C;
    public final Long D;
    public final boolean F;
    public final i04.b G;

    public bd(String str, Long l, boolean z, i04.b bVar) {
        this.C = str;
        this.D = l;
        this.F = z;
        this.G = bVar;
    }

    public final String toString() {
        Long l = this.D;
        if (l == null) {
            return "Stream";
        }
        return "Stream(" + l + ")";
    }
}
