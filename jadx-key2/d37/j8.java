package d37;

import com.anthropic.claude.mainactivity.MainActivity;
import d68.l7;
import d72.mc;
import d72.mh;
import d98.bm5;
import d98.d81;
import d98.t8;
import f16.df1;
import f16.p2;
import f16.p6;
import f16.xf;
import f33.d35;
import f33.df7;
import f33.df9;
import f33.dj9;
import j10.l6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes3.dex */
public final class j8 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(boolean z, MainActivity mainActivity, boolean z8, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 16;
        this.CG = z;
        this.CJ = mainActivity;
        this.CH = z8;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = 2;
        switch (this.CF) {
            case 0:
                j8 j8Var = new j8(this.CJ, fVar, (byte) 0);
                j8Var.CH = ((Boolean) obj).booleanValue();
                return j8Var;
            case 1:
                j8 j8Var2 = new j8(this.CJ, fVar, (byte) 1);
                j8Var2.CH = ((Boolean) obj).booleanValue();
                return j8Var2;
            case 2:
                return new j8((d72.jg) this.CJ, this.CH, fVar, b);
            case 3:
                j8 j8Var3 = new j8(this.CJ, fVar, (byte) 3);
                j8Var3.CH = ((Boolean) obj).booleanValue();
                return j8Var3;
            case 4:
                j8 j8Var4 = new j8(this.CJ, fVar, (byte) 4);
                j8Var4.CH = ((Boolean) obj).booleanValue();
                return j8Var4;
            case 5:
                j8 j8Var5 = new j8(b, fVar);
                j8Var5.CH = ((Boolean) obj).booleanValue();
                return j8Var5;
            case 6:
                j8 j8Var6 = new j8(this.CJ, fVar, (byte) 6);
                j8Var6.CH = ((Boolean) obj).booleanValue();
                return j8Var6;
            case 7:
                j8 j8Var7 = new j8(this.CJ, fVar, (byte) 7);
                j8Var7.CH = ((Boolean) obj).booleanValue();
                return j8Var7;
            case 8:
                j8 j8Var8 = new j8(this.CJ, fVar, (byte) 8);
                j8Var8.CH = ((Boolean) obj).booleanValue();
                return j8Var8;
            case 9:
                j8 j8Var9 = new j8(this.CJ, fVar, (byte) 9);
                j8Var9.CH = ((Boolean) obj).booleanValue();
                return j8Var9;
            case 10:
                j8 j8Var10 = new j8(this.CJ, fVar, (byte) 10);
                j8Var10.CH = ((Boolean) obj).booleanValue();
                return j8Var10;
            case 11:
                j8 j8Var11 = new j8(this.CJ, fVar, (byte) 11);
                j8Var11.CH = ((Boolean) obj).booleanValue();
                return j8Var11;
            case 12:
                return new j8(this.CH, (h14.g6) this.CJ, fVar);
            case 13:
                j8 j8Var12 = new j8(this.CJ, fVar, (byte) 13);
                j8Var12.CH = ((Boolean) obj).booleanValue();
                return j8Var12;
            case 14:
                j8 j8Var13 = new j8(this.CJ, fVar, (byte) 14);
                j8Var13.CH = ((Boolean) obj).booleanValue();
                return j8Var13;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j8 j8Var14 = new j8(this.CJ, fVar, (byte) 15);
                j8Var14.CH = ((Boolean) obj).booleanValue();
                return j8Var14;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new j8(this.CG, (MainActivity) this.CJ, this.CH, fVar);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                j8 j8Var15 = new j8(this.CJ, fVar, (byte) 17);
                j8Var15.CH = ((Boolean) obj).booleanValue();
                return j8Var15;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                j8 j8Var16 = new j8(this.CJ, fVar, (byte) 18);
                j8Var16.CH = ((Boolean) obj).booleanValue();
                return j8Var16;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j8 j8Var17 = new j8(this.CJ, fVar, (byte) 19);
                j8Var17.CH = ((Boolean) obj).booleanValue();
                return j8Var17;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return new j8(this.CJ, this.CH, fVar, (byte) 20);
            case 21:
                return new j8(this.CJ, this.CH, fVar, (byte) 21);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                j8 j8Var18 = new j8(this.CJ, fVar, (byte) 22);
                j8Var18.CH = ((Boolean) obj).booleanValue();
                return j8Var18;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new j8(this.CJ, this.CH, fVar, (byte) 23);
            default:
                return new j8(this.CJ, this.CH, fVar, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0376 A[LOOP:2: B:193:0x0366->B:197:0x0376, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:314:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:316:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:317:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:319:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:321:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:322:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:324:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:326:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:433:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:66:0x011d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Exception {
        d72.hw hwVarPZ;
        d72.hs hsVar;
        d72.hs hsVarRJ;
        f60.dj djVar;
        i99.d6 d6Var;
        i99.dn dnVar;
        p90.b0 b0Var;
        long j;
        byte b = this.CF;
        Object obj2 = p51.b2.B;
        Object obj3 = p59.b.CF;
        byte b44 = 9;
        byte b56 = 0;
        Object[] objArr = 0;
        byte b78 = 2;
        p58.f fVar = null;
        byte b88 = 1;
        byte b100 = 16;
        switch (b) {
            case 0:
                boolean z = this.CH;
                p51.j.F(obj);
                if (this.CG || z) {
                    return obj2;
                }
                j9 j9Var = (j9) this.CJ;
                c72.bb bbVar = j9Var.B;
                c72.b3 b3Var = j9Var.C;
                j7 j7Var = new j7(j9Var, b56);
                this.CH = z;
                this.CG = true;
                Object objT = p90.b9.T(new c72.b8((Object) bbVar, (Object) b3Var, (Object) j7Var, (p58.f) (objArr == true ? 1 : 0), (byte) 0), this);
                if (objT != obj3) {
                    objT = obj2;
                }
                return objT == obj3 ? obj3 : obj2;
            case 1:
                l7 l7Var = (l7) this.CJ;
                boolean z8 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return obj2;
                }
                if (!z8 && !l7Var.V()) {
                    return obj2;
                }
                this.CH = z8;
                this.CG = true;
                l7Var.getClass();
                Object objP = p93.v.P(g10.b.F(new b72.g(l7Var, z8, b44)), new fk(z8, l7Var, fVar, b78), this);
                if (objP != obj3) {
                    objP = obj2;
                }
                return objP == obj3 ? obj3 : obj2;
            case 2:
                boolean z10 = this.CH;
                d72.jg jgVar = (d72.jg) this.CJ;
                p51.j.F(obj);
                if (!this.CG) {
                    this.CG = true;
                    obj = jgVar.QW(null, new d72.j7(jgVar, this, (byte) 0));
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                d72.h9 h9Var = (d72.h9) obj;
                if (h9Var instanceof d72.h8) {
                    d72.h8 h8Var = (d72.h8) h9Var;
                    d44.w wVar = h8Var.CF;
                    List list = (List) wVar.D;
                    if (jgVar.R5(wVar)) {
                        if (((String) wVar.B) != null) {
                            int iQ5 = jgVar.PC().isEmpty() ? jgVar.Q5(0) : jgVar.Q5(p52.v.R(jgVar.PC())) + 1;
                            List list2 = jgVar.LZ.W().T;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj4 : list2) {
                                e7.w wVar2 = (e7.w) obj4;
                                if (!wVar2.C.equals("banner") && !wVar2.C.equals("invitations")) {
                                    int size = jgVar.PV().size();
                                    int i = wVar2.B - iQ5;
                                    if (i >= 0 && i < size) {
                                        arrayList.add(obj4);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                HashSet hashSet = new HashSet();
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    hashSet.add(((d72.gb) it.next()).getKey());
                                }
                                d72.hw hwVarPZ2 = jgVar.PZ();
                                d72.hs hsVar2 = hwVarPZ2 instanceof d72.hs ? (d72.hs) hwVarPZ2 : null;
                                List list3 = hsVar2 != null ? hsVar2.CF : null;
                                if (list3 == null) {
                                    list3 = p52.b9.CF;
                                }
                                int iB7 = p52.bl.B7(p52.b3.B5(list3, 10));
                                if (iB7 < 16) {
                                    iB7 = 16;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                                for (Object obj5 : list3) {
                                    linkedHashMap.put(((d72.gb) obj5).getKey(), obj5);
                                }
                                if (!arrayList.isEmpty()) {
                                    int size2 = arrayList.size();
                                    int i24 = 0;
                                    while (true) {
                                        if (i24 < size2) {
                                            Object obj6 = arrayList.get(i24);
                                            i24++;
                                            e7.w wVar3 = (e7.w) obj6;
                                            if (!p52.b2.BQ(hashSet, wVar3.C)) {
                                                d72.gb gbVar = (d72.gb) linkedHashMap.get(wVar3.C);
                                                if (gbVar != null) {
                                                    mc mcVar = jgVar.CH;
                                                    if (gbVar instanceof d72.g8) {
                                                        d72.g8 g8Var = (d72.g8) gbVar;
                                                        String str = g8Var.JZ;
                                                        if (g8Var.KJ && g8Var.K3 && !mcVar.G(str)) {
                                                            Long l = (Long) d55.fc.J(str, (Map) jgVar.L1.getValue());
                                                            if (!((Boolean) mc.K(mcVar.X, str, Boolean.TRUE, l != null ? l.longValue() : 0L)).booleanValue()) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (!jgVar.PT()) {
                                            jgVar.R9(jgVar.QG(wVar, z10));
                                        }
                                    }
                                } else if (!jgVar.PT()) {
                                    jgVar.R9(jgVar.QG(wVar, z10));
                                }
                            } else if (jgVar.PV().size() <= jgVar.PB()) {
                                if (!jgVar.PT()) {
                                    jgVar.R9(jgVar.QG(wVar, z10));
                                }
                            } else if (!list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((e7.w) it2.next()).B < iQ5) {
                                            if (!jgVar.PT()) {
                                                jgVar.R9(jgVar.QG(wVar, z10));
                                            }
                                        }
                                    }
                                }
                            }
                            if (h8Var.CG) {
                                hwVarPZ = jgVar.PZ();
                                if (hwVarPZ instanceof d72.hs) {
                                    hsVar = (d72.hs) hwVarPZ;
                                } else {
                                    hsVar = null;
                                }
                                if (hsVar != null) {
                                    hsVarRJ = d72.jg.RJ(hsVar);
                                    if (hsVarRJ.CF.isEmpty()) {
                                        hsVarRJ = d72.jg.QF(jgVar, wVar, null, z10, 2);
                                    }
                                    jgVar.R9(hsVarRJ);
                                }
                            }
                        } else if (!jgVar.PT()) {
                            jgVar.R9(jgVar.QG(wVar, z10));
                        } else if (h8Var.CG) {
                            hwVarPZ = jgVar.PZ();
                            if (hwVarPZ instanceof d72.hs) {
                                hsVar = (d72.hs) hwVarPZ;
                            } else {
                                hsVar = null;
                            }
                            if (hsVar != null) {
                                hsVarRJ = d72.jg.RJ(hsVar);
                                if (hsVarRJ.CF.isEmpty()) {
                                    hsVarRJ = d72.jg.QF(jgVar, wVar, null, z10, 2);
                                }
                                jgVar.R9(hsVarRJ);
                            }
                        }
                    } else if (h8Var.CG) {
                        hwVarPZ = jgVar.PZ();
                        if (hwVarPZ instanceof d72.hs) {
                            hsVar = (d72.hs) hwVarPZ;
                        } else {
                            hsVar = null;
                        }
                        if (hsVar != null) {
                            hsVarRJ = d72.jg.RJ(hsVar);
                            if (hsVarRJ.CF.isEmpty() && !list.isEmpty()) {
                                hsVarRJ = d72.jg.QF(jgVar, wVar, null, z10, 2);
                            }
                            jgVar.R9(hsVarRJ);
                        }
                    }
                } else if (p70.q.H(h9Var, d72.h6.CH)) {
                    jgVar.R9(d72.hv.CH);
                } else if (!(h9Var instanceof d72.h7)) {
                    o80.k.X();
                    return null;
                }
                return obj2;
            case 3:
                e6.b8 b8Var = (e6.b8) this.CJ;
                e0.bp bpVar = b8Var.M;
                boolean z11 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (z11 || !bpVar.S()) {
                        return obj2;
                    }
                    d54.d1 d1VarF = g10.b.F(new d98.dx(b8Var, b44));
                    t8 t8Var = new t8((byte) 16, 2, null);
                    this.CH = z11;
                    this.CG = true;
                    if (p93.v.B7(d1VarF, t8Var, this) == obj3) {
                        return obj3;
                    }
                }
                if (bpVar.G() || !d98.cz.B3(b8Var.Z())) {
                    return obj2;
                }
                try {
                    boolean zN = b8Var.N();
                    b8Var.Q(zN ? -bpVar.Q(-2.0f) : 2.0f);
                    if (zN) {
                        return obj2;
                    }
                    b8Var.B(0, 0);
                    return obj2;
                } catch (IndexOutOfBoundsException unused) {
                    return obj2;
                }
            case 4:
                boolean z12 = this.CH;
                p51.j.F(obj);
                if (this.CG || !z12) {
                    return obj2;
                }
                f60.d2 d2Var = (f60.d2) this.CJ;
                this.CH = z12;
                this.CG = true;
                return d2Var.W(this) == obj3 ? obj3 : obj2;
            case 5:
                boolean z13 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return (Boolean) this.CJ;
                }
                Boolean boolValueOf = Boolean.valueOf(z13);
                if (z13) {
                    long j30 = e36.cl.B;
                    this.CJ = boolValueOf;
                    this.CH = z13;
                    this.CG = true;
                    if (p90.b9.W(j30, this) == obj3) {
                        return obj3;
                    }
                }
                return boolValueOf;
            case 6:
                boolean z14 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    ((l6) ((p6) this.CJ).WL.C.B).BX.G(obj2);
                } else {
                    ((l6) ((p6) this.CJ).WL.C.B).BX.G(obj2);
                }
                while (z14) {
                    this.CH = z14;
                    this.CG = true;
                    if (p90.b9.V(5000L, this) == obj3) {
                        return obj3;
                    }
                    ((l6) ((p6) this.CJ).WL.C.B).BX.G(obj2);
                }
                return obj2;
            case 7:
                boolean z15 = this.CH;
                p51.j.F(obj);
                if (this.CG || z15) {
                    return obj2;
                }
                xf xfVar = (xf) this.CJ;
                g36.r rVar = xfVar.K3;
                f04.cj cjVar = new f04.cj(xfVar, b88);
                this.CH = z15;
                this.CG = true;
                return g36.g.B(rVar, true, cjVar, this) == obj3 ? obj3 : obj2;
            case 8:
                boolean z16 = this.CH;
                p51.j.F(obj);
                if (this.CG || !z16) {
                    return obj2;
                }
                d35 d35Var = ((df1) this.CJ).L2;
                this.CH = z16;
                this.CG = true;
                d35Var.getClass();
                d35Var.Q(new p2(d35Var, this, (byte) 26));
                return obj3;
            case 9:
                boolean z17 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    djVar = (f60.dj) obj;
                    if (djVar != null) {
                        return djVar;
                    }
                } else {
                    p69.j jVarB = ((bm5) this.CJ).B();
                    if (jVarB != null) {
                        Boolean boolValueOf2 = Boolean.valueOf(z17);
                        this.CH = z17;
                        this.CG = true;
                        obj = jVarB.invoke(boolValueOf2, this);
                        if (obj == obj3) {
                            return obj3;
                        }
                        djVar = (f60.dj) obj;
                        if (djVar != null) {
                            return djVar;
                        }
                    }
                }
                return new f60.dg(null, null);
            case 10:
                l88.cr crVar = (l88.cr) this.CJ;
                boolean z18 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    df9 df9Var = (df9) ((p69.b) crVar.CG).invoke();
                    if (df9Var == null) {
                        return new d27.c(new IllegalStateException("no scope on screen"));
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z18);
                    this.CH = z18;
                    this.CG = true;
                    j10.ct ctVar = (j10.ct) crVar.CH;
                    String strB21 = df9Var.B21();
                    String str2 = (String) crVar.CJ;
                    df7 df7Var = df9Var instanceof df7 ? (df7) df9Var : null;
                    obj = ctVar.BM(strB21, str2, false, null, df7Var != null ? df7Var.C : null, boolValueOf3, null, this);
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                return (d27.g) obj;
            case 11:
                boolean z19 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (z19) {
                        return obj2;
                    }
                    long j60 = f33.jx.B;
                    this.CH = z19;
                    this.CG = true;
                    if (p90.b9.W(j60, this) == obj3) {
                        return obj3;
                    }
                }
                ((p90.b0) ((f33.jq) this.CJ).B).C5(f33.j7.CH);
                return obj2;
            case 12:
                h14.g6 g6Var = (h14.g6) this.CJ;
                h14.c6 c6Var = g6Var.N;
                try {
                    if (this.CG) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        if (!this.CH) {
                            return obj2;
                        }
                        p93.cg cgVarBX = h9.j.BX(new mh(g6Var, (byte) 17));
                        dj9 dj9Var = new dj9((Object) g6Var, (byte) 25);
                        this.CG = true;
                        if (cgVarBX.B(dj9Var, this) == obj3) {
                            return obj3;
                        }
                    }
                    if (g6Var.L() && !c6Var.D()) {
                        return obj2;
                    }
                    c6Var.K(false);
                    return obj2;
                } catch (Throwable th) {
                    if (!g6Var.L() || c6Var.D()) {
                        c6Var.K(false);
                    }
                    throw th;
                }
            case 13:
                boolean z20 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (!z20) {
                        return obj2;
                    }
                    this.CH = z20;
                    this.CG = true;
                    if (p90.b9.V(1000L, this) == obj3) {
                        return obj3;
                    }
                }
                h23.cr crVarL = ((h23.cs) this.CJ).L();
                if (crVarL == null) {
                    return obj2;
                }
                crVarL.N(false);
                return obj2;
            case 14:
                boolean z21 = this.CH;
                p51.j.F(obj);
                if (this.CG || !z21) {
                    return obj2;
                }
                h43.f fVar2 = (h43.f) this.CJ;
                this.CH = z21;
                this.CG = true;
                return fVar2.H(new d67.w(fVar2, this, b88)) == obj3 ? obj3 : obj2;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                boolean z22 = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    if (!z22) {
                        return obj2;
                    }
                    this.CH = z22;
                    this.CG = true;
                    if (p90.b9.W(0L, this) == obj3) {
                        return obj3;
                    }
                }
                h78.g gVar = (h78.g) this.CJ;
                if (((h78.b) gVar.K.getValue()) != h78.b.CF) {
                    return obj2;
                }
                gVar.J.invoke();
                return obj2;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                MainActivity mainActivity = (MainActivity) this.CJ;
                p51.j.F(obj);
                boolean z23 = this.CG;
                if (z23 || h94.bs.D(g16.p.J().J())) {
                    int i39 = MainActivity.LM;
                    i58.q qVarB3 = mainActivity.B3();
                    boolean z24 = this.CH;
                    i58.p pVarB = qVarB3.B();
                    pVarB.B.putBoolean("launch_picture_next_launch", z23);
                    pVarB.D("launch_picture_as_base_next_launch", z24);
                    pVarB.C();
                }
                return obj2;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                i75.c1 c1Var = (i75.c1) this.CJ;
                boolean z25 = this.CH;
                try {
                    if (this.CG) {
                        p51.j.F(obj);
                        throw new KotlinNothingValueException();
                    }
                    p51.j.F(obj);
                    if (!z25) {
                        return obj2;
                    }
                    c1Var.M9 = new Long(c1Var.K3.B());
                    this.CH = z25;
                    this.CG = true;
                    p90.b9.N(this);
                    return obj3;
                } catch (Throwable th2) {
                    List list4 = i75.c1.MF;
                    c1Var.M8 = c1Var.PM();
                    c1Var.M9 = null;
                    throw th2;
                }
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                boolean z26 = this.CH;
                p51.j.F(obj);
                if (this.CG || !z26) {
                    i99.dr drVar = (i99.dr) this.CJ;
                    q41.p pVar = i99.dr.LN;
                    d6Var = drVar.KS;
                    obj3 = obj2;
                    if (z26) {
                        if (d6Var == null && (dnVar = drVar.KQ) != null) {
                            dnVar.B(new i98.f3((byte) 4));
                        }
                    } else if (d6Var != null && (b0Var = d6Var.P) != null) {
                        b0Var.C5(obj2);
                    }
                } else {
                    long j68 = i99.dr.LZ;
                    this.CH = z26;
                    this.CG = true;
                    if (p90.b9.W(j68, this) != obj3) {
                        i99.dr drVar2 = (i99.dr) this.CJ;
                        q41.p pVar2 = i99.dr.LN;
                        d6Var = drVar2.KS;
                        obj3 = obj2;
                        if (z26) {
                            if (d6Var != null) {
                                b0Var.C5(obj2);
                            }
                        } else if (d6Var == null) {
                            dnVar.B(new i98.f3((byte) 4));
                        }
                    }
                }
                return obj3;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j84.kt ktVar = (j84.kt) this.CJ;
                boolean z27 = this.CH;
                boolean z28 = this.CG;
                j84.ks ksVar = j84.ks.CJ;
                if (!z28) {
                    p51.j.F(obj);
                    if (!z27) {
                        ktVar.G.setValue(ksVar);
                    }
                    return obj2;
                }
                try {
                    p51.j.F(obj);
                } catch (Throwable th3) {
                    ktVar.G.setValue(ksVar);
                    throw th3;
                }
                do {
                    ktVar.G.setValue(ktVar.B());
                    j = j84.k.D;
                    this.CH = z27;
                    this.CG = true;
                    obj2 = obj3;
                } while (p90.b9.W(j, this) != obj3);
                return obj2;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                try {
                    if (this.CG) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        j88.bj bjVar = (j88.bj) this.CJ;
                        boolean z29 = this.CH;
                        t1.j jVar = (t1.j) bjVar.K6.getValue();
                        g80.bc_ bc_Var = new g80.bc_(z29, null);
                        this.CG = true;
                        obj = t5.j.F(jVar, bc_Var, this);
                        if (obj == obj3) {
                            return obj3;
                        }
                    }
                    return obj2;
                } catch (IOException unused2) {
                    return obj2;
                }
            case 21:
                p51.j.F(obj);
                if (this.CG) {
                    return obj2;
                }
                k51.h2 h2Var = (k51.h2) this.CJ;
                boolean z30 = this.CH;
                this.CG = true;
                return h2Var.FT(z30, new d81(h2Var, this, b78)) == obj3 ? obj3 : obj2;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                boolean z31 = this.CH;
                p51.j.F(obj);
                boolean z32 = this.CG;
                while (z31) {
                    k51.kt ktVar2 = new k51.kt((k57.w) this.CJ, b100);
                    this.CH = z31;
                    this.CG = true;
                    if (h9.j.B7(getContext()).BT(ktVar2, this) == obj3) {
                        return obj3;
                    }
                }
                return obj2;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                k88.dq dqVar = (k88.dq) this.CJ;
                p51.j.F(obj);
                if (!this.CG) {
                    if (dqVar.G() != null) {
                        return k88.hx.CH;
                    }
                    if (!this.CH) {
                        return null;
                    }
                    this.CG = true;
                    obj = dqVar.C(new j08.r(dqVar, this, (byte) 21));
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                return (k88.j1) obj;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    return obj;
                }
                k88.fw fwVar = (k88.fw) this.CJ;
                boolean z33 = this.CH;
                this.CG = true;
                Object objB = fwVar.B(z33, this);
                return objB == obj3 ? obj3 : objB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(boolean z, h14.g6 g6Var, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 12;
        this.CH = z;
        this.CJ = g6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j8(Object obj, boolean z, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CH = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j8(Object obj, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j8(int i, p58.f fVar) {
        super(i, fVar);
        this.CF = (byte) 5;
    }
}
