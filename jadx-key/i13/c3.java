package i13;

import android.content.Context;
import android.os.Build;
import d37.db;
import d47.dj;
import d54.ss;
import e4.f7;
import i02.gv;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c3 implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ c3(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = 3;
        byte b44 = 12;
        byte b56 = 7;
        byte b78 = 11;
        byte b88 = 0;
        byte b100 = 1;
        byte b101 = 2;
        byte b102 = 6;
        switch (this.CF) {
            case 0:
                g16.b2 b2Var = (g16.b2) obj;
                return new w(((d57.b3) b2Var.G(d57.b3.class, null)).B, String.valueOf(Build.VERSION.SDK_INT), ((k32.c8) b2Var.G(k32.c8.class, null)).B, g14.j.D((Context) b2Var.G(Context.class, null)));
            case 1:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new cj((c68.b1) b2Var2.G(c68.b1.class, null), (g62.c) b2Var2.G(g62.c.class, null), p51.j.D(new h80.c4(b2Var2, b78)), new c2((i20.bm) b2Var2.G(i20.bm.class, null), (byte) 0), new h81.b1((i20.bj) b2Var2.G(i20.bj.class, null), (byte) 13), new i01.g(((g12.j) b2Var2.G(g12.j.class, null)).C(), b2Var2, (byte) 7));
            case 2:
                g16.b2 b2Var3 = (g16.b2) obj;
                return new bc_((c72.ck) b2Var3.G(c72.ck.class, null), new gv(b2Var3, (byte) 3));
            case 3:
                return new i20.bj(new c5(p51.j.D(new h80.c4((g16.b2) obj, b44)), (byte) 0));
            case 4:
                return new c4((g16.b2) obj);
            case 5:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new i31.j((c68.b1) b2Var4.G(c68.b1.class, null), (g62.c) b2Var4.G(g62.c.class, null), (g12.j) b2Var4.G(g12.j.class, null), (g12.b) b2Var4.G(g12.b.class, null), (i20.bj) b2Var4.G(i20.bj.class, null));
            case 6:
                g16.b2 b2Var5 = (g16.b2) obj;
                Context context = (Context) b2Var5.G(Context.class, null);
                q32.g gVar = q32.g.B;
                Object obj2 = q32.g.B;
                q32.f fVar = obj2 != null ? (q32.f) obj2 : null;
                if ((fVar != null ? fVar.B() : null) == null) {
                    Context applicationContext = context.getApplicationContext();
                    Object obj3 = q32.g.B;
                    q32.f fVar2 = obj3 != null ? (q32.f) obj3 : null;
                    if (fVar2 != null) {
                        fVar2.C(applicationContext);
                    }
                }
                return new c1(p52.v.S((cr) b2Var5.G(cr.class, null)));
            case 7:
                g16.b2 b2Var6 = (g16.b2) obj;
                return !((g37.j) b2Var6.G(g37.j.class, null)).equals(g37.f.H) ? new c6() : new b3(p51.j.D(new gv(b2Var6, (byte) 6)), p51.j.D(new gv(b2Var6, (byte) 2)), new f81.b4(p51.j.D(new gv(b2Var6, (byte) 4)), p51.j.D(new gv(b2Var6, (byte) 5)), (byte) 1), p90.b9.K(((g12.j) b2Var6.G(g12.j.class, null)).C()), new i04.b((g62.c) b2Var6.G(g62.c.class, null), (byte) 6));
            case 8:
                return Boolean.FALSE;
            case 9:
                g16.w wVar = (g16.w) obj;
                wVar.B(c8.D);
                g16.c.J(wVar, g16.b.H, new c3(b44));
                return p51.b2.B;
            case 10:
                g16.c.J((g16.w) obj, g16.b9.H, new c3(b78));
                return p51.b2.B;
            case 11:
                g16.b3 b3Var = (g16.b3) obj;
                b3Var.B.B(b3Var.C, 3, i22.c5.class, null, new c3((byte) 23));
                return p51.b2.B;
            case 12:
                g16.b3 b3Var2 = (g16.b3) obj;
                c3 c3Var = new c3((byte) 24);
                g16.g gVar2 = b3Var2.B;
                gVar2.B(b3Var2.C, 3, OkHttpClient.class, null, c3Var);
                gVar2.B(b3Var2.C, 3, cf.class, null, new c3((byte) 28));
                gVar2.B(b3Var2.C, 3, g37.r.class, null, new c3((byte) 29));
                gVar2.B(b3Var2.C, 3, i17.m.class, null, new cx(b88));
                gVar2.B(b3Var2.C, 3, i23.b2.class, null, new cx(b100));
                gVar2.B(b3Var2.C, 3, q20.k.class, null, new cx(b101));
                gVar2.B(b3Var2.C, 3, i22.b6.class, null, new cx(b));
                gVar2.B(b3Var2.C, 3, bl.class, null, new cx((byte) 4));
                gVar2.B(b3Var2.C, 2, q39.b.class, null, new cx((byte) 5));
                gVar2.B(b3Var2.C, 3, i22.bf.class, j.B, new cx(b102));
                gVar2.B(b3Var2.C, 3, i23.l.class, null, new c3((byte) 25));
                gVar2.B(b3Var2.C, 3, i22.bf.class, g16.b1.D, new c3((byte) 26));
                gVar2.B(b3Var2.C, 3, OkHttpClient.class, g16.b1.F, new c3((byte) 27));
                return p51.b2.B;
            case 13:
                return new cz((g16.b2) obj);
            case 14:
                List listH = ((g16.b2) obj).H(bp.class);
                ArrayList arrayList = new ArrayList();
                Iterator it = listH.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                new LinkedHashSet();
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw j7.b.Q(it2);
                }
                return new b2();
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new cc(new gv(b2Var7, (byte) 9), new f7(p51.j.D(new gv(b2Var7, (byte) 8)), (byte) 22));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return (cc) ((g16.b2) obj).G(cc.class, null);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g16.b2 b2Var8 = (g16.b2) obj;
                List listH2 = b2Var8.H(bp.class);
                c1 c1Var = (c1) b2Var8.G(c1.class, null);
                int i = s.D;
                q20.bn bnVar = new q20.bn();
                q20.b0 b0Var = new q20.b0();
                synchronized (b0Var) {
                    b0Var.C = (byte) 32;
                }
                q20.b0.F(b0Var, null, null, null, 7);
                b0Var.G(128);
                bnVar.B = b0Var;
                bnVar.B3 = q21.l.D(s.B);
                bnVar.B5 = q21.l.D(s.C);
                bnVar.G(g37.p.B);
                bnVar.D(new g37.q());
                bm bmVar = new bm(ProxySelector.getDefault());
                if (!bmVar.equals(bnVar.Q)) {
                    bnVar.B9 = null;
                }
                bnVar.Q = bmVar;
                bnVar.L = false;
                cc ccVar = (cc) b2Var8.G(cc.class, null);
                if (!ccVar.equals(bnVar.Z)) {
                    bnVar.B9 = null;
                }
                bnVar.Z = ccVar;
                Iterator it3 = c1Var.B.iterator();
                while (it3.hasNext()) {
                    bnVar.B((q20.bh) it3.next());
                }
                bnVar.D.add(new p(bs.C(b2Var8, new h93.br((byte) 15)), true));
                Iterator it4 = listH2.iterator();
                while (it4.hasNext()) {
                    bnVar.B((bp) it4.next());
                }
                List listH3 = b2Var8.H(b0.class);
                if (listH3.size() > 1) {
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(listH3, 10));
                    Iterator it5 = listH3.iterator();
                    if (it5.hasNext()) {
                        throw j7.b.Q(it5);
                    }
                    p99.d.N(arrayList2, "More than one ConnectionPlugin is contributed, and one would silently replace the others: ");
                    return null;
                }
                if (!listH3.isEmpty()) {
                    p99.d.L(ss.N("A ConnectionPlugin is contributed (", p70.b8.B(p52.b2.D7(listH3).getClass()).D(), ") in a minified build that is no test harness's"));
                    return null;
                }
                Iterator it6 = listH3.iterator();
                if (it6.hasNext()) {
                    throw j7.b.Q(it6);
                }
                List listH4 = b2Var8.H(i23.b4.class);
                if (!listH4.isEmpty()) {
                    bnVar.D.add(0, new i23.b5(1, listH4));
                    bnVar.F.add(new i23.b5(2, listH4));
                }
                Iterator it7 = b2Var8.H(b1.class).iterator();
                while (it7.hasNext()) {
                    if (it7.next() != null) {
                        o80.k.T();
                        return null;
                    }
                    bnVar.F.add(null);
                }
                bnVar.F.add(d3.B);
                return new OkHttpClient(bnVar);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                OkHttpClient okHttpClient = (OkHttpClient) ((g16.b2) obj).G(OkHttpClient.class, g16.b1.B);
                q20.bn bnVarC = okHttpClient.C();
                i3.b.C5(bnVarC);
                List list = okHttpClient.C;
                ArrayList arrayList3 = new ArrayList();
                Iterator it8 = list.iterator();
                while (it8.hasNext()) {
                    it8.next();
                }
                int size = arrayList3.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj4 = arrayList3.get(i24);
                    i24++;
                    bnVarC.B((q20.bh) obj4);
                }
                List list2 = okHttpClient.D;
                ArrayList arrayList4 = new ArrayList();
                Iterator it9 = list2.iterator();
                while (it9.hasNext()) {
                    it9.next();
                }
                int size2 = arrayList4.size();
                int i39 = 0;
                while (i39 < size2) {
                    Object obj5 = arrayList4.get(i39);
                    i39++;
                    bnVarC.F.add((q20.bh) obj5);
                }
                String property = System.getProperty("http.agent");
                String string = null;
                if (property != null) {
                    StringBuilder sb = new StringBuilder(property.length());
                    int iCharCount = 0;
                    while (iCharCount < property.length()) {
                        int iCodePointAt = property.codePointAt(iCharCount);
                        char c = '?';
                        if (32 <= iCodePointAt && iCodePointAt < 127) {
                            c = (char) iCodePointAt;
                        }
                        sb.append(c);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                    string = sb.toString();
                }
                if (string != null) {
                    bnVarC.B(new cv(string, (byte) 0));
                }
                bnVarC.N = q20.z.JT;
                bnVarC.L = false;
                TimeZone timeZone = q21.l.B;
                bnVarC.G = new p99.d();
                return new OkHttpClient(bnVarC);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new c0((OkHttpClient) ((g16.b2) obj).G(OkHttpClient.class, g16.b1.G));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return new i23.k((OkHttpClient) ((g16.b2) obj).G(OkHttpClient.class, g16.b1.G));
            case 21:
                g16.b2 b2Var9 = (g16.b2) obj;
                return bs.F(b2Var9, (OkHttpClient) b2Var9.G(OkHttpClient.class, g16.b1.B), true);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b3 b3Var3 = (g16.b3) obj;
                cx cxVar = new cx(b56);
                g16.g gVar3 = b3Var3.B;
                gVar3.B(b3Var3.C, 3, OkHttpClient.class, null, cxVar);
                gVar3.B(b3Var3.C, 3, i22.bf.class, null, new cx((byte) 8));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.b2 b2Var10 = (g16.b2) obj;
                return new i29.d(new dj((g21.k) b2Var10.J(g21.k.class, null), b102), new p51.f((i22.l) b2Var10.G(i22.l.class, null)), p51.j.D(new gv(b2Var10, (byte) 7)));
            case 24:
                g16.b2 b2Var11 = (g16.b2) obj;
                OkHttpClient okHttpClient2 = (OkHttpClient) b2Var11.G(OkHttpClient.class, g16.b1.B);
                q20.z zVar = (q20.z) b2Var11.G(q20.z.class, null);
                final i14.f fVar3 = (i14.f) b2Var11.G(i14.f.class, null);
                q20.bn bnVarC2 = okHttpClient2.C();
                bnVarC2.N = zVar;
                ArrayList arrayList5 = bnVarC2.D;
                c9 c9VarH = bs.H(b2Var11);
                i17.b0 b0Var2 = (i17.b0) b2Var11.J(i17.b0.class, null);
                arrayList5.addAll(0, p52.t.C0(new q20.bh[]{c9VarH, b0Var2 != null ? new ct(b0Var2) : null}));
                arrayList5.add(0, (i23.b2) b2Var11.G(i23.b2.class, null));
                arrayList5.replaceAll(new g45.b(b2Var11, b100));
                arrayList5.add(0, new q20.bh() { // from class: i13.d0
                    @Override // q20.bh
                    public final q20.bx intercept(q20.bg bgVar) {
                        q27.j jVar = (q27.j) bgVar;
                        return bs.G(jVar, fVar3, jVar.G);
                    }
                });
                arrayList5.add((cf) b2Var11.G(cf.class, null));
                return new OkHttpClient(bnVarC2);
            case 25:
                return new i23.l((i22.k) ((g16.b2) obj).G(i22.k.class, null), new db((byte) 26), 4);
            case 26:
                return new c0(h01.bv.BS((OkHttpClient) ((g16.b2) obj).G(OkHttpClient.class, null)), new db((byte) 26));
            case 27:
                return h01.bv.BR((OkHttpClient) ((g16.b2) obj).G(OkHttpClient.class, null), null, true);
            case 28:
                g16.b2 b2Var12 = (g16.b2) obj;
                String str = ((k32.c) b2Var12.G(k32.c.class, null)).B;
                g56.d dVar = (g56.d) b2Var12.J(g56.d.class, null);
                String strB = bs.B(b2Var12).B();
                q20.bd bdVar = new q20.bd();
                bdVar.H(null, strB);
                return new cf(bdVar.C(), new gv(b2Var12, (byte) 11), new d38.b2(dVar, str, b78));
            default:
                return (cf) ((g16.b2) obj).G(cf.class, null);
        }
    }
}
