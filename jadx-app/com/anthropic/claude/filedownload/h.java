package com.anthropic.claude.filedownload;

import android.content.Context;
import android.net.Uri;
import c68.b1;
import c68.m;
import c70.cj;
import c70.d3;
import c70.pk;
import c70.pr;
import c70.ps;
import c70.pt;
import c72.bb;
import c72.bt;
import c72.bv;
import c72.c2;
import c72.c6;
import com.anthropic.claude.core.telemetry.SilentException;
import d37.dj;
import d98.fq;
import e8.l;
import f33.cb2;
import f67.x;
import g12.j;
import g25.b4;
import g59.z;
import g86.d2;
import h24.ch;
import h34.bn;
import h34.cm;
import h34.cp;
import h34.cq;
import h34.cr;
import h34.cw;
import h34.dh;
import h34.dp;
import h34.dq;
import h34.dr;
import h34.f9;
import h34.fc;
import h34.fx;
import h34.fz;
import h34.j1;
import h34.kf;
import h34.m6;
import h34.m7;
import h34.m9;
import h34.mb;
import i22.k;
import i22.r;
import i22.t;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import org.chromium.net.R;
import p51.b2;
import p52.v;
import p90.b9;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements fx {
    public final fz B;
    public final cq C;
    public final b1 D;
    public final j F;
    public final g62.c G;
    public final k H;
    public final cw J;
    public final i71.f K;
    public final fc L;
    public final bb M;
    public final dh N;
    public final c6 P;
    public final AtomicLong Q;

    public h(fz fzVar, cq cqVar, b1 b1Var, j jVar, g62.c cVar, k kVar, cw cwVar, i71.f fVar, fc fcVar, bb bbVar, dh dhVar, c6 c6Var) {
        this.B = fzVar;
        this.C = cqVar;
        this.D = b1Var;
        this.F = jVar;
        this.G = cVar;
        this.H = kVar;
        this.J = cwVar;
        this.K = fVar;
        this.L = fcVar;
        this.M = bbVar;
        this.N = dhVar;
        this.P = c6Var;
        this.Q = new AtomicLong(cVar.D());
    }

    public static void F(String str, Throwable th) {
        SilentException.B(new SilentException(fq.B5("File share: ", str, " (", i3.b.B4(th), ")")), z.CG, v.T("file_share", str, i3.b.B4(th)), 2);
    }

    public static k42.g H(bn bnVar) {
        int iOrdinal = bnVar.ordinal();
        return (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 6) ? j1.BC(bnVar) : new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f1412fd), null, null, null, 0, 30);
    }

    public static c2 P(Exception exc) {
        int iB = g.B(exc);
        if (iB == 0) {
            return new bt("superseded");
        }
        if (iB != 1) {
            return iB != 2 ? new bv(exc) : f9.H(j1.B9(exc), null);
        }
        return new bt("came_back_too_late");
    }

    public final void B(String str, pr prVar, pk pkVar, pt ptVar, ps psVar, boolean z) {
        String strC = b4.C(str);
        if (z) {
            strC = null;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!z) {
            boolValueOf = null;
        }
        cj cjVar = new cj(prVar, pkVar, strC, ptVar, boolValueOf);
        b1 b1Var = this.D;
        m.H(b1Var, cjVar);
        Boolean boolValueOf2 = Boolean.valueOf(z);
        if (!z) {
            boolValueOf2 = null;
        }
        m.H(b1Var, new d3(prVar, psVar, pkVar, strC, ptVar, boolValueOf2));
    }

    public final Object C(cr crVar, long j, ch chVar, mb mbVar) {
        boolean z;
        cp cpVarN;
        Object objC = mbVar.CG;
        try {
            if (mbVar.CH) {
                cpVarN = (cp) mbVar.CJ;
                p51.j.F(objC);
            } else {
                p51.j.F(objC);
                String fileName = crVar.getFileName();
                String strR = l.R(j, "file-");
                cq cqVar = this.C;
                cpVarN = cq.N(cqVar, strR, fileName, cqVar.H(), 4);
                k kVar = this.H;
                fc fcVar = this.L;
                dh dhVar = this.N;
                kf kfVar = new kf(this, (byte) 1);
                mbVar.CJ = cpVarN;
                mbVar.CH = true;
                objC = c.C(kVar, crVar, cpVarN, fcVar, dhVar, kfVar, chVar, mbVar);
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
            dr drVar = (dr) objC;
            int iT = d2.T(drVar);
            if (iT == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iT == 0) {
                m6 m6Var = new m6(((dp) drVar).B40(), ((dp) drVar).FS(), ((dp) drVar).B39(), ((dp) drVar).B38());
                cpVarN.F();
                return m6Var;
            }
            cp cpVarB38 = ((dq) drVar).B38();
            b9.X(mbVar.getContext());
            try {
                try {
                    return new m7(new m9(cpVarB38, cpVarB38.N()));
                } catch (Throwable th) {
                    th = th;
                    z = true;
                }
            } catch (IOException e) {
                F("keeping the file in app storage failed", e);
                m6 m6Var2 = new m6(j1.B9(e));
                cpVarN.F();
                return m6Var2;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
        if (!z) {
            cpVarN.F();
        }
        throw th;
    }

    public final Enum D(String str, String str2, p69.b bVar, x xVar) {
        Object objC = xVar.CG;
        p51.j.F(objC);
        boolean z = xVar.CH;
        fz fzVar = this.B;
        if (z) {
            bVar = (p69.b) xVar.CL;
            str2 = (String) xVar.CK;
            str = (String) xVar.CJ;
        } else {
            xVar.CJ = str;
            xVar.CK = str2;
            xVar.CL = bVar;
            xVar.CH = true;
            objC = ((h34.m) fzVar).C.C(xVar);
            p59.b bVar2 = p59.b.CF;
            if (objC == bVar2) {
                return bVar2;
            }
        }
        if (!((Boolean) objC).booleanValue()) {
            throw new Exception() { // from class: com.anthropic.claude.filedownload.SharedFileShare$CameBackTooLate
            };
        }
        if (!((Boolean) bVar.invoke()).booleanValue()) {
            throw new Exception() { // from class: com.anthropic.claude.filedownload.SharedFileShare$Superseded
            };
        }
        Uri uriC7 = f07.bv.C7(str);
        Context context = ((h34.m) fzVar).B;
        context.startActivity(k28.b.R(context, uriC7, str2, g72.l.L(uriC7, context), null));
        return ps.SUCCESS;
    }

    public final void G(cr crVar, pr prVar, pk pkVar, pt ptVar, boolean z) {
        B(crVar.getFileName(), prVar, pkVar, ptVar, ps.FAILED, z);
        j1.B8(this.M, prVar).M(f9.H(bn.CJ, null));
    }

    /* JADX WARN: Code duplicated, block: B:189:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:191:0x02f6 A[PHI: r1 r3 r4 r6 r10 r11 r12 r13 r15 r29 r30
      0x02f6: PHI (r1v6 c70.pr) = (r1v1 c70.pr), (r1v2 c70.pr), (r1v2 c70.pr), (r1v3 c70.pr), (r1v10 c70.pr) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r3v10 java.lang.String) = 
      (r3v4 java.lang.String)
      (r3v5 java.lang.String)
      (r3v5 java.lang.String)
      (r3v6 java.lang.String)
      (r3v14 java.lang.String)
     binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r4v7 c70.pt) = (r4v1 c70.pt), (r4v2 c70.pt), (r4v2 c70.pt), (r4v3 c70.pt), (r4v9 c70.pt) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r6v7 c70.pk) = (r6v1 c70.pk), (r6v2 c70.pk), (r6v2 c70.pk), (r6v3 c70.pk), (r6v9 c70.pk) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r10v8 c72.bf) = (r10v3 c72.bf), (r10v4 c72.bf), (r10v4 c72.bf), (r10v5 c72.bf), (r10v9 c72.bf) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r11v9 p70.b7) = (r11v4 p70.b7), (r11v5 p70.b7), (r11v5 p70.b7), (r11v6 p70.b7), (r11v10 p70.b7) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r12v5 p70.b7) = (r12v2 p70.b7), (r12v3 p70.b7), (r12v3 p70.b7), (r12v4 p70.b7), (r12v6 p70.b7) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r13v4 long) = (r13v1 long), (r13v2 long), (r13v2 long), (r13v3 long), (r13v5 long) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r15v6 p69.g) = (r15v3 p69.g), (r15v4 p69.g), (r15v4 p69.g), (r15v5 p69.g), (r15v7 p69.g) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r29v4 c70.ps) = (r29v1 c70.ps), (r29v2 c70.ps), (r29v2 c70.ps), (r29v3 c70.ps), (r29v6 c70.ps) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]
      0x02f6: PHI (r30v6 boolean) = (r30v1 boolean), (r30v2 boolean), (r30v2 boolean), (r30v3 boolean), (r30v7 boolean) binds: [B:77:0x01af, B:96:0x0209, B:98:0x0215, B:190:0x02ec, B:111:0x027d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:193:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:195:0x0309  */
    /* JADX WARN: Code duplicated, block: B:196:0x031a  */
    /* JADX WARN: Code duplicated, block: B:200:0x032c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0343  */
    /* JADX WARN: Code duplicated, block: B:205:0x0375 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:210:0x037e  */
    /* JADX WARN: Code duplicated, block: B:212:0x038a  */
    /* JADX WARN: Code duplicated, block: B:214:0x038d  */
    /* JADX WARN: Code duplicated, block: B:216:0x039a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0203 A[EXC_TOP_SPLITTER, PHI: r0 r1 r3 r4 r5 r6 r10 r11 r12 r13 r15 r16 r19 r23 r29 r30 r33
      0x0203: PHI (r0v9 p69.b) = (r0v8 p69.b), (r0v42 p69.b) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r1v2 c70.pr) = (r1v1 c70.pr), (r1v12 c70.pr) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r3v5 java.lang.String) = (r3v4 java.lang.String), (r3v16 java.lang.String) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r4v2 c70.pt) = (r4v1 c70.pt), (r4v11 c70.pt) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r5v43 java.lang.Object) = (r5v38 java.lang.Object), (r5v0 java.lang.Object) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r6v2 c70.pk) = (r6v1 c70.pk), (r6v11 c70.pk) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r10v4 c72.bf) = (r10v3 c72.bf), (r10v11 c72.bf) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r11v5 p70.b7) = (r11v4 p70.b7), (r11v12 p70.b7) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r12v3 p70.b7) = (r12v2 p70.b7), (r12v8 p70.b7) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r13v2 long) = (r13v1 long), (r13v7 long) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r15v4 p69.g) = (r15v3 p69.g), (r15v9 p69.g) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r16v20 int) = (r16v13 int), (r16v32 int) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r19v2 p70.b2) = (r19v1 p70.b2), (r19v5 p70.b2) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r23v4 h24.ch) = (r23v3 h24.ch), (r23v6 h24.ch) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r29v2 c70.ps) = (r29v1 c70.ps), (r29v7 c70.ps) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r30v2 boolean) = (r30v1 boolean), (r30v9 boolean) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r33v2 h34.cr) = (r33v1 h34.cr), (r33v4 h34.cr) binds: [B:94:0x0201, B:19:0x008a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x020b A[Catch: Exception -> 0x0296, CancellationException -> 0x0298, TryCatch #5 {CancellationException -> 0x0298, blocks: (B:95:0x0203, B:97:0x020b, B:99:0x0217), top: B:220:0x0203 }] */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0279, code lost:
    
        if (r5 != r24) goto L110;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum J(h34.cr r33, c70.pr r34, c70.pk r35, c70.pt r36, p69.g r37, boolean r38, h34.mc r39) {
        /*
            Method dump skipped, instruction units count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.filedownload.h.J(h34.cr, c70.pr, c70.pk, c70.pt, p69.g, boolean, h34.mc):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b4 A[Catch: Exception -> 0x00b7, CancellationException -> 0x015c, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x015c, blocks: (B:10:0x0042, B:46:0x0104, B:15:0x006d, B:26:0x00af, B:28:0x00b4, B:35:0x00bf, B:43:0x00d9, B:39:0x00c8, B:42:0x00d5, B:20:0x008c, B:21:0x009a, B:22:0x009c, B:23:0x009e, B:24:0x00a0), top: B:73:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[Catch: Exception -> 0x00b7, CancellationException -> 0x015c, TRY_ENTER, TryCatch #3 {CancellationException -> 0x015c, blocks: (B:10:0x0042, B:46:0x0104, B:15:0x006d, B:26:0x00af, B:28:0x00b4, B:35:0x00bf, B:43:0x00d9, B:39:0x00c8, B:42:0x00d5, B:20:0x008c, B:21:0x009a, B:22:0x009c, B:23:0x009e, B:24:0x00a0), top: B:73:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8 A[Catch: Exception -> 0x00b7, CancellationException -> 0x015c, TryCatch #3 {CancellationException -> 0x015c, blocks: (B:10:0x0042, B:46:0x0104, B:15:0x006d, B:26:0x00af, B:28:0x00b4, B:35:0x00bf, B:43:0x00d9, B:39:0x00c8, B:42:0x00d5, B:20:0x008c, B:21:0x009a, B:22:0x009c, B:23:0x009e, B:24:0x00a0), top: B:73:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108 A[PHI: r1 r2 r3 r8 r12 r14
      0x0108: PHI (r1v7 c70.pr) = (r1v1 c70.pr), (r1v8 c70.pr) binds: [B:32:0x00b9, B:47:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r2v6 c70.pk) = (r2v1 c70.pk), (r2v7 c70.pk) binds: [B:32:0x00b9, B:47:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r3v9 java.lang.String) = (r3v2 java.lang.String), (r3v10 java.lang.String) binds: [B:32:0x00b9, B:47:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r8v6 p70.b7) = (r8v2 p70.b7), (r8v7 p70.b7) binds: [B:32:0x00b9, B:47:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r12v6 p69.g) = (r12v2 p69.g), (r12v7 p69.g) binds: [B:32:0x00b9, B:47:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r14v5 c70.pt) = (r14v1 c70.pt), (r14v6 c70.pt) binds: [B:32:0x00b9, B:47:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0138  */
    /* JADX WARN: Code duplicated, block: B:63:0x015a A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0101, code lost:
    
        if (r4 != r13) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum K(java.lang.String r10, java.lang.String r11, c70.pr r12, c70.pk r13, c70.pt r14, p69.g r15, p69.j r16, e32.bt r17) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.filedownload.h.K(java.lang.String, java.lang.String, c70.pr, c70.pk, c70.pt, p69.g, p69.j, e32.bt):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0117  */
    /* JADX WARN: Code duplicated, block: B:87:0x011a  */
    /* JADX WARN: Code duplicated, block: B:89:0x011d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0120  */
    /* JADX WARN: Code duplicated, block: B:91:0x0123  */
    /* JADX WARN: Code duplicated, block: B:92:0x0126  */
    /* JADX WARN: Code duplicated, block: B:96:0x0148  */
    /* JADX WARN: Code duplicated, block: B:98:0x016a A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ab, code lost:
    
        if (r4 != r23) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum L(java.lang.String r26, c70.pr r27, c70.pk r28, c70.pt r29, p69.g r30, p69.g r31, d54.z1 r32) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.filedownload.h.L(java.lang.String, c70.pr, c70.pk, c70.pt, p69.g, p69.g, d54.z1):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:5:0x0012, B:15:0x004c, B:17:0x0062, B:19:0x006c, B:20:0x0072), top: B:27:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x006c A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:5:0x0012, B:15:0x004c, B:17:0x0062, B:19:0x006c, B:20:0x0072), top: B:27:0x0012 }] */
    public final Object M(String str, dj djVar, x xVar) {
        cp cpVarN;
        cp cpVar;
        q41.l lVar;
        t tVarV;
        Object objInvoke = xVar.CG;
        if (xVar.CH) {
            lVar = (q41.l) xVar.CL;
            cpVarN = (cp) xVar.CK;
            cpVar = (cp) xVar.CJ;
            try {
                p51.j.F(objInvoke);
                byte[] bArr = (byte[]) objInvoke;
                lVar.write(bArr, 0, bArr.length);
                tVarV = cp.V(cpVarN, lVar, new cm((byte) 14));
                if (tVarV instanceof r) {
                    throw ((r) tVarV).B38();
                }
                return new m9(cpVar, cpVar.N());
            } catch (Throwable th) {
                th = th;
                cpVar.F();
                throw th;
            }
        }
        p51.j.F(objInvoke);
        String strR = l.R(this.Q.getAndAdd(1L), "file-");
        cq cqVar = this.C;
        cpVarN = cq.N(cqVar, strR, str, cqVar.H(), 4);
        try {
            lVar = new q41.l();
            xVar.CJ = cpVarN;
            xVar.CK = cpVarN;
            xVar.CL = lVar;
            xVar.CH = true;
            objInvoke = djVar.invoke(xVar);
            p59.b bVar = p59.b.CF;
            if (objInvoke == bVar) {
                return bVar;
            }
            cpVar = cpVarN;
            byte[] bArr2 = (byte[]) objInvoke;
            lVar.write(bArr2, 0, bArr2.length);
            tVarV = cp.V(cpVarN, lVar, new cm((byte) 14));
            if (tVarV instanceof r) {
                return new m9(cpVar, cpVar.N());
            }
            throw ((r) tVarV).B38();
        } catch (Throwable th2) {
            th = th2;
            cpVar = cpVarN;
            cpVar.F();
            throw th;
        }
    }

    public final Object N(p69.g gVar, k42.t tVar, cb2 cb2Var) {
        p51.j.F(cb2Var.CH);
        boolean z = cb2Var.CJ;
        b2 b2Var = b2.B;
        if (z) {
            tVar = (k42.t) cb2Var.CG;
            gVar = (p69.g) cb2Var.CK;
        } else {
            cb2Var.CK = gVar;
            cb2Var.CG = tVar;
            cb2Var.CJ = true;
            k38.x xVar = ((h34.m) this.B).C;
            Object objD = xVar.D(new k07.dh(xVar, cb2Var, (byte) 6));
            p59.b bVar = p59.b.CF;
            if (objD != bVar) {
                objD = b2Var;
            }
            if (objD == bVar) {
                return bVar;
            }
        }
        gVar.invoke(tVar);
        return b2Var;
    }
}
