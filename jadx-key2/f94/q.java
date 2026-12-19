package f94;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements p {
    public final c CF;

    public q(c cVar) {
        this.CF = cVar;
    }

    @Override // f94.p
    public final p CP(c cVar) {
        return new q(cVar);
    }

    @Override // f94.p
    public final c FQ() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof q) && this.CF.equals(((q) obj).CF);
        }
        return true;
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
