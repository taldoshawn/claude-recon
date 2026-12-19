package e86;

import e00.fs;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class cq implements g82.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;

    public /* synthetic */ cq(p69.b bVar, byte b) {
        this.CF = b;
        this.CG = bVar;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        byte b = this.CF;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CG(-738699621);
                if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
                    h9.c6 c6Var = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new e85.h((byte) 15)), bfVar, 48);
                    g51.h.B(bfVar, j6.s.CF, e4.z.D(j6.c.CF, false));
                    g86.cb.B(g98.d.F.DL, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412bf, bfVar), null, false, false, null, null, null, null, null, null, null, false, null, (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new e73.m(c6Var, (byte) 6)), bfVar, 0, 0, 16380);
                    h03.bw.B(((Boolean) c6Var.getValue()).booleanValue(), (p69.b) g51.r.C(bfVar, bfVar.L(c6Var), new e73.m(c6Var, (byte) 7)), new d43.l(bVar, (byte) 29), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar, 0, 0, 131064);
                    bfVar.Z(true);
                } else {
                    bfVar.C4();
                }
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new fs(this, i, (byte) 27);
                }
                break;
            default:
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CG(-785599426);
                if (g51.d.J9(bfVar2, g51.d.F(bfVar2, this, i, i))) {
                    f07.t.B1(null, bVar, bfVar2, 0);
                } else {
                    bfVar2.C4();
                }
                h9.ct ctVarB6 = bfVar2.B5();
                if (ctVarB6 != null) {
                    ctVarB6.F = new i79.cs((Object) this, i, (byte) 20);
                }
                break;
        }
    }
}
