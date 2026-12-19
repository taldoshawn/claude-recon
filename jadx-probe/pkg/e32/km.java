package e32;

import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class km implements p69.j {
    public final /* synthetic */ byte CF;

    public /* synthetic */ km(byte b) {
        this.CF = b;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        f3.l lVar;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 2:
                return d3.h.B7(350, 0, j93.cp.Q, 2);
            case 3:
                return new d3.ck(0.9f, 600.0f, new o6.q(4294967297L));
            case 4:
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    h9.bf bfVar = (h9.bf) mVar3;
                    int iOrdinal = ((k34.b) bfVar.Q(k34.c.B)).ordinal();
                    int i = R.string._0_resource_name_obfuscated_res_0x7f140be5;
                    if (iOrdinal != 0) {
                        i = R.string._0_resource_name_obfuscated_res_0x7f142287;
                    }
                    String strS = g35.f.S(i, bfVar);
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.C(strS, null, j93.b4.B(bfVar).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j77.b8.B4(bfVar), bfVar, 0, 0, 131066);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 5:
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412a2, mVar4);
                    j93.b3 b3Var2 = j93.b4.B;
                    h0.kt.C(strS2, n1.x.C(sVar, false, (p69.g) g51.r.C(mVar4, false, new e33.b2((byte) 4))), j93.b4.B(mVar4).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j77.b8.B4(mVar4), mVar4, 0, 0, 131064);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 6:
                e36.c8 c8Var = (e36.c8) obj2;
                return p52.v.T(c8Var.B, c8Var.C, c8Var.D, c8Var.F);
            case 7:
                Integer num = (Integer) obj;
                num.getClass();
                g59.b1 b1Var = g59.b1.B;
                g59.b1.C("FileUploadHandler: retrying prepare-upload", new g59.b2[]{new g59.b2("retry", num), new g59.b2("failure", d27.n.B((d27.d) obj2))}, "Log");
                return b2Var;
            case 8:
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    g98.d dVar = g98.d.F.L4;
                    j93.b3 b3Var3 = j93.b4.B;
                    g98.j.D(dVar, null, null, g98.l.CH, j93.b4.B(mVar5).B.CG(), mVar5, 3120, 4);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 9:
                return new RuntimeException(i3.b.BK((p77.c) obj).concat(" (message withheld)"), (Throwable) obj2);
            case 10:
                String str = (String) obj2;
                if (str.length() > 1000) {
                    str = null;
                }
                return str == null ? "" : str;
            case 11:
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    d72.rf.F(mVar6, 0);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 12:
                ((Integer) obj2).getClass();
                k42.g gVar = e52.fj.B;
                return b2Var;
            case 13:
                ((Integer) obj2).getClass();
                h9.bf bfVar2 = (h9.bf) ((h9.m) obj);
                bfVar2.CD(-1024527462);
                j93.b3 b3Var4 = j93.b4.B;
                j93.x xVarB = j93.b4.B(bfVar2);
                boolean zBooleanValue = ((Boolean) bfVar2.Q(e52.gk.H)).booleanValue();
                long jBK = zBooleanValue ? xVarB.B.BK() : xVarB.D3;
                k3.b1 b1Var2 = new k3.b1(jBK);
                if (zBooleanValue) {
                    j93.b4.B.getClass();
                    lVar = j93.b3.N;
                } else {
                    j93.b4.B.getClass();
                    lVar = j93.b3.K;
                }
                k3.b1 b1Var3 = new k3.b1(xVarB.D1 ? xVarB.DJ : xVarB.DH);
                h96.b bVar = new h96.b(b1Var2, jBK, lVar, b1Var3, b1Var3);
                bfVar2.Z(false);
                return bVar;
            case 14:
                ((Integer) obj).getClass();
                ((Boolean) obj2).getClass();
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return d3.h.B5();
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Boolean.valueOf(((List) ((p69.b) obj2).invoke()).size() > 1);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((Float) obj).getClass();
                ((Float) obj2).getClass();
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                e6.b8 b8Var = (e6.b8) obj2;
                return p52.v.T(Integer.valueOf(((h9.cf) b8Var.G.C).N()), Integer.valueOf(((h9.cf) b8Var.G.D).N()));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar7, e4.q.B6(e4.dn.H(sVar, 1.0f), 24.0f), e4.z.D(j6.c.CK, false));
                    j93.b3 b3Var5 = j93.b4.B;
                    h02.m.B(null, h02.s.CN, j93.b4.B(mVar7).B.BQ(), false, false, mVar7, 48, 25);
                    ((h9.bf) mVar7).Z(true);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                e00.h4 h4Var = e00.h4.CG;
                ((Integer) obj).getClass();
                return d2.fn.M(h4Var.get(((e63.c0) obj2).B.B), "row:");
            case 21:
                ((Integer) obj2).intValue();
                return new e7.f(d72.pf.M(1));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                e7.b9 b9Var = (e7.b9) obj2;
                return p52.v.T(Integer.valueOf(((h9.cf) b9Var.D.B).N()), Integer.valueOf(((h9.cf) b9Var.D.D).N()));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    h02.s sVar2 = e71.j.B;
                    j93.b3 b3Var6 = j93.b4.B;
                    h02.m.B(null, sVar2, j93.b4.B(mVar8).B.BQ(), false, false, mVar8, 48, 25);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 24:
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    g98.d dVar2 = g98.d.F.C9;
                    j93.b3 b3Var7 = j93.b4.B;
                    g98.j.D(dVar2, null, null, g98.l.CH, j93.b4.B(mVar9).B.X(), mVar9, 3120, 4);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case 25:
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    g98.j.D(g98.d.F.S, null, null, null, 0L, mVar10, 48, 28);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case 26:
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    j77.fg.D(e4.dn.W(sVar, 16.0f), mVar11, 6);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
            case 27:
                h9.m mVar12 = (h9.m) obj;
                if (g51.d.J9(mVar12, ((Integer) obj2).intValue())) {
                    String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1416d5, mVar12);
                    j93.b3 b3Var8 = j93.b4.B;
                    h0.kt.C(strS3, null, j93.b4.B(mVar12).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar12).W.B.R, mVar12, 0, 0, 131066);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var;
            case 28:
                h9.m mVar13 = (h9.m) obj;
                if (g51.d.J9(mVar13, ((Integer) obj2).intValue())) {
                    g99.f.F(g98.d.F.J7, null, null, mVar13, 0, 6);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            default:
                h9.m mVar14 = (h9.m) obj;
                if (g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    g98.j.D(g98.d.F.BQ, null, null, g98.l.CH, 0L, mVar14, 3120, 20);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return b2Var;
        }
    }
}
