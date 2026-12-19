package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class qz extends g51.c {
    public final String JX;
    public final String JZ;
    public final g59.z K0;

    public qz(String str, String str2, g59.z zVar) {
        this.JX = str;
        this.JZ = str2;
        this.K0 = zVar;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{this.JX, this.JZ, Integer.valueOf(this.K0.ordinal() + 1)};
    }
}
