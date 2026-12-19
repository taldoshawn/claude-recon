package e32;

/* JADX INFO: loaded from: classes.dex */
public final class lb {
    public final h9.cj B;
    public final h9.cj C;

    public lb(boolean z) {
        this.B = h9.j.BH(Boolean.valueOf(z));
        this.C = h9.j.BH(null);
    }

    public void B() {
        this.B.setValue(Boolean.FALSE);
        this.C.setValue(null);
    }

    public boolean C() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    public void D(String str, boolean z) {
        if (!z || p79.x.D1(str)) {
            return;
        }
        this.B.setValue(Boolean.TRUE);
    }

    public lb() {
        Boolean bool = Boolean.FALSE;
        this.B = h9.j.BH(bool);
        this.C = h9.j.BH(bool);
    }
}
