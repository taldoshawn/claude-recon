package d98;

import android.content.Context;
import android.os.Build;
import com.anthropic.claude.core.telemetry.SilentException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fs implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ fs(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 5;
        byte b56 = 0;
        switch (b) {
            case 0:
                return new e89.c1(new d37.d((g16.b2) obj, (byte) 7), bd3.B);
            case 1:
                return new e98.q((e99.w) ((g16.b2) obj).G(e99.w.class, null));
            case 2:
                return new e44.t(((i58.d) ((i58.b) ((g16.b2) obj).G(i58.b.class, null))).D());
            case 3:
                return new fx(p51.j.D(new d58.n((g16.b2) obj, b44)));
            case 4:
                g16.w wVar = (g16.w) obj;
                wVar.B(e38.b3.B);
                wVar.B(e38.b3.D);
                wVar.B(cz.B);
                wVar.B(e92.h.C);
                wVar.B(cz.C);
                wVar.B(e32.k7.C);
                wVar.B(e48.m.B);
                wVar.B(e49.b.B);
                wVar.B(e54.j.B);
                wVar.B(e52.gl.B);
                wVar.B(e56.b.B);
                wVar.B(e59.c.C);
                wVar.B(e61.c.B);
                wVar.B(e04.b5.B);
                wVar.B(e65.d.C);
                wVar.B(e76.d.B);
                wVar.B(e81.bv.C);
                wVar.B(p1.C);
                wVar.B(e92.h.D);
                wVar.B(e86.x.B);
                wVar.B(e86.x.C);
                wVar.B(e89.bz.B);
                wVar.B(cz.H);
                wVar.B(f05.b.B);
                wVar.B(e22.j.C);
                wVar.B(e22.j.F);
                wVar.B(e22.j.D);
                wVar.B(f68.b.B);
                wVar.B(new g16.v(new fs((byte) 22)));
                wVar.B.F(b82.class);
                g16.c.J(wVar, g16.b9.H, new d94.c7((byte) 27));
                return b2Var;
            case 5:
                g16.b2 b2Var2 = (g16.b2) obj;
                e81.f7 f7Var = (e81.f7) b2Var2.G(e81.f7.class, null);
                f86.k kVar = (f86.k) b2Var2.G(f86.k.class, null);
                return new e50.c(f7Var.BH, new d72.kq(kVar, f86.k.class, "namesChatsSessions", "getNamesChatsSessions()Z", 0, (byte) 4), new ft(f7Var, kVar, (byte) 1), (c68.b1) b2Var2.G(c68.b1.class, null));
            case 6:
                g16.b2 b2Var3 = (g16.b2) obj;
                e81.f7 f7Var2 = (e81.f7) b2Var3.G(e81.f7.class, null);
                return new e50.b6(f7Var2.BK, new ft(f7Var2, (f86.k) b2Var3.G(f86.k.class, null), b56));
            case 7:
                return new e46.d((c88.b) ((g16.b2) obj).G(c88.b.class, null));
            case 8:
                return new fv((g21.k) ((g16.b2) obj).G(g21.k.class, null));
            case 9:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new fw((f73.h) b2Var4.G(f73.h.class, null), (i11.g) b2Var4.G(i11.g.class, null));
            case 10:
                return b84.B;
            case 11:
                return j92.h.C;
            case 12:
                return bg4.C;
            case 13:
                return cn5.C;
            case 14:
                return dd.C;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return dn.C;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return dp.C;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return e50.b3.C;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g16.b2 b2Var5 = (g16.b2) obj;
                d89.h hVar = (d89.h) b2Var5.J(d89.h.class, null);
                return hVar == null ? f04.bk.B : new f04.g((Context) b2Var5.G(Context.class, null), (d89.h9) b2Var5.G(d89.h9.class, null), (d89.ln) b2Var5.G(d89.ln.class, null), hVar, (d89.fc) b2Var5.J(d89.fc.class, null), (d89.fp) b2Var5.J(d89.fp.class, null));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                final Context context = (Context) ((g16.b2) obj).G(Context.class, null);
                g0 g0Var = g0.CF;
                final j91.b bVar = new j91.b(context);
                return new j91.g() { // from class: d98.fz
                    @Override // j91.g
                    public final List B(String str) {
                        return context.getResources().getConfiguration().getLayoutDirection() == 1 ? p52.b9.CF : bVar.B(str);
                    }
                };
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.b2 b2Var6 = (g16.b2) obj;
                return new h40.l((g21.k) b2Var6.G(g21.k.class, null), new d93.b6(0, (Context) b2Var6.G(Context.class, null), null, "", "3ce94af56038", 1, (byte) 2));
            case 21:
                g21.k kVar2 = (g21.k) ((g16.b2) obj).G(g21.k.class, null);
                Build.MODEL.getClass();
                return new h40.bs(kVar2);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.c.J((g16.w) obj, g16.b9.H, new fs((byte) 23));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.b3 b3Var = (g16.b3) obj;
                fs fsVar = new fs((byte) 18);
                g16.g gVar = b3Var.B;
                gVar.B(b3Var.C, 2, f04.bl.class, null, fsVar);
                gVar.B(b3Var.C, 3, j91.g.class, null, new fs((byte) 19));
                gVar.C(g59.bf.class, b3Var.C, 3, h40.l.class, new fs((byte) 20));
                gVar.C(g59.bf.class, b3Var.C, 3, h40.bs.class, new fs((byte) 21));
                return b2Var;
            case 24:
                SilentException.B(new SilentException("ChatScreenData: the work after a send ended failed (releasing the composer, saving or restoring its draft, moving the draft to the new chat's id, or returning a stopped message); the sends after it are still handled: ".concat(i3.b.B4((Exception) obj))), null, null, 5);
                return b2Var;
            case 25:
                SilentException.B(new SilentException(d54.ss.N("ChatScreenData: a message handed back after the composer's send threw (", i3.b.B4((Exception) obj), "); later ones still run")), null, null, 5);
                return b2Var;
            case 26:
                return d75.B9((d07) obj);
            case 27:
                return cz.BV((h3) obj);
            case 28:
                f88.k5 k5Var = (f88.k5) obj;
                if (k5Var != null) {
                    return new p51.k(new k32.d5(k5Var.C), k5Var.B);
                }
                return null;
            default:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new nq((bn1) b2Var7.G(bn1.class, null), ((b50) b2Var7.G(b50.class, null)).C());
        }
    }
}
