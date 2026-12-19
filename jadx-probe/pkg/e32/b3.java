package e32;

import d98.st;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b3 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ p69.g CJ;
    public final /* synthetic */ k0 CK;
    public final /* synthetic */ String CL;

    public /* synthetic */ b3(boolean z, boolean z8, p69.g gVar, k0 k0Var, String str, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = z8;
        this.CJ = gVar;
        this.CK = k0Var;
        this.CL = str;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b90, mVar);
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140b95, mVar);
                    h9.bf bfVar = (h9.bf) mVar;
                    p69.g gVar = this.CJ;
                    p69.b bVar = (p69.b) g51.r.C(bfVar, bfVar.L(gVar), new st(gVar, (byte) 25));
                    k0 k0Var = this.CK;
                    boolean zN = bfVar.N(k0Var);
                    boolean z = this.CH;
                    boolean zM = zN | bfVar.M(z) | bfVar.L(strS);
                    String str = this.CL;
                    k47.b0.L(this.CG, z, strS2, bVar, n1.x.C(j6.s.CF, false, (p69.g) g51.r.C(bfVar, zM | bfVar.L(str), new d55.jz(k0Var, z, strS, str, (byte) 7))), null, null, null, null, bfVar, 0, 480);
                }
                break;
            default:
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    k28.b.F(true, "send button", null, null, null, i9.k.G(-1248839975, new b3(this.CG, this.CH, this.CJ, this.CK, this.CL, (byte) 0), mVar2), mVar2, 196662, 28);
                }
                break;
        }
        return b2Var;
    }
}
