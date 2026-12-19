package q13;

import m90.jm;

/* JADX INFO: loaded from: classes2.dex */
public final class cn implements q09.d {
    public static final cn B = new cn();
    public static final bx C = new bx("kotlin.uuid.Uuid", q11.f.M);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        String strB4 = fVar.B4();
        int length = strB4.length();
        if (length == 32) {
            return jm.BM(strB4);
        }
        if (length == 36) {
            return jm.BN(strB4);
        }
        o58.b4.L(jm.BL(strB4), strB4.length());
        return null;
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.BC(((p82.c) obj).D());
    }
}
