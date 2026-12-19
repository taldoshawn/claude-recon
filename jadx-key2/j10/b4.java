package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class b4 extends g51.c {
    public final b5 JX;
    public final String JZ;

    public b4(b5 b5Var, String str) {
        this.JX = b5Var;
        this.JZ = str;
    }

    @Override // g51.c
    public final Object B37() {
        b5 b5Var = this.JX;
        return new Object[]{b5Var != null ? Integer.valueOf(b5Var.ordinal() + 1) : null, this.JZ};
    }
}
