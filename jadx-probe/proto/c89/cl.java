package c89;

import io.sentry.hl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cl implements q13.b5 {
    public static final cl B;
    private static final q11.g descriptor;

    static {
        cl clVar = new cl();
        B = clVar;
        q13.bs bsVar = new q13.bs("message_stop", clVar, 0);
        bsVar.P(new b7((byte) 1));
        descriptor = bsVar;
    }

    @Override // q13.b5
    public final q09.d[] childSerializers() {
        return new q09.d[0];
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        q11.g gVar = descriptor;
        q12.c cVarC = fVar.C(gVar);
        cVarC.getClass();
        int iR = cVarC.R(gVar);
        if (iR == -1) {
            cVarC.B5(gVar);
            return new cm();
        }
        hl.D(iR);
        return null;
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return descriptor;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.C(descriptor).F();
    }
}
