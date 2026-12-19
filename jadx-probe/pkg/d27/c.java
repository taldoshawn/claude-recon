package d27;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends g51.c implements d {
    public final Throwable B;

    public c(Throwable th) {
        this.B = th;
    }

    public final String toString() {
        String strB4 = i3.b.B4(this.B);
        String message = this.B.getMessage();
        String strConcat = message != null ? ", message=".concat(g59.k.F(message)) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        return j7.b.V("Exception(throwable=", strB4, strConcat, ")");
    }
}
