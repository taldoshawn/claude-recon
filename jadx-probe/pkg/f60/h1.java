package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends g51.c implements h2 {
    public final String JX;
    public final String JZ;

    public h1(String str) {
        this.JX = str;
        this.JZ = "prompt-of-".concat(str);
    }

    @Override // g51.c
    public final Object B37() {
        return new k32.d5(this.JX);
    }

    public final String B38() {
        return this.JX;
    }

    @Override // f60.h2
    public final String FJ() {
        return this.JZ;
    }

    @Override // f60.h2
    public final String NP() {
        return this.JX;
    }
}
