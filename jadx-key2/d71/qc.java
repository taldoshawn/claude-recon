package d71;

import d72.s3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qc implements p69.k {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;

    public /* synthetic */ qc(d72.gd gdVar, d72.gb gbVar, String str, String str2, String str3, d72.nk nkVar, String str4, boolean z, boolean z8, e2.s sVar, k56.jc jcVar, d72.rv rvVar, s3 s3Var, boolean z10) {
        this.CK = gdVar;
        this.CM = gbVar;
        this.CL = str;
        this.CN = str2;
        this.K3 = str3;
        this.CP = nkVar;
        this.JX = str4;
        this.CG = z;
        this.CH = z8;
        this.JZ = sVar;
        this.K0 = jcVar;
        this.K1 = rvVar;
        this.K2 = s3Var;
        this.CJ = z10;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        h23.bp bpVar = h23.bp.CG;
        h23.bp bpVar2 = h23.bp.CH;
        h23.bp bpVar3 = h23.bp.CJ;
        boolean z = this.CH;
        boolean z8 = this.CG;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.K2;
        Object obj5 = this.K1;
        Object obj6 = this.K0;
        Object obj7 = this.JZ;
        Object obj8 = this.JX;
        Object obj9 = this.CP;
        Object obj10 = this.K3;
        Object obj11 = this.CN;
        Object obj12 = this.CK;
        switch (b) {
            case 0:
                h23.bl blVar = (h23.bl) obj12;
                p69.b bVar = (p69.b) obj11;
                j6.w wVar = (j6.w) obj9;
                p69.j jVar = (p69.j) obj8;
                p69.j jVar2 = (p69.j) obj7;
                p69.k kVar = (p69.k) obj6;
                p69.b bVar2 = (p69.b) obj10;
                h14.f7 f7Var = (h14.f7) obj4;
                p69.k kVar2 = (p69.k) obj5;
                r7 r7Var = (r7) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                io.sentry.internal.debugmeta.d dVar = r7Var.C;
                if (!g51.d.J6(mVar, g51.d.H4(mVar, r7Var, iIntValue, iIntValue))) {
                    ((h9.bf) mVar).C4();
                } else {
                    p69.g gVar = r7Var.B;
                    if (!z8) {
                        bpVar = bpVar3;
                        if (!z) {
                            bpVar = bpVar2;
                        }
                    }
                    ArrayList arrayListCZ = p52.b2.CZ(p52.v.V(blVar), (ArrayList) dVar.CF);
                    p69.k kVar3 = (p69.k) dVar.CG;
                    h0.jh jhVar = r7Var.D;
                    i9.d dVar2 = r7Var.F;
                    h23.bp bpVar4 = bpVar;
                    h23.cl.J(this.CL, this.CM, bpVar4, bVar, gVar, wVar, jVar, arrayListCZ, kVar3, jVar2, jhVar, kVar, new c77.f((byte) 29), bVar2, this.CJ, f7Var, kVar2, dVar2, mVar, 0, 0);
                }
                break;
            case 1:
                h23.bl blVar2 = (h23.bl) obj12;
                p69.b bVar3 = (p69.b) obj11;
                j6.w wVar2 = (j6.w) obj9;
                p69.j jVar3 = (p69.j) obj8;
                p69.j jVar4 = (p69.j) obj7;
                p69.k kVar4 = (p69.k) obj6;
                p69.k kVar5 = (p69.k) obj5;
                h14.f7 f7Var2 = (h14.f7) obj4;
                k3.b1 b1Var = (k3.b1) obj10;
                r7 r7Var2 = (r7) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                io.sentry.internal.debugmeta.d dVar3 = r7Var2.C;
                if (!g51.d.J6(mVar2, g51.d.H4(mVar2, r7Var2, iIntValue2, iIntValue2))) {
                    ((h9.bf) mVar2).C4();
                } else {
                    p69.g gVar2 = r7Var2.B;
                    if (z8) {
                        bpVar3 = bpVar;
                        if (!this.CJ) {
                            bpVar3 = h23.bp.CF;
                        }
                    } else if (!z) {
                        bpVar3 = bpVar2;
                    }
                    ArrayList arrayListCZ2 = p52.b2.CZ(p52.v.V(blVar2), (ArrayList) dVar3.CF);
                    p69.k kVar6 = (p69.k) dVar3.CG;
                    h0.jh jhVar2 = r7Var2.D;
                    i9.d dVar4 = r7Var2.F;
                    h23.cl.H(this.CL, this.CM, bpVar3, bVar3, gVar2, wVar2, jVar3, arrayListCZ2, kVar6, jVar4, jhVar2, null, kVar4, new qf((byte) 0), kVar5, f7Var2, b1Var, dVar4, mVar2, 0, 0, 2048);
                }
                break;
            default:
                d72.gd gdVar = (d72.gd) obj12;
                d72.gb gbVar = (d72.gb) this.CM;
                String str = (String) obj11;
                String str2 = (String) obj10;
                d72.nk nkVar = (d72.nk) obj9;
                String str3 = (String) obj8;
                e2.s sVar = (e2.s) obj7;
                k56.jc jcVar = (k56.jc) obj6;
                d72.rv rvVar = (d72.rv) obj5;
                s3 s3Var = (s3) obj4;
                j6.w wVar3 = (j6.w) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar3, wVar3, iIntValue3, iIntValue3);
                if (!g51.d.J6(mVar3, iF)) {
                    ((h9.bf) mVar3).C4();
                } else {
                    d72.bf.F(gdVar, gbVar, this.CL, str, str2, nkVar, str3, this.CG, this.CH, sVar, jcVar.D, wVar3, rvVar, s3Var, this.CJ, mVar3, 0, (iF << 3) & 112);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ qc(boolean z, boolean z8, h23.bl blVar, String str, Object obj, p69.b bVar, j6.w wVar, p69.j jVar, p69.j jVar2, p69.k kVar, p69.b bVar2, boolean z10, h14.f7 f7Var, p69.k kVar2) {
        this.CG = z;
        this.CH = z8;
        this.CK = blVar;
        this.CL = str;
        this.CM = obj;
        this.CN = bVar;
        this.CP = wVar;
        this.JX = jVar;
        this.JZ = jVar2;
        this.K0 = kVar;
        this.K3 = bVar2;
        this.CJ = z10;
        this.K2 = f7Var;
        this.K1 = kVar2;
    }

    public /* synthetic */ qc(boolean z, boolean z8, boolean z10, h23.bl blVar, String str, Object obj, p69.b bVar, j6.w wVar, p69.j jVar, p69.j jVar2, p69.k kVar, p69.k kVar2, h14.f7 f7Var, k3.b1 b1Var) {
        this.CG = z;
        this.CH = z8;
        this.CJ = z10;
        this.CK = blVar;
        this.CL = str;
        this.CM = obj;
        this.CN = bVar;
        this.CP = wVar;
        this.JX = jVar;
        this.JZ = jVar2;
        this.K0 = kVar;
        this.K1 = kVar2;
        this.K2 = f7Var;
        this.K3 = b1Var;
    }
}
