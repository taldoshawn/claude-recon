package f60;

import d37.kf;
import d98.l5;
import d98.n9;

/* JADX INFO: loaded from: classes.dex */
public interface d2 {
    static void B1(kf kfVar) {
        p51.j.F(kfVar.CG);
        if (kfVar.CH) {
            o80.k.N();
        } else {
            kfVar.CH = true;
            p90.b9.N(kfVar);
        }
    }

    static /* synthetic */ void BW(d2 d2Var, String str, int i) {
        Integer num = (i & 1) != 0 ? null : 128;
        if ((i & 2) != 0) {
            str = null;
        }
        d2Var.BV(num, str);
    }

    static void C1(n9 n9Var) {
        p51.j.F(n9Var.CG);
        if (n9Var.CH) {
            o80.k.N();
        } else {
            n9Var.CH = true;
            p90.b9.N(n9Var);
        }
    }

    default bq B() {
        return null;
    }

    default cv B4() {
        return null;
    }

    default bc_ B5() {
        return null;
    }

    void B6(String str, c89.cd cdVar);

    default bn B9() {
        return null;
    }

    void BB(k26.s sVar);

    default bz BC() {
        return null;
    }

    g04.h BF();

    void BG(hf hfVar);

    default c0 BK() {
        return null;
    }

    void BM(f88.hr hrVar, f88.j8 j8Var);

    default bl BN() {
        return null;
    }

    default Object BP(l5 l5Var) {
        C1(new n9(this, l5Var, (byte) 23));
        return p59.b.CF;
    }

    default bb BR() {
        return null;
    }

    void BT(boolean z);

    default void BV(Integer num, String str) {
    }

    default void BX(String str) {
    }

    b4 C();

    default ct C0() {
        return null;
    }

    default cc C4() {
        return null;
    }

    default b6 C5() {
        return null;
    }

    default d1 C7() {
        return null;
    }

    default f4.d7 C9() {
        return null;
    }

    default cd CB() {
        return null;
    }

    default b7 CC() {
        return null;
    }

    default b8 CG() {
        return null;
    }

    void CH(String str);

    default cs CJ() {
        return null;
    }

    db F();

    default bg G() {
        return null;
    }

    p93.p H();

    default b9 K() {
        return null;
    }

    default bp L() {
        return null;
    }

    default void M(p69.g gVar) {
    }

    default bd N() {
        return null;
    }

    default void Q(String str) {
    }

    default cr R() {
        return null;
    }

    default bm T() {
        return null;
    }

    default void V() {
        BW(this, null, 3);
    }

    default Object W(p58.f fVar) {
        B1(new kf(this, fVar, (byte) 4));
        return p59.b.CF;
    }

    default bh X() {
        return null;
    }

    void Z(fp fpVar);

    void close();
}
