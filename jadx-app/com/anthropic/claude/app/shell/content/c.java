package com.anthropic.claude.app.shell.content;

import com.anthropic.claude.chat.navigation.AllChatsList;
import d48.bw;
import d54.cp;
import d54.fk;
import d55.gr;
import d55.hh;
import d55.ld;
import g51.p;
import j77.c6;
import j77.w;
import java.util.Collections;
import java.util.Map;
import k32.fp;
import k58.bl;
import l04.z;
import p51.b2;
import p52.b9;
import p52.v;
import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ c(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        switch (this.CF) {
            case 0:
                bl blVar = (bl) obj;
                i9.d dVar = b.B;
                byte b = 1;
                if (dVar == null) {
                    dVar = new i9.d(-867954543, new bw(b), false);
                    b.B = dVar;
                }
                i9.d dVar2 = b.C;
                if (dVar2 == null) {
                    dVar2 = new i9.d(-302008025, new fk((byte) 11), false);
                    b.C = dVar2;
                }
                blVar.B(b8.B(CoworkScheduledTasks.class), p.B(CoworkScheduledTasks.class), dVar, null, dVar2);
                i9.d dVar3 = b.D;
                byte b44 = 2;
                if (dVar3 == null) {
                    dVar3 = new i9.d(-1385735864, new bw(b44), false);
                    b.D = dVar3;
                }
                i9.d dVar4 = b.F;
                if (dVar4 == null) {
                    dVar4 = new i9.d(1273073845, new fk((byte) 12), false);
                    b.F = dVar4;
                }
                blVar.B(b8.B(CoworkScheduledTaskRuns.class), p.B(CoworkScheduledTaskRuns.class), dVar3, null, dVar4);
                i9.d dVar5 = b.G;
                byte b56 = 3;
                if (dVar5 == null) {
                    dVar5 = new i9.d(-1746195575, new bw(b56), false);
                    b.G = dVar5;
                }
                i9.d dVar6 = b.H;
                if (dVar6 == null) {
                    dVar6 = new i9.d(-1962008130, new fk((byte) 14), false);
                    b.H = dVar6;
                }
                blVar.B(b8.B(CoworkScheduledTaskHistory.class), p.B(CoworkScheduledTaskHistory.class), dVar5, null, dVar6);
                i9.d dVar7 = b.J;
                if (dVar7 == null) {
                    dVar7 = new i9.d(1274387103, new fk((byte) 13), false);
                    b.J = dVar7;
                }
                blVar.B(b8.B(CoworkDetail.CoworkScheduledTask.class), p.B(CoworkDetail.CoworkScheduledTask.class), null, null, dVar7);
                i9.d dVar8 = b.K;
                if (dVar8 == null) {
                    dVar8 = new i9.d(1612039744, new fk((byte) 10), false);
                    b.K = dVar8;
                }
                blVar.B(b8.B(CoworkDetail.CoworkScheduledTaskHistory.class), p.B(CoworkDetail.CoworkScheduledTaskHistory.class), null, null, dVar8);
                bl.H(blVar, "/cowork", "The chat list", null, "cowork_home", null, new c(b), 20);
                blVar.C(b8.B(j.class), new c(b44));
                Map mapSingletonMap = Collections.singletonMap("sessionId", "cse_0123456789");
                mapSingletonMap.getClass();
                bl.H(blVar, "/cowork/{sessionId}/{rest...}", "A Cowork session, for a `cse_` or `session_` id and any path under it. An id with a character other than a letter, a digit, `_` or `-` is refused", mapSingletonMap, "cowork_session", null, new gr(b), 16);
                blVar.C(b8.B(hh.class), new gr(b44));
                Map mapSingletonMap2 = Collections.singletonMap("triggerId", "trig_01AbCdEf");
                mapSingletonMap2.getClass();
                bl.H(blVar, "/scheduled-task/{triggerId}/{rest...}", "A scheduled task's page, for a well-formed `trig_` id and any path under it. An account that can't reach the Scheduled pages gets the task's web page", mapSingletonMap2, "scheduled_task", null, new c(b56), 16);
                blVar.C(b8.B(k.class), new c((byte) 4));
                blVar.C(b8.B(ld.class), new gr(b56));
                return b2.B;
            case 1:
                String strB5 = c6.B5((z) obj);
                return new j(strB5 != null ? cp.J(strB5) : w.C1(cp.B, null, v.S("cowork"), b9.CF));
            case 2:
                return d.L(AllChatsList.INSTANCE, new CoworkListHint(((j) obj).B));
            case 3:
                String strB = fp.B(((z) obj).B42("triggerId"));
                if (strB != null) {
                    return new k(strB);
                }
                return null;
            default:
                String str = ((k) obj).B;
                return d.L(new CoworkDetail.CoworkScheduledTask(str, ""), new ScheduledTaskLinkHint(str));
        }
    }
}
