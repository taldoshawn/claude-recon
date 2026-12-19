package d37;

import android.content.Context;
import c70.sb;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.router.model.Destination;
import d89.ln;
import d98.c24;
import d98.dt8;
import e32.mz;
import f16.br0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;

    public /* synthetic */ d(g16.b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0372  */
    /* JADX WARN: Code duplicated, block: B:167:0x051c A[Catch: all -> 0x0514, TryCatch #0 {all -> 0x0514, blocks: (B:157:0x04f9, B:158:0x04fd, B:160:0x0504, B:165:0x0517, B:167:0x051c, B:169:0x0520, B:170:0x0522, B:179:0x0541, B:181:0x0543, B:182:0x0544, B:183:0x0545, B:171:0x0523, B:173:0x0532, B:175:0x0538, B:178:0x053e), top: B:203:0x04f9, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0520 A[Catch: all -> 0x0514, TryCatch #0 {all -> 0x0514, blocks: (B:157:0x04f9, B:158:0x04fd, B:160:0x0504, B:165:0x0517, B:167:0x051c, B:169:0x0520, B:170:0x0522, B:179:0x0541, B:181:0x0543, B:182:0x0544, B:183:0x0545, B:171:0x0523, B:173:0x0532, B:175:0x0538, B:178:0x053e), top: B:203:0x04f9, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x053e A[Catch: all -> 0x053c, TRY_LEAVE, TryCatch #2 {all -> 0x053c, blocks: (B:171:0x0523, B:173:0x0532, B:175:0x0538, B:178:0x053e), top: B:205:0x0523, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0545 A[Catch: all -> 0x0514, TRY_LEAVE, TryCatch #0 {all -> 0x0514, blocks: (B:157:0x04f9, B:158:0x04fd, B:160:0x0504, B:165:0x0517, B:167:0x051c, B:169:0x0520, B:170:0x0522, B:179:0x0541, B:181:0x0543, B:182:0x0544, B:183:0x0545, B:171:0x0523, B:173:0x0532, B:175:0x0538, B:178:0x053e), top: B:203:0x04f9, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0523 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        Object next;
        String str;
        boolean zL;
        boolean z;
        boolean z8;
        g74.n nVar;
        Object lVar;
        boolean z10;
        byte b = this.CF;
        g16.b2 b2Var = this.CG;
        byte b44 = 20;
        byte b56 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        switch (b) {
            case 0:
                Context context = (Context) b2Var.G(Context.class, null);
                g67.h hVar = (g67.h) b2Var.G(g67.h.class, null);
                g66.bg bgVar = (g66.bg) b2Var.G(g66.bg.class, null);
                i92.d dVar = (i92.d) b2Var.G(i92.d.class, null);
                g29.d dVar2 = (g29.d) b2Var.G(g29.d.class, null);
                i62.bn bnVar = (i62.bn) b2Var.G(i62.bn.class, null);
                i62.d1 d1Var = (i62.d1) b2Var.G(i62.d1.class, null);
                i63.dw dwVar = (i63.dw) b2Var.G(i63.dw.class, null);
                i63.bh bhVar = (i63.bh) b2Var.G(i63.bh.class, null);
                g36.r rVar = (g36.r) b2Var.G(g36.r.class, null);
                c68.cl clVar = (c68.cl) b2Var.G(c68.cl.class, null);
                c68.b1 b1Var = (c68.b1) b2Var.G(c68.b1.class, null);
                h44.v vVar = (h44.v) b2Var.G(h44.v.class, null);
                o98.d dVar3 = new o98.d(((i58.d) ((i58.b) b2Var.G(i58.b.class, null))).D());
                g21.k kVar = (g21.k) b2Var.G(g21.k.class, null);
                g56.b9 b9Var = (g56.b9) b2Var.G(g56.b9.class, null);
                g53.m mVar = (g53.m) b2Var.G(g53.m.class, null);
                i36.dp dpVar = (i36.dp) b2Var.G(i36.dp.class, null);
                j07.c5 c5Var = (j07.c5) b2Var.G(j07.c5.class, null);
                g12.j jVar = (g12.j) b2Var.G(g12.j.class, null);
                if (b2Var.J(g66.b3.class, null) != null) {
                    o80.k.T();
                    return null;
                }
                d38.dt dtVar = (d38.dt) b2Var.J(d38.dt.class, null);
                d47.dm dmVar = new d47.dm(jVar);
                String str2 = bgVar.D;
                String str3 = bgVar.F;
                p90.b9.BF(dmVar.CF, jVar.C(), 0, new c63.g((Object) context, (Object) jVar, (Object) kVar, (p58.f) null, (byte) 5), 2);
                d38.fq fqVar = new d38.fq(4, c5Var, null, "", "b1b8ba72f475", 0, (byte) 1);
                b76.bd bdVar = new b76.bd(0, c5Var, 0 == true ? 1 : 0, "", "becb30f4c5b2", 0, (byte) 16);
                p90.b8 b8Var = dmVar.CF;
                String str4 = bgVar.D;
                String str5 = bgVar.F;
                c78.g1 g1VarG = c78.cf.G(bgVar.G());
                LinkedHashSet linkedHashSetB0 = mVar.B0(str4, str5);
                synchronized (clVar.H) {
                    try {
                        Iterator it = linkedHashSetB0.iterator();
                        do {
                            next = null;
                            if (it.hasNext()) {
                                next = it.next();
                            }
                            k32.dg dgVar = (k32.dg) next;
                            str = dgVar != null ? dgVar.B : null;
                            if (str == null) {
                                synchronized (clVar.H) {
                                    try {
                                        zL = clVar.L(str5);
                                        clVar.M = null;
                                        clVar.L = new c68.cd(str5, false);
                                        if (zL || clVar.B0(str5) != null) {
                                            clVar.C(str5);
                                        } else {
                                            clVar.H();
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } else {
                                clVar.M = null;
                                clVar.L = new c68.cg(null);
                                clVar.C(str);
                            }
                        } while (!clVar.J(((k32.dg) next).B));
                        k32.dg dgVar2 = (k32.dg) next;
                        if (dgVar2 != null) {
                        }
                        if (str == null) {
                            synchronized (clVar.H) {
                                zL = clVar.L(str5);
                                clVar.M = null;
                                clVar.L = new c68.cd(str5, false);
                                if (zL) {
                                    clVar.C(str5);
                                } else {
                                    clVar.C(str5);
                                }
                            }
                        } else {
                            clVar.M = null;
                            clVar.L = new c68.cg(null);
                            clVar.C(str);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Boolean boolG = clVar.G(str5);
                if (boolG != null ? boolG.booleanValue() : true) {
                    bdVar.invoke();
                } else {
                    fqVar.invoke(new k32.c(str4), new k32.dg(str5), g1VarG, Boolean.valueOf(b9Var.B7()));
                }
                ArrayList arrayList = dpVar.B;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    p90.b9.BF(b8Var, null, 4, new i36.dn(obj2, (p58.f) (objArr5 == true ? 1 : 0), (byte) (objArr4 == true ? 1 : 0)), 1);
                }
                c68.m.G(b1Var, bgVar, hVar.G());
                if (c78.cf.N(bgVar.G())) {
                    g1VarG = c78.g1.RAVEN;
                }
                String str6 = g1VarG.CF;
                i58.p pVarB = b9Var.B.B();
                pVarB.H("last_subscription_level", str6);
                pVarB.B();
                p90.b9.BF(dmVar.CF, null, 0, new c62.bb(new f9(kVar), objArr3 == true ? 1 : 0, (byte) 14), 3);
                p90.b9.BF(dmVar.CF, null, 0, new c62.bb(new h1(kVar), objArr2 == true ? 1 : 0, (byte) 15), 3);
                p90.b9.BF(dmVar.CF, jVar.C(), 0, new c63.j((Object) kVar, (Object) dVar3, (p58.f) (objArr == true ? 1 : 0), (byte) 18), 2);
                bnVar.D = d1Var;
                p90.b9.BF(dmVar.CF, null, 0, new d47.dl(dtVar, bnVar, dmVar, dVar2, d1Var, dwVar, bhVar, rVar, null, (byte) 0), 3);
                p90.b9.BF(dmVar.CF, jVar.C(), 0, new c72.l(kVar, vVar, context, null, (byte) 1), 2);
                p90.b8 b8Var2 = dmVar.CF;
                h44.t tVar = (h44.t) dVar;
                tVar.L(str2, new h44.q(tVar, str2, str3, null), true);
                p90.b9.BF(b8Var2, null, 0, new cc((Object) dVar2, (Object) b8Var2, (Object) dwVar, (Object) d1Var, (p58.f) null, (byte) 3), 3);
                return dmVar;
            case 1:
                byte b78 = 14;
                return new c6((d38.cl) b2Var.G(d38.cl.class, null), (h68.b) b2Var.G(h68.b.class, null), new b7.b0((i31.j) b2Var.G(i31.j.class, null), (g21.k) b2Var.G(g21.k.class, null), b78), new d3.dd((byte) 13), new d3.dd(b78), new d3.dd((byte) 15), new d3.dd((byte) 16), (n) b2Var.G(n.class, null), (g12.j) b2Var.G(g12.j.class, null));
            case 2:
                ((i33.z) b2Var.G(i33.z.class, null)).B(g66.d.CG, (p69.b) obj);
                return p51.b2.B;
            case 3:
                Destination destination = (Destination) obj;
                d54.d9 d9Var = (d54.d9) b2Var.J(d54.d9.class, null);
                if (d9Var != null) {
                    n nVar2 = d9Var.B;
                    boolean zB = d9Var.C.B();
                    k.C.getClass();
                    g21.n nVarBS = k.BS();
                    g21.k kVar2 = nVar2.B;
                    if (zB ? g21.p.N(kVar2, nVarBS) : g21.p.C(kVar2, nVarBS)) {
                        z = true;
                        if (destination instanceof Chat) {
                            Chat chat = (Chat) destination;
                            if (!((Boolean) d9Var.H.invoke(chat)).booleanValue()) {
                                k26.g gVar = chat.B.B;
                                k26.d dVar4 = gVar instanceof k26.d ? (k26.d) gVar : null;
                                if ((dVar4 != null ? d9Var.G.M(dVar4.B) : null) != br0.CG && (com.anthropic.claude.chat.navigation.f.P(d9Var.F, chat) || d9Var.B(destination))) {
                                    z = false;
                                }
                            }
                        } else if (d9Var.B(destination)) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                p69.b bVar = (p69.b) obj;
                i33.z zVar = (i33.z) b2Var.J(i33.z.class, null);
                if (zVar != null) {
                    zVar.B(g66.d.CG, bVar);
                }
                return p51.b2.B;
            case 5:
                h67.d dVar5 = (h67.d) obj;
                dt8 dt8Var = (dt8) b2Var.J(dt8.class, null);
                if (dt8Var != null && ((h93.cj) dt8Var).D()) {
                    ((h67.c) b2Var.G(h67.c.class, null)).R(dVar5);
                }
                return p51.b2.B;
            case 6:
                p69.b bVar2 = (p69.b) obj;
                i33.z zVar2 = (i33.z) b2Var.J(i33.z.class, null);
                if (zVar2 != null) {
                    zVar2.B(g66.d.CG, bVar2);
                }
                return p51.b2.B;
            case 7:
                return new e89.bn((g66.b6) b2Var.G(g66.b6.class, null), (g66.bg) b2Var.G(g66.bg.class, null), (g62.c) b2Var.G(g62.c.class, null), (f04.bl) obj, (e81.hq) b2Var.J(e81.hq.class, null));
            case 8:
                return new c24((g12.j) b2Var.G(g12.j.class, null));
            case 9:
                p51.p pVarD = p51.j.D(new d58.n(b2Var, (byte) 10));
                c68.b1 b1Var2 = (c68.b1) b2Var.G(c68.b1.class, null);
                g66.bg bgVar2 = (g66.bg) b2Var.G(g66.bg.class, null);
                return new e09.k(pVarD, b1Var2, new c68.b9(bgVar2.D, bgVar2.F), (g12.j) b2Var.G(g12.j.class, null));
            case 10:
                f39.bw bwVar = (f39.bw) obj;
                g12.z zVar3 = (g12.z) b2Var.G(g12.z.class, null);
                f04.bl blVar = (f04.bl) b2Var.G(f04.bl.class, null);
                if (!blVar.B()) {
                    blVar = null;
                }
                if (blVar != null) {
                    return new f39.bs(blVar, new f17.f((ln) b2Var.G(ln.class, null), (byte) 22), new f16.fs(b2Var, b44), zVar3, (c68.b1) b2Var.G(c68.b1.class, null), (d89.h5) b2Var.G(d89.h5.class, null), zVar3, bwVar, new d54.cf(b2Var, (byte) 5));
                }
                return null;
            case 11:
                if ((obj instanceof g74.b1) && (nVar = (g74.n) b2Var.J(g74.n.class, null)) != null) {
                    z8 = nVar.R(((g74.b1) obj).B);
                }
                return Boolean.valueOf(z8);
            case 12:
                c68.m.H((c68.b1) b2Var.G(c68.b1.class, null), new sb(((Integer) obj).intValue(), (byte) 6));
                return p51.b2.B;
            case 13:
                ((q20.bn) obj).D.add(0, new d92.cb(i13.bs.B(b2Var), (c98.m) b2Var.G(c98.m.class, null), (i14.f) b2Var.G(i14.f.class, null)));
                return p51.b2.B;
            case 14:
                c72.b3 b3Var = (c72.b3) obj;
                try {
                    g19.m mVar2 = (g19.m) b2Var.G(g19.m.class, null);
                    if (b3Var != null) {
                        lVar = mVar2.L(new g19.w(b3Var.B, b3Var.C));
                    } else {
                        g19.x xVar = (g19.w) mVar2.H.invoke();
                        if (xVar == null) {
                            xVar = g19.v.CH;
                        }
                        lVar = new g19.h(xVar, mVar2, mVar2.N(xVar));
                    }
                } catch (Throwable th3) {
                    lVar = new p51.l(th3);
                }
                if (lVar instanceof p51.l) {
                    lVar = null;
                }
                return (g19.h) lVar;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g19.w wVar = (g19.w) obj;
                i36.br brVar = (i36.br) b2Var.G(i36.br.class, null);
                Map map = (Map) brVar.M.get();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (p70.q.H(((k32.c) ((p51.k) entry.getKey()).CF).B, wVar.CF)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setDZ = p52.b2.DZ(p52.b3.B6(linkedHashMap.values()));
                d51.w wVar2 = setDZ.isEmpty() ? null : new d51.w(brVar, setDZ);
                if (wVar2 == null) {
                    return null;
                }
                return !i36.bj.P((g21.t) b2Var.G(g21.t.class, null)) ? new i13.cg((byte) 27) : wVar2;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                f75.q qVarB = ((i36.cm) b2Var.G(i36.cm.class, null)).B((g19.w) obj);
                if (qVarB == null) {
                    return null;
                }
                g21.k kVar3 = (g21.k) qVarB.CG;
                if (!kVar3.C()) {
                    return null;
                }
                i36.cf.C.getClass();
                Double d = (Double) g21.p.J(kVar3, i36.cf.M(), q13.x.B, g59.z.CG);
                int iDoubleValue = 30;
                if (d != null) {
                    if (d.doubleValue() <= 0.0d) {
                        d = null;
                    }
                    if (d != null) {
                        iDoubleValue = (int) d.doubleValue();
                    }
                }
                return Integer.valueOf(iDoubleValue);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                mz mzVarF = ((i36.br) b2Var.G(i36.br.class, null)).F((g19.x) obj);
                if (mzVarF == null) {
                    return g19.b5.CG;
                }
                return ((g21.r) mzVarF.C).C() ? g19.b5.CF : g19.b5.CH;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return i36.bj.N(b2Var, (p69.j) obj);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new i85.bg(b2Var);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((Boolean) obj).getClass();
                i94.c1 c1Var = (i94.c1) b2Var.G(i94.c1.class, null);
                if (!((Boolean) c1Var.F.invoke()).booleanValue() || c1Var.G().B44() || c1Var.G().B43()) {
                    z10 = false;
                } else {
                    c1Var.K(new d54.hq(b44), new i94.bv(b56));
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            default:
                p69.b bVar3 = (p69.b) obj;
                i33.z zVar4 = (i33.z) b2Var.J(i33.z.class, null);
                if (zVar4 != null) {
                    zVar4.B(g66.d.CG, bVar3);
                }
                return p51.b2.B;
        }
    }
}
