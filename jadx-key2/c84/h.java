package c84;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends g51.c {
    public static final k32.ff B0 = null;
    public static final k32.fh B1 = null;
    public static final k32.c5 B2 = null;
    public static final g6 X = null;
    public static final g8 Z = null;
    public static final String a = "com.anthropic.claude.api.chat.ChatCompletionRequest\nprompt\ntimezone\nmodel\nattachments\nfiles\nrendering_mode\ninput_mode\ntools\nparent_message_uuid\ncreate_conversation_params\ntool_states\neffort\nthinking_mode\ncompletion_request_id\nturn_message_uuids\ntool_allowlist\nskip_completion_notification\ncompass_suggestion_accept\nc:T:Tn?Tn?[mBn?[Ëk1#0:#2:[#3nVÈ?Çn?Mn?[mCnVmD?#4nVmE?#5nVmF?#6n?Mn?[Tn?Zn?Z";
    public final String B;
    public final String C;
    public final String D;
    public final List F;
    public final List G;
    public final f5 H;
    public final cd J;
    public final List K;
    public final String L;
    public final bx M;
    public final List N;
    public final String P;
    public final String Q;
    public final String R;
    public final gb S;
    public final List T;
    public final Boolean V;
    public final Boolean W;

    public h(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, cd cdVar, List list, String str4, bx bxVar, List list2, String str5, String str6, String str7, gb gbVar, Boolean bool, int i) {
        Boolean bool2 = Boolean.TRUE;
        arrayList = (i & 8) != 0 ? null : arrayList;
        arrayList2 = (i & 16) != 0 ? null : arrayList2;
        str4 = (i & 256) != 0 ? null : str4;
        list2 = (i & 1024) != 0 ? null : list2;
        str5 = (i & 2048) != 0 ? null : str5;
        str6 = (i & 4096) != 0 ? null : str6;
        gbVar = (i & 16384) != 0 ? null : gbVar;
        p52.b9 b9Var = (32768 & i) == 0 ? p52.b9.CF : null;
        bool2 = (65536 & i) != 0 ? null : bool2;
        bool = (i & 131072) != 0 ? null : bool;
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.F = arrayList;
        this.G = arrayList2;
        this.H = f5.MESSAGES;
        this.J = cdVar;
        this.K = list;
        this.L = str4;
        this.M = bxVar;
        this.N = list2;
        this.P = str5;
        this.Q = str6;
        this.R = str7;
        this.S = gbVar;
        this.T = b9Var;
        this.V = bool2;
        this.W = bool;
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return f6.G;
        }
        if (i == 1) {
            return f5.MESSAGES;
        }
        if (i == 2) {
            return cf.G;
        }
        if (i == 3) {
            return c91.cl.D;
        }
        if (i != 4) {
            return i != 5 ? k32.c4.B : k32.fg.B;
        }
        return k32.fd.B;
    }
}
