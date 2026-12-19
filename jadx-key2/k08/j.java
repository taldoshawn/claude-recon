package k08;

import d08.c6;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends g51.c implements m {
    public final c6 JX;
    public final h JZ;

    public j(c6 c6Var, h hVar) {
        this.JX = c6Var;
        this.JZ = hVar;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{this.JX, Integer.valueOf(this.JZ.ordinal() + 1)};
    }
}
