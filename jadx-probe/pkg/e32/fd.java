package e32;

import c70.sb;
import d98.b26;
import d98.bc1;
import d98.bh9;
import d98.br3;
import d98.d03;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fd extends p70.n implements p69.g {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(Object obj, byte b) {
        super(1, obj, null, "", "03171870bff6", 0);
        this.CF = b;
        switch (b) {
            case 6:
                super(1, obj, null, "", "215cdabeb7f3", 0);
                break;
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            default:
                break;
            case 10:
                super(1, obj, null, "", "39c391a11649", 0);
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                super(1, obj, null, "", "630e131e373d", 0);
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                super(1, obj, null, "", "3486b63df5d6", 0);
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                super(1, obj, null, "", "66fec9b85718", 0);
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                super(1, obj, null, "", "3cb0a8730ce5", 0);
                break;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                super(1, obj, null, "", "ca40662c79df", 0);
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                super(1, obj, null, "", "60920c913b89", 0);
                break;
            case 21:
                super(1, obj, null, "", "4174435ea087", 0);
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                super(1, obj, null, "", "ea9fdf7157c7", 0);
                break;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                super(1, obj, null, "", "82adac15958f", 0);
                break;
            case 24:
                super(1, obj, null, "", "1d31a1cc8ba2", 0);
                break;
            case 25:
                super(1, obj, null, "", "16cf916a9ad4", 0);
                break;
            case 26:
                super(1, obj, null, "", "a1089b5d4bdf", 0);
                break;
            case 27:
                super(1, obj, null, "", "4c9316df4ae3", 0);
                break;
            case 28:
                super(1, obj, null, "", "9b8494077422", 0);
                break;
            case 29:
                super(1, obj, null, "", "5ff32f32a9ef", 0);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x017b  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        boolean z8;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 24;
        switch (b) {
            case 0:
                return ((k0) this.receiver).B04((List) obj);
            case 1:
                return ((k0) this.receiver).B04((List) obj);
            case 2:
                return (Serializable) ((e38.cm) ((c9) this.receiver).B).M.H((p58.f) obj);
            case 3:
                return ((ks) this.receiver).B1(((k32.d5) obj).B);
            case 4:
                int iIntValue = ((Number) obj).intValue();
                k0 k0Var = (k0) this.receiver;
                if (iIntValue == 0) {
                    k0Var.getClass();
                } else {
                    k0Var.RB();
                    k0Var.S5().CH(iIntValue, c70.df.APP_SHARE);
                }
                return b2Var;
            case 5:
                String str = (String) obj;
                c63.d dVar = ((ml) this.receiver).C;
                if (dVar == null || !p79.x.DV(str, (String) dVar.CH)) {
                    dVar = null;
                }
                if (dVar == null) {
                    return str;
                }
                String string = p79.x.FG(p79.x.FJ((String) dVar.CG).toString() + p79.x.CH(str, ((String) dVar.CH).length())).toString();
                return string != null ? string : str;
            case 6:
                String str2 = ((k32.bp) obj).B;
                e59.h hVar = ((e37.cc) this.receiver).B;
                return Boolean.valueOf(hVar != null ? hVar.X(str2) : false);
            case 7:
                return Integer.valueOf(((q41.n) this.receiver).read((byte[]) obj));
            case 8:
                ((e48.bg) this.receiver).D((d08.bg) obj);
                return b2Var;
            case 9:
                ((e48.bg) this.receiver).D((d08.bg) obj);
                return b2Var;
            case 10:
                String str3 = (String) obj;
                k08.bk bkVar = (k08.bk) this.receiver;
                if (str3 != null) {
                    return d08.bx.BK(bkVar.Q().B, str3);
                }
                bkVar.getClass();
                return null;
            case 11:
                ((e48.bg) this.receiver).D((d08.bg) obj);
                return b2Var;
            case 12:
                d08.bg bgVar = (d08.bg) obj;
                e48.c1 c1Var = (e48.c1) this.receiver;
                c1Var.B9.C(bgVar, true);
                ((j4.b4) c1Var.BC.R).add(new k32.fm(bgVar.K0));
                return b2Var;
            case 13:
                ((e48.bg) this.receiver).D((d08.bg) obj);
                return b2Var;
            case 14:
                e50.bl blVar = (e50.bl) this.receiver;
                blVar.getClass();
                if (((e81.bc_) obj).K8.contains(c84.ff.CJ)) {
                    z = ((Boolean) blVar.N.get()).booleanValue();
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                br3 br3Var = (br3) obj;
                d98.mm mmVar = (d98.mm) this.receiver;
                if (((br3) mmVar.W8.getValue()) == br3Var) {
                    mmVar.W8.setValue(null);
                    long jB = mmVar.K0.B() - br3Var.C;
                    p80.h hVar2 = p80.j.CG;
                    z8 = jB < p80.j.P(p80.l.W(3, p80.m.SECONDS));
                }
                return Boolean.valueOf(z8);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return ((d98.mm) this.receiver).XN(((k32.d5) obj).B);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(((e92.x) this.receiver).J.L.add(k32.b9.B(((k32.b9) obj).B)));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((e92.x) this.receiver).H(((k32.b9) obj).B);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                k32.b9 b9Var = (k32.b9) obj;
                ((e92.x) this.receiver).H.C(b9Var != null ? b9Var.B : null);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((e92.kd) this.receiver).L((d03) obj);
                return b2Var;
            case 21:
                ((bc1) this.receiver).B((f88.fm) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((bc1) this.receiver).C((f88.fm) obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                c68.m.H(((bh9) this.receiver).F, new sb(((Number) obj).intValue(), (byte) 14));
                return b2Var;
            case 24:
                c68.m.H(((bh9) this.receiver).F, new sb(((Number) obj).intValue(), (byte) 13));
                return b2Var;
            case 25:
                String str4 = ((k32.b9) obj).B;
                e92.x xVar = (e92.x) this.receiver;
                f02.b1 b1Var = xVar.J;
                if (b1Var.K.add(k32.b9.B(str4))) {
                    p90.b9.BF(b1Var.H, null, 0, new b26(d35.c.CF, b1Var, str4, b44), 3);
                }
                xVar.C(str4, true);
                return b2Var;
            case 26:
                String str5 = ((k32.b9) obj).B;
                e92.x xVar2 = (e92.x) this.receiver;
                f02.b1 b1Var2 = xVar2.J;
                if (b1Var2.K.add(k32.b9.B(str5))) {
                    p90.b9.BF(b1Var2.H, null, 0, new b26(d35.c.CG, b1Var2, str5, b44), 3);
                }
                xVar2.C(str5, false);
                return b2Var;
            case 27:
                return Boolean.valueOf(((e92.x) this.receiver).J.K.contains(k32.b9.B(((k32.b9) obj).B)));
            case 28:
                e92.kd kdVar = (e92.kd) this.receiver;
                d03 d03VarK = kdVar.K((e65.c6) obj);
                if (d03VarK != null) {
                    p90.b9.BF(kdVar.G, null, 0, new e60.d((Object) kdVar, (Object) d03VarK, (byte) 11), 3);
                }
                return b2Var;
            default:
                ((m4.dm) this.receiver).B((String) obj);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(Object obj, byte b, boolean z, byte b44) {
        super(1, obj, null, "", "fc655073c13c", 0);
        this.CF = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(Object obj, boolean z, boolean z8, byte b) {
        super(1, obj, null, "", "a89776a6cb93", 0);
        this.CF = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }
}
