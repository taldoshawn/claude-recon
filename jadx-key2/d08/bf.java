package d08;

/* JADX INFO: loaded from: classes.dex */
public final class bf extends g51.c {
    public final String JX;
    public final String JZ;
    public final k26.b5 K0;

    public bf(String str, String str2, k26.b5 b5Var) {
        this.JX = str;
        this.JZ = str2;
        this.K0 = b5Var;
    }

    @Override // g51.c
    public final Object B37() {
        String str = this.JX;
        k32.cz czVar = str != null ? new k32.cz(str) : null;
        k26.b5 b5Var = this.K0;
        return new Object[]{czVar, this.JZ, b5Var != null ? Integer.valueOf(b5Var.ordinal() + 1) : null};
    }
}
