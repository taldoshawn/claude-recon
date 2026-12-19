package j04;

import c68.b1;
import c91.bg;
import h83.b8;
import i50.cs;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p52.b2;
import p52.b3;
import p52.b9;
import p52.bb;

/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public static final long H;
    public static final long J;
    public static final long K;
    public final g29.d B;
    public final c84.c C;
    public final b1 D;
    public final g62.c F;
    public final AtomicReference G = new AtomicReference(bb.CF);

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        H = p80.l.W(5, mVar);
        J = p80.l.W(5, mVar);
        K = p80.l.W(30, mVar);
    }

    public q(g29.d dVar, c84.c cVar, b1 b1Var, g62.c cVar2) {
        this.B = dVar;
        this.C = cVar;
        this.D = b1Var;
        this.F = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    public static List B(c91.bb bbVar) {
        ?? arrayList;
        Object lVar;
        List<c91.b> listB38 = bbVar.B38();
        if (listB38 != null) {
            arrayList = new ArrayList(b3.B5(listB38, 10));
            for (c91.b bVar : listB38) {
                String description = bVar.getDescription();
                List listB40 = bVar.B40();
                boolean z = bVar.B38() != null;
                int iB41 = bVar.B41();
                String strB39 = bVar.B39();
                p80.n nVar = null;
                if (strB39 != null) {
                    try {
                        p80.n nVar2 = p80.n.CH;
                        lVar = p80.h.F(strB39);
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    if (lVar instanceof p51.l) {
                        lVar = null;
                    }
                    nVar = (p80.n) lVar;
                }
                arrayList.add(new bg.b(description, listB40, iB41, z, nVar));
            }
        } else {
            arrayList = b9.CF;
        }
        return b2.DD(arrayList, new cs(new b8((byte) 13), (byte) 3));
    }
}
