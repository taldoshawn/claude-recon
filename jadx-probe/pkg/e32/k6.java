package e32;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k6 {
    public final /* synthetic */ g16.b2 B;

    public /* synthetic */ k6(g16.b2 b2Var) {
        this.B = b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    public final k0 B(ks ksVar, g74.b0 b0Var) {
        boolean z;
        boolean zC;
        g16.b2 b2Var = this.B;
        r0 r0Var = (r0) b2Var.G(r0.class, null);
        e19.bf bfVar = new e19.bf(ksVar, b2Var, b0Var, (byte) 17);
        k3 k3Var = r0Var.B;
        p51.k kVar = new p51.k(new k32.bp(ksVar.S()), ksVar.B());
        LinkedHashMap linkedHashMap = r0Var.C;
        k0 k0Var = (k0) linkedHashMap.get(kVar);
        if (k0Var != null) {
            nb nbVar = k0Var.CG;
            boolean z8 = ksVar.CM() == k0Var.XS();
            if (k0Var.KC.N() > 0 || !ksVar.D3()) {
                z = k0Var.R5().containsAll(ksVar.D9());
            }
            k0 k0Var2 = null;
            if (!ksVar.BF() && k0Var.Z1(ksVar) && z8 && z && (nbVar.B || !k0Var.JZ.C())) {
                if (ksVar.CM()) {
                    zC = k3Var.C();
                } else {
                    g21.k kVar2 = k3Var.B;
                    k2.C.getClass();
                    zC = g21.p.C(kVar2, k2.B1());
                }
                if (zC && nbVar.B) {
                    nbVar.C.add(0, new n9(ksVar, b0Var));
                    nbVar.G = true;
                    k0Var2 = k0Var;
                }
            }
            if (k0Var2 != null) {
                return k0Var2;
            }
        }
        k0 k0Var3 = (k0) bfVar.invoke();
        linkedHashMap.put(kVar, k0Var3);
        k0Var3.K8 = new e19.bf(r0Var, kVar, k0Var3, (byte) 18);
        return k0Var3;
    }
}
