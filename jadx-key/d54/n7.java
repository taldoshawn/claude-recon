package d54;

import c61.ch6;
import com.anthropic.claude.app.ClaudeAppOverlay;
import com.anthropic.claude.app.linkrouting.LinkReplaced;
import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.chat.navigation.ChatOpenedForTyping;
import com.anthropic.router.model.Destination;
import d98.c25;
import f16.d01;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import okhttp3.OkHttpClient;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ n7(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x043a  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        i45.g gVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CG;
        byte b44 = 0;
        byte b56 = 2;
        byte b78 = 13;
        switch (b) {
            case 0:
                return new b7.f((n9) obj2, (byte) 11);
            case 1:
                return Boolean.valueOf(p70.q.H((l04.bf) obj, (l04.bf) ((d38.gg) obj2).R));
            case 2:
                wc wcVar = (wc) obj2;
                wcVar.V.D((p90.c7) obj, wcVar.W, new g74.b1(wcVar.B1.D));
                return b2Var;
            case 3:
                bg3 bg3Var = (bg3) obj2;
                if (bg3Var != null) {
                    return bg3Var.D;
                }
                return null;
            case 4:
                ((nr) obj2).R = (m1.bh) obj;
                return b2Var;
            case 5:
                ((b24) obj2).H.invoke(((k58.db) obj).B(), new d51.c6((byte) 12));
                return b2Var;
            case 6:
                m4.dt dtVar = (m4.dt) obj2;
                if (h9.j.BQ((i9.j) obj, h11.bl.B) != null) {
                    return new o6.h((o6.k.F(dtVar.D()) - 24.0f) + 0.0f);
                }
                return null;
            case 7:
                b33 b33Var = (b33) obj2;
                i45.d dVar = b33Var.C.F;
                g20.b bVar = b33Var.B;
                int i = qk.B[((xv) obj).ordinal()];
                if (d55.w.C(bVar) && (gVar = dVar.C) != null) {
                    g21.p.C(dVar.B, gVar.B);
                }
                return b2Var;
            case 8:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((b59) obj2).F.setValue(bool);
                return b2Var;
            case 9:
                ((b96) obj2).invoke((bc4) obj, null);
                return b2Var;
            case 10:
                b72 b72Var = (b72) obj2;
                h9.cf cfVar = b72Var.H;
                cfVar.P(cfVar.N() + 1);
                return new b7.f(b72Var, b78);
            case 11:
                ((m1.bh[]) obj2)[0] = (m1.bh) obj;
                return b2Var;
            case 12:
                bm6 bm6Var = (bm6) obj2;
                g74.b1 b1Var = (g74.b1) obj;
                bm1 bm1VarC = bm6Var.C();
                if (bm1VarC != null) {
                    if (b1Var != null) {
                        int i24 = b1Var.B;
                        if (!bm6Var.B(bm1VarC, i24)) {
                            if (bm1VarC.F instanceof bm4) {
                                g74.b1 b1VarD = bm6Var.D(bm1VarC);
                                if (b1VarD != null || (b1VarD = bm1VarC.J) != null) {
                                    i24 = b1VarD.B;
                                }
                                if (!g74.b1.C(i24, b1Var)) {
                                    bm1VarC = null;
                                }
                            } else {
                                bm1VarC = null;
                            }
                        }
                    }
                    if (bm1VarC != null) {
                        bm1VarC.D.B1(new LinkReplaced());
                    }
                }
                return b2Var;
            case 13:
                return Boolean.valueOf(((bn9) obj2).B((String) obj, "WidgetTileBridge", true, false));
            case 14:
                d44.cp cpVar = (d44.cp) obj2;
                d44.bb bbVarP = cpVar.P((g74.b1) obj);
                if (bbVarP != null) {
                    cpVar.J(bbVarP, c70.rf.CANCELLED);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d55.d5 d5Var = (d55.d5) obj2;
                return d98.b50.B(d98.b55.T(d5Var.D, null, null, false, null, true, false, null, false, null, false, null, null, null, null, null, false, null, false, false, 2096847), null, null, null, false, null, false, false, false, false, false, ((Boolean) d5Var.H.invoke()).booleanValue(), false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, -65537, -1, 4095);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k58.bl blVar = (k58.bl) obj;
                blVar.G(p70.b8.B(ClaudeAppOverlay.CreateEnvironment.class), g51.p.B(ClaudeAppOverlay.CreateEnvironment.class), new k58.cf(k58.ck.CH, 1, false, false), new i9.d(60774615, new d55.dp((f23.f) obj2, b44), true));
                byte b88 = 8;
                k58.bl.H(blVar, "/code", "Code's composer, filled from `q` (or `prompt`) and `repo` (or one repository in `repositories`). With none of them, the page that New session on the Code list opens. A bare `claude://code` opens the session list, unless its `environment` is an `env_` id", null, "code_home", null, new d55.dq(b88), 20);
                k58.bl.H(blVar, "/code/new", "Code's composer, filled from `q` (or `prompt`), `mode`, `repo` (or one repository in `repositories`), `branch` and `model`. With none of them, the page that New session on the Code list opens", null, "code_new_session", null, new d55.dq(b44), 20);
                Map mapSingletonMap = Collections.singletonMap("sessionId", "session_01AbCdEf");
                mapSingletonMap.getClass();
                k58.bl.H(blVar, "/code/{sessionId}", "A Code session, opened over the Code list. When Cowork sessions open as chats, a screen that was open over a list stays under it, and the server may open its chat in its place. `cse_` ids are converted. A session link's key (`cshk_` and then anything but `/`, `?`, `#`, a backslash, whitespace or a control character) goes to the server, which says which session it opens. `routines` and `project` are not sessions. Anything else that isn't `session_` or `cse_` and then a letter, a digit, `_` or `-` is refused", mapSingletonMap, "code_session", null, new d55.dq((byte) 1), 16);
                byte b100 = 4;
                blVar.C(p70.b8.B(d55.fr.class), new d55.bz(blVar, b100));
                byte b101 = 5;
                blVar.C(p70.b8.B(d55.fk.class), new d55.bz(blVar, b101));
                k58.bl.H(blVar, "/code/search", "The session list, with the cursor in its search field. An account whose list has no search field gets the list alone", null, "code_session_search", null, new d55.dq((byte) 2), 20);
                byte b102 = 6;
                blVar.C(p70.b8.B(d55.fn.class), new d55.bz(blVar, b102));
                byte b103 = 7;
                blVar.C(p70.b8.B(d55.fs.class), new d55.bz(blVar, b103));
                for (String str : p52.v.T("routines", "scheduled")) {
                    String strN = ss.N("/code/", str, "/{triggerId}/{rest...}");
                    Map mapSingletonMap2 = Collections.singletonMap("triggerId", "trig_01AbCdEf");
                    mapSingletonMap2.getClass();
                    k58.bl.H(blVar, strN, "A routine, for a well-formed `trig_` id and any path under it", mapSingletonMap2, "code_routines", null, new d55.dq((byte) 3), 16);
                    k58.bl.H(blVar, ss.N("/code/", str, "/{rest...}"), "The routines list, for a tail that doesn't start with a routine's id", null, "code_routines", null, new d55.dq(b100), 20);
                }
                blVar.C(p70.b8.B(d55.l5.class), new d55.bz(blVar, b88));
                blVar.C(p70.b8.B(d55.fm.class), new d55.bz(blVar, (byte) 9));
                Map mapSingletonMap3 = Collections.singletonMap("key", "cshk_01AbCdEf");
                mapSingletonMap3.getClass();
                k58.bl.H(blVar, "/code/project/thread/{key}", "A shared project thread, whose read-only page only the web shows: the browser gets the link, for any account, and the app sends its key to no API. A segment that isn't a key falls to the Code home", mapSingletonMap3, "code_shared_thread", null, new d55.dq(b101), 16);
                blVar.C(p70.b8.B(d55.fv.class), new d55.bz(blVar, (byte) 10));
                Map mapSingletonMap4 = Collections.singletonMap("projectId", "chan_01AbCdEf");
                mapSingletonMap4.getClass();
                k58.bl.H(blVar, "/code/project/{projectId}/{rest...}", "A Code project, for a well-formed `chan_` id and any path under it, with a message permalink's thread and message", mapSingletonMap4, "code_project", null, new d55.dq(b102), 16);
                k58.bl.H(blVar, "/code/project/{rest...}", "The Code home, for a tail that doesn't start with a project's id", null, "code_project", null, new d55.dq(b103), 20);
                blVar.C(p70.b8.B(d55.fl.class), new d55.bz(blVar, (byte) 11));
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new b7.b4((b00.x) obj, (i44.p) obj2, b56);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                d55.l3 l3Var = (d55.l3) obj2;
                k58.db dbVar = (k58.db) obj;
                if (((l04.cp) ((gd) dbVar.G()).invoke()).V("routines") == null) {
                    g59.b1 b1Var2 = g59.b1.B;
                    g59.b1.K(g59.z.CG, "New in the Scheduled section was pressed, and the section is gone", new g59.b2[0], null, null, 56);
                } else {
                    String strX = d01.X(l3Var.C, l3Var.D);
                    Chat chatD = d55.kx.D((l04.cp) ((gd) dbVar.G()).invoke(), strX, l3Var.G);
                    if (chatD != null) {
                        dbVar.F().invoke();
                        ((d52.q) dbVar.C()).invoke(new l04.d6((Destination) chatD, "routines", (l04.bf) null, false, (l04.d0) new ChatOpenedForTyping.AsNewChat(), false, 0, false, false, 1004));
                    } else {
                        dbVar.F().invoke();
                        c68.m.H(l3Var.H, new c70.d(b78));
                        l3Var.J.B.C(b2Var);
                        ((d52.q) dbVar.C()).invoke(new l04.d6((Destination) new Chat(l3Var.F.B4(strX)), "routines", (l04.bf) null, false, (l04.d0) null, false, 0, false, false, 1020));
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((d38.g6) obj2).B.C5(b2Var);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                d89.cn.T((d6.g) obj2, (j9.g) obj);
                return b2Var;
            case 21:
                com.anthropic.claude.bardhub.mutations.d dVar2 = (com.anthropic.claude.bardhub.mutations.d) obj2;
                Throwable th = (Throwable) obj;
                dVar2.R.M(null);
                if (th != null && !(th instanceof CancellationException)) {
                    Iterator it = ((p78.b) p78.t.C0(new bf2(dVar2, (byte) 20))).iterator();
                    while (it.hasNext()) {
                        dVar2.C.invoke((ch6) it.next(), th);
                    }
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                Boolean bool2 = (Boolean) ((d9.c) obj2).K5.invoke((j9.g) obj);
                bool2.getClass();
                return bool2;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new d94.s((OkHttpClient) b2Var2.G(OkHttpClient.class, g16.b1.G), (String) b2Var2.G(String.class, g16.b1.N), (String) ((d47.cg) obj2).invoke(b2Var2), d94.bk.M);
            case 24:
                Integer num = (Integer) obj;
                num.intValue();
                return ((g35.b) ((g35.j) obj2)).D(R.string._0_resource_name_obfuscated_res_0x7f140ba5, num);
            case 25:
                k42.b4 b4Var = (k42.b4) obj;
                ((m2) obj2).B(b4Var.B(), b4Var.C());
                return b2Var;
            case 26:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                ((d98.bb2) obj2).T.setValue(bool3);
                return b2Var;
            case 27:
                d98.z zVar = (d98.z) obj2;
                zVar.F++;
                return new b7.f(zVar, (byte) 15);
            case 28:
                d98.bd1 bd1Var = (d98.bd1) obj2;
                f88.hq hqVar = (f88.hq) obj;
                bd1Var.BK.setValue(p52.bs.B5((Set) bd1Var.BK.getValue(), k32.fm.B(hqVar.C)));
                h9.cj cjVar = bd1Var.BJ;
                cjVar.setValue(p52.b2.D0((List) cjVar.getValue(), k32.fm.B(hqVar.C)));
                return b2Var;
            default:
                k3.bx bxVar = (k3.bx) obj;
                p69.b bVar2 = (p69.b) ((c25) obj2).B.getValue();
                float fBF = 1.0f - d98.cz.BF(bVar2 != null ? ((Number) bVar2.invoke()).floatValue() : 0.0f, 0.0f, 0.45f);
                if (fBF < 0.01f) {
                    fBF = 0.01f;
                }
                bxVar.D(fBF);
                bxVar.L(2);
                return b2Var;
        }
    }
}
