package l01;

import android.content.Context;
import h2.cj;
import i13.cv;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import k59.f1;
import kotlinx.serialization.json.JsonDecodingException;
import l02.bx;
import l02.db;
import l04.f2;
import m3.c3;
import m3.cg;
import m90.kq;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b7 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ b7(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [j6.v] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [j6.v] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r4v10, types: [i0.c] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [i0.c] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // p69.b
    public final Object invoke() {
        l58.l lVarH;
        k2.f fVar;
        String[] strArrNames;
        long jB;
        q29.x[] xVarArr;
        byte b = 0;
        byte b44 = 2;
        switch (this.CF) {
            case 0:
                return ((p69.g) this.CG).invoke((l55.c) this.CH);
            case 1:
                ((bx) ((f1) this.CG).D).C = (l51.b) this.CH;
                return p51.b2.B;
            case 2:
                db dbVar = (db) this.CG;
                cj cjVar = (cj) this.CH;
                dbVar.H(cjVar != null);
                if (cjVar == null) {
                    dbVar.J(false);
                }
                return p51.b2.B;
            case 3:
                ((f2) this.CG).B.remove((b6.bd) this.CH);
                return p51.b2.B;
            case 4:
                p69.g gVar = (p69.g) this.CG;
                j7.c cVar = (j7.c) this.CH;
                l58.l lVar = (l58.l) gVar.invoke((l49.v) cVar.CH);
                if (lVar == null) {
                    return null;
                }
                ArrayList arrayList = ((l49.h) cVar.CJ).CF;
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    l49.d dVar = (l49.d) obj;
                    String key = dVar.getKey();
                    if (dVar instanceof l49.b) {
                        lVarH = ((l49.b) dVar).G.H();
                    } else {
                        if (!(dVar instanceof l49.c)) {
                            o80.k.X();
                            return null;
                        }
                        lVarH = ((l49.c) dVar).D;
                    }
                    arrayList2.add(new l49.l(key, lVarH));
                }
                return new l49.b0(lVar, arrayList2);
            case 5:
                ((HashMap) ((k12.f) this.CG).CH).remove((l56.c) this.CH);
                return p51.b2.B;
            case 6:
                String str = (String) this.CG;
                Throwable th = (Throwable) this.CH;
                Locale locale = Locale.US;
                th.getClass();
                return String.format(locale, "SDK instance with name %s is not found, returning no-op implementation. Please make sure to call Datadog.initialize([instanceName]) before getting the instance. SDK instance was requested from:\n%s", Arrays.copyOf(new Object[]{str, p52.b2.C9(p52.b2.BT(p79.x.D8(l42.g.BD(th)), 1), "\n", null, null, null, 62)}, 2));
            case 7:
                m00.h hVar = (m00.h) this.CG;
                l97.c cVar2 = (l97.c) this.CH;
                q20.bn bnVarC = ((OkHttpClient) hVar.H.getValue()).C();
                if (cVar2.B) {
                    bnVarC.C(p52.v.S(q20.t.J));
                }
                bnVarC.B(new cv(hVar.B, b44));
                return new OkHttpClient(bnVarC);
            case 8:
                return "Unexpected consent migration from " + ((m46.b) this.CG) + " to " + ((m46.b) this.CH);
            case 9:
                return String.format(Locale.US, "The file provided (%s) doesn't belong to the current folder (%s)", Arrays.copyOf(new Object[]{((File) this.CG).getPath(), ((m13.f) this.CH).CF.getPath()}, 2));
            case 10:
                m3.b9 b9Var = (m3.b9) this.CG;
                p70.b7 b7Var = (p70.b7) this.CH;
                e92.l lVar2 = b9Var.KN;
                if ((((j6.v) lVar2.K).CJ & 8) != 0) {
                    for (j6.v vVar = (m3.cj) lVar2.J; vVar != null; vVar = vVar.CK) {
                        ?? R = vVar;
                        ?? cVar3 = 0;
                        if ((vVar.CH & 8) != 0) {
                            while (R != 0) {
                                if (R instanceof cg) {
                                    cg cgVar = (cg) R;
                                    if (cgVar.B9()) {
                                        n1.v vVar2 = new n1.v();
                                        b7Var.CF = vVar2;
                                        vVar2.CJ = true;
                                    }
                                    if (cgVar.F0()) {
                                        ((n1.v) b7Var.CF).CH = true;
                                    }
                                    cgVar.F((n1.b9) b7Var.CF);
                                } else if ((R.CH & 8) != 0 && (R instanceof m3.l)) {
                                    j6.v vVar3 = ((m3.l) R).K4;
                                    int i24 = 0;
                                    R = R;
                                    cVar3 = cVar3;
                                    while (vVar3 != null) {
                                        if ((vVar3.CH & 8) != 0) {
                                            i24++;
                                            cVar3 = cVar3;
                                            if (i24 == 1) {
                                                R = vVar3;
                                            } else {
                                                if (cVar3 == 0) {
                                                    cVar3 = new i0.c(new j6.v[16], 0);
                                                }
                                                if (R != 0) {
                                                    cVar3.D(R);
                                                    R = 0;
                                                }
                                                cVar3.D(vVar3);
                                            }
                                        }
                                        vVar3 = vVar3.CL;
                                        R = R;
                                        cVar3 = cVar3;
                                    }
                                    if (i24 != 1) {
                                    }
                                }
                                R = m3.d.R(cVar3);
                            }
                        }
                    }
                }
                return p51.b2.B;
            case 11:
                p69.b bVar = (p69.b) this.CG;
                c3 c3Var = (c3) this.CH;
                if (bVar != null && (fVar = (k2.f) bVar.invoke()) != null) {
                    return fVar;
                }
                if (!c3Var.FC().K2) {
                    c3Var = null;
                }
                if (c3Var != null) {
                    return i3.b.Q(0L, o6.p.B4(c3Var.CH));
                }
                return null;
            case 12:
                return kq.L((String) this.CG, q11.d.D, new q11.g[0], new q09.g((q09.h) this.CH, b));
            case 13:
                c77.g gVar2 = (c77.g) this.CG;
                String str2 = (String) this.CH;
                q13.b1 b1Var = (q13.b1) gVar2.D;
                if (b1Var == null) {
                    Enum[] enumArr = (Enum[]) gVar2.C;
                    b1Var = new q13.b1(str2, enumArr.length);
                    for (Enum r2 : enumArr) {
                        b1Var.N(r2.name(), false);
                    }
                }
                return b1Var;
            case 14:
                String str3 = (String) this.CG;
                c77.g gVar3 = (c77.g) this.CH;
                q11.l lVar3 = q11.l.G;
                q11.g[] gVarArr = new q11.g[0];
                if (p79.x.D1(str3)) {
                    p99.d.B3("Blank serial names are prohibited");
                    return null;
                }
                if (lVar3 == q11.l.C) {
                    p99.d.B3("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                    return null;
                }
                q11.b bVar2 = new q11.b(str3);
                bVar2.C = (List) gVar3.D;
                return new q11.h(str3, lVar3, bVar2.D.size(), p52.t.D7(gVarArr), bVar2);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                q11.g gVar4 = (q11.g) this.CG;
                q14.c cVar4 = (q14.c) this.CH;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                q14.l lVar4 = cVar4.B;
                q15.b1.X(gVar4, cVar4);
                int iG = gVar4.G();
                for (int i39 = 0; i39 < iG; i39++) {
                    List listJ = gVar4.J(i39);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listJ) {
                        if (obj2 instanceof q14.b0) {
                            arrayList3.add(obj2);
                        }
                    }
                    q14.b0 b0Var = (q14.b0) p52.b2.D9(arrayList3);
                    if (b0Var != null && (strArrNames = b0Var.names()) != null) {
                        for (String str4 : strArrNames) {
                            String str5 = p70.q.H(gVar4.D(), q11.k.C) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str4)) {
                                String str6 = "The suggested name '" + str4 + "' for " + str5 + ' ' + gVar4.H(i39) + " is already one of the names for " + str5 + ' ' + gVar4.H(((Number) p52.bk.B9(linkedHashMap, str4)).intValue()) + " in " + gVar4;
                                throw new JsonDecodingException(q15.b1.M(-1, str6, null, null, null), str6, null, null);
                            }
                            linkedHashMap.put(str4, Integer.valueOf(i39));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? p52.bb.CF : linkedHashMap;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                q29.n nVar = (q29.n) this.CG;
                q29.x xVar = (q29.x) this.CH;
                try {
                    nVar.CF.C(xVar);
                    break;
                } catch (IOException e) {
                    q32.g gVar5 = q32.g.B;
                    q32.g.B.M(4, "Http2Connection.Listener failure for " + nVar.CH, e);
                    try {
                        xVar.D(2, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                d38.b2 b2Var = (d38.b2) this.CG;
                q29.b2 b2Var2 = (q29.b2) this.CH;
                p70.b7 b7Var2 = new p70.b7();
                q29.n nVar2 = (q29.n) b2Var.CH;
                synchronized (nVar2.KD) {
                    try {
                        synchronized (nVar2) {
                            try {
                                q29.b2 b2Var3 = nVar2.K7;
                                q29.b2 b2Var4 = new q29.b2();
                                int i100 = 0;
                                while (true) {
                                    if (i100 < 10) {
                                        if (((1 << i100) & b2Var3.B) != 0) {
                                            b2Var4.C(i100, b2Var3.C[i100]);
                                        }
                                        i100++;
                                    } else {
                                        for (int i101 = 0; i101 < 10; i101++) {
                                            if (((1 << i101) & b2Var2.B) != 0) {
                                                b2Var4.C(i101, b2Var2.C[i101]);
                                            }
                                        }
                                        b7Var2.CF = b2Var4;
                                        jB = ((long) b2Var4.B()) - ((long) b2Var3.B());
                                        xVarArr = null;
                                        if (jB != 0 && !nVar2.CG.isEmpty()) {
                                            xVarArr = (q29.x[]) nVar2.CG.values().toArray(new q29.x[0]);
                                        }
                                        nVar2.K7 = (q29.b2) b7Var2.CF;
                                        q23.d.D(nVar2.JX, nVar2.CH + " onSettings", 0L, new b7(nVar2, b7Var2, (byte) 18), 6);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        try {
                            nVar2.KD.B((q29.b2) b7Var2.CF);
                        } catch (IOException e14) {
                            nVar2.B(2, 2, e14);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                if (xVarArr != null) {
                    for (q29.x xVar2 : xVarArr) {
                        synchronized (xVar2) {
                            xVar2.CK += jB;
                            if (jB > 0) {
                                xVar2.notifyAll();
                            }
                            break;
                        }
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((q29.n) this.CG).CF.B((q29.b2) ((p70.b7) this.CH).CF);
                return p51.b2.B;
            default:
                return t0.b.B((Context) this.CG, ((t4.b) this.CH).B.concat(".preferences_pb"));
        }
    }
}
