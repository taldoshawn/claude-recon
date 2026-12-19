package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class d4 extends g51.c {
    public final d5 JX;
    public final String JZ;
    public final d09.m K0;

    public d4(d5 d5Var, String str, d09.m mVar) {
        this.JX = d5Var;
        this.JZ = str;
        this.K0 = mVar;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{Integer.valueOf(this.JX.ordinal() + 1), this.JZ, this.K0};
    }

    public final String toString() {
        return "LinkEnd";
    }
}
