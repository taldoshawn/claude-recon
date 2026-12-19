package l32;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.text.MeasuredText;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.ext.SdkExtensions;
import b19.c2;
import com.google.common.base.VerifyException;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import d68.d9;
import h9.bf;
import j84.b52;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import k3.bm;
import k3.bn;
import k3.bp;
import k63.cl;
import l19.d5;
import l19.s6;
import l19.s7;
import l70.b6;
import l70.b8;
import m4.cm;
import m90.l2;
import m93.b3;
import m93.b4;
import m93.b7;
import o73.bs;
import okhttp3.OkHttpClient;
import p37.b5;
import p52.b9;
import p52.bl;
import u9.bq;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b0 {
    public static final long B(float f, boolean z, boolean z8) {
        return (((z ? 1L : 0L) | (z8 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    public static long B0(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public static int B1(bs bsVar, int i, byte[] bArr, int i24, int i39, o73.b0 b0Var, c2 c2Var) throws InvalidProtocolBufferException {
        Object objF = bsVar.F();
        int iC6 = C6(objF, bsVar, bArr, i24, i39, c2Var);
        bsVar.C(objF);
        c2Var.D = objF;
        b0Var.add(objF);
        while (iC6 < i39) {
            int iB9 = B9(bArr, iC6, c2Var);
            if (i != c2Var.C) {
                break;
            }
            Object objF2 = bsVar.F();
            iC6 = C6(objF2, bsVar, bArr, iB9, i39, c2Var);
            bsVar.C(objF2);
            c2Var.D = objF2;
            b0Var.add(objF2);
        }
        return iC6;
    }

    public static int B2(bq bqVar, int i, byte[] bArr, int i24, int i39, u9.b1 b1Var, u9.d dVar) throws androidx.glance.appwidget.protobuf.InvalidProtocolBufferException {
        androidx.glance.appwidget.protobuf.j jVarF = bqVar.F();
        int iC7 = C7(jVarF, bqVar, bArr, i24, i39, dVar);
        bqVar.C(jVarF);
        dVar.D = jVarF;
        b1Var.add(jVarF);
        while (iC7 < i39) {
            int iBB = BB(bArr, iC7, dVar);
            if (i != dVar.B) {
                break;
            }
            androidx.glance.appwidget.protobuf.j jVarF2 = bqVar.F();
            iC7 = C7(jVarF2, bqVar, bArr, iBB, i39, dVar);
            bqVar.C(jVarF2);
            dVar.D = jVarF2;
            b1Var.add(jVarF2);
        }
        return iC7;
    }

    public static int B3(byte[] bArr, int i, c2 c2Var) throws InvalidProtocolBufferException {
        int iB9 = B9(bArr, i, c2Var);
        int i24 = c2Var.C;
        if (i24 < 0) {
            throw InvalidProtocolBufferException.G();
        }
        if (i24 == 0) {
            c2Var.D = "";
            return iB9;
        }
        c2Var.D = new String(bArr, iB9, i24, o73.b1.B);
        return i24 + iB9;
    }

    public static int B4(byte[] bArr, int i, c2 c2Var) throws InvalidProtocolBufferException {
        int iB9 = B9(bArr, i, c2Var);
        int i24 = c2Var.C;
        if (i24 < 0) {
            throw InvalidProtocolBufferException.G();
        }
        if (i24 == 0) {
            c2Var.D = "";
            return iB9;
        }
        c2Var.D = com.google.crypto.tink.shaded.protobuf.s.B.K(bArr, iB9, i24);
        return i24 + iB9;
    }

    public static int B5(int i, byte[] bArr, int i24, int i39, androidx.glance.appwidget.protobuf.q qVar, u9.d dVar) throws androidx.glance.appwidget.protobuf.InvalidProtocolBufferException {
        if ((i >>> 3) == 0) {
            throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.B();
        }
        int i100 = i & 7;
        if (i100 == 0) {
            int iBG = BG(bArr, i24, dVar);
            qVar.F(i, Long.valueOf(dVar.C));
            return iBG;
        }
        if (i100 == 1) {
            qVar.F(i, Long.valueOf(B0(bArr, i24)));
            return i24 + 8;
        }
        if (i100 == 2) {
            int iBB = BB(bArr, i24, dVar);
            int i101 = dVar.B;
            if (i101 < 0) {
                throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.F();
            }
            if (i101 > bArr.length - iBB) {
                throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.H();
            }
            if (i101 == 0) {
                qVar.F(i, u9.k.CG);
            } else {
                qVar.F(i, u9.k.G(bArr, iBB, i101));
            }
            return iBB + i101;
        }
        if (i100 != 3) {
            if (i100 != 5) {
                throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.B();
            }
            qVar.F(i, Integer.valueOf(X(bArr, i24)));
            return i24 + 4;
        }
        androidx.glance.appwidget.protobuf.q qVarD = androidx.glance.appwidget.protobuf.q.D();
        int i102 = (i & (-8)) | 4;
        int i103 = dVar.F + 1;
        dVar.F = i103;
        int i104 = 0;
        if (i103 >= 100) {
            throw new androidx.glance.appwidget.protobuf.InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (i24 < i39) {
            i24 = BB(bArr, i24, dVar);
            i104 = dVar.B;
            if (i104 == i102) {
                break;
            }
            i24 = B5(i104, bArr, i24, i39, qVarD, dVar);
        }
        dVar.F--;
        if (i24 > i39 || i104 != i102) {
            throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.G();
        }
        qVar.F(i, qVarD);
        return i24;
    }

    public static int B6(int i, byte[] bArr, int i24, int i39, com.google.crypto.tink.shaded.protobuf.p pVar, c2 c2Var) throws InvalidProtocolBufferException {
        if ((i >>> 3) == 0) {
            throw InvalidProtocolBufferException.B();
        }
        int i100 = i & 7;
        if (i100 == 0) {
            int iBF = BF(bArr, i24, c2Var);
            pVar.F(i, Long.valueOf(c2Var.B));
            return iBF;
        }
        if (i100 == 1) {
            pVar.F(i, Long.valueOf(Z(bArr, i24)));
            return i24 + 8;
        }
        if (i100 == 2) {
            int iB9 = B9(bArr, i24, c2Var);
            int i101 = c2Var.C;
            if (i101 < 0) {
                throw InvalidProtocolBufferException.G();
            }
            if (i101 > bArr.length - iB9) {
                throw InvalidProtocolBufferException.J();
            }
            if (i101 == 0) {
                pVar.F(i, o73.j.CG);
            } else {
                pVar.F(i, o73.j.G(bArr, iB9, i101));
            }
            return iB9 + i101;
        }
        if (i100 != 3) {
            if (i100 != 5) {
                throw InvalidProtocolBufferException.B();
            }
            pVar.F(i, Integer.valueOf(W(bArr, i24)));
            return i24 + 4;
        }
        com.google.crypto.tink.shaded.protobuf.p pVarD = com.google.crypto.tink.shaded.protobuf.p.D();
        int i102 = (i & (-8)) | 4;
        int i103 = 0;
        while (i24 < i39) {
            i24 = B9(bArr, i24, c2Var);
            i103 = c2Var.C;
            if (i103 == i102) {
                break;
            }
            i24 = B6(i103, bArr, i24, i39, pVarD, c2Var);
        }
        if (i24 > i39 || i103 != i102) {
            throw InvalidProtocolBufferException.H();
        }
        pVar.F(i, pVarD);
        return i24;
    }

    public static int B7(int i, byte[] bArr, int i24, c2 c2Var) {
        int i39;
        byte b;
        int i100 = i & 127;
        int i101 = i24 + 1;
        byte b44 = bArr[i24];
        if (b44 >= 0) {
            c2Var.C = (b44 << 7) | i100;
            return i101;
        }
        int i102 = i100 | ((b44 & 127) << 7);
        int i103 = i24 + 2;
        byte b56 = bArr[i101];
        if (b56 >= 0) {
            c2Var.C = (b56 << 14) | i102;
            return i103;
        }
        int i104 = i102 | ((b56 & 127) << 14);
        int i105 = i24 + 3;
        byte b78 = bArr[i103];
        if (b78 >= 0) {
            c2Var.C = (b78 << 21) | i104;
            return i105;
        }
        int i106 = ((b78 & 127) << 21) | i104;
        int i107 = i24 + 4;
        byte b88 = bArr[i105];
        if (b88 >= 0) {
            c2Var.C = (b88 << 28) | i106;
            return i107;
        }
        int i108 = ((b88 & 127) << 28) | i106;
        do {
            i39 = i107 + 1;
            b = bArr[i107];
            i107 = i39;
        } while (b < 0);
        c2Var.C = i108;
        return i39;
    }

    public static int B8(int i, byte[] bArr, int i24, u9.d dVar) {
        int i39;
        byte b;
        int i100 = i & 127;
        int i101 = i24 + 1;
        byte b44 = bArr[i24];
        if (b44 >= 0) {
            dVar.B = (b44 << 7) | i100;
            return i101;
        }
        int i102 = i100 | ((b44 & 127) << 7);
        int i103 = i24 + 2;
        byte b56 = bArr[i101];
        if (b56 >= 0) {
            dVar.B = (b56 << 14) | i102;
            return i103;
        }
        int i104 = i102 | ((b56 & 127) << 14);
        int i105 = i24 + 3;
        byte b78 = bArr[i103];
        if (b78 >= 0) {
            dVar.B = (b78 << 21) | i104;
            return i105;
        }
        int i106 = ((b78 & 127) << 21) | i104;
        int i107 = i24 + 4;
        byte b88 = bArr[i105];
        if (b88 >= 0) {
            dVar.B = (b88 << 28) | i106;
            return i107;
        }
        int i108 = ((b88 & 127) << 28) | i106;
        do {
            i39 = i107 + 1;
            b = bArr[i107];
            i107 = i39;
        } while (b < 0);
        dVar.B = i108;
        return i39;
    }

    public static int B9(byte[] bArr, int i, c2 c2Var) {
        int i24 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return B7(b, bArr, i24, c2Var);
        }
        c2Var.C = b;
        return i24;
    }

    public static int BB(byte[] bArr, int i, u9.d dVar) {
        int i24 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return B8(b, bArr, i24, dVar);
        }
        dVar.B = b;
        return i24;
    }

    public static int BC(int i, byte[] bArr, int i24, int i39, o73.b0 b0Var, c2 c2Var) {
        o73.x xVar = (o73.x) b0Var;
        int iB9 = B9(bArr, i24, c2Var);
        xVar.D(c2Var.C);
        while (iB9 < i39) {
            int iB10 = B9(bArr, iB9, c2Var);
            if (i != c2Var.C) {
                break;
            }
            iB9 = B9(bArr, iB10, c2Var);
            xVar.D(c2Var.C);
        }
        return iB9;
    }

    public static int BD(int i, byte[] bArr, int i24, int i39, u9.b1 b1Var, u9.d dVar) {
        u9.x xVar = (u9.x) b1Var;
        int iBB = BB(bArr, i24, dVar);
        xVar.D(dVar.B);
        while (iBB < i39) {
            int iBB2 = BB(bArr, iBB, dVar);
            if (i != dVar.B) {
                break;
            }
            iBB = BB(bArr, iBB2, dVar);
            xVar.D(dVar.B);
        }
        return iBB;
    }

    public static int BF(byte[] bArr, int i, c2 c2Var) {
        int i24 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            c2Var.B = j;
            return i24;
        }
        int i39 = i + 2;
        byte b = bArr[i24];
        long j30 = (((long) (b & 127)) << 7) | (j & 127);
        int i100 = 7;
        while (b < 0) {
            b = bArr[i39];
            i100 += 7;
            j30 |= ((long) (b & 127)) << i100;
            i39++;
        }
        c2Var.B = j30;
        return i39;
    }

    public static int BG(byte[] bArr, int i, u9.d dVar) {
        int i24 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            dVar.C = j;
            return i24;
        }
        int i39 = i + 2;
        byte b = bArr[i24];
        long j30 = (((long) (b & 127)) << 7) | (j & 127);
        int i100 = 7;
        while (b < 0) {
            b = bArr[i39];
            i100 += 7;
            j30 |= ((long) (b & 127)) << i100;
            i39++;
        }
        dVar.C = j30;
        return i39;
    }

    public static final float BH(int i, h9.m mVar) {
        bf bfVar = (bf) mVar;
        return ((Resources) bfVar.Q(m4.bf.D)).getDimension(i) / ((o6.d) bfVar.Q(cm.H)).B();
    }

    public static void BJ(Canvas canvas) {
        canvas.disableZ();
    }

    public static void BK(Canvas canvas, int i, BlendMode blendMode) {
        canvas.drawColor(i, blendMode);
    }

    public static void BL(Canvas canvas, long j) {
        canvas.drawColor(j);
    }

    public static void BM(Canvas canvas, long j, BlendMode blendMode) {
        canvas.drawColor(j, blendMode);
    }

    public static void BN(Canvas canvas, RectF rectF, float f, float f22, RectF rectF2, float f59, float f83, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f, f22, rectF2, f59, f83, paint);
    }

    public static void BP(Canvas canvas, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    public static void BQ(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    public static void BR(Canvas canvas, MeasuredText measuredText, int i, int i24, int i39, int i100, float f, float f22, boolean z, Paint paint) {
        canvas.drawTextRun(measuredText, i, i24, i39, i100, f, f22, z, paint);
    }

    public static void BS(Canvas canvas) {
        canvas.enableZ();
    }

    public static final int BT(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static b7 BV(p01.f fVar) {
        try {
            p01.c cVarT = fVar.T("device");
            m93.b2 b2VarBC = cVarT != null ? l58.m.BC(cVarT.H()) : null;
            p01.c cVarT2 = fVar.T("os");
            b4 b4VarN = cVarT2 != null ? l6.f.N(cVarT2.H()) : null;
            p01.c cVarT3 = fVar.T("type");
            String strL = cVarT3 != null ? cVarT3.L() : null;
            String strL2 = fVar.T("status").L();
            String strL3 = fVar.T("message").L();
            p01.c cVarT4 = fVar.T("error");
            b3 b3VarR = cVarT4 != null ? l58.q.R(cVarT4.H()) : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ((p02.d) fVar.CF.entrySet()).iterator();
            while (((p02.h) it).hasNext()) {
                p02.j jVarB = ((p02.c) it).B();
                if (!p52.t.B9(b7.H, jVarB.getKey())) {
                    linkedHashMap.put(jVarB.getKey(), jVarB.getValue());
                }
            }
            if (strL != null && !strL.equals("log")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!p70.q.H(strL2, "error")) {
                throw new IllegalStateException("Check failed.");
            }
            strL3.getClass();
            return new b7(b2VarBC, b4VarN, strL3, b3VarR, linkedHashMap);
        } catch (IllegalStateException e) {
            m00.d.K("Unable to parse json into type Telemetry", e);
            return null;
        } catch (NullPointerException e14) {
            m00.d.K("Unable to parse json into type Telemetry", e14);
            return null;
        } catch (NumberFormatException e97) {
            m00.d.K("Unable to parse json into type Telemetry", e97);
            return null;
        }
    }

    public static final p76.d BW(p34.r rVar, b5 b5Var) {
        return new p76.d(rVar.Q().C() - (((double) (b5Var.D() / b5Var.B)) * rVar.Q().D()), (((double) ((b5Var.D + b5Var.G) / b5Var.B)) * rVar.Q().D()) + rVar.Q().B());
    }

    public static final p76.d BX(p34.r rVar, b5 b5Var, k2.f fVar, float f) {
        double dK = BW(rVar, b5Var).CF + (((double) ((rVar.K() * f) / b5Var.B)) * rVar.Q().D());
        return new p76.d(dK, (((double) ((fVar.D - fVar.B) / b5Var.B)) * rVar.Q().D()) + dK);
    }

    public static final boolean BZ() {
        return SdkExtensions.getExtensionVersion(34) >= 13;
    }

    public static final boolean C0() {
        return SdkExtensions.getExtensionVersion(34) >= 15;
    }

    public static boolean C1(k3.bq bqVar, float f, float f22) {
        if (bqVar instanceof bn) {
            k2.f fVar = ((bn) bqVar).B;
            if (fVar.B <= f && f < fVar.D && fVar.C <= f22 && f22 < fVar.F) {
                return true;
            }
        } else {
            if (!(bqVar instanceof bp)) {
                if (bqVar instanceof bm) {
                    return C2(((bm) bqVar).B, f, f22);
                }
                o80.k.X();
                return false;
            }
            k2.g gVar = ((bp) bqVar).B;
            float f59 = gVar.B;
            long j = gVar.H;
            long j30 = gVar.K;
            long j60 = gVar.J;
            float f83 = gVar.F;
            float f100 = gVar.C;
            float f101 = gVar.D;
            long j68 = gVar.G;
            if (f >= f59 && f < f101 && f22 >= f100 && f22 < f83) {
                int i = (int) (j68 >> 32);
                int i24 = (int) (j >> 32);
                if (Float.intBitsToFloat(i) + Float.intBitsToFloat(i24) <= gVar.D()) {
                    int i39 = (int) (j30 >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i39);
                    int i100 = (int) (j60 >> 32);
                    if (Float.intBitsToFloat(i100) + fIntBitsToFloat <= gVar.D()) {
                        int i101 = (int) (j68 & 4294967295L);
                        int i102 = (int) (j30 & 4294967295L);
                        if (Float.intBitsToFloat(i101) + Float.intBitsToFloat(i102) <= gVar.C()) {
                            int i103 = (int) (j & 4294967295L);
                            int i104 = (int) (j60 & 4294967295L);
                            if (Float.intBitsToFloat(i103) + Float.intBitsToFloat(i104) <= gVar.C()) {
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i) + f59;
                                float fIntBitsToFloat3 = Float.intBitsToFloat(i101) + f100;
                                float fIntBitsToFloat4 = f101 - Float.intBitsToFloat(i24);
                                float fIntBitsToFloat5 = f100 + Float.intBitsToFloat(i103);
                                float fIntBitsToFloat6 = f101 - Float.intBitsToFloat(i100);
                                float fIntBitsToFloat7 = f83 - Float.intBitsToFloat(i104);
                                float fIntBitsToFloat8 = f83 - Float.intBitsToFloat(i102);
                                float fIntBitsToFloat9 = f59 + Float.intBitsToFloat(i39);
                                if (f < fIntBitsToFloat2 && f22 < fIntBitsToFloat3) {
                                    return C4(f, f22, gVar.G, fIntBitsToFloat2, fIntBitsToFloat3);
                                }
                                if (f < fIntBitsToFloat9 && f22 > fIntBitsToFloat8) {
                                    return C4(f, f22, gVar.K, fIntBitsToFloat9, fIntBitsToFloat8);
                                }
                                if (f > fIntBitsToFloat4 && f22 < fIntBitsToFloat5) {
                                    return C4(f, f22, gVar.H, fIntBitsToFloat4, fIntBitsToFloat5);
                                }
                                if (f <= fIntBitsToFloat6 || f22 <= fIntBitsToFloat7) {
                                    return true;
                                }
                                return C4(f, f22, gVar.J, fIntBitsToFloat6, fIntBitsToFloat7);
                            }
                        }
                    }
                }
                k3.l lVarB = k3.p.B();
                k3.l.G(lVarB, gVar);
                return C2(lVarB, f, f22);
            }
        }
        return false;
    }

    public static final boolean C2(k3.l lVar, float f, float f22) {
        float f59 = f - 0.005f;
        float f83 = f22 - 0.005f;
        float f100 = f + 0.005f;
        float f101 = f22 + 0.005f;
        k3.l lVarB = k3.p.B();
        if (Float.isNaN(f59) || Float.isNaN(f83) || Float.isNaN(f100) || Float.isNaN(f101)) {
            k3.p.C("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = lVarB.C;
        if (rectF == null) {
            rectF = new RectF();
            lVarB.C = rectF;
        }
        rectF.set(f59, f83, f100, f101);
        Path path = lVarB.B;
        RectF rectF2 = lVarB.C;
        rectF2.getClass();
        path.addRect(rectF2, k3.p.D(1));
        k3.l lVarB2 = k3.p.B();
        lVarB2.N(lVar, lVarB, 1);
        boolean zIsEmpty = lVarB2.B.isEmpty();
        lVarB2.Q();
        lVarB.Q();
        return !zIsEmpty;
    }

    public static final boolean C3(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static final boolean C4(float f, float f22, long j, float f59, float f83) {
        float f100 = f - f59;
        float f101 = f22 - f83;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f100 * f100) / (fIntBitsToFloat * fIntBitsToFloat)) + ((f101 * f101) / (fIntBitsToFloat2 * fIntBitsToFloat2)) <= 1.0f;
    }

    public static int C5(Object obj, bq bqVar, byte[] bArr, int i, int i24, int i39, u9.d dVar) throws androidx.glance.appwidget.protobuf.InvalidProtocolBufferException {
        androidx.glance.appwidget.protobuf.l lVar = (androidx.glance.appwidget.protobuf.l) bqVar;
        int i100 = dVar.F + 1;
        dVar.F = i100;
        if (i100 >= 100) {
            throw new androidx.glance.appwidget.protobuf.InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iB9 = lVar.B9(obj, bArr, i, i24, i39, dVar);
        dVar.F--;
        dVar.D = obj;
        return iB9;
    }

    public static int C6(Object obj, bs bsVar, byte[] bArr, int i, int i24, c2 c2Var) throws InvalidProtocolBufferException {
        int iB7 = i + 1;
        int i39 = bArr[i];
        if (i39 < 0) {
            iB7 = B7(i39, bArr, iB7, c2Var);
            i39 = c2Var.C;
        }
        if (i39 < 0 || i39 > i24 - iB7) {
            throw InvalidProtocolBufferException.J();
        }
        int i100 = i39 + iB7;
        bsVar.K(obj, bArr, iB7, i100, c2Var);
        c2Var.D = obj;
        return i100;
    }

    public static int C7(Object obj, bq bqVar, byte[] bArr, int i, int i24, u9.d dVar) throws androidx.glance.appwidget.protobuf.InvalidProtocolBufferException {
        int iB8 = i + 1;
        int i39 = bArr[i];
        if (i39 < 0) {
            iB8 = B8(i39, bArr, iB8, dVar);
            i39 = dVar.B;
        }
        if (i39 < 0 || i39 > i24 - iB8) {
            throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.H();
        }
        int i100 = dVar.F + 1;
        dVar.F = i100;
        if (i100 >= 100) {
            throw new androidx.glance.appwidget.protobuf.InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i101 = i39 + iB8;
        bqVar.L(obj, bArr, iB8, i101, dVar);
        dVar.F--;
        dVar.D = obj;
        return i101;
    }

    public static final w C8(boolean z) {
        return new w((l28.q) l28.p.B, new s7(z ? new s6(null, null) : null, 509), (d5) null, (m) null, false, (z) null, (p69.g) null, (j) null, 508);
    }

    public static final void C9(Comparable comparable, Comparable comparable2, Comparable comparable3, String str) {
        CC(comparable, comparable2, str);
        CD(comparable, comparable3, str);
    }

    public static final void CB(double d, String str) {
        if (d >= 0.0d) {
            return;
        }
        p99.d.B5(str.concat(" must not be negative"));
    }

    public static final void CC(Comparable comparable, Comparable comparable2, String str) {
        if (comparable.compareTo(comparable2) >= 0) {
            return;
        }
        throw new IllegalArgumentException((str + " must not be less than " + comparable2 + ", currently " + comparable + '.').toString());
    }

    public static final void CD(Comparable comparable, Comparable comparable2, String str) {
        if (comparable.compareTo(comparable2) <= 0) {
            return;
        }
        throw new IllegalArgumentException((str + " must not be more than " + comparable2 + ", currently " + comparable + '.').toString());
    }

    public static final void CF(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iB7 = bl.B7(p52.b3.B5(setEntrySet, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (String) entry.getKey());
        }
    }

    public static final String CG(String str, String str2) {
        String strSubstring;
        String strDF = p79.x.DF(p79.x.FM(p79.x.F5(str2, '|', "")).toString(), "|");
        int i = 0;
        for (int i24 = 0; i24 < strDF.length(); i24++) {
            if (strDF.charAt(i24) == '|') {
                i++;
            }
        }
        int i39 = ((strDF.length() != 0 ? 0 : 1) ^ 1) + i;
        int length = str.length();
        int i100 = 0;
        while (true) {
            strSubstring = str;
            if (i100 >= length) {
                break;
            }
            if (!l2.B4(str.charAt(i100))) {
                strSubstring = str.substring(0, i100);
                break;
            }
            i100++;
        }
        String strConcat = strDF.length() != 0 ? strDF.concat("|") : "";
        int iL = l36.b.L(str);
        if (iL < 1) {
            iL = 1;
        }
        int i101 = iL - i39;
        if (i101 < 0) {
            i101 = 0;
        }
        return j7.b.V(strSubstring, "|", strConcat, p79.b5.C0("---|", i101));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0092 A[FALL_THROUGH] */
    public static boolean CH(q83.f fVar) {
        char cM;
        if (!fVar.F()) {
            return false;
        }
        int i = 0;
        boolean z = true;
        if (fVar.K('<')) {
            while (fVar.F() && (cM = fVar.M()) != '\n' && cM != '<') {
                if (cM == '>') {
                    fVar.J();
                    return true;
                }
                if (cM == '\\') {
                    fVar.J();
                    char cM2 = fVar.M();
                    switch (cM2) {
                        case '!':
                        case '\"':
                        case '#':
                        case '$':
                        case '%':
                        case '&':
                        case '\'':
                        case '(':
                        case ')':
                        case '*':
                        case '+':
                        case ',':
                        case '-':
                        case '.':
                        case '/':
                            fVar.J();
                            break;
                        default:
                            switch (cM2) {
                                case ':':
                                case ';':
                                case '<':
                                case '=':
                                case '>':
                                case '?':
                                case '@':
                                    fVar.J();
                                    break;
                                default:
                                    switch (cM2) {
                                        case '[':
                                        case '\\':
                                        case ']':
                                        case '^':
                                        case '_':
                                        case '`':
                                            fVar.J();
                                            break;
                                        default:
                                            switch (cM2) {
                                                case '{':
                                                case '|':
                                                case '}':
                                                case '~':
                                                    break;
                                                default:
                                                    continue;
                                            }
                                            fVar.J();
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    fVar.J();
                }
            }
            return false;
        }
        while (fVar.F()) {
            char cM3 = fVar.M();
            if (cM3 == ' ') {
                return !z;
            }
            if (cM3 == '\\') {
                fVar.J();
                char cM4 = fVar.M();
                switch (cM4) {
                    default:
                        switch (cM4) {
                            default:
                                switch (cM4) {
                                    case '[':
                                    case '\\':
                                    case ']':
                                    case '^':
                                    case '_':
                                    case '`':
                                        break;
                                    default:
                                        switch (cM4) {
                                            case '{':
                                            case '|':
                                            case '}':
                                            case '~':
                                                break;
                                            default:
                                                continue;
                                        }
                                        break;
                                }
                            case ':':
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                            case '?':
                            case '@':
                                fVar.J();
                                break;
                        }
                    case '!':
                    case '\"':
                    case '#':
                    case '$':
                    case '%':
                    case '&':
                    case '\'':
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '/':
                        fVar.J();
                        break;
                }
            } else if (cM3 == '(') {
                i++;
                if (i > 32) {
                    return false;
                }
                fVar.J();
            } else if (cM3 != ')') {
                if (Character.isISOControl(cM3)) {
                    return !z;
                }
                fVar.J();
            } else {
                if (i == 0) {
                    return true;
                }
                i--;
                fVar.J();
            }
            z = false;
        }
        return true;
    }

    public static boolean CJ(q83.f fVar) {
        while (fVar.F()) {
            switch (fVar.M()) {
                case '[':
                    return false;
                case '\\':
                    fVar.J();
                    char cM = fVar.M();
                    switch (cM) {
                        case '!':
                        case '\"':
                        case '#':
                        case '$':
                        case '%':
                        case '&':
                        case '\'':
                        case '(':
                        case ')':
                        case '*':
                        case '+':
                        case ',':
                        case '-':
                        case '.':
                        case '/':
                            fVar.J();
                            break;
                        default:
                            switch (cM) {
                                case ':':
                                case ';':
                                case '<':
                                case '=':
                                case '>':
                                case '?':
                                case '@':
                                    fVar.J();
                                    break;
                                default:
                                    switch (cM) {
                                        case '[':
                                        case '\\':
                                        case ']':
                                        case '^':
                                        case '_':
                                        case '`':
                                            fVar.J();
                                            break;
                                        default:
                                            switch (cM) {
                                                case '{':
                                                case '|':
                                                case '}':
                                                case '~':
                                                    break;
                                                default:
                                                    continue;
                                            }
                                            fVar.J();
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
                case ']':
                    return true;
                default:
                    fVar.J();
                    break;
            }
        }
        return true;
    }

    public static boolean CK(q83.f fVar, char c) {
        while (fVar.F()) {
            char cM = fVar.M();
            if (cM == '\\') {
                fVar.J();
                char cM2 = fVar.M();
                switch (cM2) {
                    case '!':
                    case '\"':
                    case '#':
                    case '$':
                    case '%':
                    case '&':
                    case '\'':
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '/':
                        fVar.J();
                        break;
                    default:
                        switch (cM2) {
                            case ':':
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                            case '?':
                            case '@':
                                fVar.J();
                                break;
                            default:
                                switch (cM2) {
                                    case '[':
                                    case '\\':
                                    case ']':
                                    case '^':
                                    case '_':
                                    case '`':
                                        fVar.J();
                                        break;
                                    default:
                                        switch (cM2) {
                                            case '{':
                                            case '|':
                                            case '}':
                                            case '~':
                                                break;
                                            default:
                                                continue;
                                        }
                                        fVar.J();
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                if (cM == c) {
                    return true;
                }
                if (c == ')' && cM == '(') {
                    return false;
                }
                fVar.J();
            }
        }
        return true;
    }

    public static boolean CL(Activity activity, String str) {
        return activity.shouldShowRequestPermissionRationale(str);
    }

    public static final int CM(int i, int i24) {
        return ((-i24) >> 31) & (i >>> (32 - i24));
    }

    public static void CN(Object obj, String str, boolean z) {
        if (!z) {
            throw new VerifyException(l58.q.B0(str, obj));
        }
    }

    public static final Locale F(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (p70.q.H(localeForLanguageTag.toLanguageTag(), "und")) {
            System.err.println("The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }

    public static final String G(Object obj, Object obj2) {
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void H(double d, double d42) {
        if (d42 > d) {
            return;
        }
        p99.d.B5(G(Double.valueOf(d), Double.valueOf(d42)));
    }

    public static final void J(int i, int i24) {
        if (i24 > i) {
            return;
        }
        p99.d.B5(G(Integer.valueOf(i), Integer.valueOf(i24)));
    }

    public static final void K(long j, long j30) {
        if (j30 > j) {
            return;
        }
        p99.d.B5(G(Long.valueOf(j), Long.valueOf(j30)));
    }

    public static final q07.s M(List list) {
        p70.b7 b7Var = new p70.b7();
        b9 b9Var = b9.CF;
        b7Var.CF = new q07.s(b9Var, b9Var);
        ArrayList arrayList = new ArrayList();
        Iterator itS = c68.p.S(list);
        while (true) {
            ListIterator listIterator = ((p52.bm) itS).CG;
            if (!listIterator.hasPrevious()) {
                N(arrayList, b7Var);
                return (q07.s) b7Var.CF;
            }
            q07.s sVar = (q07.s) listIterator.previous();
            if (sVar.C.isEmpty()) {
                arrayList.add(sVar.B);
            } else {
                N(arrayList, b7Var);
                b7Var.CF = Q(sVar, (q07.s) b7Var.CF);
            }
        }
    }

    public static final void N(List list, p70.b7 b7Var) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        p53.d dVarP = p52.v.P();
        Iterator it = new p52.bn(list).iterator();
        while (true) {
            ListIterator listIterator = ((p52.bm) it).CG;
            if (!listIterator.hasPrevious()) {
                b7Var.CF = Q(new q07.s(p52.v.J(dVarP), b9.CF), (q07.s) b7Var.CF);
                arrayList.clear();
                return;
            }
            dVarP.addAll((List) listIterator.previous());
        }
    }

    public static final q07.s P(List list, List list2, List list3, q07.s sVar) {
        List list4 = sVar.B;
        q07.r rVar = (q07.r) p52.b2.C3(list4);
        p53.d dVarP = p52.v.P();
        dVarP.addAll(list);
        if (list2 == null) {
            dVarP.addAll(list4);
        } else if (rVar instanceof q07.l) {
            dVarP.add(new q07.l(p52.b2.CZ(list2, ((q07.l) rVar).B)));
            int iR = p52.v.R(list4);
            int i = 1;
            if (1 <= iR) {
                while (true) {
                    dVarP.add(list4.get(i));
                    if (i == iR) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            dVarP.add(new q07.l(list2));
            dVarP.addAll(list4);
        }
        dVarP.addAll(list3);
        return new q07.s(p52.v.J(dVarP), sVar.C);
    }

    public static final q07.s Q(q07.s sVar, q07.s sVar2) {
        List listS;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = null;
        for (q07.r rVar : sVar.B) {
            if (rVar instanceof q07.l) {
                if (arrayList3 != null) {
                    arrayList3.addAll(((q07.l) rVar).B);
                } else {
                    arrayList3 = new ArrayList(((q07.l) rVar).B);
                }
            } else if (rVar instanceof q07.b0) {
                arrayList2.add(rVar);
            } else {
                if (arrayList3 != null) {
                    arrayList.add(new q07.l(arrayList3));
                    arrayList.addAll(arrayList2);
                    arrayList2.clear();
                    arrayList3 = null;
                }
                arrayList.add(rVar);
            }
        }
        List list = sVar.C;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q07.s sVarQ = Q((q07.s) it.next(), sVar2);
            if (sVarQ.B.isEmpty()) {
                listS = sVarQ.C;
                if (listS.isEmpty()) {
                    listS = p52.v.S(sVarQ);
                }
            } else {
                listS = p52.v.S(sVarQ);
            }
            p52.b7.BB(arrayList4, listS);
        }
        boolean zIsEmpty = arrayList4.isEmpty();
        List list2 = arrayList4;
        if (zIsEmpty) {
            if (!sVar2.B.isEmpty()) {
                return P(arrayList, arrayList3, arrayList2, sVar2);
            }
            list2 = sVar2.C;
        }
        if ((arrayList3 != null || arrayList.isEmpty()) && (list2 == null || !list2.isEmpty())) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (p52.b2.C3(((q07.s) it2.next()).B) instanceof q07.l) {
                    ArrayList arrayList5 = new ArrayList(p52.b3.B5(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(P(b9.CF, arrayList3, arrayList2, (q07.s) it3.next()));
                    }
                    return new q07.s(arrayList, arrayList5);
                }
            }
        }
        if (arrayList3 != null) {
            arrayList.add(new q07.l(arrayList3));
        }
        arrayList.addAll(arrayList2);
        return new q07.s(arrayList, list2);
    }

    public static l60.j R(com.bumptech.glide.b bVar, List list) {
        l63.n gVar;
        l63.n bVar2;
        l67.b bVar3 = bVar.CG;
        e7.s sVar = bVar.CK;
        l60.g gVar2 = bVar.CJ;
        Context applicationContext = gVar2.getApplicationContext();
        h83.bl blVar = gVar2.J;
        l60.j jVar = new l60.j();
        Class<ParcelFileDescriptor> cls = ParcelFileDescriptor.class;
        Class<InputStream> cls2 = InputStream.class;
        l73.k kVar = new l73.k();
        d9 d9Var = jVar.J;
        synchronized (d9Var) {
            d9Var.CG.add(kVar);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            l73.v vVar = new l73.v();
            d9 d9Var2 = jVar.J;
            synchronized (d9Var2) {
                d9Var2.CG.add(vVar);
            }
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListG = jVar.G();
        l77.b bVar4 = new l77.b(applicationContext, arrayListG, bVar3, sVar);
        com.bumptech.glide.load.resource.bitmap.c cVar = new com.bumptech.glide.load.resource.bitmap.c(bVar3, new l71.g((byte) 5));
        l73.q qVar = new l73.q(jVar.G(), resources.getDisplayMetrics(), bVar3, sVar);
        byte b = 1;
        byte b44 = 0;
        if (i < 28 || !blVar.CF.containsKey(l60.d.class)) {
            gVar = new l73.g(qVar, b44);
            bVar2 = new l73.b(qVar, sVar, (byte) 2);
        } else {
            bVar2 = new l73.h((byte) 1);
            gVar = new l73.h((byte) 0);
        }
        if (i >= 28) {
            jVar.F("Animation", InputStream.class, Drawable.class, new l75.b(new b52(arrayListG, sVar), b));
            jVar.F("Animation", ByteBuffer.class, Drawable.class, new l75.b(new b52(arrayListG, sVar), b44));
        }
        l75.d dVar = new l75.d(applicationContext);
        l73.c cVar2 = new l73.c(sVar);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        l78.d dVar2 = new l78.d((byte) 1);
        byte b56 = 2;
        l78.d dVar3 = new l78.d(b56);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        jVar.C(ByteBuffer.class, new b6((byte) 5));
        jVar.C(InputStream.class, new p((Object) sVar, (byte) 10));
        jVar.F("Bitmap", ByteBuffer.class, Bitmap.class, gVar);
        jVar.F("Bitmap", InputStream.class, Bitmap.class, bVar2);
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            jVar.F("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new l73.g(qVar, (byte) 1));
        }
        jVar.F("Bitmap", AssetFileDescriptor.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.c(bVar3, new l71.g(b56)));
        jVar.F("Bitmap", ParcelFileDescriptor.class, Bitmap.class, cVar);
        b6 b6Var = b6.CG;
        jVar.B(Bitmap.class, Bitmap.class, b6Var);
        jVar.F("Bitmap", Bitmap.class, Bitmap.class, new l73.b1(b44));
        jVar.D(Bitmap.class, cVar2);
        jVar.F("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new l73.b(resources, gVar));
        jVar.F("BitmapDrawable", InputStream.class, BitmapDrawable.class, new l73.b(resources, bVar2));
        jVar.F("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new l73.b(resources, cVar));
        jVar.D(BitmapDrawable.class, new cl(bVar3, cVar2));
        jVar.F("Animation", InputStream.class, l77.d.class, new l77.l(arrayListG, bVar4, sVar));
        jVar.F("Animation", ByteBuffer.class, l77.d.class, bVar4);
        jVar.D(l77.d.class, new l71.g((byte) 7));
        jVar.B(l62.f.class, l62.f.class, b6Var);
        jVar.F("Bitmap", l62.f.class, Bitmap.class, new l73.d(bVar3));
        jVar.F("legacy_append", Uri.class, Drawable.class, dVar);
        jVar.F("legacy_append", Uri.class, Bitmap.class, new l73.b(dVar, bVar3, (byte) 1));
        byte b78 = 2;
        jVar.L(new l64.k(b78));
        jVar.B(File.class, ByteBuffer.class, new b6((byte) 6));
        jVar.B(File.class, InputStream.class, new l70.h(new b6((byte) 9)));
        jVar.F("legacy_append", File.class, File.class, new l73.b1(b78));
        byte b88 = 8;
        jVar.B(File.class, ParcelFileDescriptor.class, new l70.h(new b6(b88)));
        jVar.B(File.class, File.class, b6Var);
        jVar.L(new l64.q(sVar));
        if (!"robolectric".equals(str)) {
            jVar.L(new l64.k((byte) 1));
        }
        b18.l lVar = new b18.l(applicationContext, (byte) 4);
        b18.l lVar2 = new b18.l(applicationContext, b78);
        b18.l lVar3 = new b18.l(applicationContext, (byte) 3);
        Class cls3 = Integer.TYPE;
        jVar.B(cls3, InputStream.class, lVar);
        jVar.B(Integer.class, InputStream.class, lVar);
        jVar.B(cls3, AssetFileDescriptor.class, lVar2);
        jVar.B(Integer.class, AssetFileDescriptor.class, lVar2);
        jVar.B(cls3, Drawable.class, lVar3);
        jVar.B(Integer.class, Drawable.class, lVar3);
        jVar.B(Uri.class, InputStream.class, new b18.l(applicationContext, (byte) 7));
        jVar.B(Uri.class, AssetFileDescriptor.class, new b18.l(applicationContext, (byte) 6));
        l70.b4 b4Var = new l70.b4(resources, b78);
        l70.b4 b4Var2 = new l70.b4(resources, (byte) 0);
        l70.b4 b4Var3 = new l70.b4(resources, (byte) 1);
        jVar.B(Integer.class, Uri.class, b4Var);
        jVar.B(cls3, Uri.class, b4Var);
        jVar.B(Integer.class, AssetFileDescriptor.class, b4Var2);
        jVar.B(cls3, AssetFileDescriptor.class, b4Var2);
        jVar.B(Integer.class, InputStream.class, b4Var3);
        jVar.B(cls3, InputStream.class, b4Var3);
        jVar.B(String.class, InputStream.class, new p((byte) 8));
        jVar.B(Uri.class, InputStream.class, new p((byte) 8));
        jVar.B(String.class, InputStream.class, new b6((byte) 13));
        jVar.B(String.class, ParcelFileDescriptor.class, new b6((byte) 12));
        jVar.B(String.class, AssetFileDescriptor.class, new b6((byte) 11));
        byte b100 = 1;
        jVar.B(Uri.class, InputStream.class, new l70.b(applicationContext.getAssets(), b100));
        byte b101 = 0;
        jVar.B(Uri.class, AssetFileDescriptor.class, new l70.b(applicationContext.getAssets(), b101));
        jVar.B(Uri.class, InputStream.class, new b18.l(applicationContext, b88));
        jVar.B(Uri.class, InputStream.class, new b18.l(applicationContext, (byte) 9));
        if (i >= 29) {
            jVar.B(Uri.class, InputStream.class, new l71.c(applicationContext, cls2));
            jVar.B(Uri.class, ParcelFileDescriptor.class, new l71.c(applicationContext, cls));
        }
        byte b102 = 2;
        jVar.B(Uri.class, InputStream.class, new b8(contentResolver, b102));
        jVar.B(Uri.class, ParcelFileDescriptor.class, new b8(contentResolver, b100));
        jVar.B(Uri.class, AssetFileDescriptor.class, new b8(contentResolver, b101));
        jVar.B(Uri.class, InputStream.class, new b6((byte) 14));
        jVar.B(URL.class, InputStream.class, new l71.g(b101));
        jVar.B(Uri.class, File.class, new b18.l(applicationContext, (byte) 5));
        jVar.B(l70.k.class, InputStream.class, new p((byte) 11));
        jVar.B(byte[].class, ByteBuffer.class, new b6(b102));
        jVar.B(byte[].class, InputStream.class, new b6((byte) 4));
        jVar.B(Uri.class, Uri.class, b6Var);
        jVar.B(Drawable.class, Drawable.class, b6Var);
        jVar.F("legacy_append", Drawable.class, Drawable.class, new l73.b1(b100));
        byte b103 = 3;
        jVar.K(Bitmap.class, BitmapDrawable.class, new l70.b4(resources, b103));
        jVar.K(Bitmap.class, byte[].class, dVar2);
        jVar.K(Drawable.class, byte[].class, new l13.l(bVar3, dVar2, dVar3));
        jVar.K(l77.d.class, byte[].class, dVar3);
        com.bumptech.glide.load.resource.bitmap.c cVar3 = new com.bumptech.glide.load.resource.bitmap.c(bVar3, new l71.g(b103));
        jVar.F("legacy_append", ByteBuffer.class, Bitmap.class, cVar3);
        jVar.F("legacy_append", ByteBuffer.class, BitmapDrawable.class, new l73.b(resources, cVar3));
        Iterator it = ((ArrayList) list).iterator();
        if (it.hasNext()) {
            throw j7.b.Q(it);
        }
        return jVar;
    }

    public static final q39.c S(q20.k kVar) {
        return new q39.c((OkHttpClient) kVar);
    }

    public static int T(byte[] bArr, int i, c2 c2Var) throws InvalidProtocolBufferException {
        int iB9 = B9(bArr, i, c2Var);
        int i24 = c2Var.C;
        if (i24 < 0) {
            throw InvalidProtocolBufferException.G();
        }
        if (i24 > bArr.length - iB9) {
            throw InvalidProtocolBufferException.J();
        }
        if (i24 == 0) {
            c2Var.D = o73.j.CG;
            return iB9;
        }
        c2Var.D = o73.j.G(bArr, iB9, i24);
        return i24 + iB9;
    }

    public static int V(byte[] bArr, int i, u9.d dVar) throws androidx.glance.appwidget.protobuf.InvalidProtocolBufferException {
        int iBB = BB(bArr, i, dVar);
        int i24 = dVar.B;
        if (i24 < 0) {
            throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.F();
        }
        if (i24 > bArr.length - iBB) {
            throw androidx.glance.appwidget.protobuf.InvalidProtocolBufferException.H();
        }
        if (i24 == 0) {
            dVar.D = u9.k.CG;
            return iBB;
        }
        dVar.D = u9.k.G(bArr, iBB, i24);
        return i24 + iBB;
    }

    public static int W(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int X(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static long Z(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}
