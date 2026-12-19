package com.anthropic.claude.chat.input.files;

import android.content.Context;
import e32.mx;
import e38.fk;
import e38.hw;
import i71.f;
import p69.g;
import q00.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements hw {
    public final Context C;
    public final fk D;
    public final f F;
    public final d G = new d();

    public b(Context context, fk fkVar, f fVar) {
        this.C = context;
        this.D = fkVar;
        this.F = fVar;
    }

    @Override // e38.hw
    public final Object B(String str, String str2, int i, g gVar, p58.f fVar) {
        return D(str, str2, i, gVar, new mx(this, fVar, (byte) 1));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x019b A[PHI: r3 r4 r5 r7 r9 r11 r12 r13 r17 r18
      0x019b: PHI (r3v6 androidx.media3.transformer.bs) = (r3v5 androidx.media3.transformer.bs), (r3v10 androidx.media3.transformer.bs) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r4v13 java.lang.Object) = (r4v12 java.lang.Object), (r4v0 java.lang.Object) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r5v4 b60.n) = (r5v3 b60.n), (r5v5 b60.n) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r7v4 int) = (r7v3 int), (r7v5 int) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r9v2 p90.z) = (r9v5 p90.z), (r9v6 p90.z) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r11v4 int) = (r11v3 int), (r11v5 int) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r12v4 int) = (r12v3 int), (r12v5 int) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r13v4 int) = (r13v3 int), (r13v5 int) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r17v2 int) = (r17v1 int), (r17v3 int) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r18v2 p69.g) = (r18v1 p69.g), (r18v3 p69.g) binds: [B:46:0x0199, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x019e A[Catch: all -> 0x01b5, TryCatch #2 {all -> 0x01b5, blocks: (B:49:0x019e, B:45:0x0173, B:51:0x01a4, B:54:0x01b7, B:44:0x0154), top: B:72:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a4 A[Catch: all -> 0x01b5, TryCatch #2 {all -> 0x01b5, blocks: (B:49:0x019e, B:45:0x0173, B:51:0x01a4, B:54:0x01b7, B:44:0x0154), top: B:72:0x0154 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0199 -> B:47:0x019b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object C(java.lang.String r15, q41.bf r16, int r17, p69.g r18, e38.fx r19) {
        /*
            Method dump skipped, instruction units count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.chat.input.files.b.C(java.lang.String, q41.bf, int, p69.g, e38.fx):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ae A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x001d, B:24:0x0099, B:36:0x00a9, B:38:0x00ae, B:41:0x00b4, B:42:0x00b8, B:47:0x00e5), top: B:53:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x001d, B:24:0x0099, B:36:0x00a9, B:38:0x00ae, B:41:0x00b4, B:42:0x00b8, B:47:0x00e5), top: B:53:0x000e }] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        if (r3 == r15) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(java.lang.String r11, java.lang.String r12, int r13, p69.g r14, e32.mx r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.chat.input.files.b.D(java.lang.String, java.lang.String, int, p69.g, e32.mx):java.lang.Object");
    }
}
