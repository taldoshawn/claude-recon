package e32;

import d98.cq8;

/* JADX INFO: loaded from: classes.dex */
public final class jr implements p69.g {
    public static final jr CG = new jr(0);
    public final /* synthetic */ byte CF;

    public /* synthetic */ jr(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        switch (this.CF) {
            case 0:
                String str = ((k32.d5) obj).B;
                return hp.CF;
            case 1:
                g16.b2 b2Var = (g16.b2) obj;
                return new e37.d2((g62.c) b2Var.G(g62.c.class, null), (g12.b) b2Var.G(g12.b.class, null));
            case 2:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new s1((e37.bb) b2Var2.G(e37.bb.class, null), (cq8) b2Var2.G(cq8.class, null), (e59.h) b2Var2.G(e59.h.class, null));
            case 3:
                return new e36.bl();
            case 4:
                g16.b2 b2Var3 = (g16.b2) obj;
                d00.d6 d6Var = (d00.d6) b2Var3.G(d00.d6.class, null);
                k32.dg dgVar = (k32.dg) b2Var3.G(k32.dg.class, null);
                return new e36.bh(d6Var, dgVar.B, (g12.z) b2Var3.G(g12.z.class, null));
            case 5:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new k3((g21.k) b2Var4.G(g21.k.class, null), (g20.b) b2Var4.G(g20.b.class, null));
            case 6:
                return new r0((k3) ((g16.b2) obj).G(k3.class, null));
            default:
                g16.b2 b2Var5 = (g16.b2) obj;
                return new rl((l7) b2Var5.G(l7.class, null), (k3) b2Var5.G(k3.class, null), (j73.bg) b2Var5.G(j73.bg.class, null));
        }
    }
}
