package j82;

import j83.k9;

/* JADX INFO: loaded from: classes6.dex */
public final class dk implements dl {
    public final k9 B;

    public dk(k9 k9Var) {
        this.B = k9Var;
    }

    @Override // j82.dl
    public final g3 B() {
        k9 k9Var = this.B;
        g7 g7Var = k9Var != null ? k9Var.C : null;
        g5 g5Var = g7Var instanceof g5 ? (g5) g7Var : null;
        if (g5Var != null) {
            return g5Var.JZ;
        }
        return null;
    }
}
