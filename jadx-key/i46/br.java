package i46;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import h94.c2;
import i62.c7;
import i62.c9;
import i93.cc;
import i94.c4;
import j11.ct;
import j25.dp;
import j77.d8;
import j77.d9;
import j77.dl;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
import k07.dj;
import k09.f8;
import k09.p9;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class br implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ br(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0276 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0278 A[Catch: all -> 0x0281, LOOP:3: B:106:0x0243->B:117:0x0278, LOOP_END, TryCatch #1 {all -> 0x0281, blocks: (B:104:0x022f, B:106:0x0243, B:108:0x0253, B:111:0x025f, B:113:0x0268, B:114:0x0270, B:117:0x0278, B:118:0x027b), top: B:231:0x022f }] */
    /* JADX WARN: Code duplicated, block: B:250:0x027b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.b
    public final Object invoke() throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        byte[] bArr;
        Double d;
        String strQ6;
        byte b = 0;
        Object[] objArr = 0;
        switch (this.CF) {
            case 0:
                i52.j jVar = (i52.j) ((bs) this.CG).C.invoke();
                synchronized (jVar.D) {
                    try {
                        jVar.D.B = true;
                        Set setD = jVar.B.D();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : setD) {
                            if (p79.b5.C5((String) obj, "opening.", false)) {
                                arrayList.add(obj);
                            }
                        }
                        jVar.C(arrayList, true);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return p51.b2.B;
            case 1:
                return h01.bq.B3((Application) this.CG);
            case 2:
                c7 c7Var = (c7) this.CG;
                g67.h hVar = c7Var.D;
                g21.k kVar = c7Var.C.B;
                c9.C.getClass();
                boolean z = false;
                if (g21.p.N(kVar, c9.L()) && hVar.Q() && g66.b3.B(hVar.G(), c7Var.F.F) != null && ((Boolean) c7Var.G.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                return Boolean.valueOf(((c4) this.CG).B);
            case 4:
                String str = (String) ((g12.s) this.CG).CJ;
                String str2 = null;
                if (str != null) {
                    try {
                        bArr = new byte[65536];
                        FileInputStream fileInputStream = new FileInputStream(new File(str));
                        try {
                            fileInputStream.read(bArr);
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                p65.b.B(fileInputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        bArr = null;
                    }
                    if (bArr != null) {
                        str2 = new String(bArr, p79.c.F);
                    }
                }
                return str2 == null ? "" : str2;
            case 5:
                p51.h hVar2 = (p51.h) this.CG;
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (TrustManager trustManager : trustManagers) {
                    if (trustManager instanceof X509ExtendedTrustManager) {
                        arrayList2.add(trustManager);
                    }
                }
                X509ExtendedTrustManager x509ExtendedTrustManager = (X509ExtendedTrustManager) p52.b2.D7(arrayList2);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new j07.b6[]{new j07.b6(x509ExtendedTrustManager, (i26.d) hVar2.getValue())}, null);
                return sSLContext.getSocketFactory();
            case 6:
                ct ctVar = (ct) this.CG;
                synchronized (ct.L) {
                    try {
                        SharedPreferences sharedPreferences = ((j11.b) ctVar.B).B.getSharedPreferences(ctVar.J, 0);
                        sharedPreferences.getClass();
                        i58.q qVar = new i58.q(sharedPreferences);
                        if (((j11.b) ctVar.B).B(ctVar.K)) {
                            if (!sharedPreferences.contains("token")) {
                                i58.q qVarC = ((j11.b) ctVar.B).C(ctVar.K);
                                if (qVarC != null) {
                                    if (!i93.b7.T(qVar, "TrustedDeviceTokenStorage: could not copy the encrypted trusted-device row to unencrypted storage; this instance stays unusable, and the encrypted file is kept for the next open to retry", new d57.j(qVarC, (byte) 1))) {
                                        i58.p pVarB = qVar.B();
                                        pVarB.B.clear();
                                        pVarB.C();
                                    }
                                }
                                return null;
                            }
                            j11.c9 c9Var = ctVar.B;
                            String str3 = ctVar.K;
                            j11.b7.D(str3, "TrustedDeviceTokenStorage encrypted-row import (retried at the next app start)", new j03.n(c9Var, (Object) str3, (byte) 7));
                        }
                        return qVar;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 7:
                return Boolean.valueOf(dp.B(((j25.bj) this.CG).C));
            case 8:
                return j29.b8.C(((j29.b6) this.CG).C);
            case 9:
                j3.c cVar = (j3.c) this.CG;
                j3.m mVar = cVar.CF;
                Object obj2 = cVar.CJ;
                if (obj2 != null) {
                    return mVar.C(cVar, obj2);
                }
                p99.d.B3("Value should be initialized");
                return null;
            case 10:
                b81.j jVar2 = ((j3.l) this.CG).CH;
                if (jVar2 == null) {
                    return null;
                }
                Bundle bundleB = q2.f.B((p51.k[]) Arrays.copyOf(new p51.k[0], 0));
                jVar2.C(bundleB);
                if (b81.d.J(bundleB)) {
                    return null;
                }
                return bundleB;
            case 11:
                j4.b3 b3Var = (j4.b3) this.CG;
                do {
                    synchronized (b3Var.J) {
                        try {
                            if (!b3Var.D) {
                                b3Var.D = true;
                                try {
                                    i0.c cVar2 = b3Var.H;
                                    Object[] objArr2 = cVar2.CF;
                                    int i = cVar2.CH;
                                    for (int i24 = 0; i24 < i; i24++) {
                                        try {
                                            j4.b2 b2Var = (j4.b2) objArr2[i24];
                                            d0.bv bvVar = b2Var.K;
                                            p69.g gVar = b2Var.B;
                                            Object[] objArr3 = bvVar.C;
                                            long[] jArr = bvVar.B;
                                            int length = jArr.length - 2;
                                            int i39 = 0;
                                            if (length >= 0) {
                                                while (true) {
                                                    long j = jArr[i39];
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i100 = 8 - ((~(i39 - length)) >>> 31);
                                                        for (int i101 = 0; i101 < i100; i101++) {
                                                            if ((255 & j) < 128) {
                                                                gVar.invoke(objArr3[(i39 << 3) + i101]);
                                                            }
                                                            j >>= 8;
                                                        }
                                                        if (i100 == 8) {
                                                            if (i39 != length) {
                                                                i39++;
                                                            }
                                                        }
                                                    } else if (i39 != length) {
                                                        i39++;
                                                    }
                                                }
                                            }
                                            bvVar.C();
                                        } catch (Throwable th5) {
                                            th = th5;
                                            b3Var.D = false;
                                            throw th;
                                        }
                                    }
                                    b3Var.D = false;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                        } catch (Throwable th7) {
                            throw th7;
                        }
                    }
                } while (b3Var.D());
                return p51.b2.B;
            case 12:
                j66.b bVar = (j66.b) ((c2) this.CG).invoke();
                double dH = 0.0d;
                if (bVar != null) {
                    g21.k kVar2 = bVar.B;
                    i43.c.C.getClass();
                    i43.b bVar2 = (i43.b) g21.p.Q(kVar2, i43.c.J(), g51.p.B(i43.b.class), null);
                    double dDoubleValue = 0.0d;
                    if (bVar2 != null && (d = bVar2.P) != null) {
                        dDoubleValue = d.doubleValue();
                    }
                    dH = p76.v.H(dDoubleValue, 0.0d, 0.1d);
                }
                return Double.valueOf(dH);
            case 13:
                j70.q qVar2 = (j70.q) this.CG;
                return qVar2.C(qVar2.N, "queue memory", new c67.m(qVar2, objArr == true ? 1 : 0, (byte) 17));
            case 14:
                return new i22.bz((q14.c) ((p51.p) ((m06.d) this.CG).CF).getValue(), "https://api3.siftscience.com/");
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g21.k kVar3 = ((j73.k) this.CG).B.B;
                j73.bh.C.getClass();
                j74.b bVar3 = (j74.b) g21.p.Q(kVar3, j73.bh.P(), cc.BT(), g59.z.CG);
                List<j74.b.C0023b> list = bVar3 != null ? bVar3.B : null;
                if (list == null) {
                    list = p52.b9.CF;
                }
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(list, 10));
                for (j74.b.C0023b c0023b : list) {
                    String strT = c0023b.T();
                    String strX0 = c0023b.X0();
                    if (strX0 == null || p79.x.D1(strX0) || p79.x.CF(strX0, "@i18n:", false)) {
                        strX0 = null;
                    }
                    arrayList3.add(new j73.l(strT, strX0));
                }
                return arrayList3;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                j73.z zVar = (j73.z) this.CG;
                return zVar.B.C(new j73.t(zVar, b));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g21.k kVar4 = ((j73.j) this.CG).B;
                j73.bh.C.getClass();
                j75.m mVar2 = (j75.m) g21.p.J(kVar4, j73.bh.X(), i94.b.BC(), g59.z.CH);
                if (mVar2 == null) {
                    return null;
                }
                if (!mVar2.B) {
                    mVar2 = null;
                }
                if (mVar2 != null) {
                    return mVar2.B39();
                }
                return null;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((InputConnection) this.CG).finishComposingText();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                dl dlVar = (dl) this.CG;
                boolean z8 = false;
                if ((dlVar.P9() == d9.CG || dlVar.P9() == d9.CH) && ((Boolean) dlVar.JX.invoke()).booleanValue() && dlVar.PL()) {
                    z8 = true;
                }
                String str4 = (String) dlVar.KG.getValue();
                if (str4 == null) {
                    str4 = "";
                }
                if (z8) {
                    strQ6 = dlVar.Q6();
                    if (p79.x.D1(strQ6)) {
                        strQ6 = null;
                    }
                } else {
                    strQ6 = null;
                }
                return new d8(str4, strQ6);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return ((j73.b5) this.CG).Q();
            case 21:
                j86.bt btVar = (j86.bt) this.CG;
                return new p51.k(btVar.B.C.invoke(), btVar.G.invoke());
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                LinkedHashSet linkedHashSetP = ((g56.b9) ((g56.g) this.CG)).P();
                return linkedHashSetP == null ? p52.bc_.CF : linkedHashSetP;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return Boolean.valueOf(((j91.b) this.CG).B.getPackageManager().hasSystemFeature("android.hardware.telephony"));
            case 24:
                return (ByteBuffer) this.CG;
            case 25:
                k0.j jVar3 = (k0.j) this.CG;
                k0.b0 b0Var = jVar3.K5;
                if (b0Var == null) {
                    b0Var = new k0.b0();
                    jVar3.K5 = b0Var;
                }
                if (b0Var.C == null) {
                    k3.f fVar = ((m4.b2) m3.d.X(jVar3)).KG;
                    b0Var.F();
                    b0Var.C = fVar;
                }
                return b0Var;
            case 26:
                return Boolean.valueOf(((dj) this.CG).B() != null);
            case 27:
                g21.k kVar5 = ((p9) this.CG).B;
                j95.c.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar5, j95.c.Z()));
            case 28:
                ((k1.b8) this.CG).FR();
                return p51.b2.B;
            default:
                return Boolean.valueOf(((k01.b1) ((f8) this.CG)).B7(j99.f.HealthConnect));
        }
    }
}
