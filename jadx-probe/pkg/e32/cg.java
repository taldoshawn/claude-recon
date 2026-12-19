package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cg implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ cg(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        byte b = this.CF;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                j77.dx dwVar = (j77.dx) obj;
                byte b44 = 0;
                if (!(dwVar instanceof j77.dw)) {
                    b44 = -2;
                    if (dwVar instanceof j77.dv) {
                        b44 = 1;
                    }
                }
                if (b44 == 0) {
                    j77.dw dwVar2 = (j77.dw) dwVar;
                    dwVar = new j77.dw(dwVar2.B, dwVar2.C, false, dwVar2.F, dwVar2.G, dwVar2.H, dwVar2.J, dwVar2.K);
                } else if (b44 == 1) {
                    j77.dv dvVar = (j77.dv) dwVar;
                    dwVar = new j77.dv(dvVar.F, dvVar.B, dvVar.C, dvVar.G, false, dvVar.H);
                }
                k0Var.B08(dwVar, k0Var.SZ() != null ? m5.CG : m5.CF, new d37.db((byte) 26));
                k0Var.B87(false);
                k0Var.B75(null);
                return p51.b2.B;
            case 1:
                p69.b bVar = (p69.b) obj;
                k0Var.PM(1);
                j77.q qVar = k0Var.P4;
                g3.w wVar = k0Var.N3;
                qVar.getClass();
                if (wVar.G().CK == null) {
                    bVar.invoke();
                } else {
                    long j = wVar.G().CJ;
                    qVar.B.invoke();
                    bVar.invoke();
                    if (n4.br.D(wVar.G().CJ, j)) {
                        qVar.C.invoke();
                    }
                }
                k0Var.PC.getClass();
                k0Var.Q0();
                return p51.b2.B;
            case 2:
                e37.j jVar = (e37.j) obj;
                e37.j jVar2 = k0Var.KT;
                if (jVar2 != null) {
                    z = d72.rt.BF(jVar2, jVar);
                }
                return Boolean.valueOf(z);
            default:
                c70.df dfVar = c70.df.FILE;
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue > 0) {
                    k0Var.S5().CH(iIntValue, dfVar);
                }
                return p51.b2.B;
        }
    }
}
