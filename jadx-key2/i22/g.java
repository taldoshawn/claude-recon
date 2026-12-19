package i22;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.AssetManager;
import com.anthropic.claude.widget.CodeShortcutsWidgetReceiver;
import d47.dj;
import d47.dl;
import d54.nq;
import d54.r3;
import d98.fq;
import f16.ct;
import h34.ff;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import k56.nm;
import k59.f4;
import k88.k3;
import k88.k4;
import p93.cz;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public Object CH;
    public Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, Object obj2, Object obj3, Object obj4, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        switch (b) {
            case 0:
                g gVar = new g((k) this.CJ, (p69.g) obj3, (p69.g) obj2, fVar, (byte) 0);
                gVar.CH = obj;
                return gVar;
            case 1:
                g gVar2 = new g((p70.b7) this.CJ, (ff) obj3, (i36.c2) obj2, fVar, (byte) 1);
                gVar2.CH = obj;
                return gVar2;
            case 2:
                g gVar3 = new g((ArrayList) this.CJ, (i88.z) obj3, (g80.bl) obj2, fVar, (byte) 2);
                gVar3.CH = obj;
                return gVar3;
            case 3:
                g gVar4 = new g((j93.bw) obj3, (AssetManager) obj2, fVar);
                gVar4.CH = obj;
                return gVar4;
            case 4:
                return new g((z9.x) this.CJ, (nm) obj3, (h9.c6) obj2, fVar, (byte) 4);
            case 5:
                return new g((l04.b6) this.CH, (k58.w) this.CJ, (l04.bf) obj3, (p70.h) obj2, fVar, (byte) 5);
            case 6:
                return new g((h9.c6) this.CH, (h9.c6) this.CJ, (h9.c6) obj3, (h9.c6) obj2, fVar, (byte) 6);
            case 7:
                return new g((Context) this.CH, (g12.j) this.CJ, (g21.k) obj3, (ct) obj2, fVar, (byte) 7);
            default:
                return new g((k3) this.CH, (h9.c6) this.CJ, (h9.c6) obj3, (h9.c6) obj2, fVar, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, p59.b] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.LinkedHashMap, java.util.Map] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        j93.h hVar;
        j93.bx bxVar;
        b83.b bVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        Object linkedHashMap = p59.b.CF;
        byte b44 = 12;
        byte b56 = 3;
        byte b78 = 24;
        byte b88 = 10;
        boolean z = false;
        boolean z8 = false;
        byte b100 = 29;
        switch (b) {
            case 0:
                n nVar = (n) this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    this.CH = null;
                    this.CG = true;
                    obj = k.L((k) this.CJ, nVar, new i17.t((byte) 27), null, null, (p69.g) obj3, this, 12);
                    if (obj == linkedHashMap) {
                        return linkedHashMap;
                    }
                }
                d27.g gVar = (d27.g) obj;
                if (gVar == null) {
                    o80.k.X();
                    return null;
                }
                if (gVar instanceof d27.f) {
                    return (d27.g) ((d27.f) gVar).CG;
                }
                return gVar instanceof d27.c ? (d27.g) ((p69.g) obj2).invoke(((d27.c) gVar).B) : gVar;
            case 1:
                p70.b7 b7Var = (p70.b7) this.CJ;
                i36.c cVar = (i36.c) this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                if (b7Var.CF == null || ((Boolean) ((ff) obj3).get()).booleanValue()) {
                    b7Var.CF = cVar.B;
                    return b2Var;
                }
                if (cVar.B.equals(b7Var.CF)) {
                    return b2Var;
                }
                i36.c2 c2Var = (i36.c2) obj2;
                g45.z zVar = i36.c2.F;
                i01.g gVar2 = new i01.g(b7Var, cVar, (byte) 11);
                this.CH = null;
                this.CG = true;
                return c2Var.B(zVar, gVar2, new nq(c2Var, this, (byte) 7)) == linkedHashMap ? linkedHashMap : b2Var;
            case 2:
                b76.bq bqVar = (b76.bq) this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                d38.bg bgVar = new d38.bg((ArrayList) this.CJ, (i88.z) obj3, (g80.bl) obj2, (p58.f) null);
                this.CH = null;
                this.CG = true;
                return bqVar.C(b76.bp.CG, bgVar, this) == linkedHashMap ? linkedHashMap : b2Var;
            case 3:
                AssetManager assetManager = (AssetManager) obj2;
                j93.bw bwVar = (j93.bw) obj3;
                p90.b8 b8Var = (p90.b8) this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    hVar = bwVar.B;
                    p90.bf bfVarM = p90.b9.M(b8Var, null, 0, new g41.b(assetManager, hVar, z8 ? 1 : 0, (byte) 14), 3);
                    if (hVar.CK) {
                        j93.bz bzVar = j93.bz.CF;
                        b6.b2.H(j93.bz.CH.getValue());
                    }
                    this.CH = b8Var;
                    this.CJ = hVar;
                    this.CG = true;
                    obj = bfVarM.V(this);
                    if (obj != linkedHashMap) {
                    }
                    return linkedHashMap;
                }
                hVar = (j93.h) this.CJ;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                linkedHashMap = 0;
                if (byteBuffer != null) {
                    Object objComputeIfAbsent = j93.bv.F.computeIfAbsent(hVar.CJ, new g16.x(new i20.bk(assetManager, (byte) 25), (byte) 2));
                    objComputeIfAbsent.getClass();
                    p51.h hVar2 = (p51.h) objComputeIfAbsent;
                    i46.br brVar = new i46.br(byteBuffer, b78);
                    i01.g gVar3 = hVar.CG != null ? new i01.g(b8Var, byteBuffer, hVar2, b100) : null;
                    boolean z10 = hVar.CK;
                    boolean z11 = hVar.CL;
                    List list = bwVar.C;
                    boolean z12 = bwVar.F;
                    List list2 = bwVar.D;
                    List<n8.b2> listD0 = list2;
                    if (z12) {
                        listD0 = p52.b2.D0(p52.b2.D0(list2, n8.b2.JX), n8.b2.JZ);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
                    if (iB7 < 16) {
                        iB7 = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iB7);
                    for (Object obj4 : list) {
                        float fFloatValue = ((Number) obj4).floatValue();
                        ArrayList arrayList = new ArrayList();
                        for (n8.b2 b2Var2 : listD0) {
                            if (z11) {
                                bxVar = new j93.bx(brVar, z10, fFloatValue, b2Var2, 0, arrayList, !z11);
                            } else {
                                Object obj5 = linkedHashMap2.get(b2Var2);
                                Object obj6 = obj5;
                                if (obj5 == null) {
                                    j93.bx bxVar2 = new j93.bx(brVar, z10, fFloatValue, b2Var2, 0, arrayList, !z11);
                                    linkedHashMap2.put(b2Var2, bxVar2);
                                    obj6 = bxVar2;
                                }
                                bxVar = (j93.bx) obj6;
                            }
                            arrayList.add(bxVar);
                            if (gVar3 != null) {
                                arrayList.add(new j93.bx(gVar3, z10, fFloatValue, b2Var2, 1, arrayList, false));
                            }
                        }
                        linkedHashMap.put(obj4, new n8.s(arrayList));
                    }
                }
                return linkedHashMap;
            case 4:
                z9.x xVar = (z9.x) this.CJ;
                try {
                    if (this.CG) {
                        bVar = (b83.b) this.CH;
                        p51.j.F(obj);
                    } else {
                        p70.b2 b2VarS = fq.S(obj);
                        bVar = new b83.b((Object) b2VarS, (byte) 4);
                        xVar.B(bVar);
                        k58.bd bdVarB2 = p93.v.B2(g10.b.F(new k13.c((nm) obj3, b44)), 1);
                        f04.p pVar = new f04.p(b2VarS, (h9.c6) obj2, (byte) 1);
                        this.CH = bVar;
                        this.CG = true;
                        if (bdVarB2.B(pVar, this) == linkedHashMap) {
                            return linkedHashMap;
                        }
                    }
                    xVar.F(bVar);
                    return b2Var;
                } catch (Throwable th) {
                    xVar.F(bVar);
                    throw th;
                }
            case 5:
                p51.j.F(obj);
                if (!this.CG) {
                    l04.b6 b6Var = (l04.b6) this.CH;
                    cz czVar = b6Var.D;
                    b70.bp bpVar = new b70.bp(this.CJ, obj3, obj2, (Object) b6Var, (byte) 9);
                    this.CG = true;
                    if (czVar.B(bpVar, this) == linkedHashMap) {
                        return linkedHashMap;
                    }
                }
                o80.k.N();
                return null;
            case 6:
                h9.c6 c6Var = (h9.c6) this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                p70.b7 b7Var2 = new p70.b7();
                b7Var2.CF = (List) c6Var.getValue();
                p70.b7 b7Var3 = new p70.b7();
                b7Var3.CF = p52.b9.CF;
                k58.bd bdVarB3 = p93.v.B2(g10.b.F(new k47.c1(c6Var, (byte) 29)), 1);
                dl dlVar = new dl(b7Var3, b7Var2, (h9.c6) this.CJ, c6Var, (h9.c6) obj3, (h9.c6) obj2, null);
                this.CG = true;
                return p93.v.P(bdVarB3, dlVar, this) == linkedHashMap ? linkedHashMap : b2Var;
            case 7:
                Context context = (Context) this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                ComponentName componentName = new ComponentName(context, (Class<?>) CodeShortcutsWidgetReceiver.class);
                context.getClass();
                r3 r3Var = new r3(z, context, componentName, (g12.j) this.CJ);
                g21.k kVar = (g21.k) obj3;
                dj djVar = new dj(kVar, b88);
                k59.bk bkVar = new k59.bk(kVar, (ct) obj2, b78);
                this.CG = true;
                Object objB = g10.b.F(new k59.bk(djVar, bkVar, (byte) 23)).B(new j25.bg(new k69.l(r3Var, b56), (byte) 21), this);
                if (objB != linkedHashMap) {
                    objB = b2Var;
                }
                if (objB != linkedHashMap) {
                    objB = b2Var;
                }
                return objB == linkedHashMap ? linkedHashMap : b2Var;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                k3 k3Var = (k3) this.CH;
                f4 f4Var = new f4((h9.c6) this.CJ, (byte) 15);
                d78.z zVar2 = new d78.z((h9.c6) obj3, (h9.c6) obj2, (byte) 12);
                this.CG = true;
                LinkedHashSet linkedHashSet = k4.B;
                Object objB2 = g10.b.F(new b79.g(f4Var, k3Var.B() != null, zVar2, b78)).B(new j25.bg(new k69.l(k3Var, (byte) 4), (byte) 21), this);
                if (objB2 != linkedHashMap) {
                    objB2 = b2Var;
                }
                if (objB2 != linkedHashMap) {
                    objB2 = b2Var;
                }
                return objB2 == linkedHashMap ? linkedHashMap : b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, Object obj2, Object obj3, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j93.bw bwVar, AssetManager assetManager, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 3;
        this.CK = bwVar;
        this.CL = assetManager;
    }
}
