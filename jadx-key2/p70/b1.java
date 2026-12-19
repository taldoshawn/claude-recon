package p70;

import kotlin.jvm.KotlinReflectionNotSupportedError;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b1 extends f implements p77.h {
    public final boolean CF;

    public b1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.CF = false;
    }

    public final p77.h B() {
        if (this.CF) {
            o80.k.K("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        p77.b bVarCompute = compute();
        if (bVarCompute != this) {
            return (p77.h) bVarCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // p70.f
    public final p77.b compute() {
        return this.CF ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b1) {
            b1 b1Var = (b1) obj;
            return getOwner().equals(b1Var.getOwner()) && getName().equals(b1Var.getName()) && getSignature().equals(b1Var.getSignature()) && q.H(getBoundReceiver(), b1Var.getBoundReceiver());
        }
        if (obj instanceof p77.h) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public final String toString() {
        p77.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
