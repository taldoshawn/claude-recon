package k67;

/* JADX INFO: loaded from: classes.dex */
public abstract class g8 {
    public static final h9.b7 B = new h9.b7(new dk((byte) 12), (byte) 0);
    public static final h9.b7 C = new h9.b7(new dk((byte) 13), (byte) 1);

    public static final k2.f B(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        k2.f fVar = (k2.f) bfVar.Q(B);
        if (fVar == null) {
            bfVar.CD(-2011514720);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(-2011514719);
        if (!((Boolean) ((p69.b) bfVar.Q(C)).invoke()).booleanValue()) {
            fVar = null;
        }
        bfVar.Z(false);
        return fVar;
    }
}
