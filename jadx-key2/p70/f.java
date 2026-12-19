package p70;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements p77.b, Serializable {
    public static final Object NO_RECEIVER = d.CF;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient p77.b reflected;
    private final String signature;

    public f(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    public p77.b compute() {
        p77.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        p77.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    public p77.b computeReflected() {
        b8.B.getClass();
        return this;
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public p77.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return b8.B(cls);
        }
        b8.B.getClass();
        return new w(cls);
    }

    public String getSignature() {
        return this.signature;
    }
}
