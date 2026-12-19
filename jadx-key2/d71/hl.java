package d71;

import f16.c83;
import f16.w3;
import f33.bb3;
import f36.b68;
import f88.s3;
import j18.bq4;
import j18.dl5;
import j18.x2;
import java.util.ArrayList;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hl implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ hl(int i, Object obj, boolean z, byte b) {
        this.CF = b;
        this.CH = i;
        this.CJ = obj;
        this.CG = z;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        String strP;
        byte b = this.CF;
        boolean z = this.CG;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        Object obj3 = this.CJ;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hw.M((d69.g1) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                d73.l.V((g98.d) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                d72.rf.N(z, (d89.ds) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                d72.nv.L((d99.f) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                c91.bg bgVar = (c91.bg) obj3;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    boolean z8 = i == 2;
                    if (z8 && bgVar.D > 0) {
                        h9.bf bfVar = (h9.bf) mVar;
                        bfVar.CD(20277458);
                        int i24 = bgVar.D;
                        strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120174, i24, new Object[]{Integer.valueOf(i24)}, bfVar);
                        bfVar.Z(false);
                    } else if (z8) {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        strP = d37.b5.Q(bfVar2, 20283181, R.string._0_resource_name_obfuscated_res_0x7f141cee, bfVar2, false);
                    } else {
                        h9.bf bfVar3 = (h9.bf) mVar;
                        bfVar3.CD(20286449);
                        int i39 = bgVar.D;
                        strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120173, i39, new Object[]{Integer.valueOf(i39)}, bfVar3);
                        bfVar3.Z(false);
                    }
                    j93.b3 b3Var = j93.b4.B;
                    h02.b5.J(strP, null, j93.b4.D(mVar).W.B.R, 0L, 0, 0, null, z8, this.CG, null, null, mVar, 0, 0, 1658);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                e21.p.H((f88.fp) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                e52.gq.B((e65.bm) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                d72.nh.C((ArrayList) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                e88.f.C((s3.b) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 9:
                ((Integer) obj2).intValue();
                e90.b4.Q((f88.pc) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                d72.nv.B4((e55.d4) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                w3.BJ((bq4) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                c83.C((bb3) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 13:
                ((Integer) obj2).intValue();
                com.anthropic.claude.code.remote.bottomsheet.n.X((x2) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 14:
                ((Integer) obj2).intValue();
                f31.k4.G((f31.hn) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Integer) obj2).intValue();
                f36.jx.J((e4.cz) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((Integer) obj2).getClass();
                b68.N((dl5) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((Integer) obj2).getClass();
                f4.c6.G((g8.cq) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((Integer) obj2).intValue();
                f44.n9.G((b42.g) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((Integer) obj2).intValue();
                h03.bw.H((h03.bn) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                k56.br brVar = (k56.br) obj3;
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    j6.s sVar = j6.s.CF;
                    boolean z10 = this.CG;
                    if (i == 2) {
                        h9.bf bfVar4 = (h9.bf) mVar2;
                        bfVar4.CD(-1483404602);
                        boolean zG = k56.bs.G(brVar);
                        float f = h13.q.B;
                        j93.b3 b3Var2 = j93.b4.B;
                        h0.bt.P(z10, e4.dn.W(sVar, 20.0f), zG, h13.q.N(j93.b4.B(bfVar4).B.BW(), bfVar4, 0), bfVar4, 432, 32);
                        bfVar4.Z(false);
                    } else if (!z10) {
                        h9.bf bfVar5 = (h9.bf) mVar2;
                        bfVar5.CD(-1482687417);
                        e4.q.F(e4.dn.W(sVar, 20.0f), bfVar5);
                        bfVar5.Z(false);
                    } else {
                        h9.bf bfVar6 = (h9.bf) mVar2;
                        bfVar6.CD(-1483001726);
                        g98.j.D(g98.d.F.C9, null, e4.dn.W(e4.q.B8(sVar, 0.0f, 2.0f, 1), 20.0f), null, 0L, bfVar6, 432, 24);
                        bfVar6.Z(false);
                    }
                }
                break;
            case 21:
                ((Integer) obj2).getClass();
                ((h14.g6) obj3).B(z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((Integer) obj2).getClass();
                h15.t.B(z, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((Integer) obj2).getClass();
                h01.bs.J((h48.t) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 24:
                ((Integer) obj2).intValue();
                i02.fg.B((i02.d7) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                i05.cs.G((b14.bc_) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 26:
                ((Integer) obj2).intValue();
                i53.s.D((i53.b1) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                h01.bv.B8((d27.d) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 28:
                ((Integer) obj2).intValue();
                i94.bw.D((j01.c) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                j49.d7.H((j49.bv) obj3, z, (h9.m) obj, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ hl(Object obj, boolean z, int i, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CG = z;
        this.CH = i;
    }

    public /* synthetic */ hl(boolean z, Object obj, int i, byte b) {
        this.CF = b;
        this.CG = z;
        this.CJ = obj;
        this.CH = i;
    }
}
