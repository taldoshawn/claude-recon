package j82;

import d09.pb;
import d09.sb;
import d09.sc;
import j78.ms;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ck {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(30, p80.m.MINUTES);
    }

    public static final p80.t B(p80.t tVar, p80.t tVar2) {
        return p80.j.J(tVar.B(), tVar2.B()) >= 0 ? tVar : tVar2;
    }

    public static final long C() {
        return B;
    }

    public static Object D(pb pbVar, String str, String str2, p80.t tVar, ms msVar) {
        p80.t tVarD7;
        p80.j jVar;
        Object objK = msVar.CG;
        p51.j.F(objK);
        if (msVar.CH) {
            tVarD7 = (p80.t) msVar.CJ;
        } else {
            tVarD7 = tVar.D7(tVar.B());
            msVar.CJ = tVarD7;
            msVar.CH = true;
            objK = pbVar.K(str, str2, msVar);
            p59.b bVar = p59.b.CF;
            if (objK == bVar) {
                return bVar;
            }
        }
        sc scVar = (sc) objK;
        sb sbVar = scVar instanceof sb ? (sb) scVar : null;
        p80.t tVarD8 = null;
        if (sbVar != null && (jVar = sbVar.B) != null) {
            tVarD8 = tVarD7.D7(jVar.CF);
        }
        return new g9(scVar, tVarD8);
    }

    public static final Object F(pb pbVar, String str, String str2, p80.t tVar, p58.f fVar) {
        return D(pbVar, str, str2, tVar, new ms(fVar, (byte) 16));
    }
}
