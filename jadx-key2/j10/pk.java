package j10;

import f33.bd4;
import j18.bc9;
import j18.bj9;
import j18.bk4;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class pk implements c8 {
    public final c9 B;
    public final i22.c5 C;
    public final q14.c D;
    public final g12.j F;
    public final h2 G;

    public pk(c9 c9Var, i22.c5 c5Var, q14.c cVar, g12.j jVar, h2 h2Var) {
        this.B = c9Var;
        this.C = c5Var;
        this.D = cVar;
        this.F = jVar;
        this.G = h2Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void D(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2124805491:
                    if (str.equals("thread_resolved")) {
                        i93.bm.BL(10);
                        return;
                    }
                    break;
                case -1310354186:
                    if (str.equals("channel_message_reactions")) {
                        i93.bm.BL(9);
                        return;
                    }
                    break;
                case -1260705128:
                    if (str.equals("session_activity")) {
                        i93.bm.BL(1);
                        return;
                    }
                    break;
                case -1031377198:
                    if (str.equals("thread_outputs_changed")) {
                        i93.bm.BL(16);
                        return;
                    }
                    break;
                case -862373148:
                    if (str.equals("thread_deleted")) {
                        i93.bm.BL(11);
                        return;
                    }
                    break;
                case 6245605:
                    if (str.equals("session_rate_limit")) {
                        i93.bm.BL(13);
                        return;
                    }
                    break;
                case 194910272:
                    if (str.equals("session_model")) {
                        i93.bm.BL(4);
                        return;
                    }
                    break;
                case 519278848:
                    if (str.equals("member_presence")) {
                        i93.bm.BL(14);
                        return;
                    }
                    break;
                case 1288953120:
                    if (str.equals("thread_session_bound")) {
                        i93.bm.BL(7);
                        return;
                    }
                    break;
                case 1666469029:
                    if (str.equals("channel_message_deleted")) {
                        i93.bm.BL(12);
                        return;
                    }
                    break;
                case 1996189891:
                    if (str.equals("session_partial_reply")) {
                        i93.bm.BL(2);
                        return;
                    }
                    break;
            }
        }
        i93.bm.BM(1, 1, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    public static void F(String str, StackOverflowError stackOverflowError) {
        String str2;
        g31.c cVar = g31.c.CG;
        c48.m mVar = g31.l.B;
        if (mVar != null && mVar.H(cVar)) {
            mVar.J(cVar, "ChannelStream", j7.b.V("dropping ", str, " frame: ", p70.b8.B(stackOverflowError.getClass()).D()));
        }
        c92.h hVar = c92.k.B;
        c92.j jVar = c92.j.CJ;
        if (str != null) {
            switch (str) {
                case "thread_resolved":
                    str2 = "ChannelThreadResolvedWire";
                    break;
                case "channel_message_reactions":
                    str2 = "ChannelMessageReactionsFrameWire";
                    break;
                case "session_activity":
                    str2 = "ChannelSessionActivityWire";
                    break;
                case "thread_outputs_changed":
                    str2 = "ChannelThreadOutputsChangedWire";
                    break;
                case "thread_deleted":
                    str2 = "ChannelThreadDeletedWire";
                    break;
                case "channel_message":
                    str2 = "ChannelMessageWire";
                    break;
                case "thread_starting":
                    str2 = "ChannelThreadStartingWire";
                    break;
                case "channel_message_updated":
                    str2 = "ChannelMessageWire";
                    break;
                case "session_rate_limit":
                    str2 = "ChannelSessionRateLimitWire";
                    break;
                case "session_model":
                    str2 = "ChannelSessionModelWire";
                    break;
                case "member_presence":
                    str2 = "ChannelMemberPresenceWire";
                    break;
                case "session_model_started":
                    str2 = "ChannelTurnSignWire";
                    break;
                case "session_recent_tools":
                    str2 = "ChannelSessionRecentToolsWire";
                    break;
                case "thread_session_bound":
                    str2 = "ChannelThreadSessionBoundWire";
                    break;
                case "session_requires_action":
                    str2 = "ChannelSessionRequiresActionWire";
                    break;
                case "voice_settled":
                    str2 = "ChannelVoiceSettledWire";
                    break;
                case "session_artifact_draft":
                    str2 = "ChannelArtifactDraftWire";
                    break;
                case "channel_message_deleted":
                    str2 = "ChannelMessageDeletedWire";
                    break;
                case "session_partial_reply":
                    str2 = "ChannelPartialReplyWire";
                    break;
                default:
                    str2 = "ChannelStreamEvent";
                    break;
            }
        } else {
            str2 = "ChannelStreamEvent";
        }
        c92.k.B(jVar, str2, "StackOverflowError");
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0258 A[Catch: StackOverflowError -> 0x0034, Exception -> 0x0037, TryCatch #2 {Exception -> 0x0037, StackOverflowError -> 0x0034, blocks: (B:4:0x0005, B:5:0x000b, B:7:0x0010, B:10:0x001a, B:12:0x002e, B:18:0x003a, B:20:0x003f, B:23:0x0049, B:25:0x005f, B:28:0x0069, B:39:0x0097, B:41:0x009d, B:34:0x0086, B:37:0x0092, B:43:0x00a2, B:46:0x00ac, B:48:0x00c0, B:50:0x00c6, B:52:0x00cc, B:55:0x00d6, B:57:0x00ea, B:59:0x00f0, B:61:0x00f5, B:64:0x00ff, B:66:0x0113, B:68:0x0119, B:70:0x011f, B:73:0x0129, B:75:0x013b, B:77:0x013f, B:79:0x0145, B:82:0x014f, B:84:0x0161, B:86:0x0165, B:88:0x016b, B:91:0x0175, B:96:0x018f, B:98:0x0195, B:100:0x019b, B:103:0x01a5, B:105:0x01bb, B:108:0x01c5, B:110:0x01d9, B:112:0x01df, B:114:0x01e3, B:117:0x01ec, B:124:0x0217, B:120:0x0209, B:122:0x020f, B:126:0x021d, B:128:0x0225, B:131:0x022e, B:136:0x0248, B:138:0x0250, B:141:0x0258, B:143:0x025e, B:145:0x0264), top: B:155:0x0005 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final cr B(String str, String str2) {
        bc9 bc9VarB7;
        g31.j jVar;
        c48.m mVar;
        if (str != null) {
            try {
                switch (str.hashCode()) {
                    case -2124805491:
                        if (str.equals("thread_resolved")) {
                            j18.kt ktVar = (j18.kt) this.D.B(g51.p.B(j18.kt.class), str2);
                            String str3 = ktVar.B;
                            if (str3.length() <= 0) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                return new cp(ktVar.C, str3);
                            }
                            i93.bm.BL(10);
                            return null;
                        }
                        break;
                    case -1310354186:
                        if (str.equals("channel_message_reactions")) {
                            j18.hf hfVar = (j18.hf) this.D.B(g51.p.B(j18.hf.class), str2);
                            ArrayList arrayListBJ = bk4.BJ(hfVar.C);
                            if (hfVar.B.length() != 0 && (!arrayListBJ.isEmpty() || hfVar.C.isEmpty())) {
                                return new ch(hfVar.B, arrayListBJ);
                            }
                            i93.bm.BL(9);
                            return null;
                        }
                        break;
                    case -1260705128:
                        if (str.equals("session_activity")) {
                            j18.k3 k3VarBB = bk4.BB((j18.k4) this.D.B(g51.p.B(j18.k4.class), str2));
                            if (k3VarBB != null) {
                                return new cj(k3VarBB);
                            }
                            i93.bm.BL(1);
                            return null;
                        }
                        break;
                    case -1031377198:
                        if (str.equals("thread_outputs_changed")) {
                            return new cn(((j18.ks) this.D.B(g51.p.B(j18.ks.class), str2)).B);
                        }
                        break;
                    case -862373148:
                        if (str.equals("thread_deleted")) {
                            String str4 = ((j18.kr) this.D.B(g51.p.B(j18.kr.class), str2)).B;
                            if (str4.length() <= 0) {
                                str4 = null;
                            }
                            if (str4 != null) {
                                return new cm(str4);
                            }
                            i93.bm.BL(11);
                            return null;
                        }
                        break;
                    case -578391861:
                        if (str.equals("channel_message")) {
                            q14.c cVar = this.D;
                            p51.h[] hVarArr = j18.hx.JX;
                            bj9 bj9VarBK = bk4.BK((j18.hx) cVar.B(j18.hz.C, str2), false);
                            if (bj9VarBK != null) {
                                return new cc(bj9VarBK);
                            }
                            i93.bm.BM(1, 1, 0);
                            return null;
                        }
                        break;
                    case -118424249:
                        if (str.equals("channel_message_updated")) {
                            q14.c cVar2 = this.D;
                            p51.h[] hVarArr2 = j18.hx.JX;
                            bj9 bj9VarBK2 = bk4.BK((j18.hx) cVar2.B(j18.hz.C, str2), false);
                            if (bj9VarBK2 != null) {
                                return new cf(bj9VarBK2);
                            }
                            i93.bm.BM(1, 1, 0);
                            return null;
                        }
                        break;
                    case 6245605:
                        if (str.equals("session_rate_limit")) {
                            j18.k9 k9VarBD = bk4.BD((j18.kb) this.D.B(g51.p.B(j18.kb.class), str2));
                            if (k9VarBD != null) {
                                return new cl(k9VarBD);
                            }
                            i93.bm.BL(13);
                            return null;
                        }
                        break;
                    case 194910272:
                        if (str.equals("session_model")) {
                            j18.k5 k5VarBC = bk4.BC((j18.k8) this.D.B(g51.p.B(j18.k8.class), str2));
                            if (k5VarBC != null) {
                                return new ck(k5VarBC);
                            }
                            i93.bm.BL(4);
                            return null;
                        }
                        break;
                    case 519278848:
                        if (str.equals("member_presence")) {
                            j18.h2 h2VarB8 = bk4.B8((j18.h3) this.D.B(g51.p.B(j18.h3.class), str2));
                            if (h2VarB8 != null) {
                                return new cb(h2VarB8);
                            }
                            i93.bm.BL(14);
                            return null;
                        }
                        break;
                    case 1288953120:
                        if (str.equals("thread_session_bound")) {
                            j18.l2 l2Var = (j18.l2) this.D.B(g51.p.B(j18.l2.class), str2);
                            p51.p pVar = bk4.B;
                            String str5 = l2Var.B;
                            if (str5.length() <= 0) {
                                str5 = null;
                            }
                            j18.l1 l1Var = (str5 == null || (bc9VarB7 = bk4.B7(l2Var.C)) == null) ? null : new j18.l1(str5, bc9VarB7);
                            if (l1Var != null) {
                                return new cq(l1Var);
                            }
                            i93.bm.BL(7);
                            return null;
                        }
                        break;
                    case 1666469029:
                        if (str.equals("channel_message_deleted")) {
                            return new cd(((j18.h7) this.D.B(g51.p.B(j18.h7.class), str2)).B);
                        }
                        break;
                    case 1996189891:
                        if (str.equals("session_partial_reply")) {
                            j18.j4 j4VarB9 = bk4.B9((j18.j5) this.D.B(g51.p.B(j18.j5.class), str2));
                            if (j4VarB9 != null) {
                                return new cg(j4VarB9);
                            }
                            i93.bm.BL(2);
                            return null;
                        }
                        break;
                }
                if (str != null) {
                    jVar = g31.j.CG;
                    mVar = g31.l.B;
                    if (mVar != null && mVar.H(jVar)) {
                        mVar.J(jVar, "ChannelStream", "ignoring an unknown channel stream event type");
                        return null;
                    }
                }
            } catch (Exception e) {
                g31.c cVar3 = g31.c.CG;
                c48.m mVar2 = g31.l.B;
                if (mVar2 != null && mVar2.H(cVar3)) {
                    mVar2.J(cVar3, "ChannelStream", j7.b.V("dropping ", str, " frame: ", c68.p.N(e)));
                }
                D(str);
            } catch (StackOverflowError e14) {
                F(str, e14);
                D(str);
            }
        } else if (str != null) {
            jVar = g31.j.CG;
            mVar = g31.l.B;
            if (mVar != null) {
                mVar.J(jVar, "ChannelStream", "ignoring an unknown channel stream event type");
                return null;
            }
        }
        return null;
    }

    public final c2 C(String str) {
        try {
            j18.kh khVarBG = bk4.BG((j18.kj) this.D.B(g51.p.B(j18.kj.class), str));
            c2 c2Var = khVarBG != null ? new c2(khVarBG) : null;
            if (c2Var != null) {
                return c2Var;
            }
            i93.bm.BL(6);
            return null;
        } catch (Exception e) {
            g31.c cVar = g31.c.CG;
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(cVar)) {
                mVar.J(cVar, "ChannelStream", "dropping session_requires_action frame: " + c68.p.N(e));
            }
            i93.bm.BL(6);
            return null;
        } catch (StackOverflowError e14) {
            F("session_requires_action", e14);
            i93.bm.BL(6);
            return null;
        }
    }

    public final p93.p G(String str, String str2, String str3, p69.b bVar, boolean z, bd4 bd4Var) {
        return p93.v.BB(new ph(i22.c5.B(this.C, c9.B(this.B, str, str2 != null ? "thread" : "timeline", str2, str3, z ? "tail" : null, false, false, false, 6368), new j01.bg(bVar, (byte) 2), 4), this, bd4Var, str2, str), this.F.C());
    }

    public final void H(String str, String str2) {
        String str3;
        p93.cl clVar = b3.B;
        k32.f2 f2Var = new k32.f2(str);
        try {
            str3 = ((j18.dt) this.D.B(g51.p.B(j18.dt.class), str2)).B;
            if (str3 == null) {
                i93.bm.BL(17);
                str3 = null;
            }
        } catch (Exception e) {
            g31.c cVar = g31.c.CG;
            c48.m mVar = g31.l.B;
            if (mVar != null && mVar.H(cVar)) {
                mVar.J(cVar, "ChannelStream", "dropping browser_windows_changed frame: " + c68.p.N(e));
            }
            i93.bm.BL(17);
            str3 = null;
        } catch (StackOverflowError e14) {
            F("browser_windows_changed", e14);
            i93.bm.BL(17);
            str3 = null;
        }
        if (str3 == null) {
            str3 = "";
        }
        clVar.C(new p51.k(f2Var, str3));
    }
}
