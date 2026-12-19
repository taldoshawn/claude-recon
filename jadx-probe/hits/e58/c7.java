package e58;

import c79.dd;
import com.anthropic.claude.chat.navigation.ChatNamedAgain;
import com.anthropic.claude.chat.navigation.ChatOpenedForTyping;
import d37.db;
import d77.dt;
import d89.lk;
import d98.b50;
import d98.c02;
import d98.cn4;
import d98.g2;
import d98.gb;
import e89.kb;
import h34.fh;
import h34.fx;
import h34.k1;
import java.util.List;
import k09.p9;
import k09.pj;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c7 implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ c7(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 1;
        byte b56 = 0;
        byte b78 = 17;
        byte b88 = 20;
        byte b100 = 19;
        byte b101 = 18;
        byte b102 = 16;
        switch (b) {
            case 0:
                b9 b9Var = (b9) obj;
                d79.bs bsVar = b9Var.B;
                if (bsVar != null) {
                    bsVar.BP();
                }
                b9Var.B = null;
                return b2Var;
            case 1:
                int iK = e57.j.K((ChatOpenedForTyping) obj);
                if (iK == -1) {
                    o80.k.X();
                    return null;
                }
                if (iK == 0 || iK == 1) {
                    return c02.CF;
                }
                return iK != 2 ? c02.CH : c02.CG;
            case 2:
                return new cn4(((ChatNamedAgain) obj).CF);
            case 3:
                b50 b50Var = (b50) obj;
                return b50Var.CG != null ? b50.B(b50Var, null, null, null, false, null, false, false, false, false, false, false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, -1, -1, 4093) : b50Var;
            case 4:
                ((g16.w) obj).B.B(g16.b5.G, 1, e59.j.class, null, new e59.b(b56));
                return b2Var;
            case 5:
                g16.c.J((g16.w) obj, g16.b9.H, new c7((byte) 6));
                return b2Var;
            case 6:
                g16.b3 b3Var = (g16.b3) obj;
                g16.g gVar = b3Var.B;
                g16.b5 b5Var = b3Var.C;
                gVar.B(b5Var, 2, e59.k.class, null, new e59.b(b44));
                gVar.B(b5Var, 3, e59.h.class, null, new e59.b((byte) 2));
                return b2Var;
            case 7:
                List list = (List) obj;
                return new e6.b8((e6.z) null, ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 8:
                return new f02.c(((i58.v) ((i58.t) ((g16.b2) obj).G(i58.t.class, null))).C("chat_screen_upsells"));
            case 9:
                return new e61.b((f02.c) ((g16.b2) obj).G(f02.c.class, null));
            case 10:
                g16.c.J((g16.w) obj, g16.b9.H, new c7((byte) 11));
                return b2Var;
            case 11:
                g16.b3 b3Var2 = (g16.b3) obj;
                c7 c7Var = new c7((byte) 8);
                g16.g gVar2 = b3Var2.B;
                gVar2.B(b3Var2.C, 3, f02.c.class, null, c7Var);
                gVar2.B(b3Var2.C, 3, g2.class, null, new c7((byte) 9));
                g16.b5 b5Var2 = b3Var2.C;
                gVar2.B(b5Var2, 3, f02.f.class, null, new lk(b102));
                gVar2.B(b5Var2, 3, f02.b.class, null, new lk(b78));
                return b2Var;
            case 12:
                g16.w wVar = (g16.w) obj;
                wVar.B(e93.l.B);
                g16.c.J(wVar, g16.b9.H, new c7((byte) 13));
                return b2Var;
            case 13:
                g16.b3 b3Var3 = (g16.b3) obj;
                g16.g gVar3 = b3Var3.B;
                g16.b5 b5Var3 = b3Var3.C;
                gVar3.B(b5Var3, 2, e62.g.class, null, new lk(b101));
                gVar3.B(b5Var3, 2, e62.p.class, null, new lk(b100));
                return b2Var;
            case 14:
                g16.w wVar2 = (g16.w) obj;
                wVar2.B.F(h34.g2.class);
                g16.c.J(wVar2, g16.b9.H, new c7((byte) 15));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b3 b3Var4 = (g16.b3) obj;
                g16.g gVar4 = b3Var4.B;
                gVar4.B(b3Var4.C, 3, e64.c.class, null, new lk(b88));
                gVar4.B(b3Var4.C, 2, e64.f.class, null, new c7(b102));
                gVar4.C(g21.q.class, b3Var4.C, 3, gb.class, new c7(b78));
                gVar4.C(kb.class, b3Var4.C, 3, e64.b5.class, new c7(b101));
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new e64.f((c68.b1) b2Var2.G(c68.b1.class, null), (e64.c) b2Var2.G(e64.c.class, null), (dt) b2Var2.G(dt.class, null), (dd) b2Var2.G(dd.class, null), (d63.c) b2Var2.G(d63.c.class, null), (fh) b2Var2.G(fh.class, null), (h34.cw) b2Var2.G(h34.cw.class, null), (k1) b2Var2.G(k1.class, null), (fx) b2Var2.G(fx.class, null), b2Var2.H(h34.g2.class));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return gb.C;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new e64.b5(p51.j.D(new d50.w((g16.b2) obj, (byte) 13)));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var3 = (g16.b2) obj;
                return new e67.bm((e65.c) b2Var3.G(e65.c.class, null), (j91.g) b2Var3.J(j91.g.class, null));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new e67.j((h95.c) b2Var4.G(h95.c.class, null), (g12.j) b2Var4.G(g12.j.class, null), (e67.bm) b2Var4.G(e67.bm.class, null), false);
            case 21:
                g16.b2 b2Var5 = (g16.b2) obj;
                return new e67.s((e67.f) b2Var5.G(e67.f.class, null), (e67.j) b2Var5.G(e67.j.class, null), (e67.w) b2Var5.G(e67.w.class, null), (pj) b2Var5.G(pj.class, null), (i08.c) b2Var5.G(i08.c.class, null), (p9) b2Var5.G(p9.class, null), (e65.c) b2Var5.G(e65.c.class, null), (j04.q) b2Var5.G(j04.q.class, null), (e65.cb) b2Var5.G(e65.cb.class, null), (i46.j) b2Var5.J(i46.j.class, null), (f62.bz) b2Var5.G(f62.bz.class, null));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b2 b2Var6 = (g16.b2) obj;
                c84.c cVar = (c84.c) b2Var6.G(c84.c.class, null);
                d08.bl blVar = (d08.bl) b2Var6.G(d08.bl.class, null);
                if (b2Var6.J(c84.fh.class, null) == null) {
                    return new e66.d(cVar, blVar);
                }
                o80.k.T();
                return null;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new e66.b((e66.d) b2Var7.G(e66.d.class, null), (i22.c5) b2Var7.G(i22.c5.class, g16.b1.B0), (e68.b) b2Var7.G(e68.b.class, null), (e68.k) b2Var7.G(e68.k.class, null), (g12.j) b2Var7.G(g12.j.class, null));
            case 24:
                c7 c7Var2 = new c7((byte) 27);
                g16.g gVar5 = ((g16.w) obj).B;
                g16.b5 b5Var4 = g16.b5.G;
                gVar5.B(b5Var4, 1, e68.k.class, null, c7Var2);
                gVar5.C(g21.q.class, b5Var4, 1, e65.b.class, new c7((byte) 28));
                return b2Var;
            case 25:
                g16.c.J((g16.w) obj, g16.b9.H, new c7((byte) 26));
                return b2Var;
            case 26:
                g16.b3 b3Var5 = (g16.b3) obj;
                g16.g gVar6 = b3Var5.B;
                g16.b5 b5Var5 = b3Var5.C;
                byte b103 = 22;
                gVar6.B(b5Var5, 3, e65.c.class, null, new lk(b103));
                byte b104 = 23;
                g16.c.B(gVar6.B(b5Var5, 3, e65.cf.class, null, new lk(b104)), p70.b8.B(e65.cb.class));
                gVar6.B(b5Var5, 3, e67.w.class, null, new lk((byte) 24));
                gVar6.B(b5Var5, 3, e67.f.class, null, new lk((byte) 25));
                gVar6.B(b3Var5.C, 3, e67.bm.class, null, new c7(b100));
                gVar6.B(b3Var5.C, 3, e67.j.class, null, new c7(b88));
                byte b105 = 21;
                gVar6.B(b3Var5.C, 3, e67.s.class, null, new c7(b105));
                gVar6.B(b3Var5.C, 2, e66.d.class, null, new c7(b103));
                gVar6.B(b5Var5, 2, e68.b.class, null, new lk(b105));
                gVar6.B(b3Var5.C, 2, e66.c.class, null, new c7(b104));
                return b2Var;
            case 27:
                g16.b2 b2Var8 = (g16.b2) obj;
                return new e68.k(q41.w.CF, ((g79.c) b2Var8.G(g79.c.class, null)).C().L("sse_transcripts"), new db((byte) 7));
            case 28:
                return e65.b.C;
            default:
                return Boolean.FALSE;
        }
    }
}
