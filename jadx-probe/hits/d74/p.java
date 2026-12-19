package d74;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.anthropic.claude.artifact.navigation.ArtifactGallery;
import d77.f1;
import d79.cc;
import d79.cl;
import d79.cm;
import d79.cp;
import d79.d1;
import d79.db;
import d89.cw;
import d89.d0;
import d89.fx;
import d89.g2;
import d89.h9;
import d89.km;
import d89.l1;
import d89.ln;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p90.c7;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ p(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00d7  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 21;
        switch (b) {
            case 0:
                ArtifactGallery artifactGallery = ArtifactGallery.INSTANCE;
                Set setKeySet = ((l04.z) obj).B41().keySet();
                if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                    return artifactGallery;
                }
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (!p79.b5.C5((String) it.next(), "utm_", false)) {
                        return null;
                    }
                }
                return artifactGallery;
            case 1:
                return t.D((l04.z) obj, p52.v.S("artifacts"));
            case 2:
                return t.D((l04.z) obj, p52.v.T("public", "artifacts"));
            case 3:
                return t.D((l04.z) obj, p52.v.S("artifact"));
            case 4:
                return t.D((l04.z) obj, p52.v.T("code", "artifact"));
            case 5:
                return t.D((l04.z) obj, p52.v.T("code", "frame"));
            case 6:
                return new f1();
            case 7:
                return Boolean.TRUE;
            case 8:
                g16.g gVar = ((g16.w) obj).B;
                g16.b5 b5Var = g16.b5.G;
                gVar.C(g33.j.class, b5Var, 1, d1.class, new d58.m(b44));
                gVar.C(g21.q.class, b5Var, 1, cm.class, new p((byte) 12));
                gVar.B(b5Var, 1, db.class, null, new d58.m((byte) 20));
                return b2Var;
            case 9:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new d79.m((Context) b2Var2.G(Context.class, null), (g56.b9) b2Var2.G(g56.b9.class, null), (g12.j) b2Var2.G(g12.j.class, null));
            case 10:
                g16.c.J((g16.w) obj, g16.b.H, new p((byte) 13));
                return b2Var;
            case 11:
                g16.c.J((g16.w) obj, g16.b9.H, new p((byte) 14));
                return b2Var;
            case 12:
                return cm.C;
            case 13:
                g16.b3 b3Var = (g16.b3) obj;
                b3Var.B.C(g33.d.class, b3Var.C, 3, d79.m.class, new p((byte) 9));
                return b2Var;
            case 14:
                g16.b3 b3Var2 = (g16.b3) obj;
                p pVar = new p((byte) 15);
                g16.g gVar2 = b3Var2.B;
                gVar2.B(b3Var2.C, 3, d79.b3.class, null, pVar);
                gVar2.B(b3Var2.C, 3, cc.class, null, new p((byte) 16));
                gVar2.B(b3Var2.C, 3, d79.b9.class, null, new d58.m((byte) 22));
                gVar2.C(d68.bf.class, b3Var2.C, 3, d79.b2.class, new p((byte) 17));
                gVar2.C(g66.b9.class, b3Var2.C, 3, cl.class, new p((byte) 18));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b2 b2Var3 = (g16.b2) obj;
                return new d79.b3((g21.k) b2Var3.G(g21.k.class, null), new d79.n((g07.b) b2Var3.G(g07.b.class, null), (g66.bg) b2Var3.G(g66.bg.class, null)));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new cp((Context) b2Var4.G(Context.class, null), (e66.c) b2Var4.G(e66.c.class, null), (c84.c) b2Var4.G(c84.c.class, null), (g12.j) b2Var4.G(g12.j.class, null), (g12.z) b2Var4.G(g12.z.class, null), (g66.bg) b2Var4.G(g66.bg.class, null), (i11.g) b2Var4.G(i11.g.class, null), (g73.b) b2Var4.G(g73.b.class, null), (g62.c) b2Var4.G(g62.c.class, null), (c26.v) b2Var4.G(c26.v.class, g16.b1.K));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new d79.b2((d79.b9) ((g16.b2) obj).G(d79.b9.class, null));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g16.b2 b2Var5 = (g16.b2) obj;
                return new cl((Context) b2Var5.G(Context.class, null), (g66.bg) b2Var5.G(g66.bg.class, null), (d79.b3) b2Var5.G(d79.b3.class, null), (g21.k) b2Var5.G(g21.k.class, null), (g12.z) b2Var5.G(g12.z.class, null), (g12.j) b2Var5.G(g12.j.class, null), (g33.n) b2Var5.G(g33.n.class, null), (g56.c) b2Var5.G(g56.c.class, null));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.k kVar = (p51.k) obj;
                ActivityManager.AppTask appTask = (ActivityManager.AppTask) kVar.CF;
                Intent intent = ((ActivityManager.RecentTaskInfo) kVar.CG).baseIntent;
                if (intent == null) {
                    return null;
                }
                p51.k kVar2 = new p51.k(appTask, intent);
                ComponentName component = intent.getComponent();
                if (p70.q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.artifactapp.ArtifactAppActivity")) {
                    return kVar2;
                }
                return null;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.w wVar = (g16.w) obj;
                p pVar2 = new p(b44);
                g16.g gVar3 = wVar.B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar3.B(b5Var2, 1, d83.l.class, null, pVar2);
                gVar3.B(b5Var2, 1, d83.g.class, null, new p((byte) 22));
                wVar.B(new g16.v(new p((byte) 23)));
                return b2Var;
            case 21:
                return d83.k.CH;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new d83.g((g12.b) ((g16.b2) obj).G(g12.b.class, null));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((g16.w) obj).B.B(g16.b5.G, 1, d83.h.class, null, new d58.m((byte) 23));
                return b2Var;
            case 24:
                c7 c7VarC = ((d87.bc_) obj).C();
                if (c7VarC != null) {
                    z = c7VarC.F();
                }
                return Boolean.valueOf(!z);
            case 25:
                p pVar3 = new p((byte) 28);
                g16.g gVar4 = ((g16.w) obj).B;
                g16.b5 b5Var3 = g16.b5.G;
                gVar4.B(b5Var3, 1, l1.class, null, pVar3);
                gVar4.B(b5Var3, 1, ln.class, null, new d58.m((byte) 24));
                gVar4.C(g21.q.class, b5Var3, 1, fx.class, new p((byte) 29));
                return b2Var;
            case 26:
                g16.c.J((g16.w) obj, g16.b9.H, new p((byte) 27));
                return b2Var;
            case 27:
                g16.b3 b3Var3 = (g16.b3) obj;
                g16.g gVar5 = b3Var3.B;
                g16.b5 b5Var4 = b3Var3.C;
                gVar5.B(b5Var4, 2, h9.class, null, new d58.m((byte) 25));
                gVar5.B(b5Var4, 2, cw.class, null, new d58.m((byte) 26));
                gVar5.B(b5Var4, 2, km.class, null, new d58.m((byte) 27));
                gVar5.B(b5Var4, 3, d0.class, null, new d58.m((byte) 28));
                gVar5.B(b5Var4, 3, g2.class, null, new d58.m((byte) 29));
                return b2Var;
            case 28:
                SharedPreferences sharedPreferences = ((i58.d) ((i58.b) ((g16.b2) obj).G(i58.b.class, null))).B.getSharedPreferences("bell_prefs", 0);
                sharedPreferences.getClass();
                return new l1(new i58.q(sharedPreferences));
            default:
                return fx.C;
        }
    }
}
