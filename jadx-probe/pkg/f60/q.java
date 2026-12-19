package f60;

/* JADX INFO: loaded from: classes5.dex */
public interface q {
    default String G2() {
        m mVar = this instanceof m ? (m) this : null;
        if (mVar != null) {
            return mVar.B;
        }
        return null;
    }
}
