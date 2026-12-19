package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class cs implements cr {
    public final /* synthetic */ byte B;

    @Override // p93.cr
    public final p B(cz czVar) {
        switch (this.B) {
            case 0:
                return new c13.p(cn.CF, (byte) 17);
            default:
                return new c17.b4(czVar, (byte) 28);
        }
    }

    public final String toString() {
        switch (this.B) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
