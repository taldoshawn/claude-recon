package com.anthropic.claude.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import b6.s;
import com.anthropic.claude.code.remote.notification.CCRPermissionActionReceiver;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.ss;
import f04.ds;
import f07.bv;
import f36.p4;
import g16.p;
import g28.c;
import g42.bd;
import h02.bk;
import i13.cg;
import i34.r;
import i34.t;
import java.util.ArrayList;
import java.util.HashMap;
import p51.b2;
import p51.h;
import p51.j;
import p52.b7;
import p69.g;
import p70.b8;
import p70.q;
import p80.l;
import p80.m;
import p90.b0;
import p90.b9;
import p90.c7;
import z9.c0;
import z9.c6;

/* JADX INFO: loaded from: classes5.dex */
public final class NotificationAnswerActivity extends s implements p {
    public static final long CP;
    public static final long JX;
    public static final long JZ;
    public static final long K0;
    public static final long K1;
    public static final /* synthetic */ int K2 = 0;
    public boolean CL;
    public c7 CM;
    public final h CF = j.C(1, new h45.h(this, 13));
    public final h CG = j.C(1, new h45.h(this, 14));
    public final h CH = j.C(1, new h45.h(this, 15));
    public final h CJ = j.C(1, new h45.h(this, 16));
    public final z9.c7 CK = new z9.c7(b8.B(b.class), new t(this, 2), new t(this, 1), new t(this, 3));
    public final b0 CN = b9.C();

    public static final class b extends c6 {
        public final ArrayList C = new ArrayList();
    }

    static {
        p80.h hVar = p80.j.CG;
        m mVar = m.SECONDS;
        CP = l.W(1, mVar);
        m mVar2 = m.MILLISECONDS;
        JX = l.W(500, mVar2);
        JZ = l.W(3, mVar);
        K0 = l.W(1500, mVar2);
        K1 = l.W(100, mVar2);
    }

    public static /* synthetic */ void K(NotificationAnswerActivity notificationAnswerActivity, Intent intent, d59.m mVar) {
        boolean z = false;
        if (mVar == d59.m.CG && !N(intent)) {
            z = true;
        }
        notificationAnswerActivity.H(intent, mVar, z);
    }

    public static boolean N(Intent intent) {
        return c.D(intent, "com.anthropic.claude.notification.CAME_LOCKED", false);
    }

    public final void H(Intent intent, d59.m mVar, boolean z) {
        if (z) {
            try {
                int i = HubPermissionActionReceiver.CK;
                bk.BP(this, intent);
            } catch (Exception e) {
                SilentException silentException = new SilentException(ss.N("NotificationAnswerActivity: sending or refusing a notification answer threw (", i3.b.B4(e), ")"));
                ds.BW(silentException, e);
                SilentException.B(silentException, null, null, 7);
                return;
            }
        }
        g gVarV = V(intent);
        if (gVarV != null) {
            gVarV.invoke(mVar);
        }
    }

    public final void L(g gVar, g gVar2) {
        ArrayList arrayList = R().C;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((Boolean) gVar.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        R().C.clear();
        b7.BB(R().C, arrayList2);
        int size2 = arrayList3.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList3.get(i24);
            i24++;
            Intent intent = (Intent) obj2;
            K(this, intent, (d59.m) gVar2.invoke(intent));
        }
        P();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        if (r3 != r6) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(android.content.Intent r10, i34.s r11) {
        /*
            r9 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CJ
            r7 = 1
            if (r0 == 0) goto Ld
            if (r0 == r7) goto L81
            return r3
        Ld:
            p51.h r5 = r9.CF
            p59.b r6 = p59.b.CF
            r8 = 2
            if (r10 == 0) goto L89
            java.lang.String r0 = r10.getAction()
            java.lang.String r1 = "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"
            boolean r0 = p70.q.H(r0, r1)
            if (r0 != 0) goto L2d
            java.lang.String r0 = r10.getAction()
            java.lang.String r1 = "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE"
            boolean r0 = p70.q.H(r0, r1)
            r1 = 0
            if (r0 == 0) goto L2e
        L2d:
            r1 = r10
        L2e:
            r3 = 0
            if (r1 == 0) goto L36
            i34.b r3 = new i34.b
            r3.<init>(r1)
        L36:
            java.lang.String r0 = "com.anthropic.claude.intent.extra.CCR_APPROVE_CARD_TEXT"
            java.lang.String r4 = g28.c.K(r10, r0)
            if (r4 == 0) goto L86
            boolean r0 = f04.dp.CN(r9, r4)
            if (r0 != 0) goto L45
            r4 = 0
        L45:
            if (r4 == 0) goto L86
            java.lang.Object r0 = r5.getValue()
            d59.h r0 = (d59.h) r0
            r2 = 2132023259(0x7f1417db, float:1.968496E38)
            if (r3 == 0) goto L59
            boolean r1 = r3.CJ
            if (r1 != 0) goto L59
            r2 = 2132023287(0x7f1417f7, float:1.9685018E38)
        L59:
            java.lang.String r2 = g35.f.F(r9, r2)
            r5 = 2132023258(0x7f1417da, float:1.9684959E38)
            if (r3 == 0) goto L6c
            boolean r1 = r3.CJ
            r5 = 2132023245(0x7f1417cd, float:1.9684932E38)
            if (r1 != 0) goto L6c
            r5 = 2132017299(0x7f140093, float:1.9672872E38)
        L6c:
            java.lang.String r3 = g35.f.F(r9, r5)
            r11.CJ = r7
            r0.getClass()
            d59.g r5 = new d59.g
            r5.<init>(r0, r11, r8)
            r1 = r9
            java.lang.Enum r3 = r0.M(r1, r2, r3, r4, r5)
            if (r3 == r6) goto Lb3
        L81:
            d59.bg r3 = (d59.bg) r3
            if (r3 == 0) goto L86
            return r3
        L86:
            d59.bg r0 = d59.bg.CH
            return r0
        L89:
            java.lang.Object r3 = r5.getValue()
            d59.h r3 = (d59.h) r3
            r0 = 2132017298(0x7f140092, float:1.967287E38)
            java.lang.String r4 = g35.f.F(r9, r0)
            r0 = 2132017299(0x7f140093, float:1.9672872E38)
            java.lang.String r0 = g35.f.F(r9, r0)
            r11.CJ = r8
            boolean r1 = r3.F()
            if (r1 != 0) goto La8
            d59.bg r0 = d59.bg.CF
            goto Lb1
        La8:
            d59.g r1 = new d59.g
            r1.<init>(r3, r11, r7)
            java.lang.Enum r0 = r3.L(r9, r4, r0, r1)
        Lb1:
            if (r0 != r6) goto Lb4
        Lb3:
            return r6
        Lb4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.NotificationAnswerActivity.M(android.content.Intent, i34.s):java.lang.Object");
    }

    public final void P() {
        if (!R().C.isEmpty() || isFinishing()) {
            return;
        }
        finish();
    }

    public final g62.c Q() {
        return (g62.c) this.CH.getValue();
    }

    public final b R() {
        return (b) this.CK.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public final int S(Intent intent) {
        Intent intent2;
        Notification notificationD;
        if (!q.H(intent.getAction(), "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE")) {
            intent2 = q.H(intent.getAction(), "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE") ? intent : null;
        }
        i34.b bVar = intent2 != null ? new i34.b(intent2) : null;
        if (bVar == null) {
            int i = CCRPermissionActionReceiver.CK;
            long j = Q().F().CF;
            g42.h hVarBG = f07.l.BG(intent);
            if (hVarBG != null) {
                return j < hVarBG.C ? 1 : 2;
            }
            return 0;
        }
        HashMap map = g40.c.B;
        int i24 = bVar.CK;
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        Notification.Action[] actionArr = null;
        if (notificationManager != null && (notificationD = g40.c.D(notificationManager, i24)) != null) {
            actionArr = notificationD.actions;
        }
        return (actionArr == null || actionArr.length == 0) ? 2 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public final void T(Intent intent) {
        Intent intent2;
        Notification notificationZ;
        PendingIntent pendingIntent;
        Notification notificationD;
        PendingIntent pendingIntent2;
        if (!q.H(intent.getAction(), "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE")) {
            intent2 = q.H(intent.getAction(), "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE") ? intent : null;
        }
        i34.b bVar = intent2 != null ? new i34.b(intent2) : null;
        try {
            if (bVar != null) {
                HashMap map = g40.c.B;
                int i = bVar.CK;
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                if (notificationManager == null || (notificationD = g40.c.D(notificationManager, i)) == null || (pendingIntent2 = notificationD.contentIntent) == null) {
                    return;
                }
                bv.C4(pendingIntent2, this);
                return;
            }
            int i24 = CCRPermissionActionReceiver.CK;
            f24.c cVarBH = f07.l.BH(intent);
            String str = cVarBH.C;
            if (str != null) {
                Object obj = bd.B;
                int i39 = cVarBH.L;
                NotificationManager notificationManager2 = (NotificationManager) getSystemService(NotificationManager.class);
                if (notificationManager2 != null) {
                    synchronized (bd.B) {
                        notificationZ = bd.Z(notificationManager2, i39, str);
                    }
                    if (notificationZ == null || (pendingIntent = notificationZ.contentIntent) == null) {
                        return;
                    }
                    bv.C4(pendingIntent, this);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3.equals("com.anthropic.claude.action.HUB_PERMISSION_DENY_WITH_COMMENT") != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        return new i34.q(r5, r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r3.equals("com.anthropic.claude.action.CCR_PERMISSION_APPROVE") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r3.equals("com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        if (r3.equals("com.anthropic.claude.action.SESSION_QUESTION_REPLY") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.equals("com.anthropic.claude.action.SESSION_REPLY") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return new i34.q(r5, r6, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (r3.equals("com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT_AND_PROMPT_TAP") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        return new i34.q(r5, r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r3.equals("com.anthropic.claude.action.HUB_PERMISSION_APPROVE") == false) goto L31;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p69.g V(final android.content.Intent r6) {
        /*
            r5 = this;
            java.lang.String r3 = r6.getAction()
            r4 = 0
            if (r3 == 0) goto L5f
            int r0 = r3.hashCode()
            switch(r0) {
                case -1028129438: goto L50;
                case -898948054: goto L42;
                case 1062414289: goto L39;
                case 1515043533: goto L30;
                case 1807896545: goto L27;
                case 1892832458: goto L18;
                case 1963119134: goto Lf;
                default: goto Le;
            }
        Le:
            goto L5f
        Lf:
            java.lang.String r0 = "com.anthropic.claude.action.HUB_PERMISSION_APPROVE"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L20
            goto L5f
        L18:
            java.lang.String r0 = "com.anthropic.claude.action.HUB_PERMISSION_DENY_WITH_COMMENT"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L5f
        L20:
            i34.q r0 = new i34.q
            r1 = 2
            r0.<init>(r5)
            return r0
        L27:
            java.lang.String r0 = "com.anthropic.claude.action.CCR_PERMISSION_APPROVE"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L58
            goto L5f
        L30:
            java.lang.String r0 = "com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L58
            goto L5f
        L39:
            java.lang.String r0 = "com.anthropic.claude.action.SESSION_QUESTION_REPLY"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4a
            goto L5f
        L42:
            java.lang.String r0 = "com.anthropic.claude.action.SESSION_REPLY"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L5f
        L4a:
            i34.q r0 = new i34.q
            r0.<init>(r5)
            return r0
        L50:
            java.lang.String r0 = "com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT_AND_PROMPT_TAP"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            i34.q r0 = new i34.q
            r1 = 1
            r0.<init>(r5)
            return r0
        L5f:
            java.lang.String r0 = r6.getAction()
            java.lang.String r1 = "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"
            boolean r0 = p70.q.H(r0, r1)
            if (r0 != 0) goto L78
            java.lang.String r0 = r6.getAction()
            java.lang.String r1 = "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE"
            boolean r0 = p70.q.H(r0, r1)
            if (r0 != 0) goto L78
            r6 = 0
        L78:
            r0 = 0
            if (r6 == 0) goto L80
            i34.b r0 = new i34.b
            r0.<init>(r6)
        L80:
            if (r0 == 0) goto L8a
            h99.c r1 = new h99.c
            r2 = 20
            r1.<init>(r0, r5, r2)
            return r1
        L8a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.NotificationAnswerActivity.V(android.content.Intent):p69.g");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017c  */
    /* JADX WARN: Code duplicated, block: B:106:0x018a  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:126:0x0211  */
    /* JADX WARN: Code duplicated, block: B:132:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[LOOP:0: B:64:0x00d0->B:134:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[LOOP:1: B:72:0x00f5->B:137:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[LOOP:2: B:94:0x0157->B:142:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:? A[LOOP:3: B:87:0x0132->B:145:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[LOOP:4: B:116:0x01b7->B:148:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108 A[EDGE_INSN: B:77:0x0108->B:78:0x010b BREAK  A[LOOP:1: B:72:0x00f5->B:137:?]] */
    /* JADX WARN: Code duplicated, block: B:82:0x011f  */
    /* JADX WARN: Code duplicated, block: B:86:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0134  */
    /* JADX WARN: Code duplicated, block: B:93:0x0152  */
    /* JADX WARN: Code duplicated, block: B:95:0x0159  */
    /* JADX WARN: Code duplicated, block: B:97:0x016c  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006a, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(android.content.Intent r14) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.NotificationAnswerActivity.W(android.content.Intent):void");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        if (l58.b.BZ(r0, r1, r2, r3, r4, r13) == r6) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X(i34.s r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r13.CG
            p51.j.F(r0)
            byte r0 = r13.CJ
            z9.w r7 = z9.w.CF
            z9.w r1 = z9.w.CK
            p59.b r6 = p59.b.CF
            r5 = r13
            r8 = 0
            r9 = 2
            r10 = 1
            if (r0 == 0) goto L19
            if (r0 == r10) goto L53
            if (r0 == r9) goto L62
            goto L9e
        L19:
            z9.x r0 = r12.getLifecycle()
            p98.f r2 = p90.bm.B
            p91.d r2 = p96.q.B
            p91.d r3 = r2.CK
            p58.k r2 = r13.getContext()
            boolean r2 = r3.FD(r2)
            if (r2 != 0) goto L44
            z9.w r4 = r0.C()
            if (r4 == r7) goto L3e
            z9.w r4 = r0.C()
            int r4 = r4.compareTo(r1)
            if (r4 < 0) goto L44
            goto L53
        L3e:
            androidx.lifecycle.LifecycleDestroyedException r0 = new androidx.lifecycle.LifecycleDestroyedException
            r0.<init>(r8)
            throw r0
        L44:
            h45.h r4 = new h45.h
            r11 = 17
            r4.<init>(r11)
            r13.CJ = r10
            java.lang.Object r0 = l58.b.BZ(r0, r1, r2, r3, r4, r5)
            if (r0 == r6) goto L9d
        L53:
            i34.r r0 = new i34.r
            r0.<init>(r12, r9)
            r13.CJ = r9
            long r2 = com.anthropic.claude.notification.NotificationAnswerActivity.CP
            java.lang.Object r0 = p90.b9.C2(r2, r0, r13)
            if (r0 == r6) goto L9d
        L62:
            z9.x r0 = r12.getLifecycle()
            p98.f r2 = p90.bm.B
            p91.d r2 = p96.q.B
            p91.d r3 = r2.CK
            p58.k r2 = r13.getContext()
            boolean r2 = r3.FD(r2)
            if (r2 != 0) goto L8d
            z9.w r4 = r0.C()
            if (r4 == r7) goto L87
            z9.w r4 = r0.C()
            int r4 = r4.compareTo(r1)
            if (r4 < 0) goto L8d
            goto L9e
        L87:
            androidx.lifecycle.LifecycleDestroyedException r0 = new androidx.lifecycle.LifecycleDestroyedException
            r0.<init>(r8)
            throw r0
        L8d:
            h45.h r4 = new h45.h
            r7 = 18
            r4.<init>(r7)
            r7 = 3
            r13.CJ = r7
            java.lang.Object r0 = l58.b.BZ(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto L9e
        L9d:
            return r6
        L9e:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.NotificationAnswerActivity.X(i34.s):java.lang.Object");
    }

    @Override // b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!R().C.isEmpty()) {
            b9.BF(c0.G(this), null, 0, new com.anthropic.claude.notification.b(this), 3);
            return;
        }
        if (bundle == null) {
            Intent intent = getIntent();
            intent.getClass();
            W(intent);
        } else {
            Intent intent2 = getIntent();
            intent2.getClass();
            K(this, intent2, d59.m.CJ);
            b9.BF(c0.G(this), null, 0, new r(this, (byte) 1), 3);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (!isChangingConfigurations()) {
            L(new cg((byte) 26), new cg((byte) 25));
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        this.CN.C5(b2.B);
    }

    @Override // b6.s, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        W(intent);
    }

    @Override // android.app.Activity
    public final void onStop() {
        c7 c7Var;
        PowerManager powerManager;
        super.onStop();
        if (isChangingConfigurations()) {
            return;
        }
        boolean zC = g14.g.C(this);
        if (!this.CL) {
            L(new p4(zC, (Object) this, (byte) 24), new cg((byte) 25));
            return;
        }
        if ((zC || (powerManager = (PowerManager) getSystemService(PowerManager.class)) == null || !powerManager.isInteractive()) && (c7Var = this.CM) != null) {
            c7Var.J(null);
            this.CL = false;
            this.CM = null;
            L(new cg((byte) 26), new cg((byte) 25));
        }
    }
}
