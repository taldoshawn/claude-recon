package d71;

import f36.bb8;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ List CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ x(List list, int i, byte b) {
        this.CF = b;
        this.CG = list;
        this.CH = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        List list = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                z.C(list, mVar, h9.j.C2(i | 1));
                break;
            case 1:
                num.getClass();
                m9.G(list, mVar, h9.j.C2(i | 1));
                break;
            case 2:
                num.getClass();
                e33.r.F(list, mVar, h9.j.C2(i | 1));
                break;
            case 3:
                num.getClass();
                e33.r.B(list, mVar, h9.j.C2(i | 1));
                break;
            case 4:
                num.intValue();
                bb8.D(list, mVar, h9.j.C2(i | 1));
                break;
            case 5:
                num.getClass();
                bb8.G(list, mVar, h9.j.C2(i | 1));
                break;
            case 6:
                num.intValue();
                f44.lv.B9(list, mVar, h9.j.C2(i | 1));
                break;
            case 7:
                num.intValue();
                f44.lv.BM(list, mVar, h9.j.C2(i | 1));
                break;
            case 8:
                num.intValue();
                h03.bw.D(list, mVar, h9.j.C2(i | 1));
                break;
            case 9:
                num.intValue();
                h14.dv.B3(list, mVar, h9.j.C2(i | 1));
                break;
            case 10:
                num.getClass();
                i93.h.M(list, mVar, h9.j.C2(i | 1));
                break;
            case 11:
                num.getClass();
                i93.h.M(list, mVar, h9.j.C2(i | 1));
                break;
            case 12:
                num.intValue();
                j49.cv.BD(list, mVar, h9.j.C2(i | 1));
                break;
            case 13:
                num.intValue();
                j49.cv.BD(list, mVar, h9.j.C2(i | 1));
                break;
            case 14:
                num.intValue();
                j62.b4.C(list, mVar, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                num.intValue();
                j84.pn.B(list, mVar, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                num.getClass();
                j77.ck.L(list, mVar, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                num.intValue();
                j77.b0.M(list, mVar, h9.j.C2(i | 1));
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                num.intValue();
                j78.bx.S(list, mVar, h9.j.C2(i | 1));
                break;
            default:
                num.intValue();
                j77.ck.BJ(list, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
