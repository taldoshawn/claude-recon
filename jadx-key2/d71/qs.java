package d71;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qs implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ qs(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = 0;
        switch (b) {
            case 0:
                qt.F((k3.l) obj, qt.C(4, 0.56f, 0.0f, 0.0f, 0.0f, 28));
                return b2Var;
            case 1:
                k3.l lVar = (k3.l) obj;
                k2.f fVarP = i3.b.P((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.36f)) & 4294967295L), 0.75f);
                float f = fVarP.B;
                float f22 = fVarP.C;
                float f59 = fVarP.D;
                float f83 = fVarP.F;
                RectF rectF = lVar.C;
                if (rectF == null) {
                    rectF = new RectF();
                    lVar.C = rectF;
                }
                rectF.set(f, f22, f59, f83);
                Path path = lVar.B;
                RectF rectF2 = lVar.C;
                rectF2.getClass();
                path.arcTo(rectF2, 180.0f, 180.0f, true);
                lVar.H();
                return b2Var;
            case 2:
                k3.l.B((k3.l) obj, i3.b.P(0L, 0.61f));
                return b2Var;
            case 3:
                k3.l.B((k3.l) obj, i3.b.P(0L, 0.72f));
                return b2Var;
            case 4:
                qt.D((k3.l) obj, qt.C(8, 0.89f, 0.3f, 0.0f, 0.0f, 24));
                return b2Var;
            case 5:
                k3.l lVar2 = (k3.l) obj;
                ArrayList arrayListC = qt.C(4, 0.4f, 0.0f, 0.0f, 0.0f, 28);
                int size = arrayListC.size();
                while (i < size) {
                    Object obj2 = arrayListC.get(i);
                    i++;
                    k3.l.B(lVar2, i3.b.P(((k2.d) obj2).B, 0.32f));
                }
                return b2Var;
            case 6:
                qt.D((k3.l) obj, qt.C(4, 0.71f, 0.0f, 0.7853982f, 0.0f, 20));
                return b2Var;
            case 7:
                qt.D((k3.l) obj, qt.C(3, 0.82f, 0.0f, 0.0f, 0.18f, 12));
                return b2Var;
            case 8:
                return ((m1.bh) obj).D();
            case 9:
                return ((m1.bh) obj).D();
            case 10:
                return ((m1.bh) obj).D();
            case 11:
                return Boolean.FALSE;
            case 12:
                ((k1.t) obj).M(new qs((byte) 13));
                return b2Var;
            case 13:
                ((k1.b) obj).C = true;
                return b2Var;
            case 14:
                float f100 = d72.bv.B;
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((Long) obj).getClass();
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return ((d72.d5) obj).JX;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.valueOf(((d72.d5) obj).JZ == null);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                String str = ((d72.d5) obj).JZ;
                if (str == null) {
                    return null;
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((Long) obj).getClass();
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                int iOrdinal = ((c79.c2) obj).ordinal();
                if (iOrdinal == 0) {
                    return g98.d.F.B3;
                }
                if (iOrdinal != 1) {
                    return iOrdinal != 2 ? g98.d.F.L1 : g98.d.F.KZ;
                }
                return g98.d.F.HM;
            case 21:
                d72.m1 m1Var = (d72.m1) obj;
                if (p70.q.H(m1Var, d72.lx.CH)) {
                    return g98.d.F.B3;
                }
                if (m1Var instanceof d72.lz) {
                    return ((d72.lz) m1Var).D;
                }
                if (p70.q.H(m1Var, d72.m0.CH)) {
                    return g98.d.F.DX;
                }
                o80.k.X();
                return null;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                e7.b bVar = d72.g0.B;
                return Boolean.FALSE;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                break;
            case 24:
                break;
            case 25:
                return new e7.f(d72.pf.M(e7.b3.D));
            case 26:
                e7.b bVar2 = d72.g0.B;
                return d72.nz.CK;
            case 27:
                return new e7.f(d72.pf.M(e7.b3.D));
            case 28:
                return new e7.f(d72.pf.M(e7.b3.D));
            default:
                return d72.nh.BJ((d23.h) obj);
        }
        e7.b bVar3 = d72.g0.B;
        return null;
    }
}
