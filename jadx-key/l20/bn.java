package l20;

import com.anthropic.voiceclient.VoiceSpeaker;
import e32.mz;
import h75.kt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.net.SocketFactory;
import kotlinx.serialization.json.JsonDecodingException;
import l09.kw;
import l09.ll;
import l09.lr;
import l19.kn;
import l19.tk;
import l19.w1;
import m90.p3;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bn implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ bn(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:259:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0210 A[LOOP:3: B:78:0x01c5->B:91:0x0210, LOOP_END] */
    @Override // p69.b
    public final Object invoke() {
        Object lVar;
        l27.h hVar;
        byte[] bArrNativeFinish;
        Integer numValueOf;
        h9.v vVar;
        boolean z;
        File[] fileArrBC;
        int length;
        File file;
        Boolean boolValueOf;
        byte b = this.CF;
        Object obj = this.CG;
        byte b44 = 4;
        switch (b) {
            case 0:
                List list = ((bp) obj).D;
                Set set = w1.B;
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(w1.C((q14.b4) it.next()));
                }
                return arrayList;
            case 1:
                try {
                    try {
                        lVar = q14.p.P(dj.F.D(((dj) obj).B));
                    } catch (JsonDecodingException e) {
                        Throwable cause = e.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw e;
                    }
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                return new p51.m(lVar);
            case 2:
                return ((l28.d) ((e58.b0) obj).C).C();
            case 3:
                l15.d dVar = (l15.d) obj;
                if (!(dVar instanceof l15.d)) {
                    dVar = null;
                }
                if (dVar != null) {
                    return Boolean.valueOf(dVar.G());
                }
                return null;
            case 4:
                b13.bv bvVar = (b13.bv) obj;
                return new l21.bh((p51.p) bvVar.C, (kn) bvVar.D, (i98.b2) bvVar.F, (l21.bb) bvVar.G, (l28.q) bvVar.H, (l28.n) bvVar.J, (bn) bvVar.K, (p90.b4) bvVar.L, bvVar.B);
            case 5:
                l22.x xVar = (l22.x) obj;
                if (!xVar.S && xVar.F().C("{ \"type\": \"KeepAlive\" }")) {
                    xVar.B6 = Long.valueOf(xVar.C.B());
                }
                return p51.b2.B;
            case 6:
                return ((l25.br) obj).Q;
            case 7:
                return Boolean.valueOf(((l25.dd) ((l25.dk) obj).L1.CF) instanceof l25.db);
            case 8:
                try {
                    kt.N((l27.j) obj);
                    break;
                } catch (Throwable unused) {
                }
                return p51.b2.B;
            case 9:
                ((l27.c) obj).CN.invoke(null);
                return p51.b2.B;
            case 10:
                l27.f fVar = (l27.f) obj;
                synchronized (fVar.CJ) {
                    hVar = fVar.CK;
                }
                if (hVar == null) {
                    return null;
                }
                com.anthropic.voiceclient.b bVar = hVar.CF;
                synchronized (bVar.CF) {
                    long j = bVar.CG;
                    bArrNativeFinish = j != 0 ? VoiceSpeaker.nativeFinish(j, true) : null;
                    break;
                }
                if (bArrNativeFinish != null) {
                    return new kw(bArrNativeFinish);
                }
                return null;
            case 11:
                return Boolean.valueOf(p90.b9.BB((p58.k) obj));
            case 12:
                l31.s sVar = (l31.s) obj;
                OkHttpClient okHttpClient = sVar.C;
                lr lrVar = sVar.B;
                q20.bn bnVarC = okHttpClient != null ? okHttpClient.C() : new q20.bn();
                p80.h hVar2 = p80.j.CG;
                bnVarC.B3 = q21.l.D(p80.l.W(20, p80.m.SECONDS));
                bnVarC.B5 = q21.l.D(p80.l.W(1, p80.m.MINUTES));
                bnVarC.L = false;
                bnVarC.M = false;
                bnVarC.G(0L);
                lrVar.getClass();
                bnVarC.B6 = q21.l.D(0L);
                bnVarC.B7 = q21.l.D(lrVar.B);
                l31.p pVar = new l31.p(okHttpClient != null ? okHttpClient.P : null);
                if (pVar != bnVarC.Q) {
                    bnVarC.B9 = null;
                }
                bnVarC.Q = pVar;
                if (okHttpClient == null || okHttpClient.R == SocketFactory.getDefault()) {
                    SocketFactory socketFactory = SocketFactory.getDefault();
                    socketFactory.getClass();
                    bnVarC.H(new l31.r(socketFactory, (byte) 0));
                }
                if (okHttpClient != null) {
                    bnVarC.N = q20.z.JT;
                    q20.q qVar = q20.c.JS;
                    bnVarC.K = qVar;
                    q20.c cVar = okHttpClient.Q;
                    if (cVar != qVar) {
                        k07.fk fkVar = new k07.fk(cVar);
                        if (fkVar != bnVarC.R) {
                            bnVarC.B9 = null;
                        }
                        bnVarC.R = fkVar;
                    }
                    bnVarC.F.clear();
                    bnVarC.G = new p99.d();
                    bnVarC.B2 = q21.l.D(0L);
                    bnVarC.D.replaceAll(new l31.m());
                    bnVarC.B(new f47.w(sVar, b44));
                } else {
                    bnVarC.B(l31.x.B);
                }
                sVar.D.invoke(bnVarC);
                return new OkHttpClient(bnVarC);
            case 13:
                l32.f fVar2 = ((l32.t) obj).B;
                double[] dArr = new double[33];
                int i = 0;
                while (true) {
                    if (i >= 3) {
                        fVar2.getClass();
                    } else {
                        int iBS = fVar2.B.BS(dArr);
                        if (iBS >= 0) {
                            if (iBS > 13) {
                                double d = dArr[13];
                                Double dValueOf = Double.valueOf(d);
                                if (Math.abs(d) > Double.MAX_VALUE) {
                                    dValueOf = null;
                                }
                                numValueOf = dValueOf != null ? Integer.valueOf((int) dValueOf.doubleValue()) : null;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (numValueOf == null) {
                    return null;
                }
                int iIntValue = numValueOf.intValue();
                List list2 = l32.v.B;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if ((((Number) ((p51.k) obj2).CG).intValue() & iIntValue) != 0) {
                        arrayList2.add(obj2);
                    }
                }
                int size = arrayList2.size();
                int i24 = 0;
                int iIntValue2 = 0;
                while (i24 < size) {
                    Object obj3 = arrayList2.get(i24);
                    i24++;
                    iIntValue2 |= ((Number) ((p51.k) obj3).CF).intValue();
                }
                return Integer.valueOf(iIntValue2);
            case 14:
                l33.r rVar = (l33.r) obj;
                if (!rVar.R) {
                    rVar.R = true;
                    rVar.D.B4(rVar);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return String.format(Locale.US, "Feature \"%s\" is being registered, but no SDK instance is available. Make sure the SDK is properly initialized.", Arrays.copyOf(new Object[]{((l92.f) obj).getName()}, 1));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((m00.w) obj).R.clear();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                m1.br brVar = (m1.br) obj;
                if (!((Boolean) brVar.J.getValue()).booleanValue() && (vVar = brVar.D) != null) {
                    vVar.V();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                m1.cv cvVar = (m1.cv) obj;
                m1.bf bfVar = cvVar.K6;
                n2.d dVar2 = bfVar != null ? (n2.d) bfVar.B.getValue() : null;
                if (!p70.q.H(cvVar.KD, dVar2)) {
                    cvVar.KD = dVar2;
                    n2.d dVar3 = cvVar.KC;
                    if (dVar3 != null) {
                        cvVar.FP(cvVar.K4, dVar3, dVar2);
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                b59.v vVar2 = (b59.v) obj;
                m11.d dVar4 = (m11.d) vVar2.CJ;
                File file2 = (File) vVar2.CG;
                File file3 = (File) vVar2.CH;
                l90.d dVar5 = l90.d.CH;
                l90.d dVar6 = l90.d.CG;
                l90.f fVar3 = dVar4.B;
                boolean zW = k26.b4.W(file2, fVar3);
                l90.f fVar4 = dVar4.B;
                if (zW) {
                    boolean zB8 = k26.b4.B8(file2, fVar4);
                    l90.f fVar5 = dVar4.B;
                    if (zB8) {
                        if (!k26.b4.W(file3, fVar5)) {
                            if (k26.b4.BF(file3, fVar3)) {
                                fileArrBC = k26.b4.BC(file2, fVar3);
                                if (fileArrBC == null) {
                                    fileArrBC = new File[0];
                                }
                                length = fileArrBC.length;
                                while (i < length) {
                                    file = fileArrBC[i];
                                    File file4 = new File(file3, file.getName());
                                    boolValueOf = Boolean.FALSE;
                                    try {
                                        boolValueOf = Boolean.valueOf(file.renameTo(file4));
                                    } catch (SecurityException e14) {
                                        l90.c.B(fVar3, 5, p52.v.T(dVar6, dVar5), new m06.c(file, (byte) 2), e14, null, 48);
                                    } catch (Exception e97) {
                                        l90.c.B(fVar3, 5, p52.v.T(dVar6, dVar5), new m06.c(file, (byte) 3), e97, null, 48);
                                    }
                                    if (!boolValueOf.booleanValue()) {
                                        z = false;
                                    }
                                }
                            } else {
                                l90.c.B(dVar4.B, 5, p52.v.T(dVar6, dVar5), new ll(file2, (byte) 4), null, null, 56);
                                z = false;
                            }
                            break;
                        } else if (k26.b4.B8(file3, fVar3)) {
                            fileArrBC = k26.b4.BC(file2, fVar3);
                            if (fileArrBC == null) {
                                fileArrBC = new File[0];
                            }
                            length = fileArrBC.length;
                            for (int i39 = 0; i39 < length; i39++) {
                                file = fileArrBC[i39];
                                File file5 = new File(file3, file.getName());
                                boolValueOf = Boolean.FALSE;
                                boolValueOf = Boolean.valueOf(file.renameTo(file5));
                                if (!boolValueOf.booleanValue()) {
                                    z = false;
                                }
                            }
                        } else {
                            l90.c.B(dVar4.B, 5, p52.v.T(dVar6, dVar5), new ll(file3, (byte) 5), null, null, 56);
                            z = false;
                        }
                    } else {
                        l90.c.B(fVar5, 5, p52.v.T(dVar6, dVar5), new ll(file2, (byte) 3), null, null, 56);
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                l90.c.C(fVar4, 3, dVar6, new ll(file2, (byte) 2), null, false, null, 56);
                z = true;
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                mz mzVar = (mz) obj;
                mzVar.B = false;
                HashSet hashSet = new HashSet();
                d0.bn bnVar = (d0.bn) mzVar.G;
                if (bnVar != null) {
                    Object[] objArr = bnVar.B;
                    int i100 = bnVar.C;
                    for (int i101 = 0; i101 < i100; i101++) {
                        m3.b9 b9Var = (m3.b9) objArr[i101];
                        d0.bn bnVar2 = (d0.bn) mzVar.H;
                        if (bnVar2 == null) {
                            bnVar2 = new d0.bn();
                            mzVar.H = bnVar2;
                        }
                        m2.g gVar = (m2.g) bnVar2.K(i101);
                        j6.v vVar3 = (j6.v) b9Var.KN.K;
                        if (vVar3.K2) {
                            mz.J(vVar3, gVar);
                        }
                    }
                    bnVar.G();
                    d0.bn bnVar3 = (d0.bn) mzVar.H;
                    if (bnVar3 != null) {
                        bnVar3.G();
                    }
                }
                d0.bn bnVar4 = (d0.bn) mzVar.D;
                if (bnVar4 != null) {
                    Object[] objArr2 = bnVar4.B;
                    int i102 = bnVar4.C;
                    for (int i103 = 0; i103 < i102; i103++) {
                        m3.c cVar2 = (m3.c) objArr2[i103];
                        d0.bn bnVar5 = (d0.bn) mzVar.F;
                        if (bnVar5 == null) {
                            bnVar5 = new d0.bn();
                            mzVar.F = bnVar5;
                        }
                        m2.g gVar2 = (m2.g) bnVar5.K(i103);
                        if (cVar2.K2) {
                            mz.J(cVar2, gVar2);
                        }
                    }
                    bnVar4.G();
                    d0.bn bnVar6 = (d0.bn) mzVar.F;
                    if (bnVar6 != null) {
                        bnVar6.G();
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((m3.c) it2.next()).FR();
                }
                return p51.b2.B;
            case 21:
                return z7.d.R("BackPressuredBlockingQueue reached capacity:", ((m20.d) obj).CK);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((m3.c) obj).K3.getClass();
                throw new ClassCastException();
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Float.valueOf(((d59.q) obj).B.getFloat("dd_profiling_sample_rate", -1.0f));
            case 24:
                return e8.l.W("Unable to clear the NDK crash report file: ", ((File) ((c26.t) obj).CL).getAbsolutePath());
            case 25:
                m51.d dVar7 = (m51.d) obj;
                return dVar7 == null ? "Continuous profiling skipped: awaiting quota decision." : String.format(Locale.US, "Continuous profiling skipped: quota denied (reason=%s).", Arrays.copyOf(new Object[]{tk.B(dVar7.C)}, 1));
            case 26:
                return String.format(Locale.US, "Quota check network error: %s", Arrays.copyOf(new Object[]{((IOException) obj).getMessage()}, 1));
            case 27:
                com.datadog.android.rum.internal.domain.scope.g gVar3 = (com.datadog.android.rum.internal.domain.scope.g) obj;
                return new m67.q(gVar3.Z, gVar3.X, gVar3.C);
            case 28:
                m76.b bVar2 = (m76.b) obj;
                long j30 = bVar2.CK;
                bVar2.CF.getClass();
                return new m68.d(j30);
            default:
                return (p3) obj;
        }
    }
}
