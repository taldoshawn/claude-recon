package d71;

import android.content.Context;
import com.anthropic.claude.settings.SettingsAppScreen;
import f16.tb;
import f33.bg4;
import j84.c05;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dm implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.g CG;

    public /* synthetic */ dm(p69.g gVar, byte b) {
        this.CF = b;
        this.CG = gVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        int i;
        byte b = this.CF;
        p69.g gVar = this.CG;
        switch (b) {
            case 0:
                gVar.invoke(new d64.bh(((d64.cf) obj).B, ((d64.b) obj2).JX));
                return p51.b2.B;
            case 1:
                ((Integer) obj).intValue();
                return gVar.invoke(obj2);
            case 2:
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    h9.bf bfVar = (h9.bf) mVar;
                    g86.w.C(g35.f.S(((k34.b) bfVar.Q(k34.c.C)).CF, bfVar), null, false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(gVar), new d43.g(gVar, (byte) 26)), bfVar, 221184, 0, 8142);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 3:
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f0, mVar2), null, false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar), new d43.g(gVar, (byte) 27)), bfVar2, 221184, 0, 8142);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 4:
                i35.f fVar = (i35.f) obj;
                int iOrdinal = ((i35.d) obj2).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    gVar.invoke(Boolean.TRUE);
                } else if (iOrdinal != 3) {
                    fVar.B();
                    gVar.invoke(Boolean.FALSE);
                } else {
                    gVar.invoke(Boolean.FALSE);
                }
                return p51.b2.B;
            case 5:
                Boolean bool = (Boolean) gVar.invoke((l55.c) obj);
                bool.getClass();
                return bool;
            case 6:
                ((Integer) obj2).intValue();
                return (e7.f) gVar.invoke((e7.b3) obj);
            case 7:
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    g86.cl.F(e4.dn.H(j6.s.CF, 1.0f), 0.0f, false, false, null, 0, 0.0f, false, null, i9.k.G(-162674660, new dm(gVar, (byte) 8), mVar3), mVar3, 6, 6, 1022);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return p51.b2.B;
            case 8:
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    for (p51.k kVar : p52.v.T(new p51.k(f88.n6.CF, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1422ac)), new p51.k(f88.n6.CG, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1422ad)), new p51.k(f88.n6.CH, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1422ae)))) {
                        f88.n6 n6Var = (f88.n6) kVar.CF;
                        h9.bf bfVar3 = (h9.bf) mVar4;
                        g86.w.C(g35.f.S(((g35.h) kVar.CG).B, mVar4), null, false, null, g86.bp.CH, g86.b0.H, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar3, bfVar3.L(gVar) | bfVar3.J(n6Var.ordinal()), new e85.n(gVar, n6Var, (byte) 1)), bfVar3, 221184, 0, 8142);
                    }
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 9:
                ((Integer) obj2).getClass();
                h9.bf bfVar4 = (h9.bf) ((h9.m) obj);
                bfVar4.CD(-1698351178);
                String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14069a, bfVar4);
                g98.c cVar = g98.d.F;
                List listT = p52.v.T(new h03.bg(strS, cVar.G0, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar4, bfVar4.L(gVar), new tb(gVar, (byte) 10)), 4194300), new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140698, bfVar4), cVar.DX, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar4, bfVar4.L(gVar), new tb(gVar, (byte) 11)), 4194300));
                bfVar4.Z(false);
                return listT;
            case 10:
                f33.rd rdVar = (f33.rd) obj;
                if (((f27.q) obj2).ordinal() != 0) {
                    int iOrdinal2 = rdVar.ordinal();
                    i = R.string._0_resource_name_obfuscated_res_0x7f14069e;
                    if (iOrdinal2 != 0) {
                        i = R.string._0_resource_name_obfuscated_res_0x7f14069b;
                    }
                } else {
                    int iOrdinal3 = rdVar.ordinal();
                    i = R.string._0_resource_name_obfuscated_res_0x7f14069d;
                    if (iOrdinal3 != 0) {
                        i = R.string._0_resource_name_obfuscated_res_0x7f14069c;
                    }
                }
                gVar.invoke(new g35.h(i));
                return p51.b2.B;
            case 11:
                gVar.invoke((bg4) obj);
                return p51.b2.B;
            case 12:
                Float f = (Float) obj;
                f.getClass();
                ((Float) obj2).getClass();
                gVar.invoke(f);
                return p51.b2.B;
            case 13:
                String str = (String) obj;
                if (str != null) {
                    gVar.invoke(str);
                }
                return p51.b2.B;
            case 14:
                ((Integer) obj).getClass();
                return gVar.invoke(obj2);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return ((h85.d6) obj).D((h85.l) gVar.invoke((h85.l) obj2));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    Context contextB = i62.bl.B(mVar5);
                    h9.bf bfVar5 = (h9.bf) mVar5;
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1419e6, mVar5), null, false, null, null, g86.b6.H, null, null, null, 0, null, null, null, (p69.b) g51.r.C(bfVar5, bfVar5.L(gVar) | bfVar5.N(contextB), new i70.d1(gVar, contextB, (byte) 0)), bfVar5, 196608, 0, 8158);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                gVar.invoke(new SettingsAppScreen.ConnectorDirectoryNames((d08.r) obj, (List) obj2));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                gVar.invoke(new SettingsAppScreen.ConnectorDirectoryNames((d08.r) obj, (List) obj2));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((Float) obj).floatValue();
                Float f22 = (Float) obj2;
                f22.floatValue();
                Boolean bool2 = (Boolean) gVar.invoke(f22);
                bool2.booleanValue();
                return bool2;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                gVar.invoke(new j82.d7((d09.fr) obj, (String) obj2, (byte) 29));
                return p51.b2.B;
            case 21:
                d08.c6 c6Var = (d08.c6) obj;
                int iOrdinal4 = ((k19.m) obj2).ordinal();
                if (iOrdinal4 == 0 || iOrdinal4 == 1) {
                    i9.d dVar = j77.fg.F;
                    if (dVar != null) {
                        return dVar;
                    }
                    i9.d dVar2 = new i9.d(-1034193347, new k07.r((byte) 15), false);
                    j77.fg.F = dVar2;
                    return dVar2;
                }
                if (iOrdinal4 == 2) {
                    int iIntValue = ((Number) gVar.invoke(c6Var)).intValue();
                    if (iIntValue > 0) {
                        return new i9.d(-266867590, new c05(iIntValue, (byte) 10), true);
                    }
                } else if (iOrdinal4 == 3) {
                    i9.d dVar3 = j77.fg.G;
                    if (dVar3 != null) {
                        return dVar3;
                    }
                    i9.d dVar4 = new i9.d(-1783924876, new k07.r((byte) 14), false);
                    j77.fg.G = dVar4;
                    return dVar4;
                }
                return null;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((Integer) obj).getClass();
                return gVar.invoke((d08.c6) obj2);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((Integer) obj).intValue();
                return (u5.b) gVar.invoke((k88.cj) obj2);
            default:
                return new l05.p((l05.n) gVar.invoke(((l05.q) obj2).B.invoke(((l05.p) obj).JX)));
        }
    }
}
