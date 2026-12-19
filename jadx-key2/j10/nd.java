package j10;

import d54.z1;
import j18.dl9;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class nd implements nt {
    public final /* synthetic */ jb B;

    public nd(jb jbVar) {
        this.B = jbVar;
    }

    public final Object B(String str, String str2, String str3, l7 l7Var) {
        j18.cb cbVar;
        Object objB = l7Var.CG;
        p51.j.F(objB);
        if (!l7Var.CH) {
            List listS = p52.v.S(new dl9(str3, j77.z.C1(str), str2));
            l7Var.CH = true;
            jc jcVar = (jc) this.B;
            objB = jcVar.B(str, listS, null, new z1(jcVar, l7Var, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        d27.f fVar = gVar instanceof d27.f ? (d27.f) gVar : null;
        boolean zH = false;
        if (fVar != null && (cbVar = (j18.cb) fVar.CG) != null) {
            zH = p70.q.H(cbVar.B, Boolean.TRUE);
        }
        if (zH) {
            return new d27.c(new IllegalStateException("the server did not know the key the command was signed with"));
        }
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return gVar;
        }
        d27.f fVar2 = (d27.f) gVar;
        int i = fVar2.CF;
        return new d27.f(i, p51.b2.B);
    }
}
