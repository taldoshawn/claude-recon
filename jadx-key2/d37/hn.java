package d37;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hn implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ List CG;
    public final /* synthetic */ h9.c6 CH;

    public /* synthetic */ hn(List list, h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = list;
        this.CH = c6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = true;
        h9.c6 c6Var = this.CH;
        List list = this.CG;
        switch (b) {
            case 0:
                c6Var.setValue(Boolean.valueOf(!list.isEmpty()));
                return b2Var;
            case 1:
                if (!list.isEmpty()) {
                    c6Var.setValue(list);
                }
                return b2Var;
            case 2:
                if (list.size() > 1) {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            default:
                k59.fq fqVar = (k59.fq) c6Var.getValue();
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (fqVar.D(((l04.bf) it.next()).CF, null)) {
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
