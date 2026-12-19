package k67;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements h9.dq {
    public final h9.cj CF = h9.j.BH(null);

    @Override // h9.dq
    public final Object getValue() {
        Object value = this.CF.getValue();
        if (value != null) {
            return value;
        }
        p99.d.Q("Required value was null.");
        return null;
    }
}
