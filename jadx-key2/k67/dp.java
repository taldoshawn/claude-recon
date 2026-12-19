package k67;

/* JADX INFO: loaded from: classes.dex */
public abstract class dp {
    public static final h9.b7 B = new h9.b7(new dk((byte) 2), (byte) 0);
    public static final h9.b7 C = new h9.b7(new dk((byte) 3), (byte) 0);

    public static final j6.w B(j6.w wVar, String str, String str2, p69.b bVar, h9.m mVar, int i, int i24) {
        if ((i24 & 2) != 0) {
            str2 = null;
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (((t) bfVar.Q(C)).H) {
            bfVar.CD(576614497);
            j6.w wVarC = n1.x.C(wVar, true, (p69.g) g51.r.B(bfVar, new k63.ct((byte) 17)));
            boolean z = true;
            if ((((i & 112) ^ 48) <= 32 || !bfVar.L(str)) && (i & 48) != 32) {
                z = false;
            }
            boolean z8 = true;
            if ((((i & 896) ^ 384) <= 256 || !bfVar.L(str2)) && (i & 384) != 256) {
                z8 = false;
            }
            boolean z10 = z | z8;
            boolean z11 = true;
            if ((((i & 7168) ^ 3072) <= 2048 || !bfVar.L(bVar)) && (i & 3072) != 2048) {
                z11 = false;
            }
            wVar = n1.x.B(wVarC, (p69.g) g51.r.C(bfVar, z11 | z10, new d81.b0(str, str2, bVar, (byte) 6)));
        } else {
            bfVar.CD(576612778);
        }
        bfVar.Z(false);
        return wVar;
    }
}
