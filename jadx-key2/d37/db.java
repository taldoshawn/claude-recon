package d37;

import com.anthropic.claude.app.main.loggedout.LoggedOutAppDestination;
import java.util.ArrayList;
import k09.pg;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db implements p69.b {
    public final /* synthetic */ byte CF;

    public /* synthetic */ db(byte b) {
        this.CF = b;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = 1;
        switch (this.CF) {
            case 0:
                d38.t.C.getClass();
                return d38.t.M();
            case 1:
                f93.h.B = true;
                return p51.b2.B;
            case 2:
                return null;
            case 3:
                return new d2.w((byte) 5);
            case 4:
                return p51.b2.B;
            case 5:
                return p51.b2.B;
            case 6:
                g59.bd bdVar = g59.bd.K;
                p93.cl clVarC = p93.v.C(0, 1, 2, 1);
                bdVar.B(new b66.f((Object) clVarC, (byte) 10));
                return clVarC;
            case 7:
                return Boolean.FALSE;
            case 8:
                return p51.b2.B;
            case 9:
                q.C.getClass();
                return q.BT();
            case 10:
                i00.c4.C();
                return p51.b2.B;
            case 11:
            case 12:
                return null;
            case 13:
                k84.gp gpVarB = k84.hp.B();
                return k84.hp.D(gpVarB != null ? gpVarB.C : null);
            case 14:
                return h9.j.BH(Boolean.FALSE);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new c72.c3((byte) 22);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new c72.c3((byte) 23);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return p52.b2.CZ(p52.b2.CZ(p52.v.T(c78.r.C, c80.b.C, i13.bs.C), p52.v.S(i17.f.C)), p52.b2.CZ(p52.v.S(f47.j.D), p52.v.S(h75.fx.B4)));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return p52.b2.CZ(p52.b2.CZ(p52.b2.CZ(p52.v.T(c78.r.D, d38.c1.C, c80.b.D, c81.d.B, c95.c.B, g20.g.B, g23.p.G, i13.bs.D, d15.h.B, g69.h.B, d17.c.C, g56.r.D, g66.b3.C), p52.v.S(k84.gn.C)), p52.b2.CZ(p52.v.S(d47.b7.C), p52.v.T(f47.j.F, i02.fg.D, i68.h.C))), h25.c.B);
            case 21:
                ArrayList arrayListCZ = p52.b2.CZ(p52.b2.D0(p52.b2.D0(p52.b2.D0(p52.b2.D0(p52.b2.CZ(p52.v.T(c78.r.F, c68.m.C, d38.c1.D, c80.b.F, c81.d.C, c84.g.B, c95.c.C, d00.bb.B, g20.g.C, d01.g.B, g25.b2.C, g23.p.H, i09.g.B, i13.bs.F, i36.bj.D, d17.c.D, i71.j.C, g53.t.C, g66.b3.D), p52.v.T(i58.k.D, k84.gn.D)), e78.c.C), e78.c.B), i94.d.D), i94.d.B), p52.b2.CZ(p52.b2.CZ(p52.v.T(d61.d.B, d62.bb.B, d72.gw.B, d70.bd.G, d70.bd.D, d70.bd.F, d70.bd.H, f62.c3.B, f62.c3.C, d89.fz.C, d89.fz.G, d89.fz.H, i62.bl.B, d98.cz.F, e30.q.B, e64.d.B, f03.f.B, f09.cc.L, f11.v.B, f34.b6.H, f41.h0.B, f40.b5.B, f15.gt.F, f14.b8.B, f34.b6.F, f39.b1.B, f42.b.C, f47.j.G, k40.bh.C, f49.m.C, f53.bj.B, h48.c1.B, i50.dn.B, k23.g.B, k87.cw.B, e53.g.B, h29.b9.B, h32.n.B, h42.c.B, h42.c.C), p52.v.T(c64.b.C, d47.b7.D, d59.k.C, d97.c.B, e59.c.C, f86.m.B, h53.d.C, i01.h.B, h80.ch.Q, i33.v.B, d51.bn.B, j63.ch.C)), p52.v.T(g76.d.B, i63.ck.B, h95.z.D, i02.fg.F, i08.f.B, c93.c.B, c96.h.B, d30.p.B, i45.b.B, i72.c.B, e75.w.B, i68.h.D, i68.h.B, j04.j.B, j20.bn.C, j24.s.C, j73.bt.C, j77.f0.B, j25.dp.B, k73.dw.B, pg.B, k12.z.B)));
                g16.v vVar = h25.t.B;
                p53.d dVarP = p52.v.P();
                dVarP.add(h25.t.B);
                dVarP.addAll(h25.t.C);
                return p52.b2.CZ(arrayListCZ, p52.v.J(dVarP));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.v vVar2 = h25.t.B;
                return p52.b2.CZ(p52.v.S(d92.p.B), p52.v.T(h89.c.C, new g16.v(new h89.b(new h25.b((byte) 21), b))));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return p52.t.C0(new g16.v[]{h80.bt.D, i21.x.C});
            case 24:
                return p52.t.C0(new g16.v[]{h80.bt.F, i21.x.D});
            case 25:
                return h9.j.BH(Boolean.FALSE);
            case 26:
                return Boolean.FALSE;
            case 27:
                return p52.v.S(LoggedOutAppDestination.LoginApp.INSTANCE);
            case 28:
                h9.b7 b7Var = d5.c7.B;
                return d5.bg.CF;
            default:
                return new d5.cw();
        }
    }
}
