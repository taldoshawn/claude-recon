package d71;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class db implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ db(p69.b bVar, boolean z, byte b) {
        this.CF = b;
        this.CH = bVar;
        this.CG = z;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.b bVar = this.CH;
        boolean z = this.CG;
        switch (b) {
            case 0:
                n1.b9 b9Var = (n1.b9) obj;
                if (z) {
                    n1.b6.C(b9Var, new d52.bf(bVar, (byte) 14));
                } else {
                    n1.b6.H(b9Var, new d52.bf(bVar, (byte) 15));
                }
                return b2Var;
            case 1:
                n1.b9 b9Var2 = (n1.b9) obj;
                if (!z && !((Boolean) bVar.invoke()).booleanValue()) {
                    n1.b8 b8Var = k61.bk.B;
                    n1.b6.BD(b9Var2, 0);
                    b9Var2.B(k61.bk.D, b2Var);
                }
                return b2Var;
            case 2:
                if (!z) {
                    bVar.invoke();
                }
                return b2Var;
            case 3:
                n1.b9 b9Var3 = (n1.b9) obj;
                if (z) {
                    n1.b6.C(b9Var3, new f36.d7(bVar, (byte) 20));
                } else {
                    n1.b6.H(b9Var3, new f36.d7(bVar, (byte) 21));
                }
                return b2Var;
            case 4:
                n1.b9 b9Var4 = (n1.b9) obj;
                if (z) {
                    n1.b6.C(b9Var4, new f36.d7(bVar, (byte) 18));
                } else {
                    n1.b6.H(b9Var4, new f36.d7(bVar, (byte) 19));
                }
                return b2Var;
            case 5:
                ((Boolean) obj).booleanValue();
                if (!z) {
                    bVar.invoke();
                }
                return b2Var;
            case 6:
                n1.b9 b9Var5 = (n1.b9) obj;
                if (z) {
                    n1.b6.C(b9Var5, new f39.b6(bVar, (byte) 6));
                } else {
                    n1.b6.H(b9Var5, new f39.b6(bVar, (byte) 7));
                }
                return b2Var;
            case 7:
                n1.b9 b9Var6 = (n1.b9) obj;
                if (z) {
                    n1.b6.C(b9Var6, new f39.b6(bVar, (byte) 8));
                } else {
                    n1.b6.H(b9Var6, new f39.b6(bVar, (byte) 9));
                }
                return b2Var;
            case 8:
                if (z) {
                    bVar.invoke();
                }
                return b2Var;
            case 9:
                if (z) {
                    return null;
                }
                return bVar;
            case 10:
                k3.bx bxVar = (k3.bx) obj;
                float fJ = p76.v.J(((Number) bVar.invoke()).floatValue(), -1.0f, 1.0f);
                float fAbs = Math.abs(fJ);
                if (z || fAbs >= 1.0f) {
                    bxVar.D(1.0f - fAbs);
                } else {
                    bxVar.B8(Float.intBitsToFloat((int) (bxVar.K5 & 4294967295L)) * fJ);
                    bxVar.Z(m90.jk.C4(1.0f, 0.7f, fAbs));
                    bxVar.B5(k3.k.J(0.5f, fJ < 0.0f ? 1.0f : 0.0f));
                }
                return b2Var;
            case 11:
                View view = (View) bVar.invoke();
                if (view == null || !z) {
                    return new k51.n((byte) 3);
                }
                k51.kd.F(view);
                return new g90.gs(view, (byte) 2);
            default:
                k1.t tVar = (k1.t) obj;
                if (z) {
                    tVar.M(new k56.c4(bVar, (byte) 13));
                }
                return b2Var;
        }
    }

    public /* synthetic */ db(boolean z, p69.b bVar, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = bVar;
    }
}
