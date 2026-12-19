package d08;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 extends c92.n {
    public final String F;

    public d1(String str, q09.d dVar) {
        super(dVar, (byte) 1);
        this.F = str;
    }

    @Override // c92.n
    public final void C(Exception exc, String str) {
        super.C(exc, this.F);
    }
}
