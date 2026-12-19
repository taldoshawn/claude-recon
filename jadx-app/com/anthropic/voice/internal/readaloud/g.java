package com.anthropic.voice.internal.readaloud;

import d38.fj;
import j83.s6;
import j84.cf1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k63.cl;
import l19.h0;
import l19.rw;
import l25.dk;
import l25.f0;
import l25.f5;
import l25.f6;
import p51.p;
import p52.b9;
import p52.v;
import p69.j;
import p69.k;
import p70.b2;
import p70.b5;
import p70.b6;
import p70.b7;
import p90.b8;
import p90.cx;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends g51.g implements j {
    public final /* synthetic */ byte CJ = 0;
    public s6 CK;
    public List CL;
    public b2 CM;
    public Object CN;
    public h CP;
    public dk JX;
    public int JZ;
    public byte K0;
    public final /* synthetic */ List K1;
    public final /* synthetic */ boolean K2;
    public final /* synthetic */ f0 K3;
    public final /* synthetic */ f0 K4;
    public final /* synthetic */ rw K5;
    public final /* synthetic */ d57.g K6;
    public final /* synthetic */ cf1 K7;
    public Object K8;
    public Serializable K9;
    public Object KB;
    public Object KC;
    public Object KD;
    public Object KF;
    public final /* synthetic */ Object KG;
    public final /* synthetic */ Object KH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, int i, dk dkVar, List list, s6 s6Var, List list2, boolean z, f0 f0Var, f0 f0Var2, rw rwVar, cx cxVar, cx cxVar2, d57.g gVar, cf1 cf1Var) {
        super(2, null);
        this.CP = hVar;
        this.JZ = i;
        this.JX = dkVar;
        this.CL = list;
        this.CK = s6Var;
        this.K1 = list2;
        this.K2 = z;
        this.K3 = f0Var;
        this.K4 = f0Var2;
        this.K5 = rwVar;
        this.KG = cxVar;
        this.KH = cxVar2;
        this.K6 = gVar;
        this.K7 = cf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x031b A[Catch: all -> 0x035e, PHI: r9 r10 r13 r36
      0x031b: PHI (r9v11 p70.b7) = (r9v1 p70.b7), (r9v13 p70.b7) binds: [B:134:0x0319, B:47:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x031b: PHI (r10v7 p70.b2) = (r10v0 p70.b2), (r10v8 p70.b2) binds: [B:134:0x0319, B:47:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x031b: PHI (r13v8 l14.d) = (r13v2 l14.d), (r13v10 l14.d) binds: [B:134:0x0319, B:47:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x031b: PHI (r36v8 p70.b6) = (r36v0 p70.b6), (r36v10 p70.b6) binds: [B:134:0x0319, B:47:0x00d8] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #21 {all -> 0x035e, blocks: (B:193:0x03f5, B:195:0x03fd, B:196:0x0406, B:135:0x031b, B:191:0x03c8, B:207:0x0416, B:208:0x041b, B:211:0x041f), top: B:281:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x039f  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:232:0x0513  */
    /* JADX WARN: Code duplicated, block: B:266:0x05b1 A[PHI: r3
      0x05b1: PHI (r3v6 'th' java.lang.Throwable) = (r3v3 'th' java.lang.Throwable), (r3v77 'th' java.lang.Throwable) binds: [B:265:0x05af, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:307:0x04a3 A[EXC_TOP_SPLITTER, PHI: r9 r10 r36
      0x04a3: PHI (r9v14 p70.b7) = (r9v1 p70.b7), (r9v2 p70.b7), (r9v6 p70.b7), (r9v8 p70.b7), (r9v15 p70.b7), (r9v15 p70.b7) binds: [B:80:0x01f1, B:222:0x04a1, B:57:0x0104, B:54:0x00f3, B:139:0x034e, B:140:0x0350] A[DONT_GENERATE, DONT_INLINE]
      0x04a3: PHI (r10v9 p70.b2) = (r10v0 p70.b2), (r10v1 p70.b2), (r10v3 p70.b2), (r10v4 p70.b2), (r10v10 p70.b2), (r10v10 p70.b2) binds: [B:80:0x01f1, B:222:0x04a1, B:57:0x0104, B:54:0x00f3, B:139:0x034e, B:140:0x0350] A[DONT_GENERATE, DONT_INLINE]
      0x04a3: PHI (r36v11 p70.b6) = (r36v0 p70.b6), (r36v1 p70.b6), (r36v5 p70.b6), (r36v7 p70.b6), (r36v12 p70.b6), (r36v12 p70.b6) binds: [B:80:0x01f1, B:222:0x04a1, B:57:0x0104, B:54:0x00f3, B:139:0x034e, B:140:0x0350] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0346, code lost:
    
        if (r38 != r11) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03f3, code lost:
    
        if (r38 != r11) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x04cd, code lost:
    
        if (r3.R(r4, r5, new l23.l(r3, r37, 1)) != r11) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0534, code lost:
    
        if (p90.b9.BX(r4, r3, r37) != r11) goto L234;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object K(java.lang.Object r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.g.K(java.lang.Object):java.lang.Object");
    }

    public static Object L(cl clVar, h hVar, b8 b8Var, dk dkVar, b5 b5Var, b7 b7Var, b6 b6Var, b2 b2Var, d57.g gVar, cf1 cf1Var, f5 f5Var) throws Throwable {
        Iterator it;
        k kVar;
        h hVar2 = hVar;
        b8 b8Var2 = b8Var;
        dk dkVar2 = dkVar;
        b5 b5Var2 = b5Var;
        b7 b7Var2 = b7Var;
        p69.b bVar = gVar;
        b2 b2Var2 = b2Var;
        b6 b6Var2 = b6Var;
        p51.j.F(f5Var.K0);
        if (f5Var.K1) {
            it = (Iterator) f5Var.JZ;
            k kVar2 = (k) f5Var.JX;
            bVar = (p69.b) f5Var.CP;
            b2Var2 = f5Var.CN;
            b6Var2 = (b6) f5Var.CM;
            b7Var2 = f5Var.CG;
            b5Var2 = f5Var.CL;
            dkVar2 = (dk) f5Var.CK;
            b8Var2 = (b8) f5Var.CJ;
            hVar2 = (h) f5Var.CH;
            kVar = kVar2;
        } else {
            Iterable iterable = (ArrayList) clVar.CH;
            if (iterable == null) {
                iterable = b9.CF;
            }
            clVar.CH = null;
            it = iterable.iterator();
            kVar = cf1Var;
        }
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            f5Var.CH = hVar2;
            f5Var.CJ = b8Var2;
            f5Var.CK = dkVar2;
            f5Var.CL = b5Var2;
            f5Var.CG = b7Var2;
            f5Var.CM = b6Var2;
            f5Var.CN = b2Var2;
            f5Var.CP = bVar;
            f5Var.JX = kVar;
            f5Var.JZ = it;
            f5Var.K1 = true;
            Object objP = P(hVar2, b8Var2, dkVar2, b5Var2, b7Var2, b6Var2, b2Var2, bVar, kVar, bArr, new f6(f5Var));
            p59.b bVar2 = p59.b.CF;
            if (objP == bVar2) {
                return bVar2;
            }
        }
        return p51.b2.B;
    }

    public static Object M(h hVar, dk dkVar, long j, fj fjVar) {
        p80.g gVarD7;
        p51.b2 b2Var = p51.b2.B;
        Object obj = fjVar.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        byte b = fjVar.CJ;
        if (b != 0) {
            j = fjVar.CG;
            gVarD7 = (p80.g) fjVar.CM;
            if (b != 1) {
                return b2Var;
            }
            dkVar = (dk) fjVar.CL;
            hVar = (h) fjVar.CK;
        } else {
            gVarD7 = ((p80.b) new l25.cx(hVar.F).B()).D7(j);
        }
        while (gVarD7.F()) {
            long j30 = h.CB;
            fjVar.CK = hVar;
            fjVar.CL = dkVar;
            fjVar.CM = gVarD7;
            fjVar.CG = j;
            fjVar.CJ = (byte) 1;
            if (p90.b9.W(j30, fjVar) == bVar) {
                return bVar;
            }
        }
        if (hVar.BC == dkVar) {
            fjVar.CK = null;
            fjVar.CL = null;
            fjVar.CM = null;
            fjVar.CG = j;
            fjVar.CJ = (byte) 2;
            if (hVar.BD(false, new h0(hVar, fjVar, (byte) 12)) == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public static Object N(b7 b7Var, cl clVar, h hVar, b8 b8Var, dk dkVar, b5 b5Var, b6 b6Var, b2 b2Var, d57.g gVar, cf1 cf1Var, byte[] bArr, f5 f5Var) throws Throwable {
        List listS;
        b7 b7Var2;
        Iterator it;
        h hVar2;
        b8 b8Var2;
        dk dkVar2;
        b5 b5Var2;
        b6 b6Var2;
        b2 b2Var2;
        p69.b bVar;
        k kVar;
        p51.j.F(f5Var.K0);
        if (f5Var.K1) {
            it = (Iterator) f5Var.JZ;
            k kVar2 = (k) f5Var.JX;
            p69.b bVar2 = (p69.b) f5Var.CP;
            b2 b2Var3 = f5Var.CN;
            b6 b6Var3 = (b6) f5Var.CM;
            b5Var2 = f5Var.CL;
            dk dkVar3 = (dk) f5Var.CK;
            b8 b8Var3 = (b8) f5Var.CJ;
            bVar = bVar2;
            hVar2 = (h) f5Var.CH;
            b2Var2 = b2Var3;
            b8Var2 = b8Var3;
            b6Var2 = b6Var3;
            dkVar2 = dkVar3;
            b7Var2 = f5Var.CG;
            kVar = kVar2;
        } else {
            if (b7Var.CF != null) {
                o80.k.T();
                return null;
            }
            ArrayList arrayList = (ArrayList) clVar.CH;
            if (arrayList == null) {
                listS = v.S(bArr);
            } else {
                arrayList.add(bArr);
                int size = arrayList.size();
                long length = 0;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    length += (long) ((byte[]) obj).length;
                }
                long jLongValue = ((Number) ((p) clVar.CG).getValue()).longValue();
                b9 b9Var = b9.CF;
                if (length >= jLongValue) {
                    List list = (ArrayList) clVar.CH;
                    if (list == null) {
                        list = b9Var;
                    }
                    clVar.CH = null;
                    listS = list;
                } else {
                    listS = b9Var;
                }
            }
            b7Var2 = b7Var;
            it = listS.iterator();
            hVar2 = hVar;
            b8Var2 = b8Var;
            dkVar2 = dkVar;
            b5Var2 = b5Var;
            b6Var2 = b6Var;
            b2Var2 = b2Var;
            bVar = gVar;
            kVar = cf1Var;
        }
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            f5Var.CG = b7Var2;
            f5Var.CH = hVar2;
            f5Var.CJ = b8Var2;
            f5Var.CK = dkVar2;
            f5Var.CL = b5Var2;
            f5Var.CM = b6Var2;
            f5Var.CN = b2Var2;
            f5Var.CP = bVar;
            f5Var.JX = kVar;
            f5Var.JZ = it;
            f5Var.K1 = true;
            Object objP = P(hVar2, b8Var2, dkVar2, b5Var2, b7Var2, b6Var2, b2Var2, bVar, kVar, bArr2, new f6(f5Var));
            p59.b bVar3 = p59.b.CF;
            if (objP == bVar3) {
                return bVar3;
            }
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[PHI: r4 r7 r9 r10 r11 r12 r13 r14 r15 r23 r28 r34
      PHI (r4v4 int) = (r4v2 int), (r4v3 int), (r4v7 int), (r4v11 int) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r7v3 p70.b7) = (r7v1 p70.b7), (r7v2 p70.b7), (r7v4 p70.b7), (r7v7 p70.b7) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r9v3 com.anthropic.voice.internal.readaloud.h) = 
      (r9v1 com.anthropic.voice.internal.readaloud.h)
      (r9v2 com.anthropic.voice.internal.readaloud.h)
      (r9v4 com.anthropic.voice.internal.readaloud.h)
      (r9v7 com.anthropic.voice.internal.readaloud.h)
     binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r10v4 p70.b7) = (r10v2 p70.b7), (r10v3 p70.b7), (r10v6 p70.b7), (r10v9 p70.b7) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r11v3 p70.b5) = (r11v1 p70.b5), (r11v2 p70.b5), (r11v4 p70.b5), (r11v7 p70.b5) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r12v3 p70.b6) = (r12v1 p70.b6), (r12v2 p70.b6), (r12v4 p70.b6), (r12v7 p70.b6) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r13v3 byte[]) = (r13v1 byte[]), (r13v2 byte[]), (r13v4 byte[]), (r13v7 byte[]) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r14v3 l25.dk) = (r14v1 l25.dk), (r14v2 l25.dk), (r14v4 l25.dk), (r14v7 l25.dk) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r15v3 p70.b2) = (r15v1 p70.b2), (r15v2 p70.b2), (r15v4 p70.b2), (r15v7 p70.b2) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r23v3 p69.k) = (r23v1 p69.k), (r23v2 p69.k), (r23v4 p69.k), (r23v7 p69.k) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r28v3 p90.b8) = (r28v1 p90.b8), (r28v2 p90.b8), (r28v4 p90.b8), (r28v7 p90.b8) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE]
      PHI (r34v3 p69.b) = (r34v1 p69.b), (r34v2 p69.b), (r34v4 p69.b), (r34v7 p69.b) binds: [B:21:0x0105, B:71:0x0218, B:78:0x0263, B:10:0x004d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x018b A[ADDED_TO_REGION, EDGE_INSN: B:107:0x018b->B:52:0x018b BREAK  A[LOOP:1: B:42:0x0160->B:50:0x017b], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0119  */
    /* JADX WARN: Code duplicated, block: B:36:0x013e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0158 A[Catch: IllegalStateException -> 0x0275, EDGE_INSN: B:40:0x0158->B:52:0x018b BREAK  A[LOOP:1: B:42:0x0160->B:50:0x017b], TryCatch #1 {IllegalStateException -> 0x0275, blocks: (B:38:0x014b, B:40:0x0158, B:42:0x0160, B:46:0x016f, B:48:0x0174, B:50:0x017b), top: B:89:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x015f  */
    /* JADX WARN: Code duplicated, block: B:45:0x016d A[EDGE_INSN: B:45:0x016d->B:52:0x018b BREAK  A[LOOP:1: B:42:0x0160->B:50:0x017b]] */
    /* JADX WARN: Code duplicated, block: B:46:0x016f A[Catch: IllegalStateException -> 0x0275, TryCatch #1 {IllegalStateException -> 0x0275, blocks: (B:38:0x014b, B:40:0x0158, B:42:0x0160, B:46:0x016f, B:48:0x0174, B:50:0x017b), top: B:89:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0174 A[Catch: IllegalStateException -> 0x0275, TryCatch #1 {IllegalStateException -> 0x0275, blocks: (B:38:0x014b, B:40:0x0158, B:42:0x0160, B:46:0x016f, B:48:0x0174, B:50:0x017b), top: B:89:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x018d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0191  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x021b  */
    /* JADX WARN: Code duplicated, block: B:95:0x01db A[EXC_TOP_SPLITTER, PHI: r1 r3 r4 r7 r9 r10 r11 r12 r13 r14 r15 r23 r28 r34
      0x01db: PHI (r1v5 q00.b) = (r1v11 q00.b), (r1v13 q00.b) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r3v3 int) = (r3v14 int), (r3v21 int) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r4v3 int) = (r4v5 int), (r4v10 int) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r7v2 p70.b7) = (r7v3 p70.b7), (r7v6 p70.b7) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r9v2 com.anthropic.voice.internal.readaloud.h) = (r9v3 com.anthropic.voice.internal.readaloud.h), (r9v6 com.anthropic.voice.internal.readaloud.h) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r10v3 p70.b7) = (r10v4 p70.b7), (r10v8 p70.b7) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r11v2 p70.b5) = (r11v3 p70.b5), (r11v6 p70.b5) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r12v2 p70.b6) = (r12v3 p70.b6), (r12v6 p70.b6) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r13v2 byte[]) = (r13v3 byte[]), (r13v6 byte[]) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r14v2 l25.dk) = (r14v3 l25.dk), (r14v6 l25.dk) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r15v2 p70.b2) = (r15v3 p70.b2), (r15v6 p70.b2) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r23v2 p69.k) = (r23v3 p69.k), (r23v6 p69.k) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r28v2 p90.b8) = (r28v3 p90.b8), (r28v6 p90.b8) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r34v2 p69.b) = (r34v3 p69.b), (r34v6 p69.b) binds: [B:61:0x01d9, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0218 -> B:24:0x0116). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x025c -> B:76:0x025f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:70:0x01f1
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object P(com.anthropic.voice.internal.readaloud.h r27, p90.b8 r28, l25.dk r29, p70.b5 r30, p70.b7 r31, p70.b6 r32, p70.b2 r33, p69.b r34, p69.k r35, byte[] r36, l25.f6 r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.g.P(com.anthropic.voice.internal.readaloud.h, p90.b8, l25.dk, p70.b5, p70.b7, p70.b6, p70.b2, p69.b, p69.k, byte[], l25.f6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02c0, code lost:
    
        if (r4.X(r5, r30) != r16) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x018c, code lost:
    
        if (r15.B(null, r30) != r16) goto L122;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(dk dkVar, p69.b bVar, h hVar, p69.b bVar2, List list, boolean z, f0 f0Var, f0 f0Var2, rw rwVar, d57.g gVar, cf1 cf1Var) {
        super(2, null);
        this.KD = dkVar;
        this.KF = bVar;
        this.KG = hVar;
        this.KH = bVar2;
        this.K1 = list;
        this.K2 = z;
        this.K3 = f0Var;
        this.K4 = f0Var2;
        this.K5 = rwVar;
        this.K6 = gVar;
        this.K7 = cf1Var;
    }
}
