package q13;

import d54.ss;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements q09.d {
    public static final z B = new z();
    public static final bx C = new bx("kotlin.time.Duration", q11.f.M);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        p80.h hVar = p80.j.CG;
        String strB4 = fVar.B4();
        try {
            long jL = p80.l.L(strB4, true);
            if (p80.j.M(jL, p80.j.CK)) {
                throw new IllegalStateException("invariant failed");
            }
            return new p80.j(jL);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ss.N("Invalid ISO duration string format: '", strB4, "'."), e);
        }
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        boolean z;
        boolean z8;
        long j = ((p80.j) obj).CF;
        p80.h hVar = p80.j.CG;
        StringBuilder sb = new StringBuilder();
        if (p80.j.Z(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jN = p80.j.N(j);
        long jB6 = p80.j.B6(jN, p80.m.HOURS);
        int iS = p80.j.S(jN);
        int iV = p80.j.V(jN);
        int iT = p80.j.T(jN);
        if (p80.j.X(j)) {
            jB6 = 9999999999999L;
        }
        boolean z10 = jB6 != 0;
        if (iV == 0) {
            z = iT != 0;
        }
        if (iS == 0) {
            z8 = false;
            if (z && z10) {
                z8 = true;
            }
        } else {
            z8 = true;
        }
        if (z10) {
            sb.append(jB6);
            sb.append('H');
        }
        if (z8) {
            sb.append(iS);
            sb.append('M');
        }
        if (z || (!z10 && !z8)) {
            p80.j.D(sb, iV, iT, 9, "S", true);
        }
        gVar.BC(sb.toString());
    }
}
