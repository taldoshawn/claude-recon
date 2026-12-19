package f92;

import com.anthropic.claude.api.errors.ClaudeApiError$CloudflareChallengeError;
import com.anthropic.claude.api.errors.ClaudeApiErrorException;
import com.anthropic.claude.bardhub.BardError;
import com.anthropic.claude.core.telemetry.ClaudeRegionUnavailableException;
import com.anthropic.claude.networking.rpc.contract.ConnectException;
import d72.p1;
import d72.pf;
import d98.n9;
import f41.kn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import m90.jk;

/* JADX INFO: loaded from: classes5.dex */
public abstract class gh {
    public static final Set B = p52.t.D9(new i28.b[]{i28.b.CANCELED, i28.b.DEADLINE_EXCEEDED, i28.b.INTERNAL_ERROR, i28.b.UNAVAILABLE, i28.b.UNKNOWN});

    public static final bs B(BardError bardError) throws Throwable {
        Throwable cause = bardError.getCause();
        if (cause == null) {
            p99.d.Q("Required value was null.");
            return null;
        }
        i28.b bVar = bardError instanceof BardError.Retryable ? i28.b.UNAVAILABLE : i28.b.FAILED_PRECONDITION;
        if (!(cause instanceof d85.w)) {
            ConnectException connectExceptionD = D(cause);
            i28.b bVar2 = connectExceptionD.CF;
            if (p1.BV(bVar2) == p1.BV(bVar)) {
                bVar = bVar2;
            }
            return F(connectExceptionD, bVar);
        }
        String str = bVar.CF;
        bm bmVar = new bm();
        bmVar.M(2);
        bmVar.H(str);
        bmVar.H("by a route");
        bmVar.P(0L);
        bmVar.D(0L);
        return new bs(new h7(20, bmVar.L()), cause);
    }

    public static Object C(f62.b6 b6Var, g5 g5Var, n9 n9Var) {
        Object objBX = n9Var.CG;
        p51.j.F(objBX);
        if (!n9Var.CH) {
            f75.q qVar = new f75.q((Object) p70.b8.B(f78.bn.class), p79.x.DF(g5Var.C, "/"), (Object) p70.b8.B(f78.bn.class));
            List<p51.k> list = g5Var.D;
            int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
            if (iB7 < 16) {
                iB7 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
            for (p51.k kVar : list) {
                linkedHashMap.put(kVar.CF, p52.v.S(kVar.CG));
            }
            byte[] bArr = g5Var.F;
            int length = bArr.length;
            jk.BL(bArr.length, 0L, length);
            f78.bn bnVar = new f78.bn(new q41.p(p52.t.BN(bArr, 0, length)));
            i28.h hVar = p79.b5.BW((String) qVar.CG, "/GetNewConversationDefaults", false) ? (i28.h) b6Var.C.invoke() : b6Var.B;
            p58.k kVar2 = g5Var.B == 4 ? i27.n.CH : p58.l.CF;
            kn knVar = new kn((Object) hVar, (Object) bnVar, (Object) linkedHashMap, (Object) qVar, (byte) 16);
            n9Var.CH = true;
            objBX = p90.b9.BX(kVar2, knVar, n9Var);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        i28.g gVar = (i28.g) objBX;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof i28.f) {
            return new bs(new h7(2, ((f78.bn) ((i28.f) gVar).B).B.B2()), null);
        }
        ConnectException connectExceptionD = D(((i28.d) gVar).B);
        return F(connectExceptionD, connectExceptionD.CF);
    }

    public static final ConnectException D(Throwable th) throws Throwable {
        ConnectException connectExceptionBF = pf.BF(th);
        if (connectExceptionBF == null) {
            throw th;
        }
        Throwable cause = connectExceptionBF.getCause();
        if (cause != null) {
            p51.p pVar = g59.q.B;
            if (cause instanceof ClaudeRegionUnavailableException) {
                throw cause;
            }
            if (B.contains(connectExceptionBF.CF)) {
                Integer num = connectExceptionBF.CK;
                if ((num != null ? num.intValue() : 200) == 200) {
                    throw cause;
                }
            }
        }
        return connectExceptionBF;
    }

    public static final bs F(ConnectException connectException, i28.b bVar) {
        Throwable cause = connectException.getCause();
        ClaudeApiErrorException claudeApiErrorException = cause instanceof ClaudeApiErrorException ? (ClaudeApiErrorException) cause : null;
        if ((claudeApiErrorException != null ? claudeApiErrorException.CF : null) instanceof ClaudeApiError$CloudflareChallengeError) {
            byte[] bArr = new byte[128];
            bArr[0] = 1;
            return new bs(new h7(20, Arrays.copyOf(bArr, 1)), null);
        }
        List<i28.c> list = connectException.CJ;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        for (i28.c cVar : list) {
            String str = cVar.B;
            arrayList.add(new bn(p79.x.F0(str, '/', str), cVar.C.B2()));
        }
        String str2 = bVar.CF;
        String message = connectException.getMessage();
        if (message == null) {
            message = "";
        }
        Long lBR = p1.BR(connectException);
        long jLongValue = (lBR != null ? lBR.longValue() : 0L) / 1000;
        bm bmVar = new bm();
        bmVar.M(2);
        bmVar.H(str2);
        bmVar.H(message);
        bmVar.P(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bn bnVar = (bn) obj;
            String str3 = bnVar.B;
            byte[] bArr2 = bnVar.C;
            bmVar.H(str3);
            bmVar.C(bArr2);
        }
        bmVar.D(jLongValue);
        return new bs(new h7(20, bmVar.L()), null);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ac A[Catch: all -> 0x0035, PHI: r4 r5 r6 r13 r14
      0x00ac: PHI (r4v6 p70.b2) = (r4v4 p70.b2), (r4v5 p70.b2), (r4v13 p70.b2) binds: [B:44:0x00a4, B:56:0x010c, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r5v5 p92.q) = (r5v13 p92.q), (r5v14 p92.q), (r5v15 p92.q) binds: [B:44:0x00a4, B:56:0x010c, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r6v3 java.util.Map) = (r6v1 java.util.Map), (r6v2 java.util.Map), (r6v8 java.util.Map) binds: [B:44:0x00a4, B:56:0x010c, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r13v5 d85.z) = (r13v3 d85.z), (r13v4 d85.z), (r13v13 d85.z) binds: [B:44:0x00a4, B:56:0x010c, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r14v3 f92.gg) = (r14v1 f92.gg), (r14v2 f92.gg), (r14v10 f92.gg) binds: [B:44:0x00a4, B:56:0x010c, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:17:0x0030, B:45:0x00ac, B:38:0x008d, B:40:0x009b, B:42:0x009f, B:43:0x00a2, B:44:0x00a4, B:36:0x0081), top: B:105:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1 A[Catch: all -> 0x0050, PHI: r3 r4 r5 r6 r13 r14
      0x00c1: PHI (r3v5 java.lang.Object) = (r3v15 java.lang.Object), (r3v0 java.lang.Object) binds: [B:46:0x00bf, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r4v5 p70.b2) = (r4v6 p70.b2), (r4v11 p70.b2) binds: [B:46:0x00bf, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r5v3 p92.q) = (r5v16 p92.q), (r5v17 p92.q) binds: [B:46:0x00bf, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r6v2 java.util.Map) = (r6v3 java.util.Map), (r6v6 java.util.Map) binds: [B:46:0x00bf, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r13v4 d85.z) = (r13v5 d85.z), (r13v11 d85.z) binds: [B:46:0x00bf, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r14v2 f92.gg) = (r14v3 f92.gg), (r14v8 f92.gg) binds: [B:46:0x00bf, B:27:0x0067] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0050, blocks: (B:68:0x013b, B:70:0x013f, B:71:0x0141, B:73:0x014c, B:75:0x0154, B:78:0x015c, B:80:0x016a, B:82:0x0175, B:84:0x018c, B:85:0x0190, B:86:0x0195, B:88:0x019b, B:90:0x01b0, B:91:0x01b4, B:95:0x01c3, B:96:0x01c7, B:22:0x004c, B:47:0x00c1, B:49:0x00c9, B:51:0x00d5, B:52:0x00d8, B:54:0x00e6, B:55:0x00f4, B:58:0x0110, B:60:0x0114, B:61:0x0117, B:63:0x011e, B:66:0x0124, B:27:0x0067), top: B:105:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:68:0x013b, B:70:0x013f, B:71:0x0141, B:73:0x014c, B:75:0x0154, B:78:0x015c, B:80:0x016a, B:82:0x0175, B:84:0x018c, B:85:0x0190, B:86:0x0195, B:88:0x019b, B:90:0x01b0, B:91:0x01b4, B:95:0x01c3, B:96:0x01c7, B:22:0x004c, B:47:0x00c1, B:49:0x00c9, B:51:0x00d5, B:52:0x00d8, B:54:0x00e6, B:55:0x00f4, B:58:0x0110, B:60:0x0114, B:61:0x0117, B:63:0x011e, B:66:0x0124, B:27:0x0067), top: B:105:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:68:0x013b, B:70:0x013f, B:71:0x0141, B:73:0x014c, B:75:0x0154, B:78:0x015c, B:80:0x016a, B:82:0x0175, B:84:0x018c, B:85:0x0190, B:86:0x0195, B:88:0x019b, B:90:0x01b0, B:91:0x01b4, B:95:0x01c3, B:96:0x01c7, B:22:0x004c, B:47:0x00c1, B:49:0x00c9, B:51:0x00d5, B:52:0x00d8, B:54:0x00e6, B:55:0x00f4, B:58:0x0110, B:60:0x0114, B:61:0x0117, B:63:0x011e, B:66:0x0124, B:27:0x0067), top: B:105:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6 A[Catch: all -> 0x0050, LOOP:1: B:53:0x00e4->B:54:0x00e6, LOOP_END, TryCatch #0 {all -> 0x0050, blocks: (B:68:0x013b, B:70:0x013f, B:71:0x0141, B:73:0x014c, B:75:0x0154, B:78:0x015c, B:80:0x016a, B:82:0x0175, B:84:0x018c, B:85:0x0190, B:86:0x0195, B:88:0x019b, B:90:0x01b0, B:91:0x01b4, B:95:0x01c3, B:96:0x01c7, B:22:0x004c, B:47:0x00c1, B:49:0x00c9, B:51:0x00d5, B:52:0x00d8, B:54:0x00e6, B:55:0x00f4, B:58:0x0110, B:60:0x0114, B:61:0x0117, B:63:0x011e, B:66:0x0124, B:27:0x0067), top: B:105:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x010c -> B:45:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object G(d85.z r13, f92.gg r14, f44.jz r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.gh.G(d85.z, f92.gg, f44.jz):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r3 == r6) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object H(f62.b6 r10, f92.g5 r11, java.lang.Long r12, b58.dv r13, f34.hq r14) throws java.lang.Throwable {
        /*
            java.lang.Object r3 = r14.CG
            byte r0 = r14.CH
            p59.b r6 = p59.b.CF
            r8 = 0
            r9 = 1
            if (r0 == 0) goto L18
            java.lang.Object r13 = r14.CJ
            b58.dv r13 = (b58.dv) r13
            if (r0 == r9) goto L14
            p51.j.F(r3)     // Catch: java.lang.Exception -> L53
            goto L50
        L14:
            p51.j.F(r3)     // Catch: java.lang.Exception -> L53
            goto L3b
        L18:
            p51.j.F(r3)
            p69.k r10 = r10.G     // Catch: java.lang.Exception -> L53
            byte[] r11 = r11.F     // Catch: java.lang.Exception -> L53
            int r7 = r11.length     // Catch: java.lang.Exception -> L53
            int r0 = r11.length     // Catch: java.lang.Exception -> L53
            long r0 = (long) r0     // Catch: java.lang.Exception -> L53
            long r4 = (long) r7     // Catch: java.lang.Exception -> L53
            r2 = 0
            m90.jk.BL(r0, r2, r4)     // Catch: java.lang.Exception -> L53
            q41.p r3 = new q41.p     // Catch: java.lang.Exception -> L53
            byte[] r0 = p52.t.BN(r11, r8, r7)     // Catch: java.lang.Exception -> L53
            r3.<init>(r0)     // Catch: java.lang.Exception -> L53
            r14.CJ = r13     // Catch: java.lang.Exception -> L53
            r14.CH = r9     // Catch: java.lang.Exception -> L53
            java.lang.Object r3 = r10.invoke(r3, r12, r14)     // Catch: java.lang.Exception -> L53
            if (r3 == r6) goto L4f
        L3b:
            d85.z r3 = (d85.z) r3     // Catch: java.lang.Exception -> L53
            r14.CJ = r8     // Catch: java.lang.Exception -> L53
            r0 = 2
            r14.CH = r0     // Catch: java.lang.Exception -> L53
            f44.jz r0 = new f44.jz     // Catch: java.lang.Exception -> L53
            r1 = 10
            r0.<init>(r14, r1)     // Catch: java.lang.Exception -> L53
            java.lang.Object r3 = G(r3, r13, r0)     // Catch: java.lang.Exception -> L53
            if (r3 != r6) goto L50
        L4f:
            return r6
        L50:
            f92.bs r3 = (f92.bs) r3     // Catch: java.lang.Exception -> L53
            return r3
        L53:
            r0 = move-exception
            com.anthropic.claude.networking.rpc.contract.ConnectException r0 = D(r0)
            i28.b r1 = r0.CF
            f92.bs r0 = F(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.gh.H(f62.b6, f92.g5, java.lang.Long, b58.dv, f34.hq):java.lang.Object");
    }
}
