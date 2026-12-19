package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class gw extends g51.c implements gx {
    public final String JX;

    public gw(String str) {
        this.JX = str;
    }

    @Override // g51.c
    public final Object B37() {
        return new k32.bp(this.JX);
    }

    public final String B38() {
        return this.JX;
    }

    @Override // e32.gx
    public final boolean HD() {
        return false;
    }

    @Override // e32.gx
    public final boolean KK(String str) {
        if (str == null) {
            return false;
        }
        return str.equals(this.JX);
    }

    @Override // e32.gx
    public final boolean NZ() {
        return true;
    }
}
