package d37;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b5 {
    public static float B(float f, float f22, float f59, float f83, float f100) {
        return (f83 - ((f * f22) + f59)) + f100;
    }

    public static void B0(i58.q qVar, String str, boolean z) {
        i58.p pVarB = qVar.B();
        pVarB.D(str, z);
        pVarB.B();
    }

    public static void B1(j7.c cVar, long j) {
        cVar.L().M();
        cVar.B9(j);
    }

    public static void B2(ArrayList arrayList, int i) {
        arrayList.add(new l04.bf(i));
    }

    public static void B3(k1.b6 b6Var, h9.c6 c6Var) {
        c6Var.setValue(Boolean.valueOf(b6Var.B()));
    }

    public static boolean B4(Number number, int i, p93.d1 d1Var, Object obj) {
        return d1Var.P(obj, Integer.valueOf(number.intValue() + i));
    }

    public static boolean B5(String str, Set set) {
        return set.contains(new k32.f5(str));
    }

    public static Comparable B6(p80.j jVar, long j) {
        return p55.c.J(jVar, new p80.j(j));
    }

    public static void B7(k1.b6 b6Var, h9.c6 c6Var) {
        c6Var.setValue(Boolean.valueOf(b6Var.D()));
    }

    public static Comparable B8(p80.j jVar, long j) {
        return p76.v.D(jVar, new p80.j(j));
    }

    public static /* synthetic */ int B9(d27.d dVar) {
        if (dVar == null) {
            return -1;
        }
        if (dVar instanceof d27.b) {
            return 0;
        }
        return dVar instanceof d27.c ? 1 : -2;
    }

    public static float C(float f, float f22, int i) {
        return (Float.intBitsToFloat(i) - f) / f22;
    }

    public static e2.t D(h9.bf bfVar) {
        e2.t tVar = new e2.t();
        bfVar.CQ(tVar);
        return tVar;
    }

    public static h0.jh F(h9.bf bfVar) {
        h0.jh jhVar = new h0.jh();
        bfVar.CQ(jhVar);
        return jhVar;
    }

    public static h9.cj G(boolean z, h9.bf bfVar) {
        h9.cj cjVarBH = h9.j.BH(Boolean.valueOf(z));
        bfVar.CQ(cjVarBH);
        return cjVarBH;
    }

    public static h9.ct H(int i, i9.d dVar, h9.bf bfVar, boolean z) {
        dVar.invoke(bfVar, Integer.valueOf(i));
        bfVar.Z(z);
        return bfVar.B5();
    }

    public static Comparable J(float f, o6.h hVar) {
        return p55.c.J(hVar, new o6.h(f));
    }

    public static Comparable K(p80.j jVar, long j) {
        return p55.c.H(jVar, new p80.j(j));
    }

    public static Integer L(j6.m mVar, boolean z, h9.bf bfVar, j6.w wVar, int i) {
        g51.h.B(bfVar, wVar, e4.z.D(mVar, z));
        return Integer.valueOf(i);
    }

    public static Object M(h9.bf bfVar) {
        Object obj = new Object();
        bfVar.CQ(obj);
        return obj;
    }

    public static Object N(String str, c09.bh bhVar) {
        return bhVar.invoke(new k32.dg(str));
    }

    public static Object P(String str, p69.g gVar) {
        return gVar.invoke(new k32.bp(str));
    }

    public static String Q(h9.bf bfVar, int i, int i24, h9.bf bfVar2, boolean z) {
        bfVar.CD(i);
        String strS = g35.f.S(i24, bfVar2);
        bfVar.Z(z);
        return strS;
    }

    public static ArrayList R(int i, h9.bf bfVar) {
        bfVar.CD(i);
        return new ArrayList();
    }

    public static Iterator S(e6.b8 b8Var) {
        return b8Var.Z().M().iterator();
    }

    public static Map T(String str, String str2, Map map) {
        return p52.bk.BL(map, new p51.k(str, str2));
    }

    public static k51.c5 V(h9.bf bfVar) {
        k51.c5 c5Var = new k51.c5();
        bfVar.CQ(c5Var);
        return c5Var;
    }

    public static NoWhenBranchMatchedException W(int i, boolean z, h9.bf bfVar) {
        bfVar.CD(i);
        bfVar.Z(z);
        return new NoWhenBranchMatchedException();
    }

    public static void X(int i, h9.cf cfVar) {
        cfVar.P(cfVar.N() + i);
    }

    public static void Z(long j, t5.b bVar, t5.d dVar) {
        bVar.J(dVar, new Long(j));
    }
}
