package i22;

import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class c6 implements p78.r {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;

    public /* synthetic */ c6(Object obj, byte b) {
        this.B = b;
        this.C = obj;
    }

    @Override // p78.r
    public final Iterator iterator() {
        byte b = this.B;
        Object obj = this.C;
        switch (b) {
            case 0:
                q41.l lVar = new q41.l();
                lVar.F0((q41.p) obj);
                lVar.G4("\n\n");
                return new p78.b5(new p78.b6(p78.t.C0(new i00.v(new c4((q41.n) lVar, Long.MAX_VALUE, false), (byte) 15)), c7.CF));
            case 1:
                return new p70.c((int[]) obj);
            case 2:
                return new p78.z(obj);
            default:
                return new p78.q(new p52.d((ViewGroup) obj, (byte) 2));
        }
    }
}
