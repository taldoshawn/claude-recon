package d08;

import c70.wq;
import e92.dd;
import e92.hm;
import h75.k5;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bn implements AutoCloseable {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ bn(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        List list;
        e92.d7 d7Var;
        byte b = this.CF;
        Object obj = this.CH;
        Object obj2 = this.CG;
        switch (b) {
            case 0:
                AtomicReference atomicReference = ((bq) obj2).B;
                p69.j jVar = (p69.j) obj;
                do {
                    list = (List) atomicReference.get();
                } while (!wq.P(atomicReference, list, p52.b2.CW(list, jVar)));
                break;
            case 1:
                p70.b2 b2Var = (p70.b2) obj2;
                dd ddVar = (dd) obj;
                h9.cf cfVar = ddVar.BJ;
                if (!b2Var.CF) {
                    byte b44 = 1;
                    b2Var.CF = true;
                    cfVar.P(cfVar.N() - 1);
                    if (cfVar.N() <= 0 && (d7Var = ddVar.BG) != null) {
                        d7Var.L(ddVar.B());
                        p90.b9.BF(ddVar.D, null, 0, new e92.db(ddVar, d7Var, b44), 3);
                        break;
                    }
                }
                break;
            case 2:
                ((g34.d) obj2).B.unregisterComponentCallbacks((c48.c) obj);
                break;
            default:
                hm hmVar = (hm) obj2;
                if (((p69.g) hmVar.CH) == ((k5) obj)) {
                    hmVar.CH = new g54.c((byte) 19);
                }
                break;
        }
    }
}
