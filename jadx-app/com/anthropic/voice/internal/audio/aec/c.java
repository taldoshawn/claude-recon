package com.anthropic.voice.internal.audio.aec;

import c68.p;
import com.anthropic.voice.internal.audio.input.MicrophoneAudioException;
import d98.fq;
import h0.ct;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import k87.bj;
import l13.b8;
import l13.bn;
import l13.bs;
import l13.c0;
import l13.c1;
import l13.db;
import l13.dn;
import l13.l;
import l32.t;
import m90.jm;
import p51.b2;
import p51.j;
import p52.b7;
import p52.s;
import p58.f;
import p69.g;
import p70.q;
import p90.b4;
import p90.b9;
import p92.k;
import p93.cd;
import p93.cf;
import p93.cl;
import p93.d1;
import p93.v;
import p99.d;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public final t B;
    public final cd B0;
    public volatile float B1;
    public volatile long B2;
    public volatile long B3;
    public volatile long B4;
    public volatile long B5;
    public volatile long B6;
    public volatile boolean B7;
    public volatile dn B8;
    public final AtomicBoolean B9;
    public volatile boolean BB;
    public long BC;
    public long BD;
    public long BF;
    public final s BG;
    public long BH;
    public long BJ;
    public final AtomicInteger BK;
    public int BL;
    public long BM;
    public final k BN;
    public final AtomicBoolean BP;
    public volatile boolean BQ;
    public Long BR;
    public final l C;
    public final int D;
    public final p69.b F;
    public final g G;
    public final p69.b H;
    public final p69.b J;
    public final b4 K;
    public final b4 L;
    public final b4 M;
    public final long N;
    public final long P;
    public volatile db Q;
    public final d1 R;
    public final cf S;
    public final d1 T;
    public final AtomicBoolean V;
    public final AtomicInteger W;
    public final cf X;
    public final cl Z;

    public c(t tVar, l lVar, int i, p69.b bVar, g gVar, p69.b bVar2, p69.b bVar3, b4 b4Var, b4 b4Var2, b4 b4Var3, long j, long j30) {
        this.B = tVar;
        this.C = lVar;
        this.D = i;
        this.F = bVar;
        this.G = gVar;
        this.H = bVar2;
        this.J = bVar3;
        this.K = b4Var;
        this.L = b4Var2;
        this.M = b4Var3;
        this.N = j;
        this.P = j30;
        d1 d1VarD = v.D(null);
        this.R = d1VarD;
        this.S = v.G(d1VarD);
        d1 d1VarD2 = v.D(Boolean.FALSE);
        this.T = d1VarD2;
        this.V = new AtomicBoolean(false);
        this.W = new AtomicInteger(0);
        this.X = v.G(d1VarD2);
        cl clVarC = v.C(0, 1, 2, 1);
        this.Z = clVarC;
        this.B0 = v.F(clVarC);
        this.B8 = new dn(0.0d, 0.0d, 0.0d, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, false, 0, 0.0d, 0L, -1, 31);
        this.B9 = new AtomicBoolean(true);
        this.BD = Long.MAX_VALUE;
        this.BF = Long.MIN_VALUE;
        this.BG = new s();
        this.BH = Long.MIN_VALUE;
        this.BJ = Long.MIN_VALUE;
        this.BK = new AtomicInteger(0);
        this.BM = Long.MIN_VALUE;
        this.BN = jm.B(-1, 0, null, 6);
        this.BP = new AtomicBoolean(false);
        if (100 > j || j >= 201) {
            d.B5(fq.K(j, "native capture: Android's answer that the microphone is not blocked cannot be trusted for ", " ms: only 100 to 200 ms are allowed"));
            throw null;
        }
        long j60 = 200 - j;
        if (0 > j30 || j30 > j60) {
            StringBuilder sbV = ct.V(j30, "native capture: pendingExtraMs = ", ": with leaseMs = ");
            sbV.append(j);
            sbV.append(" it must be 0 to ");
            sbV.append(j60);
            sbV.append(", since the two together are at most 200 ms");
            throw new IllegalArgumentException(sbV.toString().toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    public final Long B(Long l, f fVar) {
        Long lValueOf;
        Boolean bool;
        long j;
        int iB;
        int i = 0;
        while (i < 2) {
            if (this.W.get() != 0) {
                this.BJ = Long.MIN_VALUE;
                F(null);
                return null;
            }
            if (this.BK.get() != this.BL) {
                F(null);
            }
            long j30 = this.BJ;
            long j60 = this.P;
            if (j60 == 0 || j30 == Long.MIN_VALUE) {
                lValueOf = null;
            } else {
                this.BJ = Long.MIN_VALUE;
                if (this.BK.get() == this.BL) {
                    long jLongValue = ((Number) this.J.invoke()).longValue();
                    long j68 = this.N;
                    if (jLongValue >= (j68 * 1000000) + j30 || (iB = this.B.B(j30, (j = ((j60 + j68) * 1000000) + j30))) == 1) {
                        lValueOf = null;
                    } else {
                        this.BM = j30;
                        if (iB != 2) {
                            this.BH = j30;
                        }
                        M(j30, j);
                        lValueOf = Long.valueOf(j);
                    }
                } else {
                    lValueOf = null;
                }
            }
            if (lValueOf != null) {
                l = new Long(lValueOf.longValue());
            }
            int i24 = this.BK.get();
            long jLongValue2 = ((Number) this.J.invoke()).longValue();
            int iOrdinal = ((bn) this.F.invoke()).ordinal();
            if (iOrdinal != 0) {
                bool = null;
                if (iOrdinal == 1) {
                    bool = Boolean.TRUE;
                }
            } else {
                bool = Boolean.FALSE;
            }
            long jLongValue3 = ((Number) this.J.invoke()).longValue() - jLongValue2;
            long j90 = jLongValue3 / 1000000;
            this.B3 = Math.max(this.B3, j90);
            if (j90 >= 50) {
                this.B4++;
            }
            if (j90 >= 100) {
                this.B5++;
            }
            long j100 = this.BH;
            long j101 = (this.N * 1000000) + j100;
            if (j100 != Long.MIN_VALUE && jLongValue2 < j101 && ((Number) this.J.invoke()).longValue() >= j101) {
                this.B6++;
            }
            this.BH = Long.MIN_VALUE;
            Boolean bool2 = Boolean.FALSE;
            if (!q.H(bool, bool2)) {
                this.B.D();
                boolean zH = q.H(bool, Boolean.TRUE);
                db dbVar = this.Q;
                if (dbVar != null) {
                    long j102 = this.BF;
                    Long l52 = this.BR;
                    if ((l52 == null || j102 != l52.longValue()) && (j102 != Long.MIN_VALUE || zH)) {
                        this.BR = Long.valueOf(j102);
                        long jLongValue4 = j102 == Long.MIN_VALUE ? 2000L : (((Number) this.J.invoke()).longValue() - j102) / 1000000;
                        if (!dbVar.CJ) {
                            try {
                                dbVar.CF.BM((int) p76.v.M((jLongValue4 + 9) / 10, 0L, 2147483647L));
                            } catch (Throwable th) {
                                dbVar.CJ = true;
                                db.B(th);
                            }
                        }
                    }
                }
                this.BM = Long.MIN_VALUE;
                this.BD = Long.MAX_VALUE;
                D(bool);
                return null;
            }
            if (this.W.get() != 0) {
                F(null);
                return null;
            }
            b9.X(fVar.getContext());
            long j103 = this.N * 1000000;
            long j104 = this.P * 1000000;
            if (j103 - jLongValue3 < 50000000) {
                long j105 = j104 + j103;
                if (jLongValue3 < j105) {
                    j103 = j105;
                }
            }
            long j106 = j103 + jLongValue2;
            boolean zF = F(new Long(j106));
            int iB2 = this.B.B(jLongValue2, j106);
            if (iB2 != 1) {
                if (l != null) {
                    if (((Number) this.J.invoke()).longValue() > l.longValue()) {
                        this.B2++;
                    }
                }
                this.BF = jLongValue2;
                M(jLongValue2, j106);
                long j107 = this.N * 1000000;
                if (j106 == j107 + jLongValue2) {
                    this.BJ = jLongValue2;
                    this.BL = i24;
                } else {
                    this.BM = jLongValue2;
                    this.BL = i24;
                    if (iB2 != 2) {
                        this.BH = jLongValue2;
                        if (jLongValue3 >= j107) {
                            this.B6++;
                        }
                    }
                }
                if (iB2 == 4) {
                    this.BD = Long.MAX_VALUE;
                    D(bool2);
                } else if (this.BD == Long.MAX_VALUE) {
                    this.BD = jLongValue2;
                }
                if (zF) {
                    return null;
                }
                return new Long(j106);
            }
            i++;
            l = null;
        }
        this.B9.set(true);
        return null;
    }

    public final void C() {
        this.BP.set(true);
        this.BN.G(b2.B);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0041  */
    public final void D(Boolean bool) {
        boolean z;
        boolean z8;
        db dbVar = this.Q;
        if (dbVar != null) {
            if (!dbVar.K2 && !q.H(bool, Boolean.TRUE) && bool != null) {
                if (!bool.equals(Boolean.FALSE)) {
                    o80.k.X();
                    return;
                }
                dbVar.K2 = true;
            }
            synchronized (dbVar.CP) {
                try {
                    if (!q.H(bool, Boolean.TRUE)) {
                        z = false;
                        if (bool == null && dbVar.K2) {
                            z = true;
                        }
                        throw th;
                    }
                    z = true;
                    dbVar.JX = z;
                    if (!z) {
                        z8 = dbVar.JZ;
                    }
                    if (z8 != dbVar.K0 && !dbVar.K1 && !dbVar.CJ) {
                        dbVar.K0 = z8;
                        try {
                            dbVar.CF.N(z8);
                        } catch (Throwable th) {
                            dbVar.CJ = true;
                            dbVar.CL.set(th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (!q.H(bool, this.R.getValue())) {
            this.BB = true;
        }
        this.R.Q(bool);
        this.BC = 0L;
        if (!q.H(bool, Boolean.FALSE)) {
            this.B9.set(true);
        }
        this.T.R(null, Boolean.TRUE);
    }

    public final boolean F(Long l) {
        int iNextIndex;
        long j = this.BM;
        if (j == Long.MIN_VALUE) {
            return false;
        }
        this.BM = Long.MIN_VALUE;
        long j30 = this.P;
        long j60 = this.N;
        long j68 = ((j30 + j60) * 1000000) + j;
        p69.b bVar = this.J;
        long jMin = Math.min(j68, l != null ? l.longValue() : Math.max((j60 * 1000000) + j, ((Number) bVar.invoke()).longValue() + 2000000));
        if (jMin == j68) {
            return false;
        }
        long jLongValue = ((Number) bVar.invoke()).longValue();
        t tVar = this.B;
        if (jMin <= jLongValue || (tVar.B(j, jMin) == 2 && ((Number) bVar.invoke()).longValue() >= jMin)) {
            boolean z = true;
            if (this.W.get() == 0 && this.BK.get() == this.BL) {
                z = false;
            }
            if (!z && j68 > ((Number) bVar.invoke()).longValue()) {
                tVar.D();
                this.BD = Long.MAX_VALUE;
            }
            return z;
        }
        M(j, jMin);
        s sVar = this.BG;
        ListIterator listIterator = sVar.listIterator(sVar.B());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (((bs) listIterator.previous()).B < j) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex < 0 || ((bs) sVar.get(iNextIndex)).C <= jMin) {
            return false;
        }
        sVar.set(iNextIndex, new bs(((bs) sVar.get(iNextIndex)).B, jMin));
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[Catch: all -> 0x00c5, TryCatch #0 {, blocks: (B:35:0x0098, B:37:0x009c, B:39:0x00b1, B:44:0x00be, B:41:0x00b7), top: B:58:0x0098, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0070 -> B:24:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object G(com.anthropic.voice.internal.audio.aec.b r13, k88.db r14) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.audio.aec.c.G(com.anthropic.voice.internal.audio.aec.b, k88.db):java.lang.Object");
    }

    public final Object H(String str, c1 c1Var, g gVar, k01.t tVar) {
        Object obj = tVar.CG;
        try {
            if (tVar.CH) {
                c1Var = (c1) tVar.CK;
                str = (String) tVar.CJ;
                j.F(obj);
            } else {
                j.F(obj);
                tVar.CJ = str;
                tVar.CK = c1Var;
                tVar.CH = true;
                Object objInvoke = gVar.invoke(tVar);
                p59.b bVar = p59.b.CF;
                if (objInvoke == bVar) {
                    return bVar;
                }
            }
            return b2.B;
        } catch (MicrophoneAudioException e) {
            try {
                P();
            } catch (Throwable th) {
                l58.b.C(e, th);
            }
            throw e;
        } catch (CancellationException e14) {
            throw e14;
        } catch (Exception e97) {
            try {
                P();
            } catch (Throwable th2) {
                l58.b.C(e97, th2);
            }
            throw new MicrophoneAudioException(new IllegalStateException(j7.b.V("native capture: the loop that ", str, " threw ", p.N(e97)), e97), new l15.g(c1Var, e97));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008d A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #0 {all -> 0x003b, blocks: (B:7:0x0036, B:68:0x01e8, B:70:0x01f0, B:72:0x01f9, B:74:0x0207, B:78:0x0211, B:61:0x0180, B:63:0x01b4, B:64:0x01e1, B:18:0x0083, B:20:0x008d, B:24:0x0097, B:27:0x00a8, B:34:0x00ce, B:54:0x0157, B:56:0x0162, B:60:0x016e, B:58:0x0168, B:37:0x00d6, B:39:0x00fa, B:41:0x0109, B:44:0x0115, B:46:0x0119, B:48:0x0146, B:50:0x014a, B:52:0x014f, B:53:0x0156, B:51:0x014d, B:47:0x0130, B:12:0x004c, B:15:0x0054, B:17:0x005a), top: B:86:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097 A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #0 {all -> 0x003b, blocks: (B:7:0x0036, B:68:0x01e8, B:70:0x01f0, B:72:0x01f9, B:74:0x0207, B:78:0x0211, B:61:0x0180, B:63:0x01b4, B:64:0x01e1, B:18:0x0083, B:20:0x008d, B:24:0x0097, B:27:0x00a8, B:34:0x00ce, B:54:0x0157, B:56:0x0162, B:60:0x016e, B:58:0x0168, B:37:0x00d6, B:39:0x00fa, B:41:0x0109, B:44:0x0115, B:46:0x0119, B:48:0x0146, B:50:0x014a, B:52:0x014f, B:53:0x0156, B:51:0x014d, B:47:0x0130, B:12:0x004c, B:15:0x0054, B:17:0x005a), top: B:86:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b4 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:7:0x0036, B:68:0x01e8, B:70:0x01f0, B:72:0x01f9, B:74:0x0207, B:78:0x0211, B:61:0x0180, B:63:0x01b4, B:64:0x01e1, B:18:0x0083, B:20:0x008d, B:24:0x0097, B:27:0x00a8, B:34:0x00ce, B:54:0x0157, B:56:0x0162, B:60:0x016e, B:58:0x0168, B:37:0x00d6, B:39:0x00fa, B:41:0x0109, B:44:0x0115, B:46:0x0119, B:48:0x0146, B:50:0x014a, B:52:0x014f, B:53:0x0156, B:51:0x014d, B:47:0x0130, B:12:0x004c, B:15:0x0054, B:17:0x005a), top: B:86:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e1 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #0 {all -> 0x003b, blocks: (B:7:0x0036, B:68:0x01e8, B:70:0x01f0, B:72:0x01f9, B:74:0x0207, B:78:0x0211, B:61:0x0180, B:63:0x01b4, B:64:0x01e1, B:18:0x0083, B:20:0x008d, B:24:0x0097, B:27:0x00a8, B:34:0x00ce, B:54:0x0157, B:56:0x0162, B:60:0x016e, B:58:0x0168, B:37:0x00d6, B:39:0x00fa, B:41:0x0109, B:44:0x0115, B:46:0x0119, B:48:0x0146, B:50:0x014a, B:52:0x014f, B:53:0x0156, B:51:0x014d, B:47:0x0130, B:12:0x004c, B:15:0x0054, B:17:0x005a), top: B:86:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0216  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f8, code lost:
    
        if (r9 != r19) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e5, code lost:
    
        if (r9 == r19) goto L67;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0097, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01e5 -> B:68:0x01e8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J(l13.bt r33) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.audio.aec.c.J(l13.bt):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040 A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:5:0x0014, B:17:0x0054, B:24:0x0073, B:26:0x007b, B:29:0x0083, B:31:0x008b, B:32:0x0099, B:34:0x00a3, B:12:0x0036, B:14:0x0040, B:28:0x007f), top: B:45:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[Catch: all -> 0x0018, TRY_ENTER, TryCatch #0 {all -> 0x0018, blocks: (B:5:0x0014, B:17:0x0054, B:24:0x0073, B:26:0x007b, B:29:0x0083, B:31:0x008b, B:32:0x0099, B:34:0x00a3, B:12:0x0036, B:14:0x0040, B:28:0x007f), top: B:45:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:5:0x0014, B:17:0x0054, B:24:0x0073, B:26:0x007b, B:29:0x0083, B:31:0x008b, B:32:0x0099, B:34:0x00a3, B:12:0x0036, B:14:0x0040, B:28:0x007f), top: B:45:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:5:0x0014, B:17:0x0054, B:24:0x0073, B:26:0x007b, B:29:0x0083, B:31:0x008b, B:32:0x0099, B:34:0x00a3, B:12:0x0036, B:14:0x0040, B:28:0x007f), top: B:45:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:5:0x0014, B:17:0x0054, B:24:0x0073, B:26:0x007b, B:29:0x0083, B:31:0x008b, B:32:0x0099, B:34:0x00a3, B:12:0x0036, B:14:0x0040, B:28:0x007f), top: B:45:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3 A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:5:0x0014, B:17:0x0054, B:24:0x0073, B:26:0x007b, B:29:0x0083, B:31:0x008b, B:32:0x0099, B:34:0x00a3, B:12:0x0036, B:14:0x0040, B:28:0x007f), top: B:45:0x0014 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0051 -> B:17:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object K(int r13, int r14, l13.bv r15) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.audio.aec.c.K(int, int, l13.bv):java.lang.Object");
    }

    public final void L(dn dnVar) {
        Object objPrevious;
        long j = dnVar.M;
        if (j >= this.BD) {
            this.BD = this.BF > j ? j + 1 : Long.MAX_VALUE;
            s sVar = this.BG;
            ListIterator listIterator = sVar.listIterator(sVar.B());
            do {
                objPrevious = null;
                if (!listIterator.hasPrevious()) {
                    break;
                } else {
                    objPrevious = listIterator.previous();
                }
            } while (((bs) objPrevious).B != dnVar.M);
            bs bsVar = (bs) objPrevious;
            if (dnVar.N - dnVar.M < (bsVar != null ? bsVar.C - bsVar.B : this.N * 1000000)) {
                D(Boolean.FALSE);
            }
        }
    }

    public final void M(long j, long j30) {
        g91.b bVar = new g91.b(j, (byte) 27);
        s sVar = this.BG;
        b7.BG(sVar, bVar, true);
        sVar.addLast(new bs(j, j30));
        if (sVar.CH > 4) {
            sVar.removeFirst();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [l13.b8, p58.f] */
    /* JADX WARN: Type inference failed for: r9v1, types: [p58.f] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object N(int i, int i24, b8 b8Var) {
        Object obj = b8Var.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (b8Var.CH) {
                j.F(obj);
                b8Var = b8Var;
            } else {
                j.F(obj);
                if (!this.V.compareAndSet(false, true)) {
                    throw new MicrophoneAudioException(new IllegalStateException("the capture is already being collected"), new l15.g(c1.ALREADY_COLLECTED, (String) null));
                }
                this.B1 = 0.0f;
                this.T.R(null, Boolean.FALSE);
                this.B9.set(true);
                this.B.H.Q = new bj(this, (byte) 17);
                c0 c0Var = new c0(this, i, i24);
                b8Var.CH = true;
                Object objT = b9.T(c0Var, b8Var);
                b8Var = objT;
                if (objT == bVar) {
                    return bVar;
                }
            }
        } catch (NativeCaptureControl$RequestedEnd unused) {
            b9.X(b8Var.getContext());
        } finally {
            this.B.H.Q = null;
            this.R.Q(null);
            this.T.R(null, Boolean.FALSE);
            this.V.set(false);
        }
        return b2.B;
    }

    public final void P() {
        t tVar;
        l32.d dVar;
        this.B7 = true;
        this.W.addAndGet(1);
        try {
            this.B.D();
            dn dnVarF = this.B.F();
            if (dnVarF != null) {
                this.B8 = dnVarF;
            }
            tVar = this.B;
            l32.f fVar = tVar.B;
            fVar.B.close();
            dVar = fVar.C;
            if (dVar != null) {
                dVar.B.BG(null);
            }
        } catch (Throwable unused) {
            tVar = this.B;
            l32.f fVar2 = tVar.B;
            fVar2.B.close();
            dVar = fVar2.C;
            if (dVar != null) {
            }
        }
        tVar.D.invoke();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:120|65|69|(1:71)|72|(1:76)|77|124|78|(1:82)|122|85|(1:87)) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:114|56|(13:120|65|69|(1:71)|72|(1:76)|77|124|78|(1:82)|122|85|(1:87))) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:19|118|20) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:116|16|126|17|(3:19|118|20)(2:118|20)) */
    /* JADX WARN: Code duplicated, block: B:100:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01df  */
    /* JADX WARN: Code duplicated, block: B:114:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0071 A[EXC_TOP_SPLITTER, PHI: r3
      0x0071: PHI (r3v27 int) = (r3v26 int), (r3v28 int) binds: [B:18:0x006b, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0171 A[EXC_TOP_SPLITTER, PHI: r3
      0x0171: PHI (r3v18 boolean) = (r3v17 boolean), (r3v17 boolean), (r3v19 boolean) binds: [B:79:0x0165, B:81:0x016b, B:82:0x016d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x006d A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #6 {all -> 0x007f, blocks: (B:17:0x0066, B:19:0x006d), top: B:126:0x0066, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:56:0x010d, B:58:0x0111, B:60:0x0117, B:69:0x0134, B:72:0x013b, B:74:0x0148, B:77:0x014f, B:68:0x012f, B:65:0x0122), top: B:114:0x010d, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x013a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0148 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:56:0x010d, B:58:0x0111, B:60:0x0117, B:69:0x0134, B:72:0x013b, B:74:0x0148, B:77:0x014f, B:68:0x012f, B:65:0x0122), top: B:114:0x010d, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0167 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:78:0x0160, B:80:0x0167), top: B:124:0x0160, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x017a A[Catch: all -> 0x017f, TryCatch #4 {all -> 0x017f, blocks: (B:85:0x0171, B:87:0x017a, B:90:0x0181, B:91:0x0188, B:78:0x0160, B:80:0x0167), top: B:122:0x0171, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0193  */
    /* JADX WARN: Code duplicated, block: B:97:0x019e  */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01d9, code lost:
    
        if (p90.b9.V(1000, r22) == r18) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01db, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
    
        r8.CJ = true;
        l13.db.B(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0120, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012f, code lost:
    
        r3 = new p51.l(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
    
        if (p93.v.B7(r0, r1, r22) != r18) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0189, code lost:
    
        r8.CJ = true;
        l13.db.B(r0);
     */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x0193, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x01d9 -> B:110:0x01dc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(j83.qb r22) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.audio.aec.c.Q(j83.qb):java.lang.Object");
    }
}
