package k67;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g5 {
    public static final h9.b7 B = new h9.b7(new dk((byte) 11), (byte) 0);
    public static final j6.w C;
    public static final j6.w D;
    public static final j6.w F;

    static {
        final boolean z = false;
        c5 c5Var = new c5((byte) 3);
        j6.s sVar = j6.s.CF;
        j6.w wVarR = d5.t.R(k1.d.F(l8.bd.C(n1.x.B(sVar, c5Var), p51.b2.B, g4.CF), new c5((byte) 4)));
        final boolean z8 = true;
        C = m1.x.P(sVar, new p69.k() { // from class: k67.g3
            @Override // p69.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                m1.cc ccVar = (m1.cc) obj;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ccVar.C7(d2VarBM.CF, z8 ? d2VarBM.CG : 0, p52.bb.CF, new b7.b1(z8, (Object) d2VarBM, (byte) 20));
            }
        });
        D = wVarR.TS(m1.x.P(sVar, new p69.k() { // from class: k67.g3
            @Override // p69.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                m1.cc ccVar = (m1.cc) obj;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ccVar.C7(d2VarBM.CF, z8 ? d2VarBM.CG : 0, p52.bb.CF, new b7.b1(z, (Object) d2VarBM, (byte) 20));
            }
        }));
        F = wVarR.TS(m1.x.P(sVar, new p69.k() { // from class: k67.g3
            @Override // p69.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                m1.cc ccVar = (m1.cc) obj;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ccVar.C7(d2VarBM.CF, z ? d2VarBM.CG : 0, p52.bb.CF, new b7.b1(z, (Object) d2VarBM, (byte) 20));
            }
        }));
    }

    public static final j6.w B(j6.w wVar, boolean z, boolean z8) {
        j6.w wVar2;
        if (z) {
            wVar2 = z8 ? D : F;
        } else {
            wVar2 = C;
        }
        return wVar.TS(wVar2);
    }
}
