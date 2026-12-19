package l19;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class xk {
    public static final Map D = p52.bk.BC(new p51.k("message_sse", l09.bs.CF), new p51.k("background_message_sse", l09.bs.CG), new p51.k("message_complete", l09.bs.CH));
    public static final LinkedHashMap F;
    public static final Map G;
    public static final Set H;
    public final q14.w B;
    public final k57.b C;

    static {
        Map map = xt.P;
        List listT = p52.v.T("playback_start", "tool_approval_dismiss", "voice_audio_speed_changed");
        int iB7 = p52.bl.B7(p52.b3.B5(listT, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (Object obj : listT) {
            linkedHashMap.put(obj, new z7(new p51.k[0]));
        }
        F = p52.bk.BJ(map, linkedHashMap);
        G = p52.bk.BC(new p51.k("transcription_start", l09.bx.CH), new p51.k("transcript_empty", l09.bg.CH), new p51.k("playback_end", l09.bp.CH), new p51.k("playback_stop", l09.bq.CH), new p51.k("recording_started", new l09.b0()), new p51.k("clock_sync_pong", l09.br.CH));
        H = p52.t.D9(new String[]{"agent_status", "audio_capture_stopped", "call_beat_state", "debug_event", "history_record", "history_refused", "history_replaced", "media_answer", "model_select_result", "reconnect_requested", "server_duck", "server_unduck", "session_configured", "session_server_config", "speech_hint", "speech_stalled", "text_reply_end", "text_reply_start", "thinking_status", "tool_approval_granted", "tts_segment_end", "voice_compacting", "voice_language_status", "voice_listen_state_changed", "voice_model_changed", "voice_output_mode_changed"});
    }

    public xk(k57.b bVar, q14.w wVar) {
        this.B = wVar;
        this.C = bVar;
    }

    public static final l09.hb C(boolean z, q14.b4 b4Var, l09.ls lsVar) {
        q14.n nVar = b4Var != null ? (q14.n) b4Var.get("type") : null;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        return new l09.hb(z, b9Var != null ? q14.p.J(b9Var) : null, null, lsVar, 4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static l09.b6 D(String str) {
        switch (str.hashCode()) {
            case -1020592270:
                if (str.equals("user_input_end")) {
                    return new l09.b0();
                }
                break;
            case -494760417:
                if (str.equals("audio_capture_started")) {
                    return new l09.b0();
                }
                break;
            case 32254037:
                if (str.equals("tool_approval_dismiss")) {
                    return new l09.b0();
                }
                break;
            case 1768579175:
                if (str.equals("server_interrupt")) {
                    return new l09.b0();
                }
                break;
            case 2006091809:
                if (str.equals("session_server_initialized")) {
                    return new l09.b7(false, p52.b9.CF);
                }
                break;
        }
        return (l09.b6) G.get(str);
    }

    public static boolean F(q14.n nVar) {
        if (!(nVar instanceof q14.b9)) {
            return false;
        }
        q14.b9 b9Var = (q14.b9) nVar;
        if (b9Var.D()) {
            return false;
        }
        return xt.R.containsKey(b9Var.B()) || xt.S.containsKey(b9Var.B());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:102:0x012c A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #5 {all -> 0x00ef, blocks: (B:73:0x00e6, B:75:0x00eb, B:80:0x00f4, B:81:0x00f6, B:83:0x00fb, B:87:0x0102, B:88:0x0104, B:90:0x0109, B:93:0x010f, B:95:0x0113, B:98:0x011b, B:99:0x0126, B:102:0x012c), top: B:121:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[Catch: all -> 0x00ef, TryCatch #5 {all -> 0x00ef, blocks: (B:73:0x00e6, B:75:0x00eb, B:80:0x00f4, B:81:0x00f6, B:83:0x00fb, B:87:0x0102, B:88:0x0104, B:90:0x0109, B:93:0x010f, B:95:0x0113, B:98:0x011b, B:99:0x0126, B:102:0x012c), top: B:121:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4 A[Catch: all -> 0x00ef, TryCatch #5 {all -> 0x00ef, blocks: (B:73:0x00e6, B:75:0x00eb, B:80:0x00f4, B:81:0x00f6, B:83:0x00fb, B:87:0x0102, B:88:0x0104, B:90:0x0109, B:93:0x010f, B:95:0x0113, B:98:0x011b, B:99:0x0126, B:102:0x012c), top: B:121:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fb A[Catch: all -> 0x00ef, TryCatch #5 {all -> 0x00ef, blocks: (B:73:0x00e6, B:75:0x00eb, B:80:0x00f4, B:81:0x00f6, B:83:0x00fb, B:87:0x0102, B:88:0x0104, B:90:0x0109, B:93:0x010f, B:95:0x0113, B:98:0x011b, B:99:0x0126, B:102:0x012c), top: B:121:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102 A[Catch: all -> 0x00ef, TryCatch #5 {all -> 0x00ef, blocks: (B:73:0x00e6, B:75:0x00eb, B:80:0x00f4, B:81:0x00f6, B:83:0x00fb, B:87:0x0102, B:88:0x0104, B:90:0x0109, B:93:0x010f, B:95:0x0113, B:98:0x011b, B:99:0x0126, B:102:0x012c), top: B:121:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0109 A[Catch: all -> 0x00ef, TryCatch #5 {all -> 0x00ef, blocks: (B:73:0x00e6, B:75:0x00eb, B:80:0x00f4, B:81:0x00f6, B:83:0x00fb, B:87:0x0102, B:88:0x0104, B:90:0x0109, B:93:0x010f, B:95:0x0113, B:98:0x011b, B:99:0x0126, B:102:0x012c), top: B:121:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x010c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126 A[Catch: all -> 0x00ef, TryCatch #5 {all -> 0x00ef, blocks: (B:73:0x00e6, B:75:0x00eb, B:80:0x00f4, B:81:0x00f6, B:83:0x00fb, B:87:0x0102, B:88:0x0104, B:90:0x0109, B:93:0x010f, B:95:0x0113, B:98:0x011b, B:99:0x0126, B:102:0x012c), top: B:121:0x00e6 }] */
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
    public static final l09.bt G(String str, xk xkVar, l09.k6 k6Var, q14.b4 b4Var, l20.dj djVar, l09.ls lsVar) {
        Object lVar;
        Object lVar2;
        Throwable thB;
        Object btVar;
        Object lVar3;
        q14.n nVar;
        l09.fx fxVar;
        l09.hk hkVar;
        l09.hh hhVar;
        l09.hb hbVar;
        l09.ls lsVar2;
        try {
            lVar = b4Var != null ? xt.K(b4Var) : xt.G(djVar.B);
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        boolean z = lVar instanceof p51.l;
        Object obj = lVar;
        if (z) {
            obj = "";
        }
        String str2 = (String) obj;
        Map map = D;
        l09.bs bsVar = (l09.bs) map.get(str);
        l09.bs bsVar2 = (l09.bs) map.get(str);
        xkVar.getClass();
        l09.bt btVar2 = null;
        btVar2 = null;
        if (bsVar2 != null && bsVar2 != l09.bs.CH) {
            q14.n nVar2 = b4Var != null ? (q14.n) b4Var.get("event") : null;
            q14.b4 b4Var2 = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
            String strBK = b4Var2 != null ? bd6.BK(b4Var2, "type") : null;
            if (strBK == null) {
                strBK = "";
            }
            String strBK2 = b4Var2 != null ? bd6.BK(b4Var2, "data") : null;
            l09.ls lsVar3 = l09.ls.CG;
            try {
                if (strBK2 != null) {
                    try {
                        lVar3 = xkVar.B.D(strBK2);
                    } catch (Throwable th2) {
                        lVar3 = new p51.l(th2);
                    }
                    if (lVar3 instanceof p51.l) {
                        lVar3 = null;
                    }
                    nVar = (q14.n) lVar3;
                } else {
                    if (b4Var2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    nVar = (q14.n) b4Var2.get("data");
                }
                q14.b4 b4Var3 = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
                if (b4Var3 == null) {
                    try {
                        btVar2 = new l09.bt(2, strBK, lsVar3, strBK2 != null ? xt.G(strBK2) : null, bsVar2, null);
                    } catch (Throwable th3) {
                        th = th3;
                        lVar2 = new p51.l(th);
                        thB = p51.m.B(lVar2);
                        btVar = lVar2;
                        if (thB != null) {
                            btVar = new l09.bt(2, strBK, lsVar3, "", bsVar2, null);
                        }
                        btVar2 = (l09.bt) btVar;
                    }
                } else {
                    Object objD = (q14.n) b4Var3.get("type");
                    if (objD == null) {
                        objD = q14.p.D(strBK);
                    }
                    l09.b6 b6VarH = xkVar.H(new q14.b4(p52.bk.BC(new p51.k("type", objD), new p51.k("data", b4Var3))), djVar, bsVar2, k6Var);
                    if (b6VarH == null) {
                        try {
                            b6VarH = new l09.bt(2, strBK, lsVar3, xt.K(b4Var3), bsVar2, null);
                            try {
                                l09.c3 c3Var = b6VarH instanceof l09.c3 ? (l09.c3) b6VarH : null;
                                fxVar = c3Var != null ? c3Var.CF : null;
                                if (fxVar instanceof l09.hk) {
                                    hkVar = (l09.hk) fxVar;
                                } else {
                                    hkVar = null;
                                }
                                hhVar = hkVar != null ? hkVar.D : null;
                                if (hhVar instanceof l09.hb) {
                                    hbVar = (l09.hb) hhVar;
                                } else {
                                    hbVar = null;
                                }
                                if (hbVar == null && (lsVar2 = hbVar.F) != null) {
                                    String str3 = hbVar.C;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    lVar2 = new l09.bt(2, str3, lsVar2, xt.K(b4Var3), bsVar2, null);
                                } else if (b6VarH instanceof l09.bt) {
                                    lVar2 = (l09.bt) b6VarH;
                                } else {
                                    lVar2 = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                lVar2 = new p51.l(th);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } else {
                        if (b6VarH instanceof l09.c3) {
                        }
                        if (c3Var != null) {
                        }
                        if (fxVar instanceof l09.hk) {
                            hkVar = (l09.hk) fxVar;
                        } else {
                            hkVar = null;
                        }
                        if (hkVar != null) {
                        }
                        if (hhVar instanceof l09.hb) {
                            hbVar = (l09.hb) hhVar;
                        } else {
                            hbVar = null;
                        }
                        if (hbVar == null) {
                            if (b6VarH instanceof l09.bt) {
                                lVar2 = null;
                            } else {
                                lVar2 = (l09.bt) b6VarH;
                            }
                        } else if (b6VarH instanceof l09.bt) {
                            lVar2 = null;
                        } else {
                            lVar2 = (l09.bt) b6VarH;
                        }
                    }
                    thB = p51.m.B(lVar2);
                    btVar = lVar2;
                    if (thB != null) {
                        btVar = new l09.bt(2, strBK, lsVar3, "", bsVar2, null);
                    }
                    btVar2 = (l09.bt) btVar;
                }
            } catch (Throwable th6) {
                th = th6;
            }
            lVar2 = new p51.l(th);
            thB = p51.m.B(lVar2);
            btVar = lVar2;
            if (thB != null) {
                btVar = new l09.bt(2, strBK, lsVar3, "", bsVar2, null);
            }
            btVar2 = (l09.bt) btVar;
        }
        return new l09.bt(1, str, lsVar, str2, bsVar, btVar2);
    }

    public static final l09.bt J(String str, String str2, q14.b4 b4Var, l09.bs bsVar, l09.k6 k6Var, l09.ls lsVar) {
        int i = str == null ? 2 : 3;
        if (str != null) {
            str2 = str;
        }
        return new l09.bt(i, str2, lsVar, b4Var != null ? xt.K(b4Var) : null, bsVar, null);
    }

    public final l09.hh B(q14.n nVar, bb4 bb4Var, boolean z) {
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        String strBK = b4Var != null ? bd6.BK(b4Var, "type") : null;
        l09.ls lsVar = l09.ls.CG;
        if (b4Var == null || !xt.N.B(b4Var)) {
            return C(z, b4Var, lsVar);
        }
        z7 z7Var = (z7) xt.S.get(strBK);
        if (z7Var == null) {
            g51.c cVarB5 = k57.b.B5(strBK);
            if (cVarB5 != null) {
                return new l09.hb(z, strBK, cVarB5, null, 8);
            }
            q14.n nVar2 = (q14.n) b4Var.get("type");
            if (nVar2 == null || ((nVar2 instanceof q14.b9) && !F(nVar2))) {
                lsVar = l09.ls.CF;
            }
            return C(z, b4Var, lsVar);
        }
        if (!z7Var.B(b4Var) || (p70.q.H(strBK, "tool_use") && !b4Var.containsKey("input"))) {
            return C(z, b4Var, lsVar);
        }
        if (p70.q.H(strBK, "flag")) {
            return xt.F(b4Var) != null ? new l09.h9() : C(z, b4Var, lsVar);
        }
        q14.w wVar = this.B;
        k57.b bVar = this.C;
        r1 r1Var = new r1(bVar, wVar);
        if (bb4Var == null) {
            bb4Var = w1.C(b4Var);
        }
        return bd6.J(r1Var.D(bb4Var), z, bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x017d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0337  */
    /* JADX WARN: Code duplicated, block: B:211:0x0341  */
    /* JADX WARN: Code duplicated, block: B:213:0x0346  */
    /* JADX WARN: Code duplicated, block: B:216:0x034b  */
    /* JADX WARN: Instruction removed from duplicated block: B:211:0x0341, please report this as an issue */
    public final l09.b6 H(q14.b4 b4Var, l20.dj djVar, l09.bs bsVar, l09.k6 k6Var) {
        q14.b4 b4Var2;
        bc4 bc4VarB38;
        String strBK = bd6.BK(b4Var, "type");
        if (strBK != null) {
            Object obj = b4Var.get("data");
            q14.n nVar = (q14.n) obj;
            if (nVar == null || (nVar instanceof q14.b1)) {
                obj = null;
            }
            q14.n nVar2 = (q14.n) obj;
            if (nVar2 != null) {
                b4Var2 = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
                if (b4Var2 != null) {
                }
            } else {
                b4Var2 = null;
            }
            q14.n nVar3 = b4Var2 != null ? (q14.n) b4Var2.get("type") : null;
            boolean z = nVar3 instanceof q14.b9;
            if (!z || nVar3.equals(q14.p.D(strBK))) {
                q14.n nVar4 = b4Var2 != null ? (q14.n) b4Var2.get("delta") : null;
                q14.b4 b4Var3 = nVar4 instanceof q14.b4 ? (q14.b4) nVar4 : null;
                String strBK2 = b4Var3 != null ? bd6.BK(b4Var3, "type") : null;
                if (strBK2 == null) {
                    strBK2 = "";
                }
                if (!strBK.equals("content_block_delta") || !z) {
                    strBK2 = null;
                }
                q14.n nVar5 = b4Var2 != null ? (q14.n) b4Var2.get("content_block") : null;
                ArrayList arrayList = (ArrayList) p52.t.C0(new q14.b4[]{b4Var3, nVar5 instanceof q14.b4 ? (q14.b4) nVar5 : null});
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (F((q14.n) ((q14.b4) obj2).get("type"))) {
                        }
                    }
                }
                boolean zEquals = strBK.equals("ping");
                l09.bs bsVar2 = l09.bs.CG;
                if (zEquals) {
                    return new l09.c3(new l09.hl(), bsVar == bsVar2);
                }
                if (strBK.equals("error")) {
                    return new l09.c3(l09.hl.D, bsVar == bsVar2);
                }
                l09.ls lsVar = l09.ls.CF;
                l09.ls lsVar2 = l09.ls.CG;
                if (b4Var2 == null) {
                    if (!xt.Q.containsKey(strBK)) {
                        lsVar2 = lsVar;
                    }
                    return J(strBK2, strBK, b4Var2, bsVar, k6Var, lsVar2);
                }
                if (nVar3 != null && !(nVar3 instanceof q14.b9)) {
                    return J(strBK2, strBK, b4Var2, bsVar, k6Var, lsVar2);
                }
                z7 z7Var = (z7) xt.Q.get(strBK);
                if (z7Var != null) {
                    if (nVar3 == null) {
                        z7Var = null;
                    }
                    if (z7Var != null) {
                        if (!z7Var.B(b4Var2)) {
                            return J(strBK2, strBK, b4Var2, bsVar, k6Var, lsVar2);
                        }
                        bd6.B3(b4Var2, "index");
                        l09.fx hlVar = null;
                        hlVar = null;
                        hlVar = null;
                        hlVar = null;
                        hlVar = null;
                        hlVar = null;
                        switch (strBK) {
                            case "message_stop":
                                hlVar = l09.hl.F;
                            case "message_delta":
                                if (b4Var3 == null || xt.L.B(b4Var3)) {
                                    if (b4Var3 != null) {
                                        bd6.BK(b4Var3, "stop_reason");
                                    }
                                    hlVar = new l09.hl();
                                }
                            case "message_limit":
                                Object objB9 = p52.bk.B9(b4Var2, strBK);
                                objB9.getClass();
                                q14.b4 b4Var4 = (q14.b4) objB9;
                                boolean zH = p70.q.H(bd6.BK(b4Var4, "type"), "exceeded_limit");
                                Object obj3 = b4Var4.get("notice");
                                q14.b4 b4Var5 = obj3 instanceof q14.b4 ? (q14.b4) obj3 : null;
                                if (b4Var5 == null || !zH) {
                                    b4Var5 = null;
                                }
                                hlVar = new l09.hm(b4Var5 != null ? bd6.BK(b4Var5, "title") : null, b4Var5 != null ? bd6.BK(b4Var5, "text") : null);
                            case "message_start":
                                Object objB10 = p52.bk.B9(b4Var2, "message");
                                objB10.getClass();
                                q14.b4 b4Var6 = (q14.b4) objB10;
                                if (!xt.K.B(b4Var6)) {
                                    b4Var6 = null;
                                }
                                if (b4Var6 != null) {
                                    String strBK3 = bd6.BK(b4Var6, "uuid");
                                    String strBK4 = bd6.BK(b4Var6, "parent_uuid");
                                    bd6.BK(b4Var6, "model");
                                    hlVar = new l09.hn(strBK3, strBK4);
                                }
                            case "content_block_stop":
                                hlVar = new l09.hl();
                            case "content_block_delta":
                                Map map = xt.R;
                                if (!map.containsKey(strBK2)) {
                                    q14.n nVar6 = b4Var3 != null ? (q14.n) b4Var3.get("type") : null;
                                    if (nVar6 == null || ((nVar6 instanceof q14.b9) && !F(nVar6))) {
                                        lsVar2 = lsVar;
                                    }
                                    return J(strBK2, strBK, b4Var2, bsVar, k6Var, lsVar2);
                                }
                                if (b4Var3 != null) {
                                    if (strBK2 == null) {
                                        p99.d.Q("Required value was null.");
                                        return null;
                                    }
                                    if (((z7) p52.bk.B9(map, strBK2)).B(b4Var3)) {
                                        if (strBK2.equals("text_delta")) {
                                            xt.D(b4Var3, "text");
                                            hlVar = new l09.hl();
                                        } else if (strBK2.equals("input_json_delta")) {
                                            xt.D(b4Var3, "partial_json");
                                            hlVar = new l09.hl();
                                        } else if (strBK2.equals("tool_use_block_update_delta")) {
                                            new b08.b2(b4Var3).D(false, null);
                                            xt.L(b4Var3, "hidden_in_chat");
                                            hlVar = new l09.hl();
                                        } else if (strBK2.equals("citation_start_delta")) {
                                            Object objB11 = p52.bk.B9(b4Var3, "citation");
                                            objB11.getClass();
                                            q14.b4 b4Var7 = (q14.b4) objB11;
                                            bd6.BK(b4Var7, "title");
                                            Object objC3 = p52.b2.C3(xt.C(b4Var7, "sources"));
                                            q14.b4 b4Var8 = !(objC3 instanceof q14.b4) ? null : (q14.b4) objC3;
                                            if (b4Var8 == null || bd6.BK(b4Var8, "url") == null) {
                                                bd6.BK(b4Var7, "url");
                                            }
                                            bd6.B3(b4Var7, "start_index");
                                            bd6.B3(b4Var7, "end_index");
                                            hlVar = new l09.hl();
                                        } else if (!strBK2.equals("flag_delta") || xt.F(b4Var3) != null) {
                                            hlVar = new l09.hl();
                                        }
                                    }
                                }
                            case "content_block_start":
                                q14.n nVar7 = (q14.n) p52.bk.B9(b4Var2, "content_block");
                                q14.w wVar = this.B;
                                Object objD = djVar.D(wVar);
                                if (objD instanceof p51.l) {
                                    objD = null;
                                }
                                l20.d0 d0Var = (l20.d0) objD;
                                if (d0Var == null) {
                                    bc4VarB38 = null;
                                } else if (d0Var instanceof l20.bq) {
                                    bc4VarB38 = ((l20.bq) d0Var).B.B38(wVar);
                                } else if (d0Var instanceof l20.b9) {
                                    bc4VarB38 = ((l20.b9) d0Var).C.B38(wVar);
                                } else {
                                    bc4VarB38 = null;
                                }
                                bb6 bb6Var = bc4VarB38 instanceof bb6 ? (bb6) bc4VarB38 : null;
                                l09.hh hhVarB = B(nVar7, bb6Var != null ? bb6Var.D : null, true);
                                if ((hhVarB instanceof l09.hb) && ((l09.hb) hhVarB).F == lsVar2) {
                                    hhVarB = null;
                                }
                                if (hhVarB != null) {
                                    hlVar = new l09.hk(hhVarB);
                                }
                            case "content_block_retract":
                                bd6.B3(b4Var2, "from_index");
                                hlVar = new l09.hl();
                            default:
                                hlVar = new l09.hl();
                        }
                    }
                }
                return J(strBK2, strBK, b4Var2, bsVar, k6Var, lsVar);
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final l09.b6 K(String str, q14.b4 b4Var, l20.dj djVar, l09.k6 k6Var) {
        Boolean bool;
        Boolean bool2;
        Object obj = b4Var.get("data");
        q14.b4 b4Var2 = obj instanceof q14.b4 ? (q14.b4) obj : null;
        switch (str.hashCode()) {
            case -1875709892:
                if (!str.equals("background_message_sse")) {
                    return null;
                }
                break;
            case -1020592270:
                if (!str.equals("user_input_end")) {
                    return null;
                }
                q14.w wVar = xt.B;
                Object obj2 = b4Var.get("speech_end_offset_ms");
                q14.b9 b9Var = obj2 instanceof q14.b9 ? (q14.b9) obj2 : null;
                if (b9Var != null && bd6.M(b9Var)) {
                    q14.p.R(b9Var);
                }
                p70.q.H(bd6.BK(b4Var, "cause"), "typed");
                return new l09.b0();
            case -872771123:
                if (!str.equals("message_sse")) {
                    return null;
                }
                break;
            case -737477162:
                if (!str.equals("tts_word")) {
                    return null;
                }
                String strD = xt.D(b4Var, "text");
                Object obj3 = b4Var.get("pts_ms");
                q14.b9 b9Var2 = obj3 instanceof q14.b9 ? (q14.b9) obj3 : null;
                if (b9Var2 != null && bd6.M(b9Var2)) {
                    q14.p.R(b9Var2);
                }
                return new l09.bz(strD);
            case -575706027:
                if (str.equals("voice_audio_session_changed")) {
                    return new l09.bc_(xt.D(b4Var, "new_language"), bd6.BK(b4Var, "new_voice"), p70.q.H(bd6.BK(b4Var, "scope"), "session"));
                }
                return null;
            case -494760417:
                if (!str.equals("audio_capture_started")) {
                    return null;
                }
                xt.D(b4Var, "voice_session_uuid");
                return new l09.b0();
            case -289377579:
                if (str.equals("language_mismatch")) {
                    return new l09.bd(xt.D(b4Var, "language"));
                }
                return null;
            case 32254037:
                if (!str.equals("tool_approval_dismiss")) {
                    return null;
                }
                bd6.BK(b4Var, "tool_use_id");
                return new l09.b0();
            case 96784904:
                if (!str.equals("error")) {
                    return null;
                }
                if (b4Var2 == null) {
                    Object obj4 = b4Var.get("error");
                    q14.b4 b4Var3 = obj4 instanceof q14.b4 ? (q14.b4) obj4 : null;
                    if (b4Var3 == null) {
                        return null;
                    }
                    Object obj5 = b4Var3.get("details");
                    q14.b4 b4Var4 = obj5 instanceof q14.b4 ? (q14.b4) obj5 : null;
                    return new l09.bw(true, b4Var4 != null ? bd6.BK(b4Var4, "error_code") : null);
                }
                if (!xt.J.B(b4Var2)) {
                    b4Var2 = null;
                }
                if (b4Var2 == null || (bool = (Boolean) p52.bk.BC(new p51.k("error_fatal", Boolean.TRUE), new p51.k("error_temporary", Boolean.FALSE)).get(bd6.BK(b4Var2, "type"))) == null) {
                    return null;
                }
                boolean zBooleanValue = bool.booleanValue();
                String strBK = bd6.BK(b4Var2, "error_code");
                bd6.BK(b4Var2, "client_message_id");
                return new l09.bw(zBooleanValue, strBK);
            case 790723185:
                if (!str.equals("message_complete") || b4Var2 == null) {
                    return null;
                }
                if (!xt.H.B(b4Var2)) {
                    b4Var2 = null;
                }
                if (b4Var2 == null || (bool2 = (Boolean) p52.bk.BC(new p51.k("assistant", Boolean.TRUE), new p51.k("human", Boolean.FALSE)).get(bd6.BK(b4Var2, "sender"))) == null) {
                    return null;
                }
                boolean zBooleanValue2 = bool2.booleanValue();
                Object objD = djVar.D(this.B);
                if (objD instanceof p51.l) {
                    objD = null;
                }
                l20.bm bmVar = objD instanceof l20.bm ? (l20.bm) objD : null;
                l20.bp bpVar = bmVar != null ? bmVar.B : null;
                List<q14.n> listC = xt.C(b4Var2, "files");
                ArrayList arrayList = new ArrayList();
                for (q14.n nVar : listC) {
                    q14.b4 b4Var5 = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
                    String strBK2 = b4Var5 != null ? bd6.BK(b4Var5, "file_uuid") : null;
                    if (strBK2 != null) {
                        arrayList.add(strBK2);
                    }
                }
                String strBK3 = bd6.BK(b4Var2, "message_uuid");
                b47 b47Var = new b47(xt.C(b4Var2, "content"), new k60.d(this, bpVar, (byte) 18));
                String strBK4 = bd6.BK(b4Var2, "parent_message_uuid");
                String strBK5 = bd6.BK(b4Var2, "language");
                String strBK6 = bd6.BK(b4Var2, "answers_language");
                xt.J(b4Var2, "consumed_attachment_ids");
                return new l09.c9(zBooleanValue2, strBK3, b47Var, strBK4, strBK5, strBK6);
            case 1034804869:
                if (str.equals("input_passed")) {
                    return new l09.b8(xt.D(b4Var, "message_uuid"), xt.L(b4Var, "passed"));
                }
                return null;
            case 1424700279:
                if (str.equals("transcript_interim")) {
                    return new l09.bm(xt.D(b4Var, "text"), bd6.BK(b4Var, "language"));
                }
                return null;
            case 1572388158:
                if (!str.equals("playback_start")) {
                    return null;
                }
                String strBK7 = bd6.BK(b4Var, "turn_id");
                String strBK8 = bd6.BK(b4Var, "language");
                String strBK9 = bd6.BK(b4Var, "answers_language");
                p70.q.H(bd6.BK(b4Var, "kind"), "notice");
                return new l09.bn(strBK7, strBK8, strBK9);
            case 1768579175:
                if (!str.equals("server_interrupt")) {
                    return null;
                }
                xt.L(b4Var, "redelivery");
                return new l09.b0();
            case 1818276742:
                if (!str.equals("voice_audio_speed_changed")) {
                    return null;
                }
                Object obj6 = b4Var.get("new_speed");
                q14.b9 b9Var3 = obj6 instanceof q14.b9 ? (q14.b9) obj6 : null;
                if (b9Var3 == null || q14.p.K(b9Var3) == null) {
                    return null;
                }
                p70.q.H(bd6.BK(b4Var, "scope"), "session");
                return new l09.b0();
            case 2006091809:
                if (str.equals("session_server_initialized")) {
                    return bd6.V(b4Var);
                }
                return null;
            default:
                return null;
        }
        Object objB9 = p52.bk.B9(b4Var, "event");
        objB9.getClass();
        q14.b4 b4Var6 = (q14.b4) objB9;
        q14.w wVar2 = xt.B;
        if (p70.q.H(bd6.BK(b4Var6, "type"), "message_start")) {
            Object obj7 = b4Var6.get("data");
            q14.b4 b4Var7 = obj7 instanceof q14.b4 ? (q14.b4) obj7 : null;
            q14.n nVar2 = b4Var7 != null ? (q14.n) b4Var7.get("message") : null;
            q14.b4 b4Var8 = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
            q14.n nVar3 = b4Var8 != null ? (q14.n) b4Var8.get("content") : null;
            if (nVar3 != null && !(nVar3 instanceof q14.b1)) {
                q14.f fVar = nVar3 instanceof q14.f ? (q14.f) nVar3 : null;
                if (fVar == null || !fVar.CF.isEmpty()) {
                    b4Var6 = null;
                }
            }
        }
        if (b4Var6 != null) {
            return H(b4Var6, djVar, (l09.bs) p52.bk.B9(D, str), k6Var);
        }
        return null;
    }
}
