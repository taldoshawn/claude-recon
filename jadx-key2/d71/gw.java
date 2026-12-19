package d71;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class gw extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 0;
    public final /* synthetic */ float CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw(d3.g gVar, float f, p90.b8 b8Var) {
        super(2, null);
        this.CK = gVar;
        this.CJ = f;
        this.CL = b8Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:35:0x020a  */
    /* JADX WARN: Code duplicated, block: B:36:0x020c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0215  */
    /* JADX WARN: Code duplicated, block: B:39:0x021a  */
    /* JADX WARN: Code duplicated, block: B:42:0x022a  */
    /* JADX WARN: Code duplicated, block: B:46:0x023f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0246  */
    /* JADX WARN: Code duplicated, block: B:52:0x0267  */
    /* JADX WARN: Code duplicated, block: B:61:0x025e A[SYNTHETIC] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object next;
        Integer num;
        Float fValueOf;
        int iIntValue;
        float width;
        float f;
        Iterator it;
        int iNextInt;
        float f22;
        byte b = this.CH;
        Object obj2 = this.CL;
        float f59 = this.CJ;
        Object obj3 = this.CK;
        switch (b) {
            case 0:
                k3.bd bdVar = (k3.bd) obj3;
                p51.j.F(obj);
                if (o6.h.D(f59, 0.0f) > 0) {
                    List list = h0.D;
                    k6.c cVar = new k6.c();
                    k3.c cVarB = k3.d.B(bdVar);
                    float width2 = ((k3.g) bdVar).B.getWidth();
                    Bitmap bitmap = ((k3.g) bdVar).B;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(width2)) << 32) | (((long) Float.floatToRawIntBits(bitmap.getHeight())) & 4294967295L);
                    k6.b bVar = cVar.CF;
                    o6.d dVar = bVar.B;
                    o6.r rVar = bVar.C;
                    k3.b0 b0Var = bVar.D;
                    long j = bVar.F;
                    bVar.B = (o6.d) obj2;
                    bVar.C = o6.r.CF;
                    bVar.D = cVarB;
                    bVar.F = jFloatToRawIntBits;
                    cVarB.B();
                    int iBX = cVar.BX(f59);
                    if (iBX < bitmap.getHeight() && iBX * 2 <= bitmap.getWidth()) {
                        int iBX2 = cVar.BX(h0.N);
                        int[] iArr = new int[bitmap.getWidth()];
                        k3.bd.B(bdVar, iArr, 0, iBX2, 0, 1, 106);
                        k6.h.CQ(cVar, k67.fq.BG(iArr, bitmap.getWidth(), 1), 0L, 0L, 0L, (((long) bitmap.getWidth()) << 32) | (((long) iBX2) & 4294967295L), 0.0f, null, 0, 1006);
                        k3.bd.B(bdVar, iArr, 0, iBX, 0, 1, 106);
                        k3.l lVarB = k3.p.B();
                        float f83 = iBX - iBX2;
                        k3.l.G(lVarB, f93.h.S(i3.b.Q(0L, cVar.J()).P(-iBX2), (((long) Float.floatToRawIntBits(f83)) << 32) | (((long) Float.floatToRawIntBits(f83)) & 4294967295L)));
                        j7.c cVar2 = cVar.CG;
                        long jS = cVar2.S();
                        cVar2.L().B();
                        try {
                            ((k6.d) cVar2.CG).B(lVarB, 0);
                            float f100 = iBX;
                            try {
                                k6.h.DJ(cVar, ((long) iArr[iBX2]) << 32, 0L, (((long) Float.floatToRawIntBits(f100)) & 4294967295L) | (Float.floatToRawIntBits(f100) << 32), 0.0f, null, null, 0, 122);
                                k6.h.DJ(cVar, ((long) iArr[(((k3.g) bdVar).B.getWidth() - 1) - iBX2]) << 32, (((long) Float.floatToRawIntBits(((k3.g) bdVar).B.getWidth() - iBX)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f100)) << 32) | (((long) Float.floatToRawIntBits(f100)) & 4294967295L), 0.0f, null, null, 0, 120);
                                d37.b5.B1(cVar2, jS);
                            } catch (Throwable th) {
                                th = th;
                                d37.b5.B1(cVar2, jS);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    cVarB.M();
                    bVar.B = dVar;
                    bVar.C = rVar;
                    bVar.D = b0Var;
                    bVar.F = j;
                }
                List list2 = h0.D;
                int[] iArr2 = new int[((k3.g) bdVar).B.getWidth()];
                Bitmap bitmap2 = ((k3.g) bdVar).B;
                p76.l lVarV = p76.v.V(p76.v.X(0, bitmap2.getHeight()), 6);
                Iterator it2 = lVarV.iterator();
                do {
                    next = null;
                    if (((p76.m) it2).CH) {
                        next = ((p52.bh) it2).next();
                    }
                    num = (Integer) next;
                    if (num != null) {
                        iIntValue = num.intValue();
                        width = bitmap2.getWidth() / 1.9047619f;
                        if (bitmap2.getHeight() <= width) {
                            fValueOf = null;
                        } else {
                            f = iIntValue;
                            if (f < width / 3.0f) {
                                fValueOf = Float.valueOf(0.0f);
                            } else {
                                it = p76.v.T(lVarV).iterator();
                                do {
                                    if (((p76.m) it).CH) {
                                        iNextInt = ((p52.bh) it).nextInt();
                                    } else {
                                        o80.k.B0("Collection contains no element matching the predicate.");
                                    }
                                } while (!h0.P(bdVar, iArr2, iNextInt));
                                if (iNextInt - iIntValue < width) {
                                    f22 = ((iIntValue + iNextInt) - width) / 2.0f;
                                } else {
                                    f22 = f - (width / 8.0f);
                                }
                                fValueOf = Float.valueOf(p76.v.J(f22 / (bitmap2.getHeight() - width), 0.0f, 1.0f));
                            }
                        }
                        if (fValueOf != null) {
                            ((k3.g) bdVar).B.prepareToDraw();
                            return fValueOf;
                        }
                    } else {
                        fValueOf = null;
                        if (fValueOf != null) {
                            ((k3.g) bdVar).B.prepareToDraw();
                            return fValueOf;
                        }
                    }
                    return null;
                } while (!h0.P(bdVar, iArr2, ((Number) next).intValue()));
                num = (Integer) next;
                if (num != null) {
                    iIntValue = num.intValue();
                    width = bitmap2.getWidth() / 1.9047619f;
                    if (bitmap2.getHeight() <= width) {
                        fValueOf = null;
                    } else {
                        f = iIntValue;
                        if (f < width / 3.0f) {
                            fValueOf = Float.valueOf(0.0f);
                        } else {
                            it = p76.v.T(lVarV).iterator();
                            do {
                                if (((p76.m) it).CH) {
                                    iNextInt = ((p52.bh) it).nextInt();
                                } else {
                                    o80.k.B0("Collection contains no element matching the predicate.");
                                }
                            } while (!h0.P(bdVar, iArr2, iNextInt));
                            if (iNextInt - iIntValue < width) {
                                f22 = ((iIntValue + iNextInt) - width) / 2.0f;
                            } else {
                                f22 = f - (width / 8.0f);
                            }
                            fValueOf = Float.valueOf(p76.v.J(f22 / (bitmap2.getHeight() - width), 0.0f, 1.0f));
                        }
                    }
                    if (fValueOf != null) {
                        ((k3.g) bdVar).B.prepareToDraw();
                        return fValueOf;
                    }
                } else {
                    fValueOf = null;
                    if (fValueOf != null) {
                        ((k3.g) bdVar).B.prepareToDraw();
                        return fValueOf;
                    }
                }
                return null;
            default:
                p51.j.F(obj);
                d3.g gVar = (d3.g) obj3;
                if (((Number) gVar.H.getValue()).floatValue() != f59) {
                    p90.b9.BF((p90.b8) obj2, null, 0, new e52.gc(gVar, f59, (byte) 3), 3);
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw(float f, k3.bd bdVar, o6.d dVar) {
        super(2, null);
        this.CJ = f;
        this.CK = bdVar;
        this.CL = dVar;
    }
}
