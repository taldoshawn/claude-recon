package j10;

import d54.z1;
import j18.dm2;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class j4 implements j3 {
    public final jb B;

    public j4(jb jbVar) {
        this.B = jbVar;
    }

    public final Object B(String str, j18.q8 q8Var, String str2, String str3, i87.j jVar) {
        Object objB = jVar.CG;
        p51.j.F(objB);
        if (!jVar.CH) {
            List listS = p52.v.S(new dm2(str3, str2, q8Var));
            jVar.CH = true;
            jc jcVar = (jc) this.B;
            objB = jcVar.B(str, listS, null, new z1(jcVar, jVar, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (!(gVar instanceof d27.f)) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        return new d27.f(i, p51.b2.B);
    }
}
