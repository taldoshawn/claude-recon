package f60;

/* JADX INFO: loaded from: classes.dex */
public final class gs extends g51.c implements gx {
    public final gr JX;
    public final c84.c8 JZ;

    public gs(gr grVar, c84.c8 c8Var) {
        this.JX = grVar;
        this.JZ = c8Var;
    }

    @Override // g51.c
    public final Object B37() {
        gr grVar = this.JX;
        return new Object[]{grVar != null ? Integer.valueOf(grVar.ordinal() + 1) : null, this.JZ};
    }
}
