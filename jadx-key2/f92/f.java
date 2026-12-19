package f92;

import f88.mb;
import f88.t0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public static final f88.z B = new f88.z(false, null, null, false, null, null, null, 127);

    public static final z B(z zVar, t0 t0Var) {
        z zVar2 = new z(zVar.B, zVar.C);
        zVar2.D = t0Var;
        return zVar2;
    }

    public static final f88.bb C(f88.bb bbVar, f88.bb bbVar2) {
        mb mbVar;
        mb mbVar2;
        if ((bbVar instanceof f88.z) && (bbVar2 instanceof f88.z) && (mbVar2 = ((f88.z) bbVar2).H) != null) {
            return f88.z.B((f88.z) bbVar, mbVar2, 95);
        }
        return ((bbVar instanceof f88.b3) && (bbVar2 instanceof f88.b3) && (mbVar = ((f88.b3) bbVar2).BC) != null) ? f88.b3.B((f88.b3) bbVar, null, null, null, null, null, null, mbVar, -1, 125) : bbVar;
    }

    public static final f88.bc_ D(f88.bb bbVar, String str, int i, String str2, boolean z) {
        if (str2 == null) {
            str2 = z7.d.L(i, str, "#");
        }
        return new f88.bc_(str2, str, i, bbVar, z, !z, true);
    }
}
