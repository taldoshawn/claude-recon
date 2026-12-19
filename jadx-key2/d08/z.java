package d08;

/* JADX INFO: loaded from: classes5.dex */
public abstract class z {
    public static final String B(x xVar) {
        x.d dVar = xVar.B2;
        if (dVar != null) {
            return dVar.B;
        }
        return null;
    }

    public static final String C(x xVar) {
        String strB = B(xVar);
        if (H(xVar)) {
            return strB;
        }
        return null;
    }

    public static final String D(x xVar) {
        String str = xVar.F;
        if (str != null) {
            if (p79.x.D1(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return xVar.D;
    }

    public static final String F(x xVar) {
        String strC;
        int iOrdinal;
        String strD = D(xVar);
        b4 b4Var = xVar.B4;
        if ((b4Var != null && ((iOrdinal = b4Var.ordinal()) == 2 || iOrdinal == 3)) || xVar.B3 || G(xVar) || (strC = C(xVar)) == null || !g65.b.B(strC) || k33.h.D(strD)) {
            strD = null;
        }
        if (strD != null) {
            return k33.h.B(strD);
        }
        return null;
    }

    public static final boolean G(x xVar) {
        x.d dVar = xVar.B2;
        return dVar != null && dVar.D;
    }

    public static final boolean H(x xVar) {
        String strB;
        return (xVar.C != b2.CF || (strB = B(xVar)) == null || p79.x.D1(strB)) ? false : true;
    }
}
