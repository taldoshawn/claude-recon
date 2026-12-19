package k67;

/* JADX INFO: loaded from: classes6.dex */
public final class bf extends j6.v {
    public Object K3;
    public f5 K4;

    @Override // j6.v
    public final void FB() {
        this.K4.F.add(this);
    }

    @Override // j6.v
    public final void FC() {
        f5 f5Var = this.K4;
        f5Var.F.remove(this);
        if (f5Var.T == this) {
            f5Var.T = null;
            f5Var.F();
        }
    }
}
