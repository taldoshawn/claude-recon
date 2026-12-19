package d71;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final class fx implements g82.p {
    public final /* synthetic */ d5.dl CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ h9.c6 CH;

    public fx(d5.dl dlVar, p69.b bVar, h9.c6 c6Var) {
        this.CF = dlVar;
        this.CG = bVar;
        this.CH = c6Var;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        boolean zBooleanValue;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1099030236);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
            if (h14.gd.B(bfVar)) {
                bfVar.CD(674083099);
                bfVar.Z(false);
                zBooleanValue = true;
            } else {
                bfVar.CD(-393895901);
                zBooleanValue = ((Boolean) bfVar.Q(m4.cz.B)).booleanValue();
                bfVar.Z(false);
            }
            if (zBooleanValue) {
                bfVar.CD(674147962);
                d5.dl dlVar = this.CF;
                Boolean boolValueOf = Boolean.valueOf(dlVar.P());
                boolean zL = bfVar.L(dlVar);
                h9.c6 c6Var = this.CH;
                h9.j.L(bfVar, boolValueOf, (p69.j) g51.r.C(bfVar, zL, new c67.t(dlVar, c6Var, (byte) 24)));
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14022a, bfVar);
                g86.b6 b6Var = g86.b6.H;
                g86.w.C(strS, g90.d2.B9(j6.s.CF, true, (p69.g) g51.r.C(bfVar, false, new fb((byte) 3))), ((Boolean) c6Var.getValue()).booleanValue(), null, null, b6Var, null, null, null, 0, null, null, null, this.CG, bfVar, 196608, 0, 8152);
                bfVar.Z(false);
            } else {
                bfVar.CD(674467014);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.c0(this, i, (byte) 11);
        }
    }
}
