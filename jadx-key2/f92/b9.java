package f92;

import d98.nv;
import f88.n3;
import f88.n5;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b9 implements f60.cd {
    public final /* synthetic */ bb CF;

    public b9(bb bbVar) {
        this.CF = bbVar;
    }

    public static h7 D(n5 n5Var, String str, String str2) {
        String str3 = n5Var.B;
        String str4 = n5Var.C;
        bm bmVar = new bm();
        bmVar.M(15);
        bmVar.H(str3);
        bmVar.H(str4);
        bmVar.H(str);
        bmVar.H(str2);
        return new h7(12, bmVar.L());
    }

    @Override // f60.cd
    public final Long B(n5 n5Var) {
        Long l = n5Var.F;
        if (l != null) {
            return Long.valueOf(l.longValue() - ((Number) ((nv) ((b64.q) this.CF.B.G.H).CF).invoke()).longValue());
        }
        return null;
    }

    @Override // f60.cd
    public final n5 C() {
        n5 n5Var;
        bb bbVar = this.CF;
        h3 h3VarG = bbVar.C.G();
        if (h3VarG == null || (n5Var = h3VarG.D) == null || bbVar.B.B8.BB()) {
            return null;
        }
        return n5Var;
    }

    @Override // f60.cd
    public final void G(n5 n5Var, int i) {
        n5 n5VarC = C();
        f88.g gVar = null;
        if (n5VarC != null) {
            if (!p70.q.H(n5VarC.B, n5Var.B)) {
                n5VarC = null;
            }
            if (n5VarC != null) {
                gVar = n5VarC.D;
            }
        }
        if (gVar != null) {
            String str = i == 1 ? gVar.K6 : gVar.K7;
            k32.bc_ bc_Var = str != null ? new k32.bc_(str) : null;
            String str2 = bc_Var != null ? bc_Var.B : null;
            if (str2 != null) {
                bb bbVar = this.CF;
                bbVar.B.L(new f41.f1(bbVar, this, n5Var, str2));
            }
        }
    }

    @Override // f60.cd
    public final Object L(n5 n5Var, String str, String str2, e85.b5 b5Var) {
        List list;
        Object next;
        n5 n5VarC = C();
        f88.g gVar = null;
        if (n5VarC != null) {
            if (!p70.q.H(n5VarC.B, n5Var.B)) {
                n5VarC = null;
            }
            if (n5VarC != null) {
                gVar = n5VarC.D;
            }
        }
        if (gVar != null && (list = gVar.K2) != null) {
            Iterator it = list.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!p70.q.H(((f88.b3.b) next).B, str));
            f88.b3.b bVar = (f88.b3.b) next;
            if (bVar != null) {
                if (!bVar.K) {
                    str2 = "";
                }
                h7 h7VarD = D(n5Var, str, str2);
                bb bbVar = this.CF;
                return bbVar.F(new f75.f(bbVar, h7VarD, (byte) 24), b5Var);
            }
        }
        return new f60.dg(null, null);
    }

    @Override // f60.cd
    public final void M(n5 n5Var, n3 n3Var) {
        bb bbVar = this.CF;
        bbVar.B.L(new f41.f1((Object) n3Var, (Object) bbVar, (Object) n5Var, (byte) 29));
    }
}
