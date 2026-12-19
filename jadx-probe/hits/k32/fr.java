package k32;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fr implements q13.b5 {
    public static final fr B;
    private static final q11.g descriptor;

    static {
        fr frVar = new fr();
        B = frVar;
        q13.b6 b6Var = new q13.b6("com.anthropic.claude.types.strings.VoiceDeletionTraceId", frVar);
        b6Var.N("value", false);
        descriptor = b6Var;
    }

    @Override // q13.b5
    public final q09.d[] childSerializers() {
        return new q09.d[]{q13.c5.B};
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return new fs(fVar.N(descriptor).B4());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return descriptor;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        String str = ((fs) obj).B;
        q12.g gVarB6 = gVar.B6(descriptor);
        if (gVarB6 == null) {
            return;
        }
        gVarB6.BC(str);
    }
}
