package i17;

import android.content.Context;
import android.os.Build;
import c62.bh;
import d47.d9;
import d98.ll;
import g16.b3;
import g16.b5;
import i13.c0;
import i13.c4;
import i13.c5;
import i20.b4;
import i20.b7;
import i20.b9;
import i20.bc_;
import i20.bj;
import i20.bm;
import i22.bf;
import i22.bl;
import p51.b2;
import p70.b8;
import q13.cm;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ t(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        g48.j jVar;
        boolean z;
        String strD;
        boolean z8;
        byte b = this.CF;
        b2 b2Var = b2.B;
        p58.f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b44 = 1;
        switch (b) {
            case 0:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new l((p) b2Var2.G(p.class, null), f89.t.T(((g37.j) b2Var2.G(g37.j.class, null)).B()));
            case 1:
                return (p) ((g16.b2) obj).G(p.class, null);
            case 2:
                return (p) ((g16.b2) obj).G(p.class, null);
            case 3:
                return new j((p) ((g16.b2) obj).G(p.class, null));
            case 4:
                if (((i58.g) obj).ordinal() == 0) {
                    i18.b.B(i18.b.F);
                }
                return b2Var;
            case 5:
                g48.f fVar2 = (g48.f) obj;
                boolean z10 = true;
                if (!f93.h.BS(fVar2) && (jVar = fVar2.JZ) != g48.j.CL && (jVar != g48.j.CN || !fVar2.KB)) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 6:
                g16.g gVar = ((g16.w) obj).B;
                b5 b5Var = b5.G;
                gVar.B(b5Var, 2, b7.class, null, new h82.c((byte) 29));
                g16.c.B(gVar.B(b5Var, 1, b4.class, null, new t((byte) 7)), b8.B(i20.c.class));
                gVar.B(b5Var, 1, bm.class, null, new t((byte) 8));
                gVar.B(b5Var, 1, i20.t.class, null, new t((byte) 9));
                gVar.B(b5Var, 2, bc_.class, null, new b9(objArr == true ? 1 : 0));
                return b2Var;
            case 7:
                g16.b2 b2Var3 = (g16.b2) obj;
                return new b4((Context) b2Var3.G(Context.class, null), (i59.d) b2Var3.G(i59.d.class, null), (b7) b2Var3.G(b7.class, null), (g12.j) b2Var3.G(g12.j.class, null), (g62.c) b2Var3.G(g62.c.class, null));
            case 8:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new bm((i20.c) b2Var4.G(i20.c.class, null), (i59.d) b2Var4.G(i59.d.class, null), (bj) b2Var4.G(bj.class, null), (c4) b2Var4.G(c4.class, null));
            case 9:
                return (bm) ((g16.b2) obj).G(bm.class, null);
            case 10:
                ((i21.k) obj).close();
                return b2Var;
            case 11:
                g16.b2 b2Var5 = (g16.b2) obj;
                return f89.p.N(b2Var5, (i21.k) b2Var5.G(i21.k.class, null));
            case 12:
                return (i21.k) ((g16.b2) obj).G(i21.k.class, null);
            case 13:
                return (i21.k) ((g16.b2) obj).G(i21.k.class, null);
            case 14:
                g16.b2 b2Var6 = (g16.b2) obj;
                i13.c cVar = (i13.c) ((g16.b4) b2Var6).L.J().G(i13.c.class, null);
                return new i13.c(cVar.B, cVar.C, cVar.D, cVar.F, cVar.G, cVar.H, cVar.J, cVar.K, cVar.L, cVar.M, new h25.q(1, (i21.k) b2Var6.G(i21.k.class, null), null, "", "37bf42076518", 0, (byte) 27));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.g gVar2 = ((g16.w) obj).B;
                t tVar = new t((byte) 22);
                b5 b5Var2 = b5.G;
                gVar2.C(g21.q.class, b5Var2, 1, i21.l.class, tVar);
                if (Build.VERSION.SDK_INT >= 31) {
                    gVar2.B(b5Var2, 1, i21.w.class, null, new t((byte) 23));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var7 = (g16.b2) obj;
                bh bhVar = new bh(p51.j.D(new h80.c4(b2Var7, (byte) 15)), ((g12.j) b2Var7.G(g12.j.class, null)).D(), fVar, (byte) 12);
                i13.c cVar2 = (i13.c) b2Var7.G(i13.c.class, null);
                bf bfVar = (bf) b2Var7.G(bf.class, null);
                g15.d dVar = ((i21.w) b2Var7.G(i21.w.class, null)).B;
                g16.v vVar = i21.x.B;
                c5 c5Var = new c5(p51.j.D(new h80.c4(b2Var7, (byte) 14)), b44);
                p96.f fVarBH = p90.b9.BH((g12.b) b2Var7.G(g12.b.class, null), ((g12.j) b2Var7.G(g12.j.class, null)).C().FJ(1, null));
                p90.b9.M(fVarBH, null, 0, new g63.d((Object) bhVar, (Object) c5Var, (Object) dVar, (p58.f) (objArr2 == true ? 1 : 0), (byte) 13), 3);
                return i13.c.B(cVar2, new c0(new c0(bfVar, new ll((Object) c5Var, (Object) fVarBH, (Object) dVar, (byte) 4), b44), new g12.s((p) ((c) b2Var7.G(c.class, null))), (byte) 3), null, null, false, null, 254);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g16.c.J((g16.w) obj, g16.t.H, new t((byte) 24));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return ((i21.w) ((g16.b2) obj).G(i21.w.class, null)).B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new d9(p93.v.B2(((g29.d) ((g16.b2) obj).G(g29.d.class, null)).CP, 1), (byte) 8);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.v vVar2 = i21.x.B;
                return new c5(p51.j.D(new h80.c4((g16.b2) obj, (byte) 14)), b44);
            case 21:
                g16.b2 b2Var8 = (g16.b2) obj;
                return new ll((i14.f) b2Var8.G(i14.f.class, null), b2Var8);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return i21.l.C;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new i21.w(new g15.d());
            case 24:
                b3 b3Var = (b3) obj;
                b3Var.B.B(b3Var.C, 3, i22.k.class, null, new t((byte) 16));
                return b2Var;
            case 25:
                cm cmVar = i22.k.J;
                return b2Var;
            case 26:
                return (bl) obj;
            case 27:
                return Boolean.TRUE;
            case 28:
                bl blVar = (bl) obj;
                int iT = blVar.T();
                if (200 <= iT && iT < 300 && (strD = blVar.D("Content-Type")) != null) {
                    z = p79.b5.BX(p79.x.FG(p79.x.F2(strD, ';', strD)).toString(), "text/event-stream");
                }
                return Boolean.valueOf(z);
            default:
                int iT2 = ((bl) obj).T();
                if (200 <= iT2) {
                    z8 = iT2 < 300;
                }
                return Boolean.valueOf(z8);
        }
    }

    public /* synthetic */ t(Object obj, byte b) {
        this.CF = b;
    }
}
