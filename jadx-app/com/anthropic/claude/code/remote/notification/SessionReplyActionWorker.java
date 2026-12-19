package com.anthropic.claude.code.remote.notification;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c08.z;
import c68.b1;
import d38.gv;
import d51.t;
import f16.p2;
import f24.x;
import g42.bd;
import g53.m;
import g59.b2;
import java.util.concurrent.CancellationException;
import p58.f;
import p69.l;
import p70.j;

/* JADX INFO: loaded from: classes4.dex */
public final class SessionReplyActionWorker extends CoroutineWorker {
    public final x CM;
    public final m CN;
    public final b1 CP;
    public final boolean JX;
    public final l JZ;

    public static final class DroppedEntryWorker extends CoroutineWorker {
        public final g59.m CM;
        public final Integer CN;

        public DroppedEntryWorker(Context context, WorkerParameters workerParameters, g59.m mVar, Integer num) {
            super(context, workerParameters);
            this.CM = mVar;
            this.CN = num;
        }

        @Override // androidx.work.CoroutineWorker
        public final Object H(f fVar) {
            try {
                Integer num = this.CN;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Object obj = bd.B;
                    bd.F(this.CF, iIntValue, null, 12);
                }
                g59.b1 b1Var = g59.b1.B;
                g59.b1.C("SessionReplyAction: dropped work entry", new b2[]{g04.b.BC("reason", this.CM)}, "Log");
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
            return z.C();
        }
    }

    public SessionReplyActionWorker(Context context, WorkerParameters workerParameters, x xVar, m mVar, b1 b1Var, boolean z, l lVar, int i, j jVar) {
        if ((i & 64) != 0) {
            lVar = new t(4, gv.B, null, "", "6a6ff751def0", 0, (byte) 9);
        }
        this(context, workerParameters, xVar, mVar, b1Var, z, lVar);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new p2(this, (b70.j) fVar, (byte) 8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
    
        if (r3 == r9) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(f16.p2 r11) {
        /*
            r10 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CH
            p59.b r9 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Lf
            if (r0 == r1) goto L20
            goto L51
        Lf:
            r11.CH = r1
            d98.n9 r0 = new d98.n9
            r1 = 18
            r0.<init>(r11, r1)
            android.content.Context r1 = r10.CF
            java.lang.Object r0 = f07.l.P(r1, r0)
            if (r0 == r9) goto L50
        L20:
            f24.b0 r0 = new f24.b0
            c6.k r4 = new c6.k
            r1 = 26
            r4.<init>(r10, r1)
            androidx.work.WorkerParameters r1 = r10.CG
            int r5 = r1.F
            f24.t r6 = new f24.t
            r1 = 0
            r6.<init>(r10, r1)
            p69.l r7 = r10.JZ
            boolean r8 = r10.JX
            f24.x r1 = r10.CM
            g53.m r2 = r10.CN
            c68.b1 r3 = r10.CP
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = 2
            r11.CH = r1
            f16.p2 r1 = new f16.p2
            r2 = 9
            r1.<init>(r0, r11, r2)
            java.lang.Enum r3 = r0.J(r1)
            if (r3 != r9) goto L51
        L50:
            return r9
        L51:
            f24.z r3 = (f24.z) r3
            int r0 = r3.ordinal()
            if (r0 == 0) goto L5f
            c08.w r0 = new c08.w
            r0.<init>()
            return r0
        L5f:
            c08.x r0 = c08.z.C()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.notification.SessionReplyActionWorker.L(f16.p2):java.lang.Object");
    }

    public SessionReplyActionWorker(Context context, WorkerParameters workerParameters, x xVar, m mVar, b1 b1Var, boolean z, l lVar) {
        super(context, workerParameters);
        this.CM = xVar;
        this.CN = mVar;
        this.CP = b1Var;
        this.JX = z;
        this.JZ = lVar;
    }
}
