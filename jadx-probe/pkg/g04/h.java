package g04;

import f60.d4;
import f60.d6;
import f60.db;
import f60.gx;
import f88.ch;
import f88.dx;
import f88.f1;
import f88.f7;
import f88.tc;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import k32.d5;

/* JADX INFO: loaded from: classes.dex */
public interface h extends db {
    p83.j B1();

    void B3(p83.l lVar);

    void BS(p69.g gVar);

    void BX(Set set);

    void BZ(p83.j jVar);

    dx C1();

    p83.j C9();

    void CB(dx dxVar);

    Set CC();

    f7 CL();

    ArrayList CT();

    default d6 CW() {
        return null;
    }

    void D2(f1 f1Var);

    ch D8();

    p83.l D9();

    void DQ(int i);

    default boolean F() {
        f fVar = (f) this;
        d5 d5Var = (d5) fVar.K.getValue();
        String str = d5Var != null ? d5Var.B : null;
        if (str == null) {
            return false;
        }
        dx dxVarC1 = fVar.C1();
        Map map = dxVarC1 != null ? dxVarC1.B : null;
        if (map == null) {
            map = p52.bb.CF;
        }
        return map.containsKey(new d5(str)) ^ true;
    }

    void F7(ch chVar);

    void FC(p83.j jVar);

    void H(gx gxVar);

    boolean N();

    tc V();

    int W();

    void X(d4 d4Var);
}
