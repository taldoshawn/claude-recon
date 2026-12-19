package f60;

import f88.kt;
import f88.kv;
import f88.l6;
import f88.pg;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface db {
    j B2();

    default boolean B4() {
        return false;
    }

    default boolean B5() {
        return true;
    }

    default int B6() {
        return 0;
    }

    default hg B7() {
        hg hgVar = hg.H;
        return hg.H;
    }

    default boolean B8() {
        return false;
    }

    default boolean B9(String str) {
        return false;
    }

    default boolean BB() {
        return false;
    }

    p83.l BC();

    default hj BD() {
        hj hjVar = hj.F;
        return hj.F;
    }

    c84.k BF();

    default boolean BG() {
        return false;
    }

    default boolean BH() {
        return false;
    }

    default jb BJ() {
        return null;
    }

    jg BK();

    f88.dx BL();

    String BM();

    default List BN() {
        return p52.b9.CF;
    }

    default Boolean BP() {
        return null;
    }

    default p83.g BQ() {
        return p88.c.CJ;
    }

    default k32.fc BR() {
        return null;
    }

    default Boolean BW() {
        return null;
    }

    default String C() {
        return null;
    }

    boolean C2();

    String C3();

    boolean C4();

    p83.f C5();

    default boolean C8() {
        return false;
    }

    String CF();

    String CG();

    k0 CH();

    String CJ();

    default jh CK() {
        return jh.CF;
    }

    default pg CN() {
        pg pgVar = pg.D;
        return pg.D;
    }

    fv CP();

    p83.g CQ();

    f75.q CR();

    default boolean CS() {
        return false;
    }

    default List CV() {
        return p52.b9.CF;
    }

    default l6 CX() {
        return null;
    }

    String D0();

    default boolean D1() {
        return false;
    }

    default boolean D3() {
        return false;
    }

    default List D4() {
        return p52.b9.CF;
    }

    boolean D5();

    default Set D6() {
        return p52.bc_.CF;
    }

    default Long DC() {
        return null;
    }

    fc DD();

    default boolean DF() {
        return false;
    }

    default boolean DG() {
        return false;
    }

    Object DH();

    default String DK() {
        return null;
    }

    default Set DL() {
        return null;
    }

    kt DM();

    default List DP() {
        p83.f fVarC5 = C5();
        ArrayList arrayList = new ArrayList();
        for (Object obj : fVarC5) {
            if (obj instanceof f88.dh) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    default gq DR() {
        return null;
    }

    kv DS();

    default p83.g DT() {
        return p88.c.CJ;
    }

    default boolean DV() {
        return false;
    }

    kt DW();

    default Set DX() {
        return p52.bc_.CF;
    }

    d4 DZ();

    gx F0();

    g6 F2();

    default Set F3() {
        return p52.bc_.CF;
    }

    default String F4() {
        return null;
    }

    default boolean F6() {
        return false;
    }

    default Boolean F8() {
        return Boolean.FALSE;
    }

    g3 F9();

    default boolean FD() {
        kv kvVarDS;
        return (q33.k.B6(this) instanceof f87.g) || dc.K(this) || ((kvVarDS = DS()) != null && kvVarDS.isOpen());
    }

    dd J();

    List L();

    f88.f1 M();

    boolean Q();

    f88.f7 getText();
}
