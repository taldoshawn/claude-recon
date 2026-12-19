package q13;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends t {
    public final /* synthetic */ byte C;
    public final bg D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q09.d dVar, byte b) {
        super(dVar);
        this.C = b;
        switch (b) {
            case 1:
                super(dVar);
                this.D = new f(dVar.getDescriptor(), (byte) 1);
                break;
            default:
                this.D = new f(dVar.getDescriptor(), (byte) 0);
                break;
        }
    }

    @Override // q13.b
    public final Object C(int i) {
        switch (this.C) {
            case 0:
                return i == -1 ? new ArrayList() : new ArrayList(i);
            default:
                return i == -1 ? new LinkedHashSet() : c6.C(i);
        }
    }

    @Override // q13.b
    public final int D(Object obj) {
        switch (this.C) {
            case 0:
                return ((ArrayList) obj).size();
            default:
                return ((LinkedHashSet) obj).size();
        }
    }

    @Override // q13.b
    public final Object K(Object obj) {
        switch (this.C) {
            case 0:
                return (ArrayList) obj;
            default:
                return (LinkedHashSet) obj;
        }
    }

    @Override // q13.t
    public final void L(int i, Object obj, Object obj2) {
        switch (this.C) {
            case 0:
                ((ArrayList) obj).add(i, obj2);
                break;
            default:
                ((LinkedHashSet) obj).add(obj2);
                break;
        }
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        byte b = this.C;
        bg bgVar = this.D;
        switch (b) {
            case 0:
                break;
        }
        return (f) bgVar;
    }
}
