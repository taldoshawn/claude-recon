package com.anthropic.claude.connector.auth;

import android.content.Context;
import c72.bt;
import d08.cx;
import d37.db;
import d38.gw;
import d54.mm;
import d72.d1;
import f36.bg6;
import f41.f1;
import f41.kn;
import f52.b3;
import f52.b4;
import f52.b8;
import f52.c2;
import f52.k;
import f52.l;
import f52.m;
import f52.n;
import f52.q;
import f52.v;
import g51.g;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import m90.jk;
import p51.b2;
import p69.j;
import p70.b7;
import p90.b0;
import p90.b9;
import p90.bf;
import p90.bm;
import p90.c7;
import p90.cr;
import p90.z;
import p91.d;
import p98.f;
import z9.x;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends g implements j {
    public z CJ;
    public b7 CK;
    public c7 CL;
    public k CM;
    public Throwable CN;
    public c CP;
    public Object JX;
    public boolean JZ;
    public byte K0;
    public final /* synthetic */ c K1;
    public final /* synthetic */ String K2;
    public final /* synthetic */ Context K3;
    public final /* synthetic */ b8 K4;
    public final /* synthetic */ String K5;
    public final /* synthetic */ String K6;
    public final /* synthetic */ boolean K7;
    public final /* synthetic */ boolean K8;
    public final /* synthetic */ p69.b K9;
    public final /* synthetic */ x KB;
    public final /* synthetic */ p69.b KC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, String str, Context context, b8 b8Var, String str2, String str3, boolean z, boolean z8, p69.b bVar, x xVar, p69.b bVar2) {
        super(2, null);
        this.K1 = cVar;
        this.K2 = str;
        this.K3 = context;
        this.K4 = b8Var;
        this.K5 = str2;
        this.K6 = str3;
        this.K7 = z;
        this.K8 = z8;
        this.K9 = bVar;
        this.KB = xVar;
        this.KC = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x023f A[Catch: all -> 0x03a0, McpAuthException -> 0x03a3, TryCatch #0 {all -> 0x03a0, blocks: (B:100:0x0235, B:102:0x023f, B:106:0x024c, B:108:0x0254), top: B:271:0x0235 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0249  */
    /* JADX WARN: Code duplicated, block: B:106:0x024c A[Catch: all -> 0x03a0, McpAuthException -> 0x03a3, TRY_LEAVE, TryCatch #0 {all -> 0x03a0, blocks: (B:100:0x0235, B:102:0x023f, B:106:0x024c, B:108:0x0254), top: B:271:0x0235 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0275 A[Catch: all -> 0x038a, McpAuthException -> 0x038d, TRY_ENTER, TryCatch #46 {McpAuthException -> 0x038d, all -> 0x038a, blocks: (B:111:0x0271, B:113:0x0275, B:115:0x0279), top: B:279:0x0271 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0279 A[Catch: all -> 0x038a, McpAuthException -> 0x038d, TRY_LEAVE, TryCatch #46 {McpAuthException -> 0x038d, all -> 0x038a, blocks: (B:111:0x0271, B:113:0x0275, B:115:0x0279), top: B:279:0x0271 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0282  */
    /* JADX WARN: Code duplicated, block: B:147:0x0324 A[PHI: r10 r11 r12
      0x0324: PHI (r10v15 p70.b7) = (r10v10 p70.b7), (r10v13 p70.b7), (r10v14 p70.b7), (r10v16 p70.b7) binds: [B:146:0x0322, B:126:0x02d5, B:15:0x0069, B:8:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0324: PHI (r11v15 f52.k) = (r11v10 f52.k), (r11v13 f52.k), (r11v14 f52.k), (r11v16 f52.k) binds: [B:146:0x0322, B:126:0x02d5, B:15:0x0069, B:8:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0324: PHI (r12v15 p90.c7) = (r12v10 p90.c7), (r12v13 p90.c7), (r12v14 p90.c7), (r12v16 p90.c7) binds: [B:146:0x0322, B:126:0x02d5, B:15:0x0069, B:8:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:149:0x032f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0369 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:163:0x0376 A[Catch: all -> 0x037e, McpAuthException -> 0x0381, TRY_ENTER, TryCatch #50 {McpAuthException -> 0x0381, all -> 0x037e, blocks: (B:163:0x0376, B:164:0x037d, B:173:0x038f, B:174:0x0394, B:175:0x0395, B:176:0x039a), top: B:288:0x0273 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x038f A[Catch: all -> 0x037e, McpAuthException -> 0x0381, TRY_ENTER, TryCatch #50 {McpAuthException -> 0x0381, all -> 0x037e, blocks: (B:163:0x0376, B:164:0x037d, B:173:0x038f, B:174:0x0394, B:175:0x0395, B:176:0x039a), top: B:288:0x0273 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0395 A[Catch: all -> 0x037e, McpAuthException -> 0x0381, TryCatch #50 {McpAuthException -> 0x0381, all -> 0x037e, blocks: (B:163:0x0376, B:164:0x037d, B:173:0x038f, B:174:0x0394, B:175:0x0395, B:176:0x039a), top: B:288:0x0273 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03ce A[Catch: all -> 0x03c4, McpAuthException -> 0x03c7, TRY_ENTER, TryCatch #40 {McpAuthException -> 0x03c7, all -> 0x03c4, blocks: (B:195:0x03b7, B:196:0x03c3, B:205:0x03ce, B:206:0x03dc, B:207:0x03dd, B:208:0x03e2, B:209:0x03e3, B:210:0x03e8, B:211:0x03e9, B:212:0x03f1, B:213:0x03f2, B:214:0x03f7), top: B:304:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x03dd A[Catch: all -> 0x03c4, McpAuthException -> 0x03c7, TryCatch #40 {McpAuthException -> 0x03c7, all -> 0x03c4, blocks: (B:195:0x03b7, B:196:0x03c3, B:205:0x03ce, B:206:0x03dc, B:207:0x03dd, B:208:0x03e2, B:209:0x03e3, B:210:0x03e8, B:211:0x03e9, B:212:0x03f1, B:213:0x03f2, B:214:0x03f7), top: B:304:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x03e3 A[Catch: all -> 0x03c4, McpAuthException -> 0x03c7, TryCatch #40 {McpAuthException -> 0x03c7, all -> 0x03c4, blocks: (B:195:0x03b7, B:196:0x03c3, B:205:0x03ce, B:206:0x03dc, B:207:0x03dd, B:208:0x03e2, B:209:0x03e3, B:210:0x03e8, B:211:0x03e9, B:212:0x03f1, B:213:0x03f2, B:214:0x03f7), top: B:304:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x03e9 A[Catch: all -> 0x03c4, McpAuthException -> 0x03c7, TryCatch #40 {McpAuthException -> 0x03c7, all -> 0x03c4, blocks: (B:195:0x03b7, B:196:0x03c3, B:205:0x03ce, B:206:0x03dc, B:207:0x03dd, B:208:0x03e2, B:209:0x03e3, B:210:0x03e8, B:211:0x03e9, B:212:0x03f1, B:213:0x03f2, B:214:0x03f7), top: B:304:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x03f2 A[Catch: all -> 0x03c4, McpAuthException -> 0x03c7, TryCatch #40 {McpAuthException -> 0x03c7, all -> 0x03c4, blocks: (B:195:0x03b7, B:196:0x03c3, B:205:0x03ce, B:206:0x03dc, B:207:0x03dd, B:208:0x03e2, B:209:0x03e3, B:210:0x03e8, B:211:0x03e9, B:212:0x03f1, B:213:0x03f2, B:214:0x03f7), top: B:304:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x041d A[Catch: all -> 0x046d, TryCatch #29 {all -> 0x046d, blocks: (B:236:0x0419, B:238:0x041d, B:240:0x0421, B:261:0x046f), top: B:283:0x0419 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0436 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x0438  */
    /* JADX WARN: Code duplicated, block: B:247:0x043b A[Catch: all -> 0x046b, TryCatch #27 {all -> 0x046b, blocks: (B:242:0x0425, B:247:0x043b, B:255:0x0462, B:250:0x044f, B:252:0x0458, B:253:0x045b, B:254:0x045e), top: B:281:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x044f A[Catch: all -> 0x046b, TryCatch #27 {all -> 0x046b, blocks: (B:242:0x0425, B:247:0x043b, B:255:0x0462, B:250:0x044f, B:252:0x0458, B:253:0x045b, B:254:0x045e), top: B:281:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0458 A[Catch: all -> 0x046b, TryCatch #27 {all -> 0x046b, blocks: (B:242:0x0425, B:247:0x043b, B:255:0x0462, B:250:0x044f, B:252:0x0458, B:253:0x045b, B:254:0x045e), top: B:281:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x045b A[Catch: all -> 0x046b, TryCatch #27 {all -> 0x046b, blocks: (B:242:0x0425, B:247:0x043b, B:255:0x0462, B:250:0x044f, B:252:0x0458, B:253:0x045b, B:254:0x045e), top: B:281:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x045e A[Catch: all -> 0x046b, TryCatch #27 {all -> 0x046b, blocks: (B:242:0x0425, B:247:0x043b, B:255:0x0462, B:250:0x044f, B:252:0x0458, B:253:0x045b, B:254:0x045e), top: B:281:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x047b  */
    /* JADX WARN: Code duplicated, block: B:269:0x04b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:273:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0271 A[EXC_TOP_SPLITTER, PHI: r3 r4 r5 r6 r21 r22 r23
      0x0271: PHI (r3v45 f52.b8) = (r3v36 f52.b8), (r3v67 f52.b8) binds: [B:110:0x026f, B:18:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0271: PHI (r4v17 java.lang.Object) = (r4v14 java.lang.Object), (r4v0 java.lang.Object) binds: [B:110:0x026f, B:18:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0271: PHI (r5v4 com.anthropic.claude.connector.auth.c) = (r5v2 com.anthropic.claude.connector.auth.c), (r5v7 com.anthropic.claude.connector.auth.c) binds: [B:110:0x026f, B:18:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0271: PHI (r6v3 boolean) = (r6v1 boolean), (r6v5 boolean) binds: [B:110:0x026f, B:18:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0271: PHI (r21v11 f52.k) = (r21v6 f52.k), (r21v12 f52.k) binds: [B:110:0x026f, B:18:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0271: PHI (r22v11 p90.c7) = (r22v6 p90.c7), (r22v12 p90.c7) binds: [B:110:0x026f, B:18:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0271: PHI (r23v11 p70.b7) = (r23v6 p70.b7), (r23v12 p70.b7) binds: [B:110:0x026f, B:18:0x0086] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0419 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x03a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0299 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x017e A[EXC_TOP_SPLITTER, PHI: r4 r10 r11 r12 r14 r21 r22 r23
      0x017e: PHI (r4v7 java.lang.Object) = (r4v6 java.lang.Object), (r4v0 java.lang.Object) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r10v5 p70.b7) = (r10v3 p70.b7), (r10v6 p70.b7) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r11v5 f52.k) = (r11v3 f52.k), (r11v6 f52.k) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r12v5 p90.c7) = (r12v3 p90.c7), (r12v6 p90.c7) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r14v4 p90.z) = (r14v2 p90.z), (r14v6 p90.z) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r21v6 f52.k) = (r21v4 f52.k), (r21v7 f52.k) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r22v6 p90.c7) = (r22v4 p90.c7), (r22v7 p90.c7) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r23v6 p70.b7) = (r23v4 p70.b7), (r23v7 p70.b7) binds: [B:52:0x017c, B:32:0x00d1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x02f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0183 A[Catch: all -> 0x03c9, McpAuthException -> 0x03cc, TryCatch #39 {McpAuthException -> 0x03cc, all -> 0x03c9, blocks: (B:53:0x017e, B:55:0x0183, B:57:0x0188, B:59:0x018d, B:66:0x019a, B:68:0x01a1, B:70:0x01a6, B:76:0x01b1), top: B:305:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0188 A[Catch: all -> 0x03c9, McpAuthException -> 0x03cc, TryCatch #39 {McpAuthException -> 0x03cc, all -> 0x03c9, blocks: (B:53:0x017e, B:55:0x0183, B:57:0x0188, B:59:0x018d, B:66:0x019a, B:68:0x01a1, B:70:0x01a6, B:76:0x01b1), top: B:305:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:59:0x018d A[Catch: all -> 0x03c9, McpAuthException -> 0x03cc, TryCatch #39 {McpAuthException -> 0x03cc, all -> 0x03c9, blocks: (B:53:0x017e, B:55:0x0183, B:57:0x0188, B:59:0x018d, B:66:0x019a, B:68:0x01a1, B:70:0x01a6, B:76:0x01b1), top: B:305:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0192  */
    /* JADX WARN: Code duplicated, block: B:64:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x019a A[Catch: all -> 0x03c9, McpAuthException -> 0x03cc, TryCatch #39 {McpAuthException -> 0x03cc, all -> 0x03c9, blocks: (B:53:0x017e, B:55:0x0183, B:57:0x0188, B:59:0x018d, B:66:0x019a, B:68:0x01a1, B:70:0x01a6, B:76:0x01b1), top: B:305:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a1 A[Catch: all -> 0x03c9, McpAuthException -> 0x03cc, TryCatch #39 {McpAuthException -> 0x03cc, all -> 0x03c9, blocks: (B:53:0x017e, B:55:0x0183, B:57:0x0188, B:59:0x018d, B:66:0x019a, B:68:0x01a1, B:70:0x01a6, B:76:0x01b1), top: B:305:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a6 A[Catch: all -> 0x03c9, McpAuthException -> 0x03cc, TryCatch #39 {McpAuthException -> 0x03cc, all -> 0x03c9, blocks: (B:53:0x017e, B:55:0x0183, B:57:0x0188, B:59:0x018d, B:66:0x019a, B:68:0x01a1, B:70:0x01a6, B:76:0x01b1), top: B:305:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:75:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1 A[Catch: all -> 0x03c9, McpAuthException -> 0x03cc, TRY_LEAVE, TryCatch #39 {McpAuthException -> 0x03cc, all -> 0x03c9, blocks: (B:53:0x017e, B:55:0x0183, B:57:0x0188, B:59:0x018d, B:66:0x019a, B:68:0x01a1, B:70:0x01a6, B:76:0x01b1), top: B:305:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e4 A[PHI: r10 r11 r12
      0x01e4: PHI (r10v7 p70.b7) = (r10v5 p70.b7), (r10v8 p70.b7) binds: [B:82:0x01e2, B:29:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r11v7 f52.k) = (r11v5 f52.k), (r11v8 f52.k) binds: [B:82:0x01e2, B:29:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x01e4: PHI (r12v7 p90.c7) = (r12v5 p90.c7), (r12v8 p90.c7) binds: [B:82:0x01e2, B:29:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:99:0x0234  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        b7 b7Var;
        k kVar;
        c7 c7VarBD;
        b7 b7Var2;
        c7 c7Var;
        k kVar2;
        p58.k kVarBV;
        v vVar;
        String str;
        int iB4;
        bt btVar;
        z zVarC;
        q qVar;
        byte b;
        d27.g gVar;
        byte b44;
        String str2;
        String str3;
        b8 b8Var;
        c cVar;
        boolean z;
        p58.k kVarC9;
        v vVar2;
        String str4;
        b4 b4Var;
        String str5;
        bg6 bg6Var;
        bf bfVarM;
        Object objJ;
        p58.k kVarBV2;
        v vVar3;
        String str6;
        Object objBD = obj;
        c cVar2 = this.K1;
        c2 c2Var = cVar2.V;
        p90.b8 b8Var2 = (p90.b8) this.CH;
        byte b56 = this.K0;
        b2 b2Var = b2.B;
        boolean z8 = this.K8;
        x xVar = this.KB;
        p59.b bVar = p59.b.CF;
        try {
            try {
                switch (b56) {
                    case 0:
                        p51.j.F(obj);
                        zVarC = b9.C();
                        b7Var = new b7();
                        f fVar = bm.B;
                        d dVar = p96.q.B;
                        c7VarBD = b9.BD(b8Var2, dVar.CK, 4, new kn(zVarC, b7Var, cVar2, (byte) 6));
                        kVar = new k(new d1(b7Var, (byte) 5), new f1(cVar2, zVarC, xVar, (byte) 12));
                        try {
                            d dVar2 = dVar.CK;
                            v vVar4 = new v(xVar, kVar, cVar2);
                            this.CH = b8Var2;
                            this.CJ = zVarC;
                            this.CK = b7Var;
                            this.CL = c7VarBD;
                            this.CM = kVar;
                            this.K0 = (byte) 1;
                            if (b9.BX(dVar2, vVar4, this) != bVar) {
                                kVar2 = kVar;
                                c7Var = c7VarBD;
                                b7Var2 = b7Var;
                                try {
                                    String str7 = this.K2;
                                    Context context = this.K3;
                                    b8 b8Var3 = this.K4;
                                    String str8 = this.K5;
                                    try {
                                        String str9 = this.K6;
                                        boolean z10 = this.K7;
                                        boolean z11 = this.K8;
                                        p69.b bVar2 = this.K9;
                                        this.CH = b8Var2;
                                        this.CJ = zVarC;
                                        this.CK = b7Var;
                                        this.CL = c7VarBD;
                                        this.CM = kVar;
                                        try {
                                            this.K0 = (byte) 2;
                                            try {
                                                objBD = c.BD(cVar2, str7, context, null, null, b8Var3, str8, str9, z10, false, z11, false, null, null, bVar2, this, 7180);
                                                if (objBD != bVar) {
                                                    try {
                                                        qVar = (q) objBD;
                                                        b = -1;
                                                        if (qVar != null) {
                                                            b = 0;
                                                            if (!(qVar instanceof m)) {
                                                                b = 1;
                                                                if (!(qVar instanceof l)) {
                                                                    b = -2;
                                                                    if (qVar instanceof n) {
                                                                        b = 2;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            if (b == -1) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (b == 0) {
                                                                throw new McpAuthException.HandedToABrowser(6, "Authentication continues in a browser", null);
                                                            }
                                                            if (b == 1) {
                                                                throw new McpAuthException.Cancelled(true);
                                                            }
                                                            gVar = ((n) qVar).B;
                                                            b44 = -1;
                                                            if (gVar != null) {
                                                                b44 = 0;
                                                                if (!(gVar instanceof d27.f)) {
                                                                    b44 = -2;
                                                                    if (gVar instanceof d27.d) {
                                                                        b44 = 1;
                                                                    }
                                                                }
                                                            }
                                                            if (b44 == -1) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (b44 != 0) {
                                                                throw new McpAuthException.StartFailed(d27.n.B0((d27.d) gVar), (d27.d) gVar);
                                                            }
                                                            if (p70.q.H(((cx) ((d27.f) gVar).CG).D, Boolean.TRUE)) {
                                                                try {
                                                                    try {
                                                                        str2 = this.K2;
                                                                        this.CH = null;
                                                                        this.CJ = null;
                                                                        this.CK = b7Var;
                                                                        this.CL = c7VarBD;
                                                                        this.CM = kVar;
                                                                        this.CN = null;
                                                                        this.CP = null;
                                                                        this.K0 = (byte) 3;
                                                                        try {
                                                                            try {
                                                                                if (cVar2.BJ(str2, z8, new d71.l(cVar2, this, (byte) 8)) != bVar) {
                                                                                    cVar2.BF = null;
                                                                                    c7VarBD.J(null);
                                                                                    if (b9.BC(cVar2.H) && (str4 = (String) b7Var.CF) != null) {
                                                                                        c2Var.B(str4);
                                                                                    }
                                                                                    cr crVar = cr.CG;
                                                                                    f fVar2 = bm.B;
                                                                                    kVarC9 = jk.C9(crVar, p96.q.B.CK);
                                                                                    vVar2 = new v(cVar2, xVar, kVar);
                                                                                    this.CH = null;
                                                                                    this.CJ = null;
                                                                                    this.CK = null;
                                                                                    this.CL = null;
                                                                                    this.CM = null;
                                                                                    this.CN = null;
                                                                                    this.CP = null;
                                                                                    this.JX = b2Var;
                                                                                    this.K0 = (byte) 4;
                                                                                    if (b9.BX(kVarC9, vVar2, this) != bVar) {
                                                                                        return b2Var;
                                                                                    }
                                                                                }
                                                                            } catch (McpAuthException e) {
                                                                                e = e;
                                                                                kVar2 = kVar;
                                                                                c7Var = c7VarBD;
                                                                                b7Var2 = b7Var;
                                                                                if (z8) {
                                                                                    try {
                                                                                        if (!(e instanceof McpAuthException.ExchangeFailed)) {
                                                                                            try {
                                                                                                String str10 = this.K2;
                                                                                                String strW = c.W(e);
                                                                                                int iV = c.V(e);
                                                                                                iB4 = f52.f.B4(e);
                                                                                                if (iB4 != -1) {
                                                                                                    if (iB4 != 0) {
                                                                                                        if (iB4 == 1) {
                                                                                                            btVar = b3.F;
                                                                                                            if (!((McpAuthException.Denied) e).C().equals("access_denied")) {
                                                                                                            }
                                                                                                        }
                                                                                                    } else if (((McpAuthException.Cancelled) e).C()) {
                                                                                                        btVar = b3.G;
                                                                                                    } else {
                                                                                                        btVar = b3.B;
                                                                                                    }
                                                                                                    c.BL(cVar2, str10, strW, iV, null, btVar, 8);
                                                                                                } else {
                                                                                                    o80.k.X();
                                                                                                }
                                                                                                btVar = null;
                                                                                                c.BL(cVar2, str10, strW, iV, null, btVar, 8);
                                                                                            } catch (Throwable th) {
                                                                                                th = th;
                                                                                                cVar2.BF = null;
                                                                                                c7Var.J(null);
                                                                                                if (cVar2.X()) {
                                                                                                    c2Var.B(str);
                                                                                                }
                                                                                                cr crVar2 = cr.CG;
                                                                                                f fVar3 = bm.B;
                                                                                                kVarBV = crVar2.BV(p96.q.B.CK);
                                                                                                vVar = new v(cVar2, xVar, kVar2);
                                                                                                this.CH = null;
                                                                                                this.CJ = null;
                                                                                                this.CK = null;
                                                                                                this.CL = null;
                                                                                                this.CM = null;
                                                                                                this.CN = th;
                                                                                                this.CP = null;
                                                                                                this.JX = null;
                                                                                                this.K0 = (byte) 9;
                                                                                                if (b9.BX(kVarBV, vVar, this) != bVar) {
                                                                                                    return bVar;
                                                                                                }
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th2) {
                                                                                        th = th2;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                throw e;
                                                                            }
                                                                        } catch (McpAuthException e14) {
                                                                            e = e14;
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        cVar2.BF = null;
                                                                        c7Var.J(null);
                                                                        if (cVar2.X() && (str = (String) b7Var2.CF) != null) {
                                                                            c2Var.B(str);
                                                                        }
                                                                        cr crVar3 = cr.CG;
                                                                        f fVar4 = bm.B;
                                                                        kVarBV = crVar3.BV(p96.q.B.CK);
                                                                        vVar = new v(cVar2, xVar, kVar2);
                                                                        this.CH = null;
                                                                        this.CJ = null;
                                                                        this.CK = null;
                                                                        this.CL = null;
                                                                        this.CM = null;
                                                                        this.CN = th;
                                                                        this.CP = null;
                                                                        this.JX = null;
                                                                        this.K0 = (byte) 9;
                                                                        if (b9.BX(kVarBV, vVar, this) != bVar) {
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (McpAuthException e97) {
                                                                    e = e97;
                                                                }
                                                                break;
                                                            } else {
                                                                try {
                                                                    try {
                                                                        str3 = ((cx) ((d27.f) gVar).CG).C;
                                                                        if (str3 != null) {
                                                                            if (((cx) ((d27.f) gVar).CG).B == null) {
                                                                                str3 = null;
                                                                            }
                                                                            if (str3 != null) {
                                                                                b7Var.CF = str3;
                                                                                cVar2.BF = str3;
                                                                                b8Var = this.K4;
                                                                                cVar = cVar2;
                                                                                z = z8;
                                                                                try {
                                                                                    this.CH = b8Var2;
                                                                                    this.CJ = null;
                                                                                    this.CK = b7Var;
                                                                                    this.CL = c7VarBD;
                                                                                    this.CM = kVar;
                                                                                    this.CN = null;
                                                                                    this.CP = cVar2;
                                                                                    this.JX = b8Var;
                                                                                    this.JZ = z8;
                                                                                    this.K0 = (byte) 5;
                                                                                    try {
                                                                                        objBD = ((b0) zVarC).V(this);
                                                                                        if (objBD != bVar) {
                                                                                            try {
                                                                                                try {
                                                                                                    b4Var = (b4) objBD;
                                                                                                    try {
                                                                                                        if (b4Var != null) {
                                                                                                            throw new McpAuthException.Cancelled();
                                                                                                        }
                                                                                                        str5 = b4Var.D;
                                                                                                        if (str5 == null) {
                                                                                                            throw new McpAuthException.Denied(str5);
                                                                                                        }
                                                                                                        if (b4Var.B.length() != 0) {
                                                                                                            throw new McpAuthException.MissingCallbackParameters(6, "Authentication failed: missing 'code' parameter", null);
                                                                                                        }
                                                                                                        b7Var = b7Var2;
                                                                                                        kVar = kVar2;
                                                                                                        c7VarBD = c7Var;
                                                                                                        try {
                                                                                                            bg6Var = new bg6(b8Var2, this.KC, cVar2, (byte) 24);
                                                                                                            if (cVar2.B0()) {
                                                                                                                try {
                                                                                                                    String str11 = this.K2;
                                                                                                                    String str12 = b4Var.B;
                                                                                                                    String str13 = b4Var.C;
                                                                                                                    try {
                                                                                                                        List list = b4Var.F;
                                                                                                                        db dbVar = new db((byte) 26);
                                                                                                                        boolean z12 = this.K8;
                                                                                                                        this.CH = null;
                                                                                                                        this.CJ = null;
                                                                                                                        this.CK = b7Var2;
                                                                                                                        this.CL = c7Var;
                                                                                                                        this.CM = kVar2;
                                                                                                                        this.CN = null;
                                                                                                                        this.CP = null;
                                                                                                                        this.JX = null;
                                                                                                                        this.K0 = (byte) 6;
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                objJ = cVar2.J(str11, str12, str13, list, dbVar, z12, bg6Var, new gw(cVar2, this, (byte) 15));
                                                                                                                                b7Var = b7Var2;
                                                                                                                                kVar = kVar2;
                                                                                                                                c7VarBD = c7Var;
                                                                                                                                if (objJ != bVar) {
                                                                                                                                    cVar2.BF = null;
                                                                                                                                    c7VarBD.J(null);
                                                                                                                                    if (cVar2.X() && (str6 = (String) b7Var.CF) != null) {
                                                                                                                                        c2Var.B(str6);
                                                                                                                                    }
                                                                                                                                    cr crVar4 = cr.CG;
                                                                                                                                    f fVar5 = bm.B;
                                                                                                                                    kVarBV2 = crVar4.BV(p96.q.B.CK);
                                                                                                                                    vVar3 = new v(cVar2, xVar, kVar);
                                                                                                                                    this.CH = null;
                                                                                                                                    this.CJ = null;
                                                                                                                                    this.CK = null;
                                                                                                                                    this.CL = null;
                                                                                                                                    this.CM = null;
                                                                                                                                    this.CN = null;
                                                                                                                                    this.CP = null;
                                                                                                                                    this.JX = null;
                                                                                                                                    this.K0 = (byte) 8;
                                                                                                                                    if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                                                                                                                        return b2Var;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } catch (McpAuthException e100) {
                                                                                                                                e = e100;
                                                                                                                                b7Var = b7Var2;
                                                                                                                                kVar = kVar2;
                                                                                                                                c7VarBD = c7Var;
                                                                                                                                kVar2 = kVar;
                                                                                                                                c7Var = c7VarBD;
                                                                                                                                b7Var2 = b7Var;
                                                                                                                                if (z8) {
                                                                                                                                    if (!(e instanceof McpAuthException.ExchangeFailed)) {
                                                                                                                                        String str14 = this.K2;
                                                                                                                                        String strW2 = c.W(e);
                                                                                                                                        int iV2 = c.V(e);
                                                                                                                                        iB4 = f52.f.B4(e);
                                                                                                                                        if (iB4 != -1) {
                                                                                                                                            if (iB4 != 0) {
                                                                                                                                                if (iB4 == 1) {
                                                                                                                                                    btVar = b3.F;
                                                                                                                                                    if (!((McpAuthException.Denied) e).C().equals("access_denied")) {
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else if (((McpAuthException.Cancelled) e).C()) {
                                                                                                                                                btVar = b3.G;
                                                                                                                                            } else {
                                                                                                                                                btVar = b3.B;
                                                                                                                                            }
                                                                                                                                            c.BL(cVar2, str14, strW2, iV2, null, btVar, 8);
                                                                                                                                        } else {
                                                                                                                                            o80.k.X();
                                                                                                                                        }
                                                                                                                                        btVar = null;
                                                                                                                                        c.BL(cVar2, str14, strW2, iV2, null, btVar, 8);
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                throw e;
                                                                                                                            } catch (Throwable th4) {
                                                                                                                                th = th4;
                                                                                                                                cVar2.BF = null;
                                                                                                                                c7Var.J(null);
                                                                                                                                if (cVar2.X()) {
                                                                                                                                    c2Var.B(str);
                                                                                                                                }
                                                                                                                                cr crVar5 = cr.CG;
                                                                                                                                f fVar6 = bm.B;
                                                                                                                                kVarBV = crVar5.BV(p96.q.B.CK);
                                                                                                                                vVar = new v(cVar2, xVar, kVar2);
                                                                                                                                this.CH = null;
                                                                                                                                this.CJ = null;
                                                                                                                                this.CK = null;
                                                                                                                                this.CL = null;
                                                                                                                                this.CM = null;
                                                                                                                                this.CN = th;
                                                                                                                                this.CP = null;
                                                                                                                                this.JX = null;
                                                                                                                                this.K0 = (byte) 9;
                                                                                                                                if (b9.BX(kVarBV, vVar, this) != bVar) {
                                                                                                                                    throw th;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } catch (McpAuthException e101) {
                                                                                                                            e = e101;
                                                                                                                        } catch (Throwable th5) {
                                                                                                                            th = th5;
                                                                                                                        }
                                                                                                                    } catch (McpAuthException e102) {
                                                                                                                        e = e102;
                                                                                                                    } catch (Throwable th6) {
                                                                                                                        th = th6;
                                                                                                                    }
                                                                                                                } catch (McpAuthException e103) {
                                                                                                                    e = e103;
                                                                                                                } catch (Throwable th7) {
                                                                                                                    th = th7;
                                                                                                                }
                                                                                                            } else {
                                                                                                                try {
                                                                                                                    bfVarM = b9.M(cVar2.H, null, 0, new mm((byte) 16, cVar2, b4Var, bg6Var, this.K2, this.K8), 3);
                                                                                                                    this.CH = null;
                                                                                                                    this.CJ = null;
                                                                                                                    this.CK = b7Var;
                                                                                                                    this.CL = c7VarBD;
                                                                                                                    this.CM = kVar;
                                                                                                                    this.CN = null;
                                                                                                                    this.CP = null;
                                                                                                                    this.JX = null;
                                                                                                                    this.K0 = (byte) 7;
                                                                                                                    if (bfVarM.V(this) != bVar) {
                                                                                                                        cVar2.BF = null;
                                                                                                                        c7VarBD.J(null);
                                                                                                                        if (cVar2.X()) {
                                                                                                                            c2Var.B(str6);
                                                                                                                        }
                                                                                                                        cr crVar6 = cr.CG;
                                                                                                                        f fVar7 = bm.B;
                                                                                                                        kVarBV2 = crVar6.BV(p96.q.B.CK);
                                                                                                                        vVar3 = new v(cVar2, xVar, kVar);
                                                                                                                        this.CH = null;
                                                                                                                        this.CJ = null;
                                                                                                                        this.CK = null;
                                                                                                                        this.CL = null;
                                                                                                                        this.CM = null;
                                                                                                                        this.CN = null;
                                                                                                                        this.CP = null;
                                                                                                                        this.JX = null;
                                                                                                                        this.K0 = (byte) 8;
                                                                                                                        if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                                                                                                            return b2Var;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (McpAuthException e104) {
                                                                                                                    e = e104;
                                                                                                                    b7Var = b7Var2;
                                                                                                                    kVar = kVar2;
                                                                                                                    c7VarBD = c7Var;
                                                                                                                    kVar2 = kVar;
                                                                                                                    c7Var = c7VarBD;
                                                                                                                    b7Var2 = b7Var;
                                                                                                                    if (z8) {
                                                                                                                        if (!(e instanceof McpAuthException.ExchangeFailed)) {
                                                                                                                            String str15 = this.K2;
                                                                                                                            String strW3 = c.W(e);
                                                                                                                            int iV3 = c.V(e);
                                                                                                                            iB4 = f52.f.B4(e);
                                                                                                                            if (iB4 != -1) {
                                                                                                                                if (iB4 != 0) {
                                                                                                                                    if (iB4 == 1) {
                                                                                                                                        btVar = b3.F;
                                                                                                                                        if (!((McpAuthException.Denied) e).C().equals("access_denied")) {
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else if (((McpAuthException.Cancelled) e).C()) {
                                                                                                                                    btVar = b3.G;
                                                                                                                                } else {
                                                                                                                                    btVar = b3.B;
                                                                                                                                }
                                                                                                                                c.BL(cVar2, str15, strW3, iV3, null, btVar, 8);
                                                                                                                            } else {
                                                                                                                                o80.k.X();
                                                                                                                            }
                                                                                                                            btVar = null;
                                                                                                                            c.BL(cVar2, str15, strW3, iV3, null, btVar, 8);
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    throw e;
                                                                                                                } catch (Throwable th8) {
                                                                                                                    th = th8;
                                                                                                                    cVar2.BF = null;
                                                                                                                    c7Var.J(null);
                                                                                                                    if (cVar2.X()) {
                                                                                                                        c2Var.B(str);
                                                                                                                    }
                                                                                                                    cr crVar7 = cr.CG;
                                                                                                                    f fVar8 = bm.B;
                                                                                                                    kVarBV = crVar7.BV(p96.q.B.CK);
                                                                                                                    vVar = new v(cVar2, xVar, kVar2);
                                                                                                                    this.CH = null;
                                                                                                                    this.CJ = null;
                                                                                                                    this.CK = null;
                                                                                                                    this.CL = null;
                                                                                                                    this.CM = null;
                                                                                                                    this.CN = th;
                                                                                                                    this.CP = null;
                                                                                                                    this.JX = null;
                                                                                                                    this.K0 = (byte) 9;
                                                                                                                    if (b9.BX(kVarBV, vVar, this) != bVar) {
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (McpAuthException e105) {
                                                                                                            e = e105;
                                                                                                        } catch (Throwable th9) {
                                                                                                            th = th9;
                                                                                                        }
                                                                                                    } catch (McpAuthException e106) {
                                                                                                        e = e106;
                                                                                                        b7Var = b7Var2;
                                                                                                        kVar = kVar2;
                                                                                                        c7VarBD = c7Var;
                                                                                                    } catch (Throwable th10) {
                                                                                                        th = th10;
                                                                                                    }
                                                                                                } catch (CancellationException e107) {
                                                                                                    e = e107;
                                                                                                    if (z) {
                                                                                                        try {
                                                                                                            cVar.BH(b8Var, "cancelled");
                                                                                                        } catch (McpAuthException e108) {
                                                                                                            e = e108;
                                                                                                        } catch (Throwable th11) {
                                                                                                            th = th11;
                                                                                                            cVar2.BF = null;
                                                                                                            c7Var.J(null);
                                                                                                            if (cVar2.X()) {
                                                                                                                c2Var.B(str);
                                                                                                            }
                                                                                                            cr crVar8 = cr.CG;
                                                                                                            f fVar9 = bm.B;
                                                                                                            kVarBV = crVar8.BV(p96.q.B.CK);
                                                                                                            vVar = new v(cVar2, xVar, kVar2);
                                                                                                            this.CH = null;
                                                                                                            this.CJ = null;
                                                                                                            this.CK = null;
                                                                                                            this.CL = null;
                                                                                                            this.CM = null;
                                                                                                            this.CN = th;
                                                                                                            this.CP = null;
                                                                                                            this.JX = null;
                                                                                                            this.K0 = (byte) 9;
                                                                                                            if (b9.BX(kVarBV, vVar, this) != bVar) {
                                                                                                                return bVar;
                                                                                                            }
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                    cVar.X();
                                                                                                    throw e;
                                                                                                }
                                                                                            } catch (McpAuthException e109) {
                                                                                                e = e109;
                                                                                            } catch (Throwable th12) {
                                                                                                th = th12;
                                                                                            }
                                                                                            b7Var = b7Var2;
                                                                                            kVar = kVar2;
                                                                                            c7VarBD = c7Var;
                                                                                        }
                                                                                    } catch (Throwable th13) {
                                                                                        th = th13;
                                                                                        cVar2.BF = null;
                                                                                        c7Var.J(null);
                                                                                        if (cVar2.X()) {
                                                                                            c2Var.B(str);
                                                                                        }
                                                                                        cr crVar9 = cr.CG;
                                                                                        f fVar10 = bm.B;
                                                                                        kVarBV = crVar9.BV(p96.q.B.CK);
                                                                                        vVar = new v(cVar2, xVar, kVar2);
                                                                                        this.CH = null;
                                                                                        this.CJ = null;
                                                                                        this.CK = null;
                                                                                        this.CL = null;
                                                                                        this.CM = null;
                                                                                        this.CN = th;
                                                                                        this.CP = null;
                                                                                        this.JX = null;
                                                                                        this.K0 = (byte) 9;
                                                                                        if (b9.BX(kVarBV, vVar, this) != bVar) {
                                                                                            return bVar;
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (CancellationException e110) {
                                                                                    e = e110;
                                                                                    if (z) {
                                                                                        cVar.BH(b8Var, "cancelled");
                                                                                    }
                                                                                    cVar.X();
                                                                                    throw e;
                                                                                }
                                                                            }
                                                                        }
                                                                        throw new McpAuthException.StartFailed(new IllegalStateException("start-auth returned neither connected=true nor an auth_url/state pair"), null);
                                                                    } catch (Throwable th14) {
                                                                        th = th14;
                                                                    }
                                                                } catch (McpAuthException e111) {
                                                                    e = e111;
                                                                }
                                                            }
                                                        } catch (McpAuthException e112) {
                                                            e = e112;
                                                        } catch (Throwable th15) {
                                                            th = th15;
                                                        }
                                                    } catch (McpAuthException e113) {
                                                        e = e113;
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                    }
                                                    kVar2 = kVar;
                                                    c7Var = c7VarBD;
                                                    b7Var2 = b7Var;
                                                    if (z8) {
                                                        if (!(e instanceof McpAuthException.ExchangeFailed) && !(e instanceof McpAuthException.StartFailed) && !(e instanceof McpAuthException.HandedToABrowser)) {
                                                            String str16 = this.K2;
                                                            String strW4 = c.W(e);
                                                            int iV4 = c.V(e);
                                                            iB4 = f52.f.B4(e);
                                                            if (iB4 != -1) {
                                                                if (iB4 != 0) {
                                                                    if (iB4 == 1) {
                                                                        btVar = b3.F;
                                                                        if (!((McpAuthException.Denied) e).C().equals("access_denied")) {
                                                                        }
                                                                    }
                                                                } else if (((McpAuthException.Cancelled) e).C()) {
                                                                    btVar = b3.G;
                                                                } else {
                                                                    btVar = b3.B;
                                                                }
                                                                c.BL(cVar2, str16, strW4, iV4, null, btVar, 8);
                                                            } else {
                                                                o80.k.X();
                                                            }
                                                            btVar = null;
                                                            c.BL(cVar2, str16, strW4, iV4, null, btVar, 8);
                                                        }
                                                    }
                                                    throw e;
                                                }
                                            } catch (McpAuthException e114) {
                                                e = e114;
                                            } catch (Throwable th17) {
                                                th = th17;
                                                cVar2.BF = null;
                                                c7Var.J(null);
                                                if (cVar2.X()) {
                                                    c2Var.B(str);
                                                }
                                                cr crVar10 = cr.CG;
                                                f fVar11 = bm.B;
                                                kVarBV = crVar10.BV(p96.q.B.CK);
                                                vVar = new v(cVar2, xVar, kVar2);
                                                this.CH = null;
                                                this.CJ = null;
                                                this.CK = null;
                                                this.CL = null;
                                                this.CM = null;
                                                this.CN = th;
                                                this.CP = null;
                                                this.JX = null;
                                                this.K0 = (byte) 9;
                                                if (b9.BX(kVarBV, vVar, this) != bVar) {
                                                    return bVar;
                                                }
                                                throw th;
                                            }
                                        } catch (McpAuthException e115) {
                                            e = e115;
                                        } catch (Throwable th18) {
                                            th = th18;
                                        }
                                    } catch (McpAuthException e116) {
                                        e = e116;
                                    } catch (Throwable th19) {
                                        th = th19;
                                    }
                                } catch (McpAuthException e117) {
                                    e = e117;
                                } catch (Throwable th20) {
                                    th = th20;
                                }
                            }
                            break;
                        } catch (McpAuthException e118) {
                            e = e118;
                        } catch (Throwable th21) {
                            th = th21;
                            kVar2 = kVar;
                            c7Var = c7VarBD;
                            b7Var2 = b7Var;
                            cVar2.BF = null;
                            c7Var.J(null);
                            if (cVar2.X()) {
                                c2Var.B(str);
                            }
                            cr crVar11 = cr.CG;
                            f fVar12 = bm.B;
                            kVarBV = crVar11.BV(p96.q.B.CK);
                            vVar = new v(cVar2, xVar, kVar2);
                            this.CH = null;
                            this.CJ = null;
                            this.CK = null;
                            this.CL = null;
                            this.CM = null;
                            this.CN = th;
                            this.CP = null;
                            this.JX = null;
                            this.K0 = (byte) 9;
                            if (b9.BX(kVarBV, vVar, this) != bVar) {
                                return bVar;
                            }
                            throw th;
                        }
                        return bVar;
                    case 1:
                        kVar = this.CM;
                        c7VarBD = this.CL;
                        b7Var = this.CK;
                        zVarC = this.CJ;
                        p51.j.F(obj);
                        kVar2 = kVar;
                        c7Var = c7VarBD;
                        b7Var2 = b7Var;
                        String str17 = this.K2;
                        Context context2 = this.K3;
                        b8 b8Var4 = this.K4;
                        String str18 = this.K5;
                        String str19 = this.K6;
                        boolean z13 = this.K7;
                        boolean z14 = this.K8;
                        p69.b bVar3 = this.K9;
                        this.CH = b8Var2;
                        this.CJ = zVarC;
                        this.CK = b7Var;
                        this.CL = c7VarBD;
                        this.CM = kVar;
                        this.K0 = (byte) 2;
                        objBD = c.BD(cVar2, str17, context2, null, null, b8Var4, str18, str19, z13, false, z14, false, null, null, bVar3, this, 7180);
                        if (objBD != bVar) {
                            qVar = (q) objBD;
                            b = -1;
                            if (qVar != null) {
                                b = 0;
                                if (!(qVar instanceof m)) {
                                    b = 1;
                                    if (!(qVar instanceof l)) {
                                        b = -2;
                                        if (qVar instanceof n) {
                                            b = 2;
                                        }
                                    }
                                }
                            }
                            if (b == -1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (b == 0) {
                                throw new McpAuthException.HandedToABrowser(6, "Authentication continues in a browser", null);
                            }
                            if (b == 1) {
                                throw new McpAuthException.Cancelled(true);
                            }
                            gVar = ((n) qVar).B;
                            b44 = -1;
                            if (gVar != null) {
                                b44 = 0;
                                if (!(gVar instanceof d27.f)) {
                                    b44 = -2;
                                    if (gVar instanceof d27.d) {
                                        b44 = 1;
                                    }
                                }
                            }
                            if (b44 == -1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (b44 != 0) {
                                throw new McpAuthException.StartFailed(d27.n.B0((d27.d) gVar), (d27.d) gVar);
                            }
                            if (p70.q.H(((cx) ((d27.f) gVar).CG).D, Boolean.TRUE)) {
                                str3 = ((cx) ((d27.f) gVar).CG).C;
                                if (str3 != null) {
                                    if (((cx) ((d27.f) gVar).CG).B == null) {
                                        str3 = null;
                                    }
                                    if (str3 != null) {
                                        b7Var.CF = str3;
                                        cVar2.BF = str3;
                                        b8Var = this.K4;
                                        cVar = cVar2;
                                        z = z8;
                                        this.CH = b8Var2;
                                        this.CJ = null;
                                        this.CK = b7Var;
                                        this.CL = c7VarBD;
                                        this.CM = kVar;
                                        this.CN = null;
                                        this.CP = cVar2;
                                        this.JX = b8Var;
                                        this.JZ = z8;
                                        this.K0 = (byte) 5;
                                        objBD = ((b0) zVarC).V(this);
                                        if (objBD != bVar) {
                                            b4Var = (b4) objBD;
                                            if (b4Var != null) {
                                                throw new McpAuthException.Cancelled();
                                            }
                                            str5 = b4Var.D;
                                            if (str5 == null) {
                                                throw new McpAuthException.Denied(str5);
                                            }
                                            if (b4Var.B.length() != 0) {
                                                throw new McpAuthException.MissingCallbackParameters(6, "Authentication failed: missing 'code' parameter", null);
                                            }
                                            b7Var = b7Var2;
                                            kVar = kVar2;
                                            c7VarBD = c7Var;
                                            bg6Var = new bg6(b8Var2, this.KC, cVar2, (byte) 24);
                                            if (cVar2.B0()) {
                                                String str110 = this.K2;
                                                String str111 = b4Var.B;
                                                String str112 = b4Var.C;
                                                List list2 = b4Var.F;
                                                db dbVar2 = new db((byte) 26);
                                                boolean z15 = this.K8;
                                                this.CH = null;
                                                this.CJ = null;
                                                this.CK = b7Var2;
                                                this.CL = c7Var;
                                                this.CM = kVar2;
                                                this.CN = null;
                                                this.CP = null;
                                                this.JX = null;
                                                this.K0 = (byte) 6;
                                                objJ = cVar2.J(str110, str111, str112, list2, dbVar2, z15, bg6Var, new gw(cVar2, this, (byte) 15));
                                                b7Var = b7Var2;
                                                kVar = kVar2;
                                                c7VarBD = c7Var;
                                                if (objJ != bVar) {
                                                    cVar2.BF = null;
                                                    c7VarBD.J(null);
                                                    if (cVar2.X()) {
                                                        c2Var.B(str6);
                                                    }
                                                    cr crVar12 = cr.CG;
                                                    f fVar13 = bm.B;
                                                    kVarBV2 = crVar12.BV(p96.q.B.CK);
                                                    vVar3 = new v(cVar2, xVar, kVar);
                                                    this.CH = null;
                                                    this.CJ = null;
                                                    this.CK = null;
                                                    this.CL = null;
                                                    this.CM = null;
                                                    this.CN = null;
                                                    this.CP = null;
                                                    this.JX = null;
                                                    this.K0 = (byte) 8;
                                                    if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                                        return b2Var;
                                                    }
                                                }
                                            } else {
                                                bfVarM = b9.M(cVar2.H, null, 0, new mm((byte) 16, cVar2, b4Var, bg6Var, this.K2, this.K8), 3);
                                                this.CH = null;
                                                this.CJ = null;
                                                this.CK = b7Var;
                                                this.CL = c7VarBD;
                                                this.CM = kVar;
                                                this.CN = null;
                                                this.CP = null;
                                                this.JX = null;
                                                this.K0 = (byte) 7;
                                                if (bfVarM.V(this) != bVar) {
                                                    cVar2.BF = null;
                                                    c7VarBD.J(null);
                                                    if (cVar2.X()) {
                                                        c2Var.B(str6);
                                                    }
                                                    cr crVar13 = cr.CG;
                                                    f fVar14 = bm.B;
                                                    kVarBV2 = crVar13.BV(p96.q.B.CK);
                                                    vVar3 = new v(cVar2, xVar, kVar);
                                                    this.CH = null;
                                                    this.CJ = null;
                                                    this.CK = null;
                                                    this.CL = null;
                                                    this.CM = null;
                                                    this.CN = null;
                                                    this.CP = null;
                                                    this.JX = null;
                                                    this.K0 = (byte) 8;
                                                    if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                                        return b2Var;
                                                    }
                                                }
                                            }
                                            b7Var = b7Var2;
                                            kVar = kVar2;
                                            c7VarBD = c7Var;
                                        }
                                    }
                                }
                                throw new McpAuthException.StartFailed(new IllegalStateException("start-auth returned neither connected=true nor an auth_url/state pair"), null);
                            }
                            str2 = this.K2;
                            this.CH = null;
                            this.CJ = null;
                            this.CK = b7Var;
                            this.CL = c7VarBD;
                            this.CM = kVar;
                            this.CN = null;
                            this.CP = null;
                            this.K0 = (byte) 3;
                            if (cVar2.BJ(str2, z8, new d71.l(cVar2, this, (byte) 8)) != bVar) {
                                cVar2.BF = null;
                                c7VarBD.J(null);
                                if (b9.BC(cVar2.H)) {
                                    c2Var.B(str4);
                                }
                                cr crVar14 = cr.CG;
                                f fVar15 = bm.B;
                                kVarC9 = jk.C9(crVar14, p96.q.B.CK);
                                vVar2 = new v(cVar2, xVar, kVar);
                                this.CH = null;
                                this.CJ = null;
                                this.CK = null;
                                this.CL = null;
                                this.CM = null;
                                this.CN = null;
                                this.CP = null;
                                this.JX = b2Var;
                                this.K0 = (byte) 4;
                                if (b9.BX(kVarC9, vVar2, this) != bVar) {
                                    return b2Var;
                                }
                            }
                            kVar2 = kVar;
                            c7Var = c7VarBD;
                            b7Var2 = b7Var;
                            if (z8) {
                                if (!(e instanceof McpAuthException.ExchangeFailed)) {
                                    String str113 = this.K2;
                                    String strW5 = c.W(e);
                                    int iV5 = c.V(e);
                                    iB4 = f52.f.B4(e);
                                    if (iB4 != -1) {
                                        if (iB4 != 0) {
                                            if (iB4 == 1) {
                                                btVar = b3.F;
                                                if (!((McpAuthException.Denied) e).C().equals("access_denied")) {
                                                }
                                            }
                                        } else if (((McpAuthException.Cancelled) e).C()) {
                                            btVar = b3.G;
                                        } else {
                                            btVar = b3.B;
                                        }
                                        c.BL(cVar2, str113, strW5, iV5, null, btVar, 8);
                                    } else {
                                        o80.k.X();
                                    }
                                    btVar = null;
                                    c.BL(cVar2, str113, strW5, iV5, null, btVar, 8);
                                }
                                break;
                            }
                            throw e;
                        }
                        return bVar;
                    case 2:
                        kVar = this.CM;
                        c7VarBD = this.CL;
                        b7Var = this.CK;
                        zVarC = this.CJ;
                        kVar2 = kVar;
                        c7Var = c7VarBD;
                        b7Var2 = b7Var;
                        p51.j.F(obj);
                        qVar = (q) objBD;
                        b = -1;
                        if (qVar != null) {
                            b = 0;
                            if (!(qVar instanceof m)) {
                                b = 1;
                                if (!(qVar instanceof l)) {
                                    b = -2;
                                    if (qVar instanceof n) {
                                        b = 2;
                                    }
                                }
                            }
                        }
                        if (b == -1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (b == 0) {
                            throw new McpAuthException.HandedToABrowser(6, "Authentication continues in a browser", null);
                        }
                        if (b == 1) {
                            throw new McpAuthException.Cancelled(true);
                        }
                        gVar = ((n) qVar).B;
                        b44 = -1;
                        if (gVar != null) {
                            b44 = 0;
                            if (!(gVar instanceof d27.f)) {
                                b44 = -2;
                                if (gVar instanceof d27.d) {
                                    b44 = 1;
                                }
                            }
                        }
                        if (b44 == -1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (b44 != 0) {
                            throw new McpAuthException.StartFailed(d27.n.B0((d27.d) gVar), (d27.d) gVar);
                        }
                        if (p70.q.H(((cx) ((d27.f) gVar).CG).D, Boolean.TRUE)) {
                            str3 = ((cx) ((d27.f) gVar).CG).C;
                            if (str3 != null) {
                                if (((cx) ((d27.f) gVar).CG).B == null) {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    b7Var.CF = str3;
                                    cVar2.BF = str3;
                                    b8Var = this.K4;
                                    cVar = cVar2;
                                    z = z8;
                                    this.CH = b8Var2;
                                    this.CJ = null;
                                    this.CK = b7Var;
                                    this.CL = c7VarBD;
                                    this.CM = kVar;
                                    this.CN = null;
                                    this.CP = cVar2;
                                    this.JX = b8Var;
                                    this.JZ = z8;
                                    this.K0 = (byte) 5;
                                    objBD = ((b0) zVarC).V(this);
                                    if (objBD != bVar) {
                                        b4Var = (b4) objBD;
                                        if (b4Var != null) {
                                            throw new McpAuthException.Cancelled();
                                        }
                                        str5 = b4Var.D;
                                        if (str5 == null) {
                                            throw new McpAuthException.Denied(str5);
                                        }
                                        if (b4Var.B.length() != 0) {
                                            throw new McpAuthException.MissingCallbackParameters(6, "Authentication failed: missing 'code' parameter", null);
                                        }
                                        b7Var = b7Var2;
                                        kVar = kVar2;
                                        c7VarBD = c7Var;
                                        bg6Var = new bg6(b8Var2, this.KC, cVar2, (byte) 24);
                                        if (cVar2.B0()) {
                                            String str114 = this.K2;
                                            String str115 = b4Var.B;
                                            String str116 = b4Var.C;
                                            List list3 = b4Var.F;
                                            db dbVar3 = new db((byte) 26);
                                            boolean z16 = this.K8;
                                            this.CH = null;
                                            this.CJ = null;
                                            this.CK = b7Var2;
                                            this.CL = c7Var;
                                            this.CM = kVar2;
                                            this.CN = null;
                                            this.CP = null;
                                            this.JX = null;
                                            this.K0 = (byte) 6;
                                            objJ = cVar2.J(str114, str115, str116, list3, dbVar3, z16, bg6Var, new gw(cVar2, this, (byte) 15));
                                            b7Var = b7Var2;
                                            kVar = kVar2;
                                            c7VarBD = c7Var;
                                            if (objJ != bVar) {
                                                cVar2.BF = null;
                                                c7VarBD.J(null);
                                                if (cVar2.X()) {
                                                    c2Var.B(str6);
                                                }
                                                cr crVar15 = cr.CG;
                                                f fVar16 = bm.B;
                                                kVarBV2 = crVar15.BV(p96.q.B.CK);
                                                vVar3 = new v(cVar2, xVar, kVar);
                                                this.CH = null;
                                                this.CJ = null;
                                                this.CK = null;
                                                this.CL = null;
                                                this.CM = null;
                                                this.CN = null;
                                                this.CP = null;
                                                this.JX = null;
                                                this.K0 = (byte) 8;
                                                if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                                    return b2Var;
                                                }
                                            }
                                        } else {
                                            bfVarM = b9.M(cVar2.H, null, 0, new mm((byte) 16, cVar2, b4Var, bg6Var, this.K2, this.K8), 3);
                                            this.CH = null;
                                            this.CJ = null;
                                            this.CK = b7Var;
                                            this.CL = c7VarBD;
                                            this.CM = kVar;
                                            this.CN = null;
                                            this.CP = null;
                                            this.JX = null;
                                            this.K0 = (byte) 7;
                                            if (bfVarM.V(this) != bVar) {
                                                cVar2.BF = null;
                                                c7VarBD.J(null);
                                                if (cVar2.X()) {
                                                    c2Var.B(str6);
                                                }
                                                cr crVar16 = cr.CG;
                                                f fVar17 = bm.B;
                                                kVarBV2 = crVar16.BV(p96.q.B.CK);
                                                vVar3 = new v(cVar2, xVar, kVar);
                                                this.CH = null;
                                                this.CJ = null;
                                                this.CK = null;
                                                this.CL = null;
                                                this.CM = null;
                                                this.CN = null;
                                                this.CP = null;
                                                this.JX = null;
                                                this.K0 = (byte) 8;
                                                if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                                    return b2Var;
                                                }
                                            }
                                        }
                                        b7Var = b7Var2;
                                        kVar = kVar2;
                                        c7VarBD = c7Var;
                                    }
                                }
                            }
                            throw new McpAuthException.StartFailed(new IllegalStateException("start-auth returned neither connected=true nor an auth_url/state pair"), null);
                        }
                        str2 = this.K2;
                        this.CH = null;
                        this.CJ = null;
                        this.CK = b7Var;
                        this.CL = c7VarBD;
                        this.CM = kVar;
                        this.CN = null;
                        this.CP = null;
                        this.K0 = (byte) 3;
                        if (cVar2.BJ(str2, z8, new d71.l(cVar2, this, (byte) 8)) != bVar) {
                            cVar2.BF = null;
                            c7VarBD.J(null);
                            if (b9.BC(cVar2.H)) {
                                c2Var.B(str4);
                            }
                            cr crVar17 = cr.CG;
                            f fVar18 = bm.B;
                            kVarC9 = jk.C9(crVar17, p96.q.B.CK);
                            vVar2 = new v(cVar2, xVar, kVar);
                            this.CH = null;
                            this.CJ = null;
                            this.CK = null;
                            this.CL = null;
                            this.CM = null;
                            this.CN = null;
                            this.CP = null;
                            this.JX = b2Var;
                            this.K0 = (byte) 4;
                            if (b9.BX(kVarC9, vVar2, this) != bVar) {
                                return b2Var;
                            }
                        }
                        return bVar;
                        kVar2 = kVar;
                        c7Var = c7VarBD;
                        b7Var2 = b7Var;
                        if (z8) {
                            if (!(e instanceof McpAuthException.ExchangeFailed)) {
                                String str117 = this.K2;
                                String strW6 = c.W(e);
                                int iV6 = c.V(e);
                                iB4 = f52.f.B4(e);
                                if (iB4 != -1) {
                                    if (iB4 != 0) {
                                        if (iB4 == 1) {
                                            btVar = b3.F;
                                            if (!((McpAuthException.Denied) e).C().equals("access_denied")) {
                                            }
                                        }
                                    } else if (((McpAuthException.Cancelled) e).C()) {
                                        btVar = b3.G;
                                    } else {
                                        btVar = b3.B;
                                    }
                                    c.BL(cVar2, str117, strW6, iV6, null, btVar, 8);
                                } else {
                                    o80.k.X();
                                }
                                btVar = null;
                                c.BL(cVar2, str117, strW6, iV6, null, btVar, 8);
                            }
                            break;
                        }
                        throw e;
                    case 3:
                        kVar = this.CM;
                        c7VarBD = this.CL;
                        b7Var = this.CK;
                        p51.j.F(obj);
                        cVar2.BF = null;
                        c7VarBD.J(null);
                        if (b9.BC(cVar2.H)) {
                            c2Var.B(str4);
                        }
                        cr crVar18 = cr.CG;
                        f fVar19 = bm.B;
                        kVarC9 = jk.C9(crVar18, p96.q.B.CK);
                        vVar2 = new v(cVar2, xVar, kVar);
                        this.CH = null;
                        this.CJ = null;
                        this.CK = null;
                        this.CL = null;
                        this.CM = null;
                        this.CN = null;
                        this.CP = null;
                        this.JX = b2Var;
                        this.K0 = (byte) 4;
                        if (b9.BX(kVarC9, vVar2, this) != bVar) {
                            return bVar;
                        }
                        return b2Var;
                    case 4:
                        b2 b2Var2 = (b2) this.JX;
                        p51.j.F(obj);
                        return b2Var2;
                    case 5:
                        z = this.JZ;
                        b8Var = (b8) this.JX;
                        cVar = this.CP;
                        kVar2 = this.CM;
                        c7Var = this.CL;
                        b7Var2 = this.CK;
                        try {
                            p51.j.F(obj);
                            b4Var = (b4) objBD;
                            if (b4Var != null) {
                                throw new McpAuthException.Cancelled();
                            }
                            str5 = b4Var.D;
                            if (str5 == null) {
                                throw new McpAuthException.Denied(str5);
                            }
                            if (b4Var.B.length() != 0) {
                                throw new McpAuthException.MissingCallbackParameters(6, "Authentication failed: missing 'code' parameter", null);
                            }
                            b7Var = b7Var2;
                            kVar = kVar2;
                            c7VarBD = c7Var;
                            bg6Var = new bg6(b8Var2, this.KC, cVar2, (byte) 24);
                            if (cVar2.B0()) {
                                String str118 = this.K2;
                                String str119 = b4Var.B;
                                String str1110 = b4Var.C;
                                List list4 = b4Var.F;
                                db dbVar4 = new db((byte) 26);
                                boolean z17 = this.K8;
                                this.CH = null;
                                this.CJ = null;
                                this.CK = b7Var2;
                                this.CL = c7Var;
                                this.CM = kVar2;
                                this.CN = null;
                                this.CP = null;
                                this.JX = null;
                                this.K0 = (byte) 6;
                                objJ = cVar2.J(str118, str119, str1110, list4, dbVar4, z17, bg6Var, new gw(cVar2, this, (byte) 15));
                                b7Var = b7Var2;
                                kVar = kVar2;
                                c7VarBD = c7Var;
                                if (objJ != bVar) {
                                    cVar2.BF = null;
                                    c7VarBD.J(null);
                                    if (cVar2.X()) {
                                        c2Var.B(str6);
                                    }
                                    cr crVar19 = cr.CG;
                                    f fVar110 = bm.B;
                                    kVarBV2 = crVar19.BV(p96.q.B.CK);
                                    vVar3 = new v(cVar2, xVar, kVar);
                                    this.CH = null;
                                    this.CJ = null;
                                    this.CK = null;
                                    this.CL = null;
                                    this.CM = null;
                                    this.CN = null;
                                    this.CP = null;
                                    this.JX = null;
                                    this.K0 = (byte) 8;
                                    if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                        return b2Var;
                                    }
                                }
                            } else {
                                bfVarM = b9.M(cVar2.H, null, 0, new mm((byte) 16, cVar2, b4Var, bg6Var, this.K2, this.K8), 3);
                                this.CH = null;
                                this.CJ = null;
                                this.CK = b7Var;
                                this.CL = c7VarBD;
                                this.CM = kVar;
                                this.CN = null;
                                this.CP = null;
                                this.JX = null;
                                this.K0 = (byte) 7;
                                if (bfVarM.V(this) != bVar) {
                                    cVar2.BF = null;
                                    c7VarBD.J(null);
                                    if (cVar2.X()) {
                                        c2Var.B(str6);
                                    }
                                    cr crVar110 = cr.CG;
                                    f fVar111 = bm.B;
                                    kVarBV2 = crVar110.BV(p96.q.B.CK);
                                    vVar3 = new v(cVar2, xVar, kVar);
                                    this.CH = null;
                                    this.CJ = null;
                                    this.CK = null;
                                    this.CL = null;
                                    this.CM = null;
                                    this.CN = null;
                                    this.CP = null;
                                    this.JX = null;
                                    this.K0 = (byte) 8;
                                    if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                                        return b2Var;
                                    }
                                }
                            }
                            return bVar;
                        } catch (McpAuthException e119) {
                            e = e119;
                            b7Var = b7Var2;
                            kVar = kVar2;
                            c7VarBD = c7Var;
                        } catch (CancellationException e120) {
                            e = e120;
                            if (z) {
                                cVar.BH(b8Var, "cancelled");
                            }
                            cVar.X();
                            throw e;
                        } catch (Throwable th22) {
                            th = th22;
                            cVar2.BF = null;
                            c7Var.J(null);
                            if (cVar2.X()) {
                                c2Var.B(str);
                            }
                            cr crVar111 = cr.CG;
                            f fVar112 = bm.B;
                            kVarBV = crVar111.BV(p96.q.B.CK);
                            vVar = new v(cVar2, xVar, kVar2);
                            this.CH = null;
                            this.CJ = null;
                            this.CK = null;
                            this.CL = null;
                            this.CM = null;
                            this.CN = th;
                            this.CP = null;
                            this.JX = null;
                            this.K0 = (byte) 9;
                            if (b9.BX(kVarBV, vVar, this) != bVar) {
                                return bVar;
                            }
                            throw th;
                        }
                        b7Var = b7Var2;
                        kVar = kVar2;
                        c7VarBD = c7Var;
                        kVar2 = kVar;
                        c7Var = c7VarBD;
                        b7Var2 = b7Var;
                        if (z8) {
                            if (!(e instanceof McpAuthException.ExchangeFailed)) {
                                String str1111 = this.K2;
                                String strW7 = c.W(e);
                                int iV7 = c.V(e);
                                iB4 = f52.f.B4(e);
                                if (iB4 != -1) {
                                    if (iB4 != 0) {
                                        if (iB4 == 1) {
                                            btVar = b3.F;
                                            if (!((McpAuthException.Denied) e).C().equals("access_denied")) {
                                            }
                                        }
                                    } else if (((McpAuthException.Cancelled) e).C()) {
                                        btVar = b3.G;
                                    } else {
                                        btVar = b3.B;
                                    }
                                    c.BL(cVar2, str1111, strW7, iV7, null, btVar, 8);
                                } else {
                                    o80.k.X();
                                }
                                btVar = null;
                                c.BL(cVar2, str1111, strW7, iV7, null, btVar, 8);
                            }
                            break;
                        }
                        throw e;
                    case 6:
                        kVar = this.CM;
                        c7VarBD = this.CL;
                        b7Var = this.CK;
                        p51.j.F(obj);
                        cVar2.BF = null;
                        c7VarBD.J(null);
                        if (cVar2.X()) {
                            c2Var.B(str6);
                        }
                        cr crVar112 = cr.CG;
                        f fVar113 = bm.B;
                        kVarBV2 = crVar112.BV(p96.q.B.CK);
                        vVar3 = new v(cVar2, xVar, kVar);
                        this.CH = null;
                        this.CJ = null;
                        this.CK = null;
                        this.CL = null;
                        this.CM = null;
                        this.CN = null;
                        this.CP = null;
                        this.JX = null;
                        this.K0 = (byte) 8;
                        if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                            return b2Var;
                        }
                        return bVar;
                    case 7:
                        kVar = this.CM;
                        c7VarBD = this.CL;
                        b7Var = this.CK;
                        p51.j.F(obj);
                        cVar2.BF = null;
                        c7VarBD.J(null);
                        if (cVar2.X()) {
                            c2Var.B(str6);
                        }
                        cr crVar113 = cr.CG;
                        f fVar114 = bm.B;
                        kVarBV2 = crVar113.BV(p96.q.B.CK);
                        vVar3 = new v(cVar2, xVar, kVar);
                        this.CH = null;
                        this.CJ = null;
                        this.CK = null;
                        this.CL = null;
                        this.CM = null;
                        this.CN = null;
                        this.CP = null;
                        this.JX = null;
                        this.K0 = (byte) 8;
                        if (b9.BX(kVarBV2, vVar3, this) != bVar) {
                            return b2Var;
                        }
                        return bVar;
                    case 8:
                        p51.j.F(obj);
                        return b2Var;
                    default:
                        Throwable th23 = this.CN;
                        p51.j.F(obj);
                        throw th23;
                }
            } catch (McpAuthException e121) {
                e = e121;
            } catch (Throwable th24) {
                th = th24;
            }
        } catch (McpAuthException e122) {
            e = e122;
        } catch (Throwable th25) {
            th = th25;
        }
    }
}
