package p70;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends f implements l, p77.b, p51.d {
    private final int arity;

    public m(int i, Object obj, Class cls, String str, String str2, int i24) {
        super(obj, cls, str, str2, (i24 & 1) == 1);
        this.arity = i;
    }

    @Override // p70.f
    public p77.b computeReflected() {
        b8.B.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            return getName().equals(mVar.getName()) && getSignature().equals(mVar.getSignature()) && q.H(getBoundReceiver(), mVar.getBoundReceiver()) && q.H(getOwner(), mVar.getOwner());
        }
        if (obj instanceof m) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p70.l
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return ((getName().hashCode() + (getOwner() != null ? getOwner().hashCode() * 31 : 0)) * 31) + getSignature().hashCode();
    }

    public String toString() {
        p77.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
