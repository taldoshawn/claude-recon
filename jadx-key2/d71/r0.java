package d71;

import android.content.Context;
import android.content.pm.ResolveInfo;
import com.anthropic.router.material.panes.PaneWidthRecord;
import d37.b5;
import e00.fg;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p70.b7;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements p69.g {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ long CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    public /* synthetic */ r0(Context context, ResolveInfo resolveInfo, boolean z, CharSequence charSequence, long j) {
        this.CJ = context;
        this.CK = resolveInfo;
        this.CG = z;
        this.CL = charSequence;
        this.CH = j;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        String message;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = this.CG;
        Object obj2 = this.CL;
        Object obj3 = this.CK;
        Object obj4 = this.CJ;
        switch (b) {
            case 0:
                r5 r5Var = (r5) obj4;
                k3.c1 c1Var = (k3.c1) obj3;
                h9.dq dqVar = (h9.dq) obj2;
                k0.k kVar = (k0.k) obj;
                k2.f fVar = (k2.f) r5Var.J.getValue();
                h9.cd cdVar = r5Var.L;
                k2.f fVarQ = (k2.f) r5Var.K.getValue();
                if (z) {
                    fVarQ = null;
                }
                if (fVarQ == null) {
                    fVarQ = i3.b.Q(0L, kVar.CF.J());
                }
                float f = fVarQ.D;
                float f22 = fVarQ.B;
                k2.f fVar2 = c1Var == null ? new k2.f(f22, 0.0f, f, Math.max(Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L)), cdVar.C())) : new k2.f(f22, fVarQ.C, f, Math.max(fVarQ.F, cdVar.C()));
                k3.bq bqVarK3 = c1Var != null ? c1Var.K3(fVar2.L(), kVar.CF.getLayoutDirection(), kVar) : null;
                o6.h hVar = (o6.h) r5Var.M.getValue();
                if (o6.h.D(hVar.CF, 0.0f) <= 0) {
                    hVar = null;
                }
                return kVar.G(new r1(r5Var, fVar, this.CH, hVar != null ? new d3.bj(kVar.BX(hVar.CF)) : null, dqVar, bqVarK3, fVar2));
            case 1:
                final e31.b bVar = (e31.b) obj4;
                final List list = (List) obj3;
                final e31.b4 b4Var = (e31.b4) obj2;
                final k0.k kVar2 = (k0.k) obj;
                float[] fArrB = k3.bl.B();
                final long j = this.CH;
                k3.bl.K(fArrB, Float.intBitsToFloat((int) (j >> 32)) / bVar.B.B, Float.intBitsToFloat((int) (j & 4294967295L)) / bVar.B.C);
                List list2 = bVar.C;
                int iB7 = p52.bl.B7(p52.b3.B5(list2, 10));
                if (iB7 < 16) {
                    iB7 = 16;
                }
                final LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                for (Object obj5 : list2) {
                    k3.l lVarH = l1.c.H(((e31.t) obj5).C, k3.p.B());
                    lVarH.S(1);
                    lVarH.T(fArrB);
                    linkedHashMap.put(obj5, lVarH);
                }
                final ArrayList arrayList = new ArrayList();
                for (Object obj6 : list2) {
                    if (!((e31.t) obj6).B.C) {
                        arrayList.add(obj6);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj7 = arrayList.get(i);
                    i++;
                    arrayList2.add(Float.valueOf((((e31.t) obj7).F * k2.h.G(j)) / (((e31.v.J + e31.v.K) + 0.0f) * kVar2.B())));
                }
                final float fDF = p52.b2.DF(arrayList2);
                int size2 = arrayList.size();
                int i24 = 0;
                final int size3 = 0;
                while (i24 < size2) {
                    Object obj8 = arrayList.get(i24);
                    i24++;
                    size3 = ((e31.t) obj8).C.size() + size3;
                }
                final ArrayList arrayList3 = new ArrayList();
                final ArrayList arrayList4 = new ArrayList();
                for (Object obj9 : list2) {
                    int i39 = ((e31.t) obj9).B.B;
                    Integer num = bVar.D;
                    if (num == null || i39 != num.intValue()) {
                        arrayList4.add(obj9);
                    } else {
                        arrayList3.add(obj9);
                    }
                }
                ArrayList arrayList5 = arrayList4;
                if (!arrayList3.isEmpty()) {
                    arrayList5 = arrayList3;
                }
                float f59 = e31.v.F;
                boolean zIsEmpty = arrayList3.isEmpty();
                boolean z8 = bVar.G;
                long j30 = j93.ck.D;
                float f83 = 0.5f;
                if (z) {
                    if (!zIsEmpty) {
                        f83 = 0.7f;
                    }
                } else if (z8) {
                    f83 = 0.1f;
                    if (!zIsEmpty) {
                        f83 = 0.25f;
                    }
                } else if (zIsEmpty) {
                    f83 = 0.22f;
                }
                final long jBG = j93.bh.BG(j30, f83);
                final k3.h hVarH = k3.k.H();
                hVarH.F(0.4f);
                final p70.b7 b7Var = new p70.b7();
                b7Var.CF = new e31.l(arrayList, fDF, size3, linkedHashMap, list, kVar2, j, bVar, 1.0f);
                final k2.f fVarQ2 = i3.b.Q(0L, j);
                final ArrayList arrayList6 = arrayList5;
                return kVar2.F(new p69.g() { // from class: e31.k
                    @Override // p69.g
                    public final Object invoke(Object obj10) {
                        k2.f fVar3;
                        List list3 = arrayList3;
                        k3.h hVar2 = hVarH;
                        List list4 = arrayList6;
                        long j60 = jBG;
                        List list5 = arrayList4;
                        k6.h hVar3 = (k6.h) obj10;
                        b4 b4Var2 = b4Var;
                        if (b4Var2 == null || (fVar3 = (k2.f) b4Var2.C.get()) == null) {
                            fVar3 = fVarQ2;
                        }
                        float f100 = fVar3.D;
                        float f101 = fVar3.B;
                        long j68 = j;
                        float fIntBitsToFloat = (f100 - f101) / Float.intBitsToFloat((int) (j68 >> 32));
                        b7 b7Var2 = b7Var;
                        if (Math.abs(fIntBitsToFloat - ((l) b7Var2.CF).B) > 1.0E-4f) {
                            b7Var2.CF = new l(arrayList, fDF, size3, linkedHashMap, list, kVar2, j68, bVar, fIntBitsToFloat);
                        }
                        j7.c cVarDG = hVar3.DG();
                        long jS = cVarDG.S();
                        cVarDG.L().B();
                        try {
                            k6.d dVar = (k6.d) cVarDG.CG;
                            k6.d.D(dVar, fVar3.B, fVar3.C, fVar3.D, fVar3.F, 16);
                            dVar.J(f101, fVar3.C);
                            r.C(hVar3, fIntBitsToFloat, list4, b7Var2, new d81.g((byte) 1, j60, j68));
                            if (!list3.isEmpty()) {
                                k3.b0 b0VarL = hVar3.DG().L();
                                try {
                                    b0VarL.D(i3.b.Q(0L, fVar3.L()), hVar2);
                                    r.C(hVar3, fIntBitsToFloat, list4, b7Var2, new fg(list5, b7Var2, (byte) 27));
                                    r.F(hVar3, b7Var2, list5);
                                    b0VarL.M();
                                } catch (Throwable th) {
                                    b0VarL.M();
                                    throw th;
                                }
                            }
                            j7.c cVarDG2 = hVar3.DG();
                            long jS2 = cVarDG2.S();
                            cVarDG2.L().B();
                            try {
                                ((k6.d) cVarDG2.CG).H(fIntBitsToFloat, fIntBitsToFloat, 0L);
                                r.D(hVar3, b7Var2, list4);
                                cVarDG2.L().M();
                                cVarDG2.B9(jS2);
                                r.F(hVar3, b7Var2, list4);
                                b5.B1(cVarDG, jS);
                                return p51.b2.B;
                            } catch (Throwable th2) {
                                cVarDG2.L().M();
                                cVarDG2.B9(jS2);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            b5.B1(cVarDG, jS);
                            throw th3;
                        }
                    }
                });
            case 2:
                f5.b.C.X5((Context) obj4, (ResolveInfo) obj3, Boolean.valueOf(z), (CharSequence) obj2, new n4.br(this.CH));
                ((f7.j) obj).close();
                return b2Var;
            default:
                m1.d2 d2Var = (m1.d2) obj4;
                l02.dq dqVar2 = (l02.dq) obj3;
                long j60 = this.CH;
                boolean z10 = this.CG;
                o6.d dVar = (o6.d) obj2;
                try {
                    ((m1.d1) obj).K(d2Var, 0, 0, 0.0f);
                    return b2Var;
                } catch (IllegalArgumentException e) {
                    try {
                        int iBX = dVar.BX(24.0f);
                        if (e.getClass().equals(IllegalArgumentException.class) && e.getCause() == null && (message = e.getMessage()) != null && p79.b5.C5(message, "Cannot coerce value to an empty range", false) && o6.b.M(j60) < iBX) {
                            Throwable[] suppressed = e.getSuppressed();
                            suppressed.getClass();
                            for (Throwable th : suppressed) {
                                if (!(th instanceof PaneWidthRecord)) {
                                }
                            }
                            l58.b.C(e, new PaneWidthRecord(l02.b3.B(dqVar2.K3, z10, j60, iBX, m3.d.Z(dqVar2))));
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    throw e;
                }
        }
    }

    public /* synthetic */ r0(r5 r5Var, k3.c1 c1Var, boolean z, long j, d3.j jVar) {
        this.CJ = r5Var;
        this.CK = c1Var;
        this.CG = z;
        this.CH = j;
        this.CL = jVar;
    }

    public /* synthetic */ r0(e31.b bVar, boolean z, long j, List list, e31.b4 b4Var) {
        this.CJ = bVar;
        this.CG = z;
        this.CH = j;
        this.CK = list;
        this.CL = b4Var;
    }

    public /* synthetic */ r0(m1.d2 d2Var, l02.dq dqVar, long j, boolean z, o6.d dVar) {
        this.CJ = d2Var;
        this.CK = dqVar;
        this.CH = j;
        this.CG = z;
        this.CL = dVar;
    }
}
