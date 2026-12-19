package d37;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class dg implements p25.f {
    public final /* synthetic */ g90.fk B;
    public final /* synthetic */ k54.bw C;
    public final /* synthetic */ m4.dm D;
    public final /* synthetic */ k64.n F;
    public final /* synthetic */ k54.bw G;
    public final /* synthetic */ p69.g H;
    public final /* synthetic */ h9.c6 J;

    public dg(g90.fk fkVar, k54.bw bwVar, m4.dm dmVar, k64.n nVar, k54.bw bwVar2, p69.g gVar, h9.cj cjVar) {
        this.B = fkVar;
        this.C = bwVar;
        this.D = dmVar;
        this.F = nVar;
        this.G = bwVar2;
        this.H = gVar;
        this.J = cjVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    @Override // p25.f
    public final void B(String str, p69.g gVar) {
        Object lVar;
        boolean z;
        Object lVar2;
        f3 f3VarF = dh.F(str, this.B, str.equals(this.C.B), new b63.k(this.G, str, (byte) 3));
        boolean z8 = f3VarF instanceof f1;
        m4.dm dmVar = this.D;
        if (z8) {
            try {
                dmVar.B(((f1) f3VarF).getUrl());
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        if (!(f3VarF instanceof f0)) {
            if (!f3VarF.equals(f2.CH)) {
                o80.k.X();
                return;
            }
            k64.n nVarF = this.F.F();
            if (str.length() > 256) {
                str = Character.isHighSurrogate(str.charAt(255)) ? p79.x.F8(str, 255).concat("…") : p79.x.F8(str, 256).concat("…");
            }
            j78.cf.CK(nVarF, R.string._0_resource_name_obfuscated_res_0x7f142736, p52.v.S(str), null, null, false, 28);
            return;
        }
        f0 f0Var = (f0) f3VarF;
        if (dh.G(f0Var.getUrl())) {
            try {
                lVar2 = (Boolean) this.H.invoke(((f0) f3VarF).getUrl());
                lVar2.getClass();
            } catch (Throwable th) {
                lVar2 = new p51.l(th);
            }
            Object obj = Boolean.FALSE;
            if (lVar2 instanceof p51.l) {
                lVar2 = obj;
            }
            if (((Boolean) lVar2).booleanValue()) {
                return;
            }
        }
        if (dmVar instanceof k54.t) {
            String url = f0Var.getUrl();
            k54.bc_ bc_Var = ((k54.t) dmVar).B.B;
            try {
                if (bc_Var.B(url)) {
                    z = false;
                } else {
                    z = true;
                    if (bc_Var.F(url, false) == 1) {
                        z = false;
                    }
                }
                lVar = Boolean.valueOf(z);
            } catch (Throwable th2) {
                lVar = new p51.l(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (lVar instanceof p51.l) {
                lVar = obj2;
            }
            if (((Boolean) lVar).booleanValue()) {
                return;
            }
        }
        this.J.setValue(new j1(f0Var.getUrl(), false));
    }
}
