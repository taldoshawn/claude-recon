package com.anthropic.claude.logout;

import c68.b1;
import com.anthropic.claude.core.telemetry.SilentException;
import d07.d;
import d37.cb;
import d38.b2;
import d38.f7;
import d45.bf;
import e37.d2;
import e81.kr;
import f19.l6;
import f31.dj;
import f67.x;
import g12.j;
import g33.h;
import g56.b9;
import g59.z;
import g82.cd;
import h02.b5;
import h25.q;
import h39.l;
import h80.b0;
import h80.cf;
import h80.cw;
import h80.cz;
import h80.d0;
import h80.m;
import h80.n;
import h80.s;
import h80.t;
import h9.cj;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p51.k;
import p52.bb;
import p52.bk;
import p52.bs;
import p52.v;
import p58.f;
import p69.g;
import p90.c7;
import p90.c8;
import p90.cx;
import p93.d1;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final d B;
    public final cd B0;
    public final kr B1;
    public final List B2;
    public final b2 B3;
    public volatile cx B5;
    public boolean B6;
    public volatile boolean B9;
    public final i17.b C;
    public final b1 D;
    public final String F;
    public final g25.d G;
    public final b9 H;
    public final g12.b J;
    public final j K;
    public final bf L;
    public final q M;
    public final q N;
    public final h80.b1 P;
    public final s Q;
    public final h80.cd R;
    public final f7 S;
    public final List T;
    public final cf V;
    public final m06.d W;
    public final t X;
    public final cz Z;
    public final cj B4 = h9.j.BH(null);
    public final LinkedHashMap B7 = new LinkedHashMap();
    public final c8 B8 = p90.b9.G();

    public c(d dVar, i17.b bVar, b1 b1Var, String str, g25.d dVar2, b9 b9Var, g12.b bVar2, j jVar, bf bfVar, q qVar, q qVar2, h80.b1 b1Var2, s sVar, h80.cd cdVar, f7 f7Var, List list, cf cfVar, m06.d dVar3, t tVar, cz czVar, cd cdVar2, kr krVar, List list2, b2 b2Var) {
        this.B = dVar;
        this.C = bVar;
        this.D = b1Var;
        this.F = str;
        this.G = dVar2;
        this.H = b9Var;
        this.J = bVar2;
        this.K = jVar;
        this.L = bfVar;
        this.M = qVar;
        this.N = qVar2;
        this.P = b1Var2;
        this.Q = sVar;
        this.R = cdVar;
        this.S = f7Var;
        this.T = list;
        this.V = cfVar;
        this.W = dVar3;
        this.X = tVar;
        this.Z = czVar;
        this.B0 = cdVar2;
        this.B1 = krVar;
        this.B2 = list2;
        this.B3 = b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0027  */
    public static String J(h hVar, g56.b bVar) {
        boolean z;
        String str = hVar.CF;
        if (bVar == null) {
            return str;
        }
        int iOrdinal = hVar.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 7 && iOrdinal != 8 && iOrdinal != 10) {
            z = iOrdinal != 12;
        }
        return (p70.q.H(bVar.C, "account_deleted") || (p70.q.H(bVar.C, "server_says_account_deleted") && hVar != h.ACCOUNT_DELETED) || (z && b5.BB(bVar))) ? bVar.C : str;
    }

    public static void K(String str, CancellationException cancellationException, z zVar, Map map) {
        if (g59.q.J(cancellationException)) {
            return;
        }
        g59.b1.M(g59.b1.B, new SilentException(j7.b.V("AccountLogoutCleaner.", str, ": ", i3.b.B4(cancellationException))), null, zVar, map, Q(str, cancellationException, zVar), 18);
    }

    public static /* synthetic */ void L(String str, CancellationException cancellationException) {
        K(str, cancellationException, z.CH, bb.CF);
    }

    public static List Q(String str, Exception exc, z zVar) {
        int iOrdinal = zVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return v.T("account_logout_cleaner", str, i3.b.B4(exc));
        }
        return null;
    }

    public static Object S(long j, final String str, g gVar, e82.b bVar) {
        Object objC2 = bVar.CH;
        p51.j.F(objC2);
        if (bVar.CJ) {
            str = bVar.CG;
        } else {
            l6 l6Var = new l6(gVar, (byte) 21);
            bVar.CG = str;
            bVar.CJ = true;
            objC2 = p90.b9.C2(j, l6Var, bVar);
            p59.b bVar2 = p59.b.CF;
            if (objC2 == bVar2) {
                return bVar2;
            }
        }
        if (objC2 != null) {
            return objC2;
        }
        throw new IllegalStateException(str) { // from class: com.anthropic.claude.logout.AccountLogoutCleaner$StepTimedOut
        };
    }

    public static Object T(c cVar, long j, g gVar, f fVar, int i) {
        if ((i & 1) != 0) {
            j = n.C;
        }
        return S(j, "timed out after ".concat(p80.j.B7(j)), gVar, new e82.b(cVar, fVar, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02c3 A[Catch: Exception -> 0x02e8, TryCatch #17 {Exception -> 0x02e8, blocks: (B:89:0x0287, B:109:0x02bd, B:111:0x02c3, B:112:0x02d0, B:114:0x02db, B:108:0x02b8), top: B:312:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02db A[Catch: Exception -> 0x02e8, TRY_LEAVE, TryCatch #17 {Exception -> 0x02e8, blocks: (B:89:0x0287, B:109:0x02bd, B:111:0x02c3, B:112:0x02d0, B:114:0x02db, B:108:0x02b8), top: B:312:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x033a A[PHI: r10 r12 r13 r14 r15
      0x033a: PHI (r10v9 g33.h) = (r10v6 g33.h), (r10v11 g33.h) binds: [B:122:0x0338, B:27:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x033a: PHI (r12v7 boolean) = (r12v5 boolean), (r12v8 boolean) binds: [B:122:0x0338, B:27:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x033a: PHI (r13v7 boolean) = (r13v5 boolean), (r13v8 boolean) binds: [B:122:0x0338, B:27:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x033a: PHI (r14v7 boolean) = (r14v5 boolean), (r14v8 boolean) binds: [B:122:0x0338, B:27:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x033a: PHI (r15v7 boolean) = (r15v5 boolean), (r15v8 boolean) binds: [B:122:0x0338, B:27:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:125:0x034f A[PHI: r10 r12 r13 r14 r15
      0x034f: PHI (r10v12 g33.h) = (r10v9 g33.h), (r10v14 g33.h) binds: [B:124:0x034d, B:26:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x034f: PHI (r12v9 boolean) = (r12v7 boolean), (r12v10 boolean) binds: [B:124:0x034d, B:26:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x034f: PHI (r13v9 boolean) = (r13v7 boolean), (r13v10 boolean) binds: [B:124:0x034d, B:26:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x034f: PHI (r14v9 boolean) = (r14v7 boolean), (r14v10 boolean) binds: [B:124:0x034d, B:26:0x00d3] A[DONT_GENERATE, DONT_INLINE]
      0x034f: PHI (r15v9 boolean) = (r15v7 boolean), (r15v10 boolean) binds: [B:124:0x034d, B:26:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:134:0x039b  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b9 A[PHI: r10 r12 r13 r14 r15
      0x03b9: PHI (r10v16 g33.h) = (r10v12 g33.h), (r10v15 g33.h), (r10v15 g33.h), (r10v18 g33.h) binds: [B:127:0x0376, B:135:0x03a3, B:134:0x039b, B:22:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x03b9: PHI (r12v12 boolean) = (r12v9 boolean), (r12v11 boolean), (r12v11 boolean), (r12v13 boolean) binds: [B:127:0x0376, B:135:0x03a3, B:134:0x039b, B:22:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x03b9: PHI (r13v12 boolean) = (r13v9 boolean), (r13v11 boolean), (r13v11 boolean), (r13v13 boolean) binds: [B:127:0x0376, B:135:0x03a3, B:134:0x039b, B:22:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x03b9: PHI (r14v12 boolean) = (r14v9 boolean), (r14v11 boolean), (r14v11 boolean), (r14v13 boolean) binds: [B:127:0x0376, B:135:0x03a3, B:134:0x039b, B:22:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x03b9: PHI (r15v12 boolean) = (r15v9 boolean), (r15v11 boolean), (r15v11 boolean), (r15v13 boolean) binds: [B:127:0x0376, B:135:0x03a3, B:134:0x039b, B:22:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0424  */
    /* JADX WARN: Code duplicated, block: B:159:0x042c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0442 A[PHI: r10 r12 r13 r14 r15
      0x0442: PHI (r10v20 g33.h) = (r10v16 g33.h), (r10v19 g33.h), (r10v19 g33.h), (r10v22 g33.h) binds: [B:144:0x03f6, B:159:0x042c, B:158:0x0424, B:17:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x0442: PHI (r12v15 boolean) = (r12v12 boolean), (r12v14 boolean), (r12v14 boolean), (r12v16 boolean) binds: [B:144:0x03f6, B:159:0x042c, B:158:0x0424, B:17:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x0442: PHI (r13v15 boolean) = (r13v12 boolean), (r13v14 boolean), (r13v14 boolean), (r13v16 boolean) binds: [B:144:0x03f6, B:159:0x042c, B:158:0x0424, B:17:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x0442: PHI (r14v15 boolean) = (r14v12 boolean), (r14v14 boolean), (r14v14 boolean), (r14v16 boolean) binds: [B:144:0x03f6, B:159:0x042c, B:158:0x0424, B:17:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x0442: PHI (r15v15 boolean) = (r15v12 boolean), (r15v14 boolean), (r15v14 boolean), (r15v16 boolean) binds: [B:144:0x03f6, B:159:0x042c, B:158:0x0424, B:17:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:163:0x044f A[Catch: Exception -> 0x045d, TRY_LEAVE, TryCatch #11 {Exception -> 0x045d, blocks: (B:161:0x0449, B:163:0x044f), top: B:300:0x0449 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:185:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:186:0x04f9 A[PHI: r10 r12 r13 r14 r15
      0x04f9: PHI (r10v24 g33.h) = (r10v20 g33.h), (r10v23 g33.h), (r10v23 g33.h), (r10v26 g33.h) binds: [B:176:0x04b5, B:185:0x04e1, B:184:0x04d9, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x04f9: PHI (r12v18 boolean) = (r12v15 boolean), (r12v17 boolean), (r12v17 boolean), (r12v19 boolean) binds: [B:176:0x04b5, B:185:0x04e1, B:184:0x04d9, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x04f9: PHI (r13v18 boolean) = (r13v15 boolean), (r13v17 boolean), (r13v17 boolean), (r13v19 boolean) binds: [B:176:0x04b5, B:185:0x04e1, B:184:0x04d9, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x04f9: PHI (r14v18 boolean) = (r14v15 boolean), (r14v17 boolean), (r14v17 boolean), (r14v19 boolean) binds: [B:176:0x04b5, B:185:0x04e1, B:184:0x04d9, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x04f9: PHI (r15v18 boolean) = (r15v15 boolean), (r15v17 boolean), (r15v17 boolean), (r15v19 boolean) binds: [B:176:0x04b5, B:185:0x04e1, B:184:0x04d9, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:191:0x051b A[Catch: Exception -> 0x0528, TRY_LEAVE, TryCatch #19 {Exception -> 0x0528, blocks: (B:189:0x050c, B:191:0x051b), top: B:316:0x050c }] */
    /* JADX WARN: Code duplicated, block: B:217:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:219:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:230:0x05fa A[Catch: Exception -> 0x05ee, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x05ee, blocks: (B:220:0x05e6, B:230:0x05fa), top: B:281:0x05e6 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x0623  */
    /* JADX WARN: Code duplicated, block: B:246:0x0647  */
    /* JADX WARN: Code duplicated, block: B:247:0x064f  */
    /* JADX WARN: Code duplicated, block: B:248:0x0667 A[DONT_INVERT, PHI: r7 r10 r12 r13 r14 r15
      0x0667: PHI (r7v3 g65.f) = (r7v1 g65.f), (r7v1 g65.f), (r7v2 g65.f), (r7v2 g65.f), (r7v0 g65.f) binds: [B:216:0x05de, B:236:0x0625, B:247:0x064f, B:246:0x0647, B:7:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0667: PHI (r10v28 g33.h) = (r10v24 g33.h), (r10v24 g33.h), (r10v27 g33.h), (r10v27 g33.h), (r10v30 g33.h) binds: [B:216:0x05de, B:236:0x0625, B:247:0x064f, B:246:0x0647, B:7:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0667: PHI (r12v21 boolean) = (r12v18 boolean), (r12v18 boolean), (r12v20 boolean), (r12v20 boolean), (r12v22 boolean) binds: [B:216:0x05de, B:236:0x0625, B:247:0x064f, B:246:0x0647, B:7:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0667: PHI (r13v21 boolean) = (r13v18 boolean), (r13v18 boolean), (r13v20 boolean), (r13v20 boolean), (r13v22 boolean) binds: [B:216:0x05de, B:236:0x0625, B:247:0x064f, B:246:0x0647, B:7:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0667: PHI (r14v21 boolean) = (r14v18 boolean), (r14v18 boolean), (r14v20 boolean), (r14v20 boolean), (r14v22 boolean) binds: [B:216:0x05de, B:236:0x0625, B:247:0x064f, B:246:0x0647, B:7:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0667: PHI (r15v21 boolean) = (r15v18 boolean), (r15v18 boolean), (r15v20 boolean), (r15v20 boolean), (r15v22 boolean) binds: [B:216:0x05de, B:236:0x0625, B:247:0x064f, B:246:0x0647, B:7:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:249:0x0669  */
    /* JADX WARN: Code duplicated, block: B:251:0x0686 A[PHI: r7 r10 r12 r13 r14 r15
      0x0686: PHI (r7v4 g65.f) = (r7v3 g65.f), (r7v3 g65.f), (r7v0 g65.f) binds: [B:248:0x0667, B:250:0x0684, B:5:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0686: PHI (r10v31 g33.h) = (r10v28 g33.h), (r10v28 g33.h), (r10v33 g33.h) binds: [B:248:0x0667, B:250:0x0684, B:5:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0686: PHI (r12v23 boolean) = (r12v21 boolean), (r12v21 boolean), (r12v24 boolean) binds: [B:248:0x0667, B:250:0x0684, B:5:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0686: PHI (r13v23 boolean) = (r13v21 boolean), (r13v21 boolean), (r13v24 boolean) binds: [B:248:0x0667, B:250:0x0684, B:5:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0686: PHI (r14v23 boolean) = (r14v21 boolean), (r14v21 boolean), (r14v24 boolean) binds: [B:248:0x0667, B:250:0x0684, B:5:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x0686: PHI (r15v23 boolean) = (r15v21 boolean), (r15v21 boolean), (r15v24 boolean) binds: [B:248:0x0667, B:250:0x0684, B:5:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0179  */
    /* JADX WARN: Code duplicated, block: B:55:0x0183  */
    /* JADX WARN: Code duplicated, block: B:56:0x019b A[PHI: r10 r12 r13 r14 r15
      0x019b: PHI (r10v2 g33.h) = (r10v0 g33.h), (r10v0 g33.h), (r10v1 g33.h), (r10v1 g33.h), (r10v4 g33.h) binds: [B:39:0x0138, B:44:0x0153, B:55:0x0183, B:54:0x0179, B:34:0x012d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r12v2 boolean) = (r12v0 boolean), (r12v0 boolean), (r12v1 boolean), (r12v1 boolean), (r12v3 boolean) binds: [B:39:0x0138, B:44:0x0153, B:55:0x0183, B:54:0x0179, B:34:0x012d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r13v2 boolean) = (r13v0 boolean), (r13v0 boolean), (r13v1 boolean), (r13v1 boolean), (r13v3 boolean) binds: [B:39:0x0138, B:44:0x0153, B:55:0x0183, B:54:0x0179, B:34:0x012d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r14v2 boolean) = (r14v0 boolean), (r14v0 boolean), (r14v1 boolean), (r14v1 boolean), (r14v3 boolean) binds: [B:39:0x0138, B:44:0x0153, B:55:0x0183, B:54:0x0179, B:34:0x012d] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r15v2 boolean) = (r15v0 boolean), (r15v0 boolean), (r15v1 boolean), (r15v1 boolean), (r15v3 boolean) binds: [B:39:0x0138, B:44:0x0153, B:55:0x0183, B:54:0x0179, B:34:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x0221  */
    /* JADX WARN: Code duplicated, block: B:79:0x022b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0243 A[PHI: r10 r12 r13 r14 r15
      0x0243: PHI (r10v6 g33.h) = (r10v2 g33.h), (r10v5 g33.h), (r10v5 g33.h), (r10v8 g33.h) binds: [B:69:0x01ff, B:79:0x022b, B:78:0x0221, B:29:0x010d] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r12v5 boolean) = (r12v2 boolean), (r12v4 boolean), (r12v4 boolean), (r12v6 boolean) binds: [B:69:0x01ff, B:79:0x022b, B:78:0x0221, B:29:0x010d] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r13v5 boolean) = (r13v2 boolean), (r13v4 boolean), (r13v4 boolean), (r13v6 boolean) binds: [B:69:0x01ff, B:79:0x022b, B:78:0x0221, B:29:0x010d] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r14v5 boolean) = (r14v2 boolean), (r14v4 boolean), (r14v4 boolean), (r14v6 boolean) binds: [B:69:0x01ff, B:79:0x022b, B:78:0x0221, B:29:0x010d] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r15v5 boolean) = (r15v2 boolean), (r15v4 boolean), (r15v4 boolean), (r15v6 boolean) binds: [B:69:0x01ff, B:79:0x022b, B:78:0x0221, B:29:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0296  */
    /* JADX WARN: Code duplicated, block: B:94:0x0299 A[Catch: Exception -> 0x029c, TRY_LEAVE, TryCatch #13 {Exception -> 0x029c, blocks: (B:90:0x0290, B:94:0x0299, B:100:0x02a1), top: B:304:0x0290 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x029e  */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x06a1, code lost:
    
        if (P(r3, r10, r37) == r4) goto L253;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(g33.h r32, boolean r33, boolean r34, boolean r35, boolean r36, h80.j r37) {
        /*
            Method dump skipped, instruction units count: 1900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.logout.c.B(g33.h, boolean, boolean, boolean, boolean, h80.j):java.lang.Object");
    }

    public final c7 C(h hVar, boolean z, c98.b1 b1Var) {
        if (hVar == h.SERVER_SESSION_INVALID || hVar == h.SERVER_SESSION_ENDED_ON_PURPOSE) {
            k32.c cVar = (k32.c) this.B3.invoke();
            String str = cVar != null ? cVar.B : null;
            if (str != null && f89.t.BR(str, this.F)) {
                hVar = h.SERVER_SAYS_ACCOUNT_DELETED;
            }
        }
        return D(hVar, z, b1Var, false);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    public final c7 D(h hVar, boolean z, c98.b1 b1Var, boolean z8) {
        boolean z10;
        Object value;
        Map map;
        k32.c cVar;
        b0 b0Var;
        Object value2;
        Object value3;
        Map map2;
        boolean z11;
        if (!z8) {
            try {
                d2 d2Var = (d2) this.B1;
                d2Var.C();
                if (!hVar.CN) {
                    d2Var.B();
                }
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    L("signOutTextRequested", (CancellationException) e);
                } else {
                    SilentException.B(new SilentException("AccountLogoutCleaner.signOutTextRequested", e), null, null, 7);
                }
            }
            Iterator it = this.B2.iterator();
            while (it.hasNext()) {
                try {
                    ((d0) it.next()).C(this.F, hVar);
                } catch (Exception e14) {
                    if (e14 instanceof CancellationException) {
                        L("signOutRequested", (CancellationException) e14);
                    } else {
                        SilentException.B(new SilentException("AccountLogoutCleaner.signOutRequested", e14), null, null, 7);
                    }
                }
            }
        }
        if (hVar == h.ACCOUNT_DELETED) {
            try {
                this.M.invoke(new k32.c(this.F));
            } catch (Exception e97) {
                if (e97 instanceof CancellationException) {
                    L("markUnsentEventsForDeletion", (CancellationException) e97);
                } else {
                    SilentException.B(new SilentException("AccountLogoutCleaner.markUnsentEventsForDeletion", e97), null, null, 7);
                }
            }
        }
        h hVar2 = hVar;
        if (z8) {
            hVar2 = h.SAVED_SESSION_MISSING;
        }
        cx cxVar = this.B5;
        if (cxVar != null) {
            int iOrdinal = hVar2.ordinal();
            if (iOrdinal != 1) {
                z11 = true;
                if (iOrdinal != 4) {
                    if (iOrdinal == 10 || iOrdinal == 12) {
                        z11 = this.B6;
                    } else {
                        z11 = false;
                        if (iOrdinal == 7) {
                            z11 = this.B6;
                        }
                    }
                }
            } else {
                z11 = this.B6;
            }
            if (!z11) {
                g59.b1 b1Var2 = g59.b1.B;
                g59.b1.C("AccountLogoutCleaner.clear ignored — already in flight", new g59.b2[]{g04.b.BF("reason", hVar)}, "Log");
                return cxVar;
            }
            c7 c7Var = (c7) this.B7.get(hVar);
            if (c7Var != null) {
                if (!c7Var.F()) {
                    c7Var = null;
                }
                if (c7Var != null) {
                    return c7Var;
                }
            }
            cx cxVarBD = p90.b9.BD(this.J, this.K.C(), 3, new cb((Object) cxVar, (Object) this, (Object) hVar, (byte) 14));
            cxVarBD.BM(new h80.g(hVar));
            this.B7.put(hVar, cxVarBD);
            return cxVarBD;
        }
        if (!hVar2.CH) {
            z10 = hVar2.CG;
        }
        this.B6 = z10;
        if (!z8) {
            try {
                kr krVar = this.B1;
                String str = this.F;
                d2 d2Var2 = (d2) krVar;
                d2Var2.C();
                if (hVar.CN) {
                    d2Var2.B();
                    d2Var2.D = new e37.d0(str, d2Var2.B.B());
                }
            } catch (Exception e100) {
                if (e100 instanceof CancellationException) {
                    L("signOutTextBegan", (CancellationException) e100);
                } else {
                    SilentException.B(new SilentException("AccountLogoutCleaner.signOutTextBegan", e100), null, null, 7);
                }
            }
        }
        s sVar = this.Q;
        sVar.CK = true;
        sVar.CJ = true;
        h80.b1 b1Var3 = this.P;
        String str2 = this.F;
        b1Var3.D.setValue(bk.BF((Map) b1Var3.D.getValue(), new k32.c(str2)));
        d1 d1Var = b1Var3.B;
        do {
            value = d1Var.getValue();
            map = (Map) value;
            cVar = new k32.c(str2);
            b0Var = (b0) z7.d.H(str2, map);
        } while (!d1Var.P(value, bk.BL(map, new k(cVar, new b0((b0Var != null ? b0Var.B : 0) + 1, true)))));
        d1 d1Var2 = b1Var3.C;
        do {
            value2 = d1Var2.getValue();
        } while (!d1Var2.P(value2, bs.B9((Set) value2, new k32.c(str2))));
        d1 d1Var3 = b1Var3.G;
        do {
            value3 = d1Var3.getValue();
            map2 = (Map) value3;
        } while (!d1Var3.P(value3, bk.BF(map2, new k32.c(str2))));
        List list = (List) z7.d.H(str2, map2);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((h80.z) it2.next()).B.invoke();
            }
        }
        f7 f7Var = this.S;
        synchronized (f7Var.D) {
            f7Var.F = true;
        }
        String strR = this.H.R();
        k32.c cVar2 = strR != null ? new k32.c(strR) : null;
        String str3 = cVar2 != null ? cVar2.B : null;
        boolean z12 = true;
        if (!(str3 != null ? str3.equals(this.F) : false) && (str3 != null || z7.d.B6(this.H.BS(), this.F))) {
            z12 = false;
        }
        if (!z8) {
            Iterator it3 = this.B2.iterator();
            while (it3.hasNext()) {
                try {
                    ((d0) it3.next()).B(this.F, hVar, z12);
                } catch (Exception e101) {
                    if (e101 instanceof CancellationException) {
                        L("signOutBegan", (CancellationException) e101);
                    } else {
                        SilentException.B(new SilentException("AccountLogoutCleaner.signOutBegan", e101), null, null, 7);
                    }
                }
            }
        }
        cx cxVarBF = p90.b9.BF(this.J, null, 3, new dj(this, hVar, hVar2, b1Var, z12, z8, z), 1);
        this.B5 = cxVarBF;
        if (this.B9) {
            cxVarBF.BM(new l(this, (byte) 21));
        }
        return cxVarBF;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0144  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x011f, code lost:
    
        if (T(r13, 0, r3, r15, 3) == r9) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(g33.h r14, h80.m r15) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.logout.c.F(g33.h, h80.m):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0096 A[Catch: Exception -> 0x00aa, TRY_LEAVE, TryCatch #0 {Exception -> 0x00aa, blocks: (B:26:0x0092, B:28:0x0096), top: B:38:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        if (r4.invoke(r15) == r8) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(g33.h r14, f44.jz r15) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.logout.c.G(g33.h, f44.jz):java.lang.Object");
    }

    public final h H() {
        return (h) this.B4.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r11.B(r3, r12, r13) == r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (T(r10, r1, r3, r13, 2) == r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(g33.d r11, g33.h r12, h80.m r13) {
        /*
            r10 = this;
            java.lang.Object r3 = r13.CK
            byte r0 = r13.CM
            if (r0 == 0) goto L13
            g59.z r6 = r13.CJ
            java.lang.String r8 = r13.CH
            com.anthropic.claude.logout.c r10 = r13.CG
            p51.j.F(r3)     // Catch: java.lang.Exception -> L11
            goto L91
        L11:
            r5 = move-exception
            goto L59
        L13:
            p51.j.F(r3)
            java.lang.String r8 = r11.getName()
            g59.z r6 = r11.B4()
            p80.j r0 = r11.B5()     // Catch: java.lang.Exception -> L58
            p59.b r7 = p59.b.CF
            if (r0 != 0) goto L3a
            java.lang.String r3 = r10.F     // Catch: java.lang.Exception -> L38
            r13.CG = r10     // Catch: java.lang.Exception -> L38
            r13.CH = r8     // Catch: java.lang.Exception -> L38
            r13.CJ = r6     // Catch: java.lang.Exception -> L38
            r0 = 1
            r13.CM = r0     // Catch: java.lang.Exception -> L38
            java.lang.Object r11 = r11.B(r3, r12, r13)     // Catch: java.lang.Exception -> L38
            if (r11 != r7) goto L91
            goto L55
        L38:
            r5 = move-exception
            goto L59
        L3a:
            long r1 = r0.CF     // Catch: java.lang.Exception -> L58
            f65.l r3 = new f65.l     // Catch: java.lang.Exception -> L58
            r0 = 15
            r3.<init>(r11, r10, r12, r0)     // Catch: java.lang.Exception -> L58
            r13.CG = r10     // Catch: java.lang.Exception -> L58
            r13.CH = r8     // Catch: java.lang.Exception -> L58
            r13.CJ = r6     // Catch: java.lang.Exception -> L58
            r0 = 2
            r13.CM = r0     // Catch: java.lang.Exception -> L58
            r0 = r10
            r4 = r13
            r5 = 2
            java.lang.Object r10 = T(r0, r1, r3, r4, r5)     // Catch: java.lang.Exception -> L56
            if (r10 != r7) goto L91
        L55:
            return r7
        L56:
            r5 = move-exception
            goto L59
        L58:
            r5 = move-exception
        L59:
            p58.k r0 = r13.getContext()
            p90.b9.X(r0)
            p58.k r13 = r13.getContext()
            g65.f r0 = h80.cw.CH
            p58.h r0 = r13.F0(r0)
            h80.cw r0 = (h80.cw) r0
            java.util.Map r7 = r10.R(r0)
            boolean r0 = r5 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto L7a
            java.util.concurrent.CancellationException r5 = (java.util.concurrent.CancellationException) r5
            K(r8, r5, r6, r7)
            goto L91
        L7a:
            g59.b1 r3 = g59.b1.B
            com.anthropic.claude.core.telemetry.SilentException r4 = new com.anthropic.claude.core.telemetry.SilentException
            java.lang.String r0 = "AccountLogoutCleaner."
            java.lang.String r0 = e8.l.W(r0, r8)
            r4.<init>(r0, r5)
            java.util.List r8 = Q(r8, r5, r6)
            r5 = 0
            r9 = 18
            g59.b1.M(r3, r4, r5, r6, r7, r8, r9)
        L91:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.logout.c.M(g33.d, g33.h, h80.m):java.lang.Object");
    }

    public final Object N(g33.c cVar, h hVar, x xVar) {
        Iterator it;
        p51.j.F(xVar.CG);
        if (xVar.CH) {
            it = (Iterator) xVar.CL;
            hVar = (h) xVar.CK;
            cVar = (g33.c) xVar.CJ;
        } else {
            it = this.T.iterator();
        }
        while (it.hasNext()) {
            g33.d dVar = (g33.d) it.next();
            if (dVar.W() == cVar) {
                xVar.CJ = cVar;
                xVar.CK = hVar;
                xVar.CL = it;
                xVar.CH = true;
                Object objM = M(dVar, hVar, new m(this, xVar, (byte) 1));
                p59.b bVar = p59.b.CF;
                if (objM == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }

    public final Object P(g33.c cVar, h hVar, f fVar) {
        return N(cVar, hVar, new x(this, fVar, (byte) 11));
    }

    public final Map R(cw cwVar) {
        return (cwVar == null || this.B9) ? bb.CF : cwVar.CG();
    }
}
