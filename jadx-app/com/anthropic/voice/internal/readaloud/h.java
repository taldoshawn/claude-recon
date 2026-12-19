package com.anthropic.voice.internal.readaloud;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioFocusRequest;
import c68.p;
import com.anthropic.claude.bell.tts.TTSPlaybackService;
import d2.fn;
import d37.hj;
import d94.b7;
import d94.c5;
import e38.hl;
import e89.rf;
import f15.bm;
import f92.g1;
import g59.b1;
import h29.c8;
import h34.kj;
import i06.j;
import i50.cs;
import j77.f5;
import j77.f6;
import j77.fc;
import j77.fg;
import j78.bj;
import j78.fb;
import j83.s6;
import j84.b52;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k07.fk;
import k87.bl;
import l09.d9;
import l09.gb;
import l09.h1;
import l19.b15;
import l19.jv;
import l19.rw;
import l19.vw;
import l19.xs;
import l25.b2;
import l25.bv;
import l25.c7;
import l25.c9;
import l25.cb;
import l25.cd;
import l25.cf;
import l25.cg;
import l25.ch;
import l25.cj;
import l25.ck;
import l25.cv;
import l25.cw;
import l25.cx;
import l25.d0;
import l25.df;
import l25.dg;
import l25.dk;
import l25.dq;
import l25.dt;
import l25.dw;
import l25.dx;
import l25.dz;
import l25.r;
import l26.l;
import l28.bc_;
import l28.bd;
import l28.bf;
import l28.m;
import l28.n;
import l28.w;
import l35.bw;
import l35.c1;
import l35.c3;
import l35.c4;
import l35.cc;
import m90.jk;
import m90.l2;
import p51.k;
import p52.bk;
import p52.bp;
import p70.q;
import p70.t;
import p79.b5;
import p79.s;
import p79.x;
import p90.b4;
import p90.b8;
import p90.b9;
import p90.cr;
import p93.b3;
import p93.cl;
import p93.d1;
import p93.v;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    public static final long C6;
    public static final long C7;
    public static final long C8;
    public static final long C9;
    public static final long CB;
    public static final long CC;
    public static final long CD;
    public static final long CF;
    public final b52 B;
    public volatile boolean B1;
    public l B3;
    public l17.d B6;
    public int B7;
    public int B8;
    public String B9;
    public Integer BB;
    public volatile dk BC;
    public final d1 BD;
    public final d1 BF;
    public boolean BG;
    public boolean BH;
    public boolean BJ;
    public volatile int BK;
    public final df BL;
    public final dg BM;
    public final hl BN;
    public final hl BP;
    public final d1 BQ;
    public final hl BR;
    public final d1 BS;
    public final d1 BT;
    public final m BV;
    public final d1 BW;
    public final d1 BX;
    public final hl BZ;
    public final bv C;
    public final cl C0;
    public final cl C1;
    public final hl C2;
    public final hl C3;
    public final b8 D;
    public final n F;
    public final b2 G;
    public final fk H;
    public final l18.b J;
    public final b15 K;
    public final b09.b L;
    public final i98.b2 M;
    public final fk N;
    public final fk P;
    public final rf Q;
    public final b3 R;
    public final b8 S;
    public final l07.c T;
    public final b4 V;
    public final j W;
    public static final /* synthetic */ p77.h[] C5 = {new t(h.class, "currentMessageId", "getCurrentMessageId()Ljava/lang/String;", 0), new t(h.class, "waitsForPlay", "getWaitsForPlay()Z", 0), new t(h.class, "sessionMessageId", "getSessionMessageId()Ljava/lang/String;", 0), new t(h.class, "audioStartedState", "getAudioStartedState()Z", 0)};
    public static final g65.f C4 = new g65.f(18);
    public final d1 X = v.D(new d9(null, false));
    public final d1 Z = v.D(0L);
    public final m B0 = new m();
    public final d1 B2 = v.D(null);
    public final q00.d B4 = new q00.d();
    public final q00.d B5 = new q00.d();

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        C6 = p80.l.W(1, mVar);
        C7 = p80.l.W(60, mVar);
        p80.m mVar2 = p80.m.MINUTES;
        C8 = p80.l.W(30, mVar2);
        C9 = p80.l.W(10, mVar2);
        CB = p80.l.W(30, mVar);
        CC = p80.l.W(2, mVar);
        CD = p80.l.W(1, mVar);
        CF = p80.l.W(2, mVar);
    }

    public h(b52 b52Var, bv bvVar, b8 b8Var, n nVar, c8 c8Var, b2 b2Var, fk fkVar, l18.b bVar, b15 b15Var, b09.b bVar2, i98.b2 b2Var2, fk fkVar2, fk fkVar3, rf rfVar, b3 b3Var, b8 b8Var2, l07.c cVar, b4 b4Var) {
        this.B = b52Var;
        this.C = bvVar;
        this.D = b8Var;
        this.F = nVar;
        this.G = b2Var;
        this.H = fkVar;
        this.J = bVar;
        this.K = b15Var;
        this.L = bVar2;
        this.M = b2Var2;
        this.N = fkVar2;
        this.P = fkVar3;
        this.Q = rfVar;
        this.R = b3Var;
        this.S = b8Var2;
        this.T = cVar;
        this.V = b4Var;
        this.W = new j(this, c8Var, (byte) 16);
        byte b = 0;
        Boolean bool = Boolean.FALSE;
        this.BD = v.D(bool);
        this.BF = v.D(0);
        this.BL = new df(this, b);
        this.BM = new dg(this, b);
        this.BN = BL(null);
        this.BP = BL(bool);
        this.BQ = v.D(bool);
        this.BR = BL(bool);
        this.BS = v.D(bool);
        this.BT = v.D(new l25.c8(false, 0));
        this.BV = new m();
        this.BW = v.D(null);
        this.BX = v.D(0);
        this.BZ = BL(bool);
        this.C0 = v.C(0, 1, 0, 5);
        this.C1 = v.C(0, 1, 0, 5);
        this.C2 = BL(null);
        this.C3 = BL(bool);
        this.B1 = true;
    }

    public static void B4(l lVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!x.D1(str)) {
                lVar.B6(str, null);
            }
        }
        lVar.F();
    }

    public static Object BF(h hVar, c1 c1Var, p58.f fVar, int i) {
        if ((i & 1) != 0) {
            c1Var = c1.CF;
        }
        Object objBX = b9.BX(hVar.C.B, new fb((Object) hVar, (i & 2) == 0, (Object) c1Var, (byte) 13), fVar);
        return objBX == p59.b.CF ? objBX : p51.b2.B;
    }

    public static Long BG(dk dkVar, l17.d dVar) {
        Object lVar;
        int iIntValue = 0;
        if (dVar != null) {
            try {
                lVar = Integer.valueOf(dVar.B.getPlaybackHeadPosition());
            } catch (Throwable th) {
                lVar = new p51.l(th);
            }
            if (lVar instanceof p51.l) {
                lVar = null;
            }
            Integer num = (Integer) lVar;
            if (num == null) {
                return null;
            }
            iIntValue = num.intValue();
        }
        return Long.valueOf(dkVar.K9 + dkVar.KB + ((long) iIntValue));
    }

    public static int BJ(int i, Throwable th, dk dkVar) {
        g1 g1Var;
        if (i == 4) {
            l lVarH8 = dkVar.H8();
            if (lVarH8 != null && lVarH8.N()) {
                return 5;
            }
            cw cwVar = dkVar.K1;
            if (cwVar != null && cwVar.CK > 0 && cwVar.JX == cwVar.CK) {
                return 5;
            }
        }
        if (!bj.BR(th) || !dkVar.H9()) {
            return i;
        }
        cw cwVar2 = dkVar.K1;
        if (cwVar2 != null && (g1Var = cwVar2.KN) != null && g1Var.D && g1Var.B == 1 && p52.b2.BQ(p52.t.D9(new bw[]{bw.CM, bw.CN, bw.CP}), (bw) g1Var.F)) {
            return i;
        }
        return 8;
    }

    public final void B() {
        if (!this.BG || this.BH) {
            return;
        }
        try {
            l18.b bVar = this.J;
            AudioFocusRequest audioFocusRequest = bVar.D;
            if (audioFocusRequest != null) {
                bVar.C.abandonAudioFocusRequest(audioFocusRequest);
                bVar.D = null;
            }
        } catch (Exception e) {
            fk.B5(this.H, e, 2, bk.BC(new k("category", "tts"), new k("during", "abandon_focus")), 2);
        }
        this.BG = false;
    }

    public final void B0(l14.d dVar, dk dkVar) {
        boolean z = dVar instanceof r;
        bf bfVar = bc_.B;
        bd bdVar = new bd("decode_ahead", Boolean.valueOf(z));
        String str = dkVar.K7;
        bc_.B("tts_decoder_close_timed_out", new bd[]{bdVar, f6.C9("backend", str != null ? new w(str) : null)}, "Log");
        fk fkVar = this.H;
        StringBuilder sbP = fn.P("read-aloud: the Opus decoder had not closed after ", p80.j.B7(CC), ", so the read ended without waiting for it; the codec may never be released (opus_backend ", dkVar.K7, ", decode_ahead ");
        sbP.append(z);
        sbP.append(")");
        fkVar.BS("read_aloud_decoder_close_timed_out", sbP.toString());
    }

    public final Object B1(d20.k kVar) {
        boolean z;
        Object objB = kVar.CH;
        try {
            if (kVar.CJ) {
                z = kVar.CG;
                p51.j.F(objB);
            } else {
                p51.j.F(objB);
                z = this.BG;
                byte b = 1;
                this.BG = true;
                this.BH = true;
                l18.b bVar = this.J;
                int i = this.G.N;
                df dfVar = new df(this, b);
                kVar.CG = z;
                kVar.CJ = true;
                objB = bVar.B(i, dfVar, kVar);
                p59.b bVar2 = p59.b.CF;
                if (objB == bVar2) {
                    return bVar2;
                }
            }
            ((Boolean) objB).getClass();
            b9.X(kVar.getContext());
            Boolean bool = (Boolean) objB;
            boolean zBooleanValue = bool.booleanValue();
            this.BH = false;
            if (!zBooleanValue) {
                this.BG = z;
            }
            return bool;
        } catch (Throwable th) {
            this.BH = false;
            B();
            throw th;
        }
    }

    public final Object B2(boolean z, hj hjVar) {
        d1 d1Var;
        Object value;
        Object objBX = hjVar.CH;
        p51.j.F(objBX);
        byte b = hjVar.CJ;
        bv bvVar = this.C;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            if (b == 1) {
                z = hjVar.CG;
            } else if (b == 2) {
                return objBX;
            }
            return null;
        }
        b4 b4Var = bvVar.B;
        fb fbVar = new fb(this, z);
        hjVar.CG = z;
        hjVar.CJ = (byte) 1;
        objBX = b9.BX(b4Var, fbVar, hjVar);
        if (objBX != bVar) {
        }
        return bVar;
        if (((Boolean) objBX).booleanValue()) {
            do {
                d1Var = this.BX;
                value = d1Var.getValue();
            } while (!z7.d.B4(((Number) value).intValue() + 1, d1Var, value));
            IllegalStateException illegalStateException = new IllegalStateException("Audio focus request denied on resume");
            hjVar.CG = z;
            hjVar.CJ = (byte) 2;
            Object objBX2 = b9.BX(jk.C9(cr.CG, bvVar.C), new bl(this, illegalStateException, (byte) 19), hjVar);
            if (objBX2 != bVar) {
                return objBX2;
            }
        } else {
            hjVar.CG = z;
            hjVar.CJ = (byte) 3;
            Object objBX3 = b9.BX(bvVar.B, new j25.dk(this, null), hjVar);
            if (objBX3 != bVar) {
                objBX3 = p51.b2.B;
            }
            if (objBX3 != bVar) {
                return null;
            }
        }
        return bVar;
    }

    public final Object B3(dk dkVar, dz dzVar) {
        Object objBX = dzVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objBX);
        if (dzVar.CH) {
            dkVar = (dk) dzVar.CJ;
        } else {
            cr crVar = cr.CG;
            dx dxVar = new dx(this, dkVar, (byte) 1);
            dzVar.CJ = dkVar;
            dzVar.CH = true;
            objBX = b9.BX(crVar, dxVar, dzVar);
            if (objBX == bVar) {
                return bVar;
            }
        }
        Long l = (Long) objBX;
        if (l != null) {
            l25.m mVar = dkVar.KM;
            long jLongValue = l.longValue();
            synchronized (mVar.D) {
                mVar.B(jLongValue);
            }
        }
        return p51.b2.B;
    }

    public final void B5(boolean z) {
        p77.h hVar = C5[3];
        this.C3.H(Boolean.valueOf(z));
    }

    public final void B6(boolean z) {
        this.BR.H(Boolean.valueOf(z));
        B8();
    }

    public final void B7(boolean z) {
        this.BP.H(Boolean.valueOf(z));
        Boolean boolValueOf = Boolean.valueOf(z);
        d1 d1Var = this.BQ;
        d1Var.getClass();
        d1Var.R(null, boolValueOf);
        B8();
    }

    public final void B8() {
        synchronized (this.BV) {
            boolean zL = L();
            l25.c8 c8Var = (l25.c8) this.BT.getValue();
            if (c8Var.B != zL) {
                d1 d1Var = this.BT;
                l25.c8 c8Var2 = new l25.c8(zL, c8Var.C + 1);
                d1Var.getClass();
                d1Var.R(null, c8Var2);
                d1 d1Var2 = this.BS;
                Boolean boolValueOf = Boolean.valueOf(zL);
                d1Var2.getClass();
                d1Var2.R(null, boolValueOf);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01a7 A[Catch: all -> 0x01ad, TRY_LEAVE, TryCatch #10 {all -> 0x01ad, blocks: (B:126:0x01a1, B:128:0x01a7, B:133:0x01b0), top: B:261:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x01b0 A[Catch: all -> 0x01ad, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x01ad, blocks: (B:126:0x01a1, B:128:0x01a7, B:133:0x01b0), top: B:261:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x01bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c0 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x00c9, CancellationException -> 0x00cc, TryCatch #27 {AudioPlaybackException -> 0x00c9, blocks: (B:52:0x00bb, B:129:0x01a9, B:134:0x01b6, B:149:0x01f8, B:150:0x0201, B:152:0x0207, B:154:0x0214, B:155:0x0218, B:157:0x0220, B:158:0x022e, B:160:0x0238, B:161:0x023c, B:139:0x01c0, B:141:0x01c6, B:144:0x01cb, B:145:0x01d1, B:146:0x01e2, B:148:0x01e8), top: B:271:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01c6 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x00c9, CancellationException -> 0x00cc, TryCatch #27 {AudioPlaybackException -> 0x00c9, blocks: (B:52:0x00bb, B:129:0x01a9, B:134:0x01b6, B:149:0x01f8, B:150:0x0201, B:152:0x0207, B:154:0x0214, B:155:0x0218, B:157:0x0220, B:158:0x022e, B:160:0x0238, B:161:0x023c, B:139:0x01c0, B:141:0x01c6, B:144:0x01cb, B:145:0x01d1, B:146:0x01e2, B:148:0x01e8), top: B:271:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:144:0x01cb A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x00c9, CancellationException -> 0x00cc, TryCatch #27 {AudioPlaybackException -> 0x00c9, blocks: (B:52:0x00bb, B:129:0x01a9, B:134:0x01b6, B:149:0x01f8, B:150:0x0201, B:152:0x0207, B:154:0x0214, B:155:0x0218, B:157:0x0220, B:158:0x022e, B:160:0x0238, B:161:0x023c, B:139:0x01c0, B:141:0x01c6, B:144:0x01cb, B:145:0x01d1, B:146:0x01e2, B:148:0x01e8), top: B:271:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:148:0x01e8 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x00c9, CancellationException -> 0x00cc, LOOP:2: B:146:0x01e2->B:148:0x01e8, LOOP_END, TryCatch #27 {AudioPlaybackException -> 0x00c9, blocks: (B:52:0x00bb, B:129:0x01a9, B:134:0x01b6, B:149:0x01f8, B:150:0x0201, B:152:0x0207, B:154:0x0214, B:155:0x0218, B:157:0x0220, B:158:0x022e, B:160:0x0238, B:161:0x023c, B:139:0x01c0, B:141:0x01c6, B:144:0x01cb, B:145:0x01d1, B:146:0x01e2, B:148:0x01e8), top: B:271:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0207 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x00c9, CancellationException -> 0x00cc, TryCatch #27 {AudioPlaybackException -> 0x00c9, blocks: (B:52:0x00bb, B:129:0x01a9, B:134:0x01b6, B:149:0x01f8, B:150:0x0201, B:152:0x0207, B:154:0x0214, B:155:0x0218, B:157:0x0220, B:158:0x022e, B:160:0x0238, B:161:0x023c, B:139:0x01c0, B:141:0x01c6, B:144:0x01cb, B:145:0x01d1, B:146:0x01e2, B:148:0x01e8), top: B:271:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0220 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x00c9, CancellationException -> 0x00cc, LOOP:1: B:156:0x021e->B:157:0x0220, LOOP_END, TryCatch #27 {AudioPlaybackException -> 0x00c9, blocks: (B:52:0x00bb, B:129:0x01a9, B:134:0x01b6, B:149:0x01f8, B:150:0x0201, B:152:0x0207, B:154:0x0214, B:155:0x0218, B:157:0x0220, B:158:0x022e, B:160:0x0238, B:161:0x023c, B:139:0x01c0, B:141:0x01c6, B:144:0x01cb, B:145:0x01d1, B:146:0x01e2, B:148:0x01e8), top: B:271:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0238 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x00c9, CancellationException -> 0x00cc, TryCatch #27 {AudioPlaybackException -> 0x00c9, blocks: (B:52:0x00bb, B:129:0x01a9, B:134:0x01b6, B:149:0x01f8, B:150:0x0201, B:152:0x0207, B:154:0x0214, B:155:0x0218, B:157:0x0220, B:158:0x022e, B:160:0x0238, B:161:0x023c, B:139:0x01c0, B:141:0x01c6, B:144:0x01cb, B:145:0x01d1, B:146:0x01e2, B:148:0x01e8), top: B:271:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0264 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x0282, CancellationException -> 0x0285, TRY_LEAVE, TryCatch #45 {AudioPlaybackException -> 0x0282, blocks: (B:187:0x02b9, B:189:0x02bd, B:193:0x02cf, B:197:0x02d8, B:199:0x02de, B:176:0x0288, B:178:0x028e, B:180:0x0291, B:183:0x029b, B:166:0x025a, B:168:0x0264, B:163:0x024f, B:211:0x02f2, B:212:0x02f5), top: B:277:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0288 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x0282, CancellationException -> 0x0285, PHI: r9 r11 r12 r13 r14 r15
      0x0288: PHI (r9v11 l25.dj) = (r9v10 l25.dj), (r9v10 l25.dj), (r9v18 l25.dj) binds: [B:167:0x0262, B:170:0x027f, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r11v7 ??) = (r11v16 ??), (r11v17 ??), (r11v18 ??) binds: [B:167:0x0262, B:170:0x027f, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r12v6 p69.b) = (r12v5 p69.b), (r12v5 p69.b), (r12v15 p69.b) binds: [B:167:0x0262, B:170:0x027f, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r13v5 p69.b) = (r13v4 p69.b), (r13v4 p69.b), (r13v13 p69.b) binds: [B:167:0x0262, B:170:0x027f, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r14v5 p69.b) = (r14v4 p69.b), (r14v4 p69.b), (r14v13 p69.b) binds: [B:167:0x0262, B:170:0x027f, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r15v5 boolean) = (r15v4 boolean), (r15v4 boolean), (r15v6 boolean) binds: [B:167:0x0262, B:170:0x027f, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #45 {AudioPlaybackException -> 0x0282, blocks: (B:187:0x02b9, B:189:0x02bd, B:193:0x02cf, B:197:0x02d8, B:199:0x02de, B:176:0x0288, B:178:0x028e, B:180:0x0291, B:183:0x029b, B:166:0x025a, B:168:0x0264, B:163:0x024f, B:211:0x02f2, B:212:0x02f5), top: B:277:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:178:0x028e A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x0282, CancellationException -> 0x0285, TRY_LEAVE, TryCatch #45 {AudioPlaybackException -> 0x0282, blocks: (B:187:0x02b9, B:189:0x02bd, B:193:0x02cf, B:197:0x02d8, B:199:0x02de, B:176:0x0288, B:178:0x028e, B:180:0x0291, B:183:0x029b, B:166:0x025a, B:168:0x0264, B:163:0x024f, B:211:0x02f2, B:212:0x02f5), top: B:277:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0291 A[Catch: all -> 0x00c0, Exception -> 0x00c3, AudioDecoderException -> 0x00c6, AudioPlaybackException -> 0x0282, CancellationException -> 0x0285, TRY_ENTER, TRY_LEAVE, TryCatch #45 {AudioPlaybackException -> 0x0282, blocks: (B:187:0x02b9, B:189:0x02bd, B:193:0x02cf, B:197:0x02d8, B:199:0x02de, B:176:0x0288, B:178:0x028e, B:180:0x0291, B:183:0x029b, B:166:0x025a, B:168:0x0264, B:163:0x024f, B:211:0x02f2, B:212:0x02f5), top: B:277:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0303  */
    /* JADX WARN: Code duplicated, block: B:222:0x030a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0314  */
    /* JADX WARN: Code duplicated, block: B:228:0x031c  */
    /* JADX WARN: Code duplicated, block: B:233:0x033f  */
    /* JADX WARN: Code duplicated, block: B:234:0x0349  */
    /* JADX WARN: Code duplicated, block: B:236:0x034f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0373  */
    /* JADX WARN: Code duplicated, block: B:242:0x037b  */
    /* JADX WARN: Code duplicated, block: B:248:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:251:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:253:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:254:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:261:0x01a1 A[EXC_TOP_SPLITTER, PHI: r4 r5 r6 r9 r11 r12 r13 r14 r15 r22
      0x01a1: PHI (r4v6 java.lang.String) = (r4v3 java.lang.String), (r4v14 java.lang.String) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r5v5 q00.b) = (r5v4 q00.b), (r5v11 q00.b) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r6v4 l25.dj) = (r6v2 l25.dj), (r6v8 l25.dj) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r9v9 l25.dj) = (r9v7 l25.dj), (r9v15 l25.dj) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r11v3 ??) = (r11v21 ??), (r11v22 ??) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r12v4 p69.b) = (r12v2 p69.b), (r12v11 p69.b) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r13v3 p69.b) = (r13v1 p69.b), (r13v9 p69.b) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r14v3 p69.b) = (r14v1 p69.b), (r14v9 p69.b) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r15v3 boolean) = (r15v1 boolean), (r15v6 boolean) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r22v3 java.util.List) = (r22v1 java.util.List), (r22v7 java.util.List) binds: [B:125:0x019f, B:52:0x00bb] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x025a A[EXC_TOP_SPLITTER, PHI: r9 r11 r12 r13 r14 r15
      0x025a: PHI (r9v10 l25.dj) = (r9v9 l25.dj), (r9v17 l25.dj) binds: [B:165:0x0258, B:39:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r11v6 ??) = (r11v19 ??), (r11v20 ??) binds: [B:165:0x0258, B:39:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r12v5 p69.b) = (r12v4 p69.b), (r12v13 p69.b) binds: [B:165:0x0258, B:39:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r13v4 p69.b) = (r13v3 p69.b), (r13v11 p69.b) binds: [B:165:0x0258, B:39:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r14v4 p69.b) = (r14v3 p69.b), (r14v11 p69.b) binds: [B:165:0x0258, B:39:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r15v4 boolean) = (r15v3 boolean), (r15v6 boolean) binds: [B:165:0x0258, B:39:0x0084] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02b6, code lost:
    
        if (p90.b9.T(r0, r28) == r19) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0156, code lost:
    
        if (r3 != r19) goto L96;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x01bd, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:240:0x0373, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B9(l25.dj r21, java.util.List r22, java.util.List r23, boolean r24, p69.b r25, p69.b r26, p69.b r27, e37.c4 r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.h.B9(l25.dj, java.util.List, java.util.List, boolean, p69.b, p69.b, p69.b, e37.c4):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0223 A[EXC_TOP_SPLITTER, PHI: r4 r6 r8 r9 r10 r11 r13
      0x0223: PHI (r4v22 java.lang.Object) = (r4v17 java.lang.Object), (r4v0 java.lang.Object) binds: [B:74:0x0221, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r6v5 int) = (r6v3 int), (r6v9 int) binds: [B:74:0x0221, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r8v8 l25.dj) = (r8v4 l25.dj), (r8v13 l25.dj) binds: [B:74:0x0221, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r9v9 int) = (r9v7 int), (r9v12 int) binds: [B:74:0x0221, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r10v8 l25.dk) = (r10v4 l25.dk), (r10v13 l25.dk) binds: [B:74:0x0221, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r11v4 long) = (r11v2 long), (r11v7 long) binds: [B:74:0x0221, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r13v4 boolean) = (r13v2 boolean), (r13v7 boolean) binds: [B:74:0x0221, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x01af  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0141, code lost:
    
        if (r6 != 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0256, code lost:
    
        if (p90.b9.BX(r5, r4, r22) != r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02bf, code lost:
    
        if (p90.b9.BX(r5, r4, r22) == r3) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BB(java.lang.String r15, c13.p r16, p69.b r17, p69.b r18, boolean r19, java.lang.String r20, l20.bn r21, l25.f2 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.h.BB(java.lang.String, c13.p, p69.b, p69.b, boolean, java.lang.String, l20.bn, l25.f2):java.lang.Object");
    }

    public final void BC() {
        try {
            b15 b15Var = this.K;
            b15Var.D = null;
            b01.c cVar = (b01.c) b15Var.B;
            if (cVar != null) {
                try {
                    TTSPlaybackService.CM.C((Context) cVar.CF, cVar);
                } finally {
                    c5 c5Var = TTSPlaybackService.CM;
                    if (c5.B() == null) {
                        String str = b7.B;
                        b1 b1Var = b1.B;
                        b1.S(b7.B, "none");
                    }
                }
            }
        } catch (Exception e) {
            Map mapSingletonMap = Collections.singletonMap("category", "tts");
            mapSingletonMap.getClass();
            fk.B4(2, "Failed to stop TTS foreground service", e, mapSingletonMap);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003d  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01aa, code lost:
    
        if (p90.b9.BX(r0, r1, r15) == r11) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01c3, code lost:
    
        if (p90.b9.BX(r0, r1, r15) != r11) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01dc, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BD(boolean r14, l19.h0 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.h.BD(boolean, l19.h0):java.lang.Object");
    }

    public final void BH(dk dkVar, cc ccVar) {
        this.W.V(new d0(dkVar.CJ, dkVar.CK.CF, ccVar, null, null, null, 2040));
    }

    public final void BK() {
        if (this.BJ) {
            try {
                l18.b bVar = this.J;
                if (bVar.G) {
                    try {
                        bVar.B.unregisterReceiver(bVar.F);
                    } catch (IllegalArgumentException unused) {
                    }
                    bVar.F = null;
                    bVar.G = false;
                }
            } catch (Exception e) {
                fk.B5(this.H, e, 2, bk.BC(new k("category", "tts"), new k("during", "unwatch_becoming_noisy")), 2);
            }
            this.BJ = false;
        }
    }

    public final hl BL(Object obj) {
        return new hl(obj, new vw(0, this, null, "", "8db461908985", 0, (byte) 6));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ac A[DONT_INVERT, PHI: r3 r4 r5 r7 r9 r11 r12 r13
      0x00ac: PHI (r3v3 l25.dk) = (r3v4 l25.dk), (r3v9 l25.dk) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r4v3 p90.c7) = (r4v5 p90.c7), (r4v10 p90.c7) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r5v4 long) = (r5v6 long), (r5v10 long) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r7v3 long) = (r7v6 long), (r7v13 long) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r9v3 long) = (r9v6 long), (r9v10 long) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r11v3 p69.b) = (r11v4 p69.b), (r11v8 p69.b) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r12v4 java.lang.Object) = (r12v7 java.lang.Object), (r12v0 java.lang.Object) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r13v3 java.lang.Integer) = (r13v4 java.lang.Integer), (r13v8 java.lang.Integer) binds: [B:23:0x00aa, B:17:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:38:0x0105  */
    /* JADX WARN: Code duplicated, block: B:40:0x0109 A[PHI: r3 r4 r5 r7 r9 r11 r13
      0x0109: PHI (r3v2 l25.dk) = (r3v3 l25.dk), (r3v3 l25.dk), (r3v10 l25.dk) binds: [B:35:0x00e2, B:39:0x0107, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r4v2 p90.c7) = (r4v3 p90.c7), (r4v3 p90.c7), (r4v11 p90.c7) binds: [B:35:0x00e2, B:39:0x0107, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r5v3 long) = (r5v4 long), (r5v4 long), (r5v11 long) binds: [B:35:0x00e2, B:39:0x0107, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r7v2 long) = (r7v3 long), (r7v3 long), (r7v14 long) binds: [B:35:0x00e2, B:39:0x0107, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r9v2 long) = (r9v4 long), (r9v4 long), (r9v11 long) binds: [B:35:0x00e2, B:39:0x0107, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r11v2 p69.b) = (r11v3 p69.b), (r11v3 p69.b), (r11v9 p69.b) binds: [B:35:0x00e2, B:39:0x0107, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r13v2 java.lang.Integer) = (r13v3 java.lang.Integer), (r13v3 java.lang.Integer), (r13v9 java.lang.Integer) binds: [B:35:0x00e2, B:39:0x0107, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x0178  */
    /* JADX WARN: Code duplicated, block: B:59:0x0182  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r12 != r14) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0124, code lost:
    
        if (r12 != r14) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0171, code lost:
    
        if (BD(false, new l19.h0(r15, r19, 12)) != r14) goto L55;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0124 -> B:42:0x0126). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(p90.c7 r16, l25.dk r17, p69.b r18, l25.dl r19) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.h.C(p90.c7, l25.dk, p69.b, l25.dl):java.lang.Object");
    }

    public final void D(dk dkVar, long j) {
        synchronized (dkVar) {
            if (!dkVar.L0) {
                dkVar.L0 = true;
                BH(dkVar, new c3(j, null));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01e4, code lost:
    
        if (r5 == r17) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01e4 -> B:68:0x01e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(l25.dk r22, java.util.List r23, p69.j r24, l25.dm r25) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.h.F(l25.dk, java.util.List, p69.j, l25.dm):java.lang.Object");
    }

    public final boolean G() {
        hl hlVar = this.C3;
        p77.h hVar = C5[3];
        return ((Boolean) hlVar.CF).booleanValue();
    }

    public final String H() {
        hl hlVar = this.BN;
        p77.h hVar = C5[0];
        return (String) hlVar.CF;
    }

    public final boolean J(dk dkVar) {
        l25.b8 b8Var;
        return !K() && (b8Var = dkVar.K2) != null && b8Var.B() && p52.b2.BQ(c7.B, dkVar.KP);
    }

    public final boolean K() {
        return ((Boolean) this.BP.CF).booleanValue();
    }

    public final boolean L() {
        return K() && !((Boolean) this.BR.CF).booleanValue();
    }

    public final boolean M() {
        if (!L()) {
            hl hlVar = this.BZ;
            p77.h hVar = C5[1];
            if (!((Boolean) hlVar.CF).booleanValue()) {
                return false;
            }
        }
        String strH = H();
        hl hlVar2 = this.C2;
        p77.h hVar2 = C5[2];
        return q.H(strH, (String) hlVar2.CF);
    }

    public final void N(dk dkVar, w wVar, l17.d dVar) {
        if (dkVar.KV) {
            return;
        }
        dkVar.KV = true;
        bf bfVar = bc_.B;
        bc_.B("tts_frame_drop", new bd[]{f6.C9("kind", wVar), new bd("track_state", dVar != null ? Integer.valueOf(dVar.B.getState()) : null), new bd("play_state", dVar != null ? Integer.valueOf(dVar.B.getPlayState()) : null), new bd("head", dVar != null ? Integer.valueOf(dVar.B.getPlaybackHeadPosition()) : null), f6.C7("interrupt", dkVar.KP), new bd("paused", Boolean.valueOf(K())), new bd("recoveries", Integer.valueOf(dkVar.KD))}, "Log");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[RETURN] */
    public final Object P(h1 h1Var, boolean z, String str, jv jvVar) {
        p51.j.F(jvVar.CG);
        byte b = jvVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (b != 0) {
            return b2Var;
        }
        if (h1Var != h1.CF || !z || !((Boolean) this.BD.getValue()).booleanValue() || !L()) {
            String str2 = null;
            this.W.V(new d0(str, str2, new c4(null, h1Var, z), null, null, null, 2040));
            int iOrdinal = h1Var.ordinal();
            p59.b bVar = p59.b.CF;
            boolean z8 = true;
            char c = 1;
            if (iOrdinal == 0) {
                jvVar.CH = (byte) 1;
                if (B2(true, new hj(this, jvVar, (byte) 21)) == bVar) {
                    return bVar;
                }
            } else if (iOrdinal != 1) {
                jvVar.CH = (byte) 3;
                if (BF(this, null, jvVar, 3) == bVar) {
                    return bVar;
                }
            } else {
                jvVar.CH = (byte) 2;
                Object objBX = b9.BX(this.C.B, new dq(this, z8, c == true ? 1 : 0), jvVar);
                if (objBX != bVar) {
                    objBX = b2Var;
                }
                if (objBX != bVar) {
                    objBX = b2Var;
                }
                if (objBX == bVar) {
                    return bVar;
                }
            }
        }
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0204  */
    /* JADX WARN: Code duplicated, block: B:128:0x020f  */
    /* JADX WARN: Code duplicated, block: B:137:0x023a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0244 A[LOOP:5: B:135:0x0237->B:139:0x0244, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x026f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0272  */
    /* JADX WARN: Code duplicated, block: B:151:0x027b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0283  */
    /* JADX WARN: Code duplicated, block: B:156:0x028b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0290  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:188:0x0322  */
    /* JADX WARN: Code duplicated, block: B:196:0x0338  */
    /* JADX WARN: Code duplicated, block: B:225:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:231:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:244:0x0403  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:393:0x0732  */
    /* JADX WARN: Code duplicated, block: B:415:0x076c  */
    /* JADX WARN: Code duplicated, block: B:441:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x0222 A[EDGE_INSN: B:450:0x0222->B:134:0x0222 BREAK  A[LOOP:4: B:126:0x020c->B:133:0x0220], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x024a A[EDGE_INSN: B:453:0x024a->B:141:0x024a BREAK  A[LOOP:5: B:135:0x0237->B:139:0x0244], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final s6 Q(dk dkVar, List list, p69.b bVar) {
        gb gbVar;
        Collection<p76.n> collectionCZ;
        boolean z;
        boolean z8;
        int i;
        ArrayList arrayList;
        Object next;
        Object objPrevious;
        Object objPrevious2;
        boolean z10;
        boolean z11;
        boolean z12;
        List arrayList2;
        boolean z13;
        int i24;
        String string;
        int length;
        int i39;
        String strSubstring;
        String string2;
        int length2;
        int i100;
        String strSubstring2;
        boolean z14;
        int i101;
        int i102;
        boolean zContains;
        char cCharAt;
        boolean zContains2;
        ck ckVar;
        boolean z15;
        l09.dz pVar;
        String str = (String) p52.b2.D9(list);
        if (str == null || dkVar.CK != l33.b.OPUS_48000_32 || (gbVar = (gb) bVar.invoke()) == null) {
            return null;
        }
        b2 b2Var = this.G;
        if (!b2Var.K) {
            dkVar.K1 = new cw(3, 0, null);
            return null;
        }
        String str2 = (String) b2Var.C.invoke();
        if (str2 == null) {
            str2 = "";
        }
        p79.v vVar = ck.J;
        String str3 = str2;
        s sVarC = vVar.C(str3, 0);
        boolean z16 = (sVarC != null ? (String) ((bp) sVarC.C()).get(1) : null) == null;
        int i103 = gbVar.G;
        boolean z17 = gbVar.J;
        boolean z18 = gbVar.H;
        boolean z19 = fg.B7(str) < 1000;
        if (!z17) {
            collectionCZ = p52.b9.CF;
        } else if (z19) {
            collectionCZ = p52.b2.CZ(p52.b2.CZ(ck.D, ck.F), ck.G);
        } else {
            collectionCZ = z18 ? p52.b2.CZ(ck.D, ck.F) : ck.D;
        }
        s sVarC2 = vVar.C(str3, 0);
        String str4 = sVarC2 != null ? (String) ((bp) sVarC2.C()).get(1) : null;
        if (str4 != null) {
            z = str4.equals("en") ? false : true;
        }
        int i104 = 0;
        if ((z16 || z) && !p52.b2.BQ(ck.H, str4)) {
            int i105 = 0;
            int i106 = 0;
            int i107 = 0;
            if (z) {
                i104 = 1;
            } else {
                while (i107 < str.length()) {
                    char cCharAt2 = str.charAt(i107);
                    if (Character.isHighSurrogate(cCharAt2) && (i = i107 + 1) < str.length()) {
                        z8 = Character.isLowSurrogate(str.charAt(i));
                    }
                    int i108 = (z8 ? 2 : 1) + i107;
                    int iCharAt = cCharAt2;
                    if (z8) {
                        iCharAt = 65536 + ((cCharAt2 - 55296) << 10) + (str.charAt(i107 + 1) - 56320);
                    }
                    if (fc.BJ(iCharAt)) {
                        i105++;
                        if (Character.UnicodeScript.of(iCharAt) == Character.UnicodeScript.LATIN) {
                            i106++;
                            break;
                        }
                        if (collectionCZ == null || !collectionCZ.isEmpty()) {
                            for (p76.n nVar : collectionCZ) {
                                int i109 = nVar.CF;
                                if (iCharAt <= nVar.CG && i109 <= iCharAt) {
                                    i106++;
                                    break;
                                    break;
                                }
                            }
                        }
                    }
                    i107 = i108;
                }
                if (i105 - i106 <= ((double) i105) * 0.1d) {
                    i104 = 2;
                }
            }
        }
        if (i104 == 0) {
            ckVar = new ck(3, null);
        } else {
            if (!z19) {
                p79.v vVar2 = l25.b7.B;
                boolean[] zArr = new boolean[str.length() + 1];
                b24.b bVar2 = null;
                int iD = 0;
                for (String str5 : x.DQ(str, new char[]{'\n'}, 0, 6)) {
                    if (bVar2 == null) {
                        string = null;
                        break;
                    }
                    int i110 = bVar2.C;
                    int i111 = 0;
                    int i112 = 0;
                    while (true) {
                        if (i112 >= i110) {
                            string = x.FG(str5.substring(i111)).toString();
                            break;
                        }
                        while (i111 < str5.length() && l2.B4(str5.charAt(i111))) {
                            i111++;
                        }
                        Character chCR = x.CR(str5, i111);
                        if (chCR == null || chCR.charValue() != '>') {
                            string = null;
                            break;
                        }
                        i111++;
                        i112++;
                    }
                    if (bVar2 != null) {
                        String str6 = bVar2.D;
                        if (string == null || (str6 == null && (string.length() == 0 || b5.C5(string, "```", false)))) {
                            if (bVar2 != null) {
                                l25.b7.B(bVar2, str, zArr, iD);
                            }
                            length = str5.length();
                            i39 = 0;
                            while (true) {
                                strSubstring = str5;
                                if (i39 >= length) {
                                    break;
                                }
                                cCharAt = str5.charAt(i39);
                                if (cCharAt == '>' && !l2.B4(cCharAt)) {
                                    strSubstring = str5.substring(0, i39);
                                    break;
                                }
                                i39++;
                            }
                            string2 = x.FJ(x.CH(str5, strSubstring.length())).toString();
                            length2 = string2.length();
                            i100 = 0;
                            while (true) {
                                strSubstring2 = string2;
                                if (i100 >= length2) {
                                    break;
                                }
                                if (string2.charAt(i100) == string2.charAt(0)) {
                                    strSubstring2 = string2.substring(0, i100);
                                    break;
                                }
                                i100++;
                            }
                            if (strSubstring2.length() < 3 && x.CG("`~", strSubstring2.charAt(0))) {
                                z14 = x.CF(x.CH(string2, strSubstring2.length()), x.F8(strSubstring2, 3), false) ? false : true;
                            }
                            if (z14) {
                                i102 = 0;
                                for (i101 = 0; i101 < strSubstring.length(); i101++) {
                                    if (strSubstring.charAt(i101) == '>') {
                                        i102++;
                                    }
                                }
                                if (!z14) {
                                    strSubstring2 = null;
                                }
                                bVar2 = new b24.b(iD, i102, strSubstring2);
                            } else {
                                zContains = l25.b7.C.contains(string2);
                                bVar2 = null;
                                if (zContains) {
                                    i102 = 0;
                                    while (i101 < strSubstring.length()) {
                                        if (strSubstring.charAt(i101) == '>') {
                                            i102++;
                                        }
                                    }
                                    if (!z14) {
                                        strSubstring2 = null;
                                    }
                                    bVar2 = new b24.b(iD, i102, strSubstring2);
                                }
                            }
                        } else {
                            if (str6 != null) {
                                int i113 = 0;
                                if (string.length() < str6.length()) {
                                    zContains2 = false;
                                    break;
                                }
                                while (true) {
                                    zContains2 = true;
                                    if (i113 >= string.length()) {
                                        break;
                                    }
                                    if (string.charAt(i113) != str6.charAt(0)) {
                                        zContains2 = false;
                                        break;
                                    }
                                    i113++;
                                }
                            } else {
                                zContains2 = l25.b7.D.contains(string);
                            }
                            if (zContains2) {
                                l25.b7.B(bVar2, str, zArr, str5.length() + iD);
                                bVar2 = null;
                            }
                        }
                    } else {
                        if (bVar2 != null) {
                            l25.b7.B(bVar2, str, zArr, iD);
                        }
                        length = str5.length();
                        i39 = 0;
                        while (true) {
                            strSubstring = str5;
                            if (i39 >= length) {
                                break;
                                break;
                            }
                            cCharAt = str5.charAt(i39);
                            if (cCharAt == '>') {
                            }
                            i39++;
                        }
                        string2 = x.FJ(x.CH(str5, strSubstring.length())).toString();
                        length2 = string2.length();
                        i100 = 0;
                        while (true) {
                            strSubstring2 = string2;
                            if (i100 >= length2) {
                                break;
                                break;
                            }
                            if (string2.charAt(i100) == string2.charAt(0)) {
                                strSubstring2 = string2.substring(0, i100);
                                break;
                            }
                            i100++;
                        }
                        if (strSubstring2.length() < 3) {
                        }
                        if (z14) {
                            zContains = l25.b7.C.contains(string2);
                            bVar2 = null;
                            if (zContains) {
                                i102 = 0;
                                while (i101 < strSubstring.length()) {
                                    if (strSubstring.charAt(i101) == '>') {
                                        i102++;
                                    }
                                }
                                if (!z14) {
                                    strSubstring2 = null;
                                }
                                bVar2 = new b24.b(iD, i102, strSubstring2);
                            }
                        } else {
                            i102 = 0;
                            while (i101 < strSubstring.length()) {
                                if (strSubstring.charAt(i101) == '>') {
                                    i102++;
                                }
                            }
                            if (!z14) {
                                strSubstring2 = null;
                            }
                            bVar2 = new b24.b(iD, i102, strSubstring2);
                        }
                    }
                    iD = z7.d.D(1, iD, str5);
                }
                if (bVar2 != null) {
                    l25.b7.B(bVar2, str, zArr, str.length());
                }
                cj cjVar = cj.B;
                bm bmVar = new bm(zArr, (byte) 14);
                if (str.length() < 1000) {
                    arrayList = null;
                    break;
                }
                ch chVar = new ch(str, i103, bmVar);
                ArrayList arrayList3 = chVar.M;
                ArrayList arrayList4 = chVar.N;
                ArrayList arrayList5 = chVar.P;
                ArrayList arrayList6 = chVar.L;
                int i114 = chVar.F;
                cf cfVar = new cf(0, i114);
                ArrayList arrayList7 = new ArrayList();
                int i115 = 0;
                while (i115 < i114) {
                    int i116 = i115 + 1;
                    if (chVar.B(i115, 16)) {
                        while (i116 < i114 && chVar.B(i116, 56)) {
                            i116++;
                        }
                        if (i116 < i114 && !chVar.B(i116, 257)) {
                            arrayList5.add(new l25.cc(i116, i116));
                        }
                    } else {
                        boolean z20 = false;
                        boolean z21 = false;
                        boolean z22 = false;
                        if (chVar.B(i115, 257)) {
                            i116 = i115;
                            while (i116 < i114 && chVar.B(i116, 257)) {
                                if (!z22) {
                                    z22 = chVar.B(i116, 1);
                                }
                                if (chVar.B(i116, 2)) {
                                    if (z21) {
                                        z21 = true;
                                    } else {
                                        z21 = false;
                                        if (i116 > i115 && chVar.B(i116 - 1, 2)) {
                                            z21 = true;
                                        }
                                    }
                                    z20 = true;
                                }
                                i116++;
                            }
                            int iL = cj.L(chVar, i115);
                            boolean z23 = i115 > 0 && i116 < i114 && (z22 || (iL & 16) != 0);
                            if (z23 && z21) {
                                cfVar.C = i115;
                                arrayList6.add(cfVar);
                                cfVar = new cf(i116, i114);
                                arrayList7.add(new l25.cc(i115, i116));
                            } else if (z23) {
                                if (z20) {
                                    cfVar.D++;
                                }
                                arrayList4.add(new cd(i115, i116, z20, iL != 0));
                            }
                        }
                    }
                    i115 = i116;
                }
                arrayList6.add(cfVar);
                int size = arrayList7.size();
                int i117 = 0;
                int i118 = 0;
                while (i118 < size) {
                    Object obj = arrayList7.get(i118);
                    i118++;
                    int i119 = i117 + 1;
                    if (i117 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    l25.cc ccVar = (l25.cc) obj;
                    int i120 = ccVar.B;
                    int i121 = ccVar.C;
                    cf cfVar2 = (cf) arrayList6.get(i117);
                    cf cfVar3 = (cf) p52.b2.C4(arrayList6, i117 - 1);
                    if (chVar.B(cfVar2.C - 1, 64)) {
                        z11 = true;
                    } else {
                        if (cfVar3 != null && cj.K(chVar, cfVar3)) {
                            z10 = cj.K(chVar, cfVar2);
                        }
                        if (cfVar2.D == 1) {
                            int i122 = cfVar2.C;
                            if (i122 - cfVar2.B <= 120 && cj.L(chVar, i122) == 0 && !z10) {
                                z11 = true;
                            }
                        }
                        z11 = false;
                    }
                    if (cj.K(chVar, (cf) arrayList6.get(i117))) {
                        z12 = true;
                        if (!cj.K(chVar, (cf) arrayList6.get(i119))) {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                    arrayList3.add(new cb(i120, i121, z11, z12));
                    i117 = i119;
                }
                int i123 = chVar.F;
                if (i123 < 1000 || cj.B(cjVar, chVar, 0, i123)) {
                    arrayList = null;
                    break;
                }
                arrayList = new ArrayList();
                int i124 = 0;
                while (i124 < i114) {
                    int size2 = arrayList.size();
                    List list2 = cj.C;
                    cg cgVar = (cg) list2.get(Math.min(size2, p52.v.R(list2)));
                    short s = cgVar.C;
                    int i125 = chVar.C;
                    int iJ = t6.b8.J(s, i125, 1200, i124);
                    int iJ2 = t6.b8.J(cgVar.B, i125, 1200, i124);
                    int iJ3 = t6.b8.J(cgVar.D, i125, 1200, i124);
                    b05.cc ccVar2 = new b05.cc(iJ, iJ2, iJ3);
                    List listD = cj.D(arrayList3, iJ2, iJ3);
                    bp bpVar = new bp(cj.D(arrayList3, iJ, iJ2 - 1), (byte) 0);
                    ArrayList arrayListCZ = p52.b2.CZ(bpVar, listD);
                    Iterator it = listD.iterator();
                    while (true) {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                        cb cbVar = (cb) next;
                        if (!cbVar.D && !cbVar.F && cjVar.H(chVar, i124, cbVar)) {
                            break;
                        }
                    }
                    l25.cc ccVarJ = (cb) next;
                    if (ccVarJ == null) {
                        ccVarJ = null;
                        if (i114 <= iJ3) {
                            int[] iArr = chVar.J;
                            if (iArr[i114] > iArr[i124] && !cj.B(cjVar, chVar, i124, chVar.F)) {
                                ccVarJ = new l25.cc(i114, i114);
                            }
                        }
                        if (ccVarJ == null) {
                            Iterator it2 = bpVar.iterator();
                            while (true) {
                                p52.bm bmVar2 = (p52.bm) it2;
                                objPrevious = null;
                                if (!bmVar2.CG.hasPrevious()) {
                                    break;
                                }
                                objPrevious = bmVar2.CG.previous();
                                cb cbVar2 = (cb) objPrevious;
                                if (!cbVar2.D && !cbVar2.F && cjVar.H(chVar, i124, cbVar2)) {
                                    break;
                                }
                            }
                            ccVarJ = (cb) objPrevious;
                            if (ccVarJ == null) {
                                ArrayList arrayList8 = new ArrayList();
                                int size3 = arrayListCZ.size();
                                int i126 = 0;
                                while (i126 < size3) {
                                    Object obj2 = arrayListCZ.get(i126);
                                    i126++;
                                    cb cbVar3 = (cb) obj2;
                                    if (cbVar3.F && !cbVar3.D) {
                                        arrayList8.add(obj2);
                                    }
                                }
                                ccVarJ = cj.J(chVar, i124, iJ2, arrayList8);
                                if (ccVarJ == null) {
                                    ArrayList arrayList9 = new ArrayList();
                                    int size4 = arrayListCZ.size();
                                    int i127 = 0;
                                    while (i127 < size4) {
                                        Object obj3 = arrayListCZ.get(i127);
                                        i127++;
                                        cb cbVar4 = (cb) obj3;
                                        if (cbVar4.D && !cbVar4.F) {
                                            arrayList9.add(obj3);
                                        }
                                    }
                                    ccVarJ = cj.J(chVar, i124, iJ2, arrayList9);
                                    if (ccVarJ == null) {
                                        ArrayList arrayList10 = new ArrayList();
                                        int size5 = arrayListCZ.size();
                                        int i128 = 0;
                                        while (i128 < size5) {
                                            Object obj4 = arrayListCZ.get(i128);
                                            i128++;
                                            cb cbVar5 = (cb) obj4;
                                            if (cbVar5.D && cbVar5.F) {
                                                arrayList10.add(obj4);
                                            }
                                        }
                                        ccVarJ = cj.J(chVar, i124, iJ2, arrayList10);
                                        if (ccVarJ == null) {
                                            ArrayList arrayList11 = new ArrayList();
                                            int size6 = arrayList6.size();
                                            int i129 = iJ + 1;
                                            int i130 = 0;
                                            while (i130 < size6) {
                                                int i131 = (i130 + size6) >>> 1;
                                                if (((cf) arrayList6.get(i131)).C < i129) {
                                                    i130 = i131 + 1;
                                                } else {
                                                    size6 = i131;
                                                }
                                            }
                                            while (i130 < arrayList6.size() && ((cf) arrayList6.get(i130)).B < iJ3) {
                                                arrayList11.add(arrayList6.get(i130));
                                                i130++;
                                            }
                                            Iterator it3 = p52.b2.DD(arrayList11, new cs((Object) ccVar2, (byte) 26)).iterator();
                                            do {
                                                ccVarJ = null;
                                                if (!it3.hasNext()) {
                                                    break;
                                                }
                                                cf cfVar4 = (cf) it3.next();
                                                int iMax = Math.max(iJ, cfVar4.B + 1);
                                                int iMin = Math.min(iJ3, cfVar4.C - 1);
                                                List listD2 = cj.D(arrayList4, iMax, iMin);
                                                ArrayList arrayList12 = new ArrayList();
                                                for (Object obj5 : listD2) {
                                                    if (((cd) obj5).F) {
                                                        arrayList12.add(obj5);
                                                    }
                                                }
                                                ArrayList arrayListCZ2 = p52.b2.CZ(arrayList12, cj.D(arrayList5, iMax, iMin));
                                                ArrayList arrayList13 = new ArrayList();
                                                for (Object obj6 : listD2) {
                                                    if (((cd) obj6).D) {
                                                        arrayList13.add(obj6);
                                                    }
                                                }
                                                ccVarJ = cj.J(chVar, i124, iJ2, arrayList13);
                                                if (ccVarJ == null && (ccVarJ = cj.J(chVar, i124, iJ2, arrayListCZ2)) == null) {
                                                    Iterator itS = p.S(listD2);
                                                    do {
                                                        p52.bm bmVar3 = (p52.bm) itS;
                                                        objPrevious2 = null;
                                                        if (!bmVar3.CG.hasPrevious()) {
                                                            break;
                                                        }
                                                        objPrevious2 = bmVar3.CG.previous();
                                                    } while (!cjVar.H(chVar, i124, (cd) objPrevious2));
                                                    ccVarJ = (l25.cc) objPrevious2;
                                                }
                                            } while (ccVarJ == null);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (ccVarJ != null) {
                        int i132 = ccVarJ.B;
                        int i133 = ccVarJ.C;
                        if (i132 > i124 && chVar.R >= 0) {
                            boolean z24 = i133 >= i114;
                            String strSubstring3 = z24 ? str.substring(chVar.G[i124]) : chVar.C(i124, i132);
                            String strC = "";
                            if (!z24) {
                                strC = chVar.C(i132, i133);
                            }
                            arrayList.add(new c9(strSubstring3, strC));
                            i124 = i133;
                        }
                    }
                    arrayList = null;
                    break;
                }
                arrayList2 = 0;
                if (arrayList != null) {
                    arrayList2 = new ArrayList(arrayList);
                    int iR = p52.v.R(arrayList);
                    int i134 = 1;
                    if (1 <= iR) {
                        while (true) {
                            String str7 = ((c9) arrayList2.get(i134)).B;
                            int length3 = 0;
                            while (true) {
                                s sVarF = l25.b7.B.F(str7, length3);
                                if (sVarF == null) {
                                    break;
                                }
                                length3 += sVarF.getValue().length();
                            }
                            int i135 = i134 - 1;
                            c9 c9Var = (c9) arrayList2.get(i135);
                            arrayList2.set(i135, new c9(c9Var.B, e8.l.B8(c9Var.C, x.F8(str7, length3))));
                            c9 c9Var2 = (c9) arrayList2.get(i134);
                            String strCH = x.CH(str7, length3);
                            String str8 = c9Var2.C;
                            c9Var2.getClass();
                            arrayList2.set(i134, new c9(strCH, str8));
                            if (i134 == iR) {
                                break;
                            }
                            i134++;
                        }
                    }
                }
                if (arrayList2 == 0) {
                    arrayList2 = 0;
                    break;
                }
                List<c9> listBT = p52.b2.BT(arrayList2, 1);
                if (!listBT.isEmpty()) {
                    for (c9 c9Var3 : listBT) {
                        cj cjVar2 = cj.B;
                        String strSubstring4 = c9Var3.B;
                        int i136 = 0;
                        int i137 = 300;
                        while (i136 < strSubstring4.length()) {
                            if (Character.isHighSurrogate(strSubstring4.charAt(i136)) && (i24 = i136 + 1) < strSubstring4.length()) {
                                z13 = Character.isLowSurrogate(strSubstring4.charAt(i24));
                            }
                            int i138 = (z13 ? 2 : 1) + i136;
                            if (z13) {
                                strSubstring4.charAt(i136 + 1);
                            }
                            int i139 = i137 - 1;
                            if (i137 == 0) {
                                strSubstring4 = strSubstring4.substring(0, i136);
                                break;
                            }
                            i136 = i138;
                            i137 = i139;
                        }
                        if (cj.C(strSubstring4)) {
                            arrayList2 = 0;
                            break;
                        }
                    }
                }
            } else {
                arrayList2 = p52.v.S(new c9(str, ""));
            }
            if (arrayList2 == 0) {
                i104 = 3;
            }
            ckVar = new ck(i104, arrayList2);
        }
        List list3 = ckVar.C;
        if (gbVar.F) {
            z15 = this.Q.CF != null;
        }
        int i140 = ckVar.B;
        if (list3 == null) {
            dkVar.K1 = new cw(i140, 0, null);
            return null;
        }
        cw cwVar = new cw(i140, list3.size(), Boolean.valueOf(z15));
        cwVar.K0 = fg.B7(((c9) list3.get(0)).B);
        if (z15) {
            rf rfVar = this.Q;
            rw rwVar = new rw(this, cwVar);
            try {
                p69.g gVar = rfVar.CF;
                pVar = gVar != null ? (l09.dz) gVar.invoke(new rw((Object) rwVar, (byte) 6)) : null;
            } catch (Throwable th) {
                f5.C5(th, "A hook or a setting of the app's threw in a reading", 0, null, null, 124);
            }
            if (pVar == null) {
                pVar = new d94.p((byte) 1);
                rwVar.invoke(null);
            }
        } else {
            pVar = new d94.p((byte) 1);
        }
        l25.b1 b1Var = new l25.b1(pVar, new xs((byte) 22));
        dkVar.K1 = cwVar;
        dkVar.K4 = b1Var;
        dkVar.K5 = str2;
        return new s6(list3, gbVar, b1Var, cwVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        if (r3 == r10) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R(l25.dk r14, long r15, l23.l r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.h.R(l25.dk, long, l23.l):java.lang.Object");
    }

    public final Object S(dt dtVar) {
        q00.d dVar;
        Object lVar;
        p51.j.F(dtVar.CH);
        if (dtVar.CK) {
            dVar = dtVar.CG;
        } else {
            dVar = this.B5;
            dtVar.CG = dVar;
            dtVar.CK = true;
            Object objB = dVar.B(null, dtVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        try {
            l17.d dVar2 = this.B6;
            dVar.S(null);
            if (dVar2 == null) {
                return null;
            }
            try {
                lVar = new Integer(dVar2.B.getPlaybackHeadPosition());
            } catch (Throwable th) {
                lVar = new p51.l(th);
            }
            if (lVar instanceof p51.l) {
                lVar = null;
            }
            return (Integer) lVar;
        } catch (Throwable th2) {
            dVar.S(null);
            throw th2;
        }
    }

    public final cv T(s6 s6Var, dk dkVar, h43.bv bvVar, f15.dz dzVar, kj kjVar, rw rwVar) {
        d dVar = new d(bvVar, this, dkVar, rwVar, dkVar.CK.CG * 2, kjVar, dzVar);
        return new cv((List) s6Var.CF, (gb) s6Var.CG, (l25.b1) s6Var.CH, (cw) s6Var.CJ, dVar, this.P, new cx(this.F), C8, C9);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:182|61|161|62|167|63|157|64|65|66|(5:68|69|188|70|71)(3:169|110|111)) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:169|110|111) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:(2:171|75)|155|76|136) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:86|194|98|99) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:68|69|188|70|71) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:190|81|82|(2:180|84)|165|88|89|90) */
    /* JADX WARN: Code duplicated, block: B:145:0x02e4 A[Catch: all -> 0x02e7, TRY_LEAVE, TryCatch #4 {all -> 0x02e7, blocks: (B:143:0x02de, B:145:0x02e4), top: B:163:0x02de }] */
    /* JADX WARN: Code duplicated, block: B:169:0x024e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0190 A[PHI: r3 r5 r6 r7 r8 r10 r11 r12 r15 r24
      0x0190: PHI (r3v6 l25.dk) = (r3v7 l25.dk), (r3v11 l25.dk) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r5v6 p70.b5) = (r5v7 p70.b5), (r5v12 p70.b5) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r6v4 int) = (r6v5 int), (r6v8 int) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r7v4 int) = (r7v5 int), (r7v8 int) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r8v4 int) = (r8v5 int), (r8v8 int) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r10v4 int) = (r10v5 int), (r10v8 int) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r11v4 int) = (r11v5 int), (r11v8 int) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r12v4 p69.k) = (r12v5 p69.k), (r12v8 p69.k) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r15v7 int) = (r15v8 int), (r15v11 int) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r24v4 long) = (r24v5 long), (r24v8 long) binds: [B:57:0x018e, B:17:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0194  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b5 A[Catch: CancellationException -> 0x0247, Exception -> 0x024c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x024c, blocks: (B:64:0x01a4, B:68:0x01b5), top: B:157:0x01a4 }] */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0243, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0245, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x024a, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x024c, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0256, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0258, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x025a, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x028a, code lost:
    
        if (r9.B(null, r28) == r19) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00de, code lost:
    
        if (r4.B(null, r28) != r19) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01de, code lost:
    
        if (r9.B(null, r28) != r19) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01f0, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0238, code lost:
    
        r17 = e;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x028a -> B:120:0x028d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(l17.d r21, int r22, int r23, long r24, l25.dk r26, p69.k r27, l25.dv r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.h.V(l17.d, int, int, long, l25.dk, p69.k, l25.dv):java.lang.Object");
    }

    public final void W() {
        if (this.BJ) {
            return;
        }
        dg dgVar = new dg(this, (byte) 2);
        l18.b bVar = this.J;
        if (!bVar.G) {
            b08.b8 b8Var = new b08.b8(dgVar, (byte) 9);
            bVar.B.registerReceiver(b8Var, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            bVar.F = b8Var;
            bVar.G = true;
        }
        this.BJ = true;
    }

    public final Object X(l17.d dVar, g gVar) {
        Object objBX = b9.BX(cr.CG, new dw(dVar, this), gVar);
        return objBX == p59.b.CF ? objBX : p51.b2.B;
    }

    public final Comparable Z(dt dtVar) {
        q00.d dVar;
        Object lVar;
        Object obj = dtVar.CH;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (dtVar.CK) {
            dVar = dtVar.CG;
        } else {
            dVar = this.B5;
            dtVar.CG = dVar;
            dtVar.CK = true;
            if (dVar.B(null, dtVar) == bVar) {
                return bVar;
            }
        }
        try {
            dk dkVar = this.BC;
            p80.j jVar = null;
            if (dkVar != null) {
                l17.d dVar2 = this.B6;
                long jLongValue = 0;
                if (dVar2 != null) {
                    try {
                        lVar = new Long(dVar2.B.getPlaybackHeadPosition());
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    Throwable thB = p51.m.B(lVar);
                    if (thB != null && (thB instanceof Error)) {
                        throw thB;
                    }
                    if (lVar instanceof p51.l) {
                        lVar = null;
                    }
                    Long l = (Long) lVar;
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                }
                p80.h hVar = p80.j.CG;
                jVar = new p80.j(p80.l.X(((dkVar.K9 + Math.max(jLongValue, dkVar.CP)) * 1000) / ((long) dkVar.CK.CG), p80.m.MILLISECONDS));
            }
            dVar.S(null);
            return jVar;
        } catch (Throwable th2) {
            dVar.S(null);
            throw th2;
        }
    }
}
