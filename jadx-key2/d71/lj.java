package d71;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lj implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ String CK;

    public /* synthetic */ lj(String str, p69.b bVar, String str2, p69.b bVar2, byte b) {
        this.CF = b;
        this.CG = bVar;
        this.CH = str;
        this.CJ = bVar2;
        this.CK = str2;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.CF) {
            case 0:
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    g86.b4 b4Var = g86.b4.H;
                    j6.s sVar = j6.s.CF;
                    f04.f1.G(false, this.CG, qp.F(e4.dn.H(sVar, 1.0f), this.CH, bfVar), b4Var, bfVar, 3078, 0);
                    g86.w.C(this.CK, e4.dn.H(sVar, 1.0f), false, null, g86.bp.CH, b4Var, null, null, null, 0, null, null, null, this.CJ, bfVar, 221232, 0, 8140);
                } else {
                    bfVar.C4();
                }
                return p51.b2.B;
            default:
                ((Integer) obj3).getClass();
                h9.bf bfVar2 = (h9.bf) ((h9.m) obj2);
                bfVar2.CD(-17988226);
                p69.b bVar = this.CG;
                List listC0 = p52.t.C0(new h03.bn[]{bVar != null ? new h03.bg(this.CK, g98.d.F.DN, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar, 4194300) : null, bVar != null ? h03.bj.CH : null, new h03.bg(this.CH, g98.d.F.KV, false, null, true, null, null, null, 0, null, false, null, 0, 0, null, null, this.CJ, 4194284)});
                bfVar2.Z(false);
                return listC0;
        }
    }
}
