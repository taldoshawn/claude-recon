package d71;

import android.content.Context;
import android.widget.FrameLayout;
import j84.b47;
import j84.bh7;
import j84.bj0;
import j84.bn0;
import j84.cg0;
import j84.cq7;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kp implements p69.g {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ h9.c6 CP;
    public final /* synthetic */ h9.c6 JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;

    public /* synthetic */ kp(d68.fc fcVar, q qVar, mg mgVar, boolean z, g56.k kVar, p69.b bVar, h9.c6 c6Var, d69.g1 g1Var, h9.c6 c6Var2, k67.dc dcVar, p69.b bVar2) {
        this.CH = fcVar;
        this.CJ = qVar;
        this.CK = mgVar;
        this.CG = z;
        this.CL = kVar;
        this.CM = bVar;
        this.CP = c6Var;
        this.JZ = g1Var;
        this.JX = c6Var2;
        this.K0 = dcVar;
        this.CN = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0130  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        float f;
        byte b = this.CF;
        h9.c6 c6Var = this.JX;
        h9.c6 c6Var2 = this.CP;
        boolean z = this.CG;
        Object obj2 = this.K0;
        Object obj3 = this.JZ;
        Object obj4 = this.CN;
        Object obj5 = this.CM;
        Object obj6 = this.CL;
        Object obj7 = this.CK;
        Object obj8 = this.CJ;
        Object obj9 = this.CH;
        switch (b) {
            case 0:
                d68.fc fcVar = (d68.fc) obj9;
                q qVar = (q) obj8;
                mg mgVar = (mg) obj7;
                g56.k kVar = (g56.k) obj6;
                p69.b bVar = (p69.b) obj5;
                d69.g1 g1Var = (d69.g1) obj3;
                k67.dc dcVar = (k67.dc) obj2;
                p69.b bVar2 = (p69.b) obj4;
                Context context = (Context) obj;
                if (mgVar == null) {
                    p99.d.Q("Required value was null.");
                    return null;
                }
                n7 n7VarB5 = g1.B5(context, fcVar, qVar, mgVar, this.CG, kVar, new gq(c6Var2, (byte) 7), bVar);
                if (n7VarB5 == null) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    g1Var.BG();
                    return frameLayout;
                }
                c6Var.setValue(n7VarB5.F);
                k84.b9 b9Var = n7VarB5.B;
                k84.b6 b6Var = new k84.b6(b9Var, new d52.bf(bVar2, (byte) 17));
                b9Var.addOnAttachStateChangeListener(b6Var);
                b9Var.addOnLayoutChangeListener(b6Var);
                dcVar.B(b9Var);
                g1Var.BF(b9Var, n7VarB5.C, n7VarB5.D);
                return b9Var;
            case 1:
                d95.q qVar2 = (d95.q) obj9;
                h9.c5 c5Var = (h9.c5) obj8;
                p70.b6 b6Var2 = (p70.b6) obj7;
                h9.cg cgVar = (h9.cg) obj6;
                d96.f fVar = (d96.f) obj5;
                h9.c5 c5Var2 = (h9.c5) obj4;
                h9.c5 c5Var3 = (h9.c5) c6Var2;
                h9.c5 c5Var4 = (h9.c5) c6Var;
                h9.c5 c5Var5 = (h9.c5) obj3;
                p69.j jVar = (p69.j) obj2;
                long jLongValue = ((Long) obj).longValue();
                if (qVar2 == null || !qVar2.H || c5Var.C() < 1.6f || k68.b8.C(jLongValue) != k68.b8.C(b6Var2.CF)) {
                    long j = b6Var2.CF;
                    float fJ = j != 0 ? p76.v.J((jLongValue - j) / 1.0E9f, 0.001f, 0.05f) : 0.016666668f;
                    b6Var2.CF = jLongValue;
                    if (cgVar.N() == 0) {
                        cgVar.P(jLongValue);
                    }
                    double d = jLongValue / 1.0E9d;
                    if (qVar2 != null) {
                        float[] fArr = d96.g.B;
                        if (d95.k.C(qVar2, fArr)) {
                            float fMax = fArr[0];
                            int i = 1;
                            while (true) {
                                fMax = Math.max(fMax, fArr[i]);
                                if (i != 6) {
                                    i++;
                                } else {
                                    f = fMax / 2.0f;
                                    if (f > 1.0f) {
                                        f = 1.0f;
                                    }
                                }
                            }
                        } else {
                            f = 0.0f;
                        }
                    } else {
                        f = 0.0f;
                    }
                    fVar.getClass();
                    float fExp = (float) Math.exp((-1.358196f) * fJ * 2.0f * 3.1415927f);
                    float fExp2 = (float) Math.exp((-1.647794f) * fJ * 2.0f * 3.1415927f);
                    float F = d2.fn.F(1.0f, fExp, f, fVar.F * fExp);
                    fVar.F = F;
                    float F2 = d2.fn.F(1.0f, fExp2, F, fVar.B * fExp2);
                    fVar.B = F2;
                    if (z || F2 > 0.06f) {
                        fVar.G = d;
                    }
                    float f22 = d - fVar.G >= 0.9d ? 0.0f : 1.0f;
                    if (f22 == 1.0f && !fVar.H) {
                        fVar.D = d - 0.15d;
                    }
                    fVar.H = f22 == 1.0f;
                    float fPow = 1.0f - ((float) Math.pow(1.0f - (f22 > fVar.C ? 0.1f : 0.045f), 60.0f * fJ));
                    float f59 = fVar.C;
                    fVar.C = d2.fn.F(f22, f59, fPow, f59);
                    c5Var2.F((float) ((jLongValue - cgVar.N()) / 1.0E9d));
                    c5Var3.F(c5Var3.C() + (((fVar.B * 9.0f) + 3.0f) * fJ * 0.6f));
                    c5Var.F((float) Math.max(d - fVar.D, 0.0d));
                    c5Var4.F(fVar.C);
                    c5Var5.F(fVar.B);
                    jVar.invoke(Float.valueOf(fVar.C), Float.valueOf(c5Var.C()));
                }
                return p51.b2.B;
            default:
                cq7 cq7Var = (cq7) obj9;
                g62.c cVar = (g62.c) obj8;
                bn0 bn0Var = (bn0) obj7;
                p70.b2 b2Var = new p70.b2();
                p70.b7 b7Var = new p70.b7();
                Object obj10 = new Object();
                j84.nr nrVar = new j84.nr(b7Var, cVar, (byte) 21);
                p70.b7 b7Var2 = new p70.b7();
                b7Var2.CF = new b47((byte) 21);
                bh7 bh7Var = new bh7(this.CP, b2Var, bn0Var, obj10, nrVar, (k61.cc) obj6, (float[]) obj5, (m1.bh[]) obj4, (e6.b8) obj3, b7Var, this.JX, (p90.b8) obj2, b7Var2, cq7Var, cVar);
                if (z) {
                    long jP = p80.j.P(bj0.H);
                    cq7Var.getClass();
                    f9.d dVar = new f9.d(bh7Var, (byte) 9);
                    cq7Var.B.postDelayed(dVar, jP);
                    b7Var2.CF = new cg0(cq7Var, dVar, (byte) 6);
                }
                return new d54.bh7((Object) b2Var, (Object) b7Var2, (Object) bn0Var, obj10, (byte) 9);
        }
    }

    public /* synthetic */ kp(d95.q qVar, h9.c5 c5Var, p70.b6 b6Var, h9.cg cgVar, d96.f fVar, boolean z, h9.c5 c5Var2, h9.c5 c5Var3, h9.c5 c5Var4, h9.c5 c5Var5, p69.j jVar) {
        this.CH = qVar;
        this.CJ = c5Var;
        this.CK = b6Var;
        this.CL = cgVar;
        this.CM = fVar;
        this.CG = z;
        this.CN = c5Var2;
        this.CP = c5Var3;
        this.JX = c5Var4;
        this.JZ = c5Var5;
        this.K0 = jVar;
    }

    public /* synthetic */ kp(boolean z, cq7 cq7Var, g62.c cVar, h9.c6 c6Var, bn0 bn0Var, k61.h hVar, float[] fArr, m1.bh[] bhVarArr, e6.b8 b8Var, h9.c6 c6Var2, p90.b8 b8Var2) {
        this.CG = z;
        this.CH = cq7Var;
        this.CJ = cVar;
        this.CP = c6Var;
        this.CK = bn0Var;
        this.CL = hVar;
        this.CM = fArr;
        this.CN = bhVarArr;
        this.JZ = b8Var;
        this.JX = c6Var2;
        this.K0 = b8Var2;
    }
}
