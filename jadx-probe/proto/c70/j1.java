package c70;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 extends mj {
    public final String B;
    public final int B0;
    public final mq B1;
    public final kb B2;
    public final Long B3;
    public final Long B4;
    public final long C;
    public final boolean D;
    public final Long F;
    public final String G;
    public final String H;
    public final Long J;
    public final String K;
    public final Long L;
    public final Long M;
    public final int N;
    public final int P;
    public final Long Q;
    public final Boolean R;
    public final hw S;
    public final int T;
    public final k9 V;
    public final Long W;
    public final Long X;
    public final Boolean Z;

    public j1(String str, long j, boolean z, Long l, String str2, String str3, Long l52, String str4, Long l53, Long l74, int i, int i24, Long l76, Boolean bool, hw hwVar, int i39, k9 k9Var, Long l80, Long l100, Boolean bool2, int i100, mq mqVar, kb kbVar, Long l101, Long l102) {
        this.B = str;
        this.C = j;
        this.D = z;
        this.F = l;
        this.G = str2;
        this.H = str3;
        this.J = l52;
        this.K = str4;
        this.L = l53;
        this.M = l74;
        this.N = i;
        this.P = i24;
        this.Q = l76;
        this.R = bool;
        this.S = hwVar;
        this.T = i39;
        this.V = k9Var;
        this.W = l80;
        this.X = l100;
        this.Z = bool2;
        this.B0 = i100;
        this.B1 = mqVar;
        this.B2 = kbVar;
        this.B3 = l101;
        this.B4 = l102;
    }

    public static j1 L(j1 j1Var, Long l, hw hwVar, int i) {
        String str = j1Var.B;
        long j = j1Var.C;
        boolean z = j1Var.D;
        Long l52 = j1Var.F;
        String str2 = j1Var.G;
        String str3 = j1Var.H;
        Long l53 = j1Var.J;
        String str4 = j1Var.K;
        Long l74 = j1Var.L;
        Long l76 = j1Var.M;
        int i24 = j1Var.N;
        int i39 = j1Var.P;
        if ((i & 4096) != 0) {
            l = j1Var.Q;
        }
        Boolean bool = j1Var.R;
        int i100 = (i & 32768) != 0 ? j1Var.T : 2;
        j1Var.getClass();
        k9 k9Var = j1Var.V;
        Long l80 = j1Var.W;
        Long l100 = j1Var.X;
        Boolean bool2 = j1Var.Z;
        int i101 = j1Var.B0;
        mq mqVar = j1Var.B1;
        j1Var.getClass();
        kb kbVar = j1Var.B2;
        Long l101 = j1Var.B3;
        Long l102 = j1Var.B4;
        j1Var.getClass();
        return new j1(str, j, z, l52, str2, str3, l53, str4, l74, l76, i24, i39, l, bool, hwVar, i100, k9Var, l80, l100, bool2, i101, mqVar, kbVar, l101, l102);
    }

    @Override // c70.p
    public final String B() {
        return "claudeai.code.session.ttft";
    }

    @Override // c70.mj
    public final void K(q14.b5 b5Var) {
        m90.jm.BG(b5Var, "session_id", this.B);
        m90.jm.BF(b5Var, "ttft_ms", Long.valueOf(this.C));
        m90.jm.BD(b5Var, "is_new_session", Boolean.valueOf(this.D));
        Long l = this.F;
        if (l != null) {
            c68.p.W(l, b5Var, "time_to_request_ms");
        }
        String str = this.G;
        if (str != null) {
            m90.jm.BG(b5Var, "surface", str);
        }
        String str2 = this.H;
        if (str2 != null) {
            m90.jm.BG(b5Var, "session_type", str2);
        }
        Long l52 = this.J;
        if (l52 != null) {
            c68.p.W(l52, b5Var, "time_in_background_ms");
        }
        String str3 = this.K;
        if (str3 != null) {
            m90.jm.BG(b5Var, "user_message_uuid", str3);
        }
        Long l53 = this.L;
        if (l53 != null) {
            c68.p.W(l53, b5Var, "client_send_epoch_ms");
        }
        Long l74 = this.M;
        if (l74 != null) {
            c68.p.W(l74, b5Var, "ttft_first_frame_ms");
        }
        String str4 = "unspecified";
        int i = this.N;
        if (i != 0) {
            String str5 = "unspecified";
            if (i != 1) {
                if (i == 2) {
                    str5 = "content_block_delta";
                } else if (i == 3) {
                    str5 = "thinking_tokens";
                } else {
                    if (i != 4) {
                        throw null;
                    }
                    str5 = "durable_assistant";
                }
            }
            m90.jm.BG(b5Var, "first_frame_kind", str5);
        }
        int i24 = this.P;
        if (i24 != 0) {
            String str6 = "unspecified";
            if (i24 != 1) {
                if (i24 == 2) {
                    str6 = "text";
                } else if (i24 == 3) {
                    str6 = "thinking";
                } else {
                    if (i24 != 4) {
                        throw null;
                    }
                    str6 = "tool_use";
                }
            }
            m90.jm.BG(b5Var, "first_content_type", str6);
        }
        Long l76 = this.Q;
        if (l76 != null) {
            c68.p.W(l76, b5Var, "ttft_first_paint_ms");
        }
        Boolean bool = this.R;
        if (bool != null) {
            m90.jm.BD(b5Var, "mid_turn", bool);
        }
        hw hwVar = this.S;
        if (hwVar != null) {
            m90.jm.BG(b5Var, "first_paint_wait_end", hwVar.CF);
        }
        int i39 = this.T;
        if (i39 != 0) {
            String str7 = "unspecified";
            if (i39 != 1) {
                if (i39 == 2) {
                    str7 = "transcript";
                } else {
                    if (i39 != 3) {
                        throw null;
                    }
                    str7 = "status_row";
                }
            }
            m90.jm.BG(b5Var, "first_paint_kind", str7);
        }
        k9 k9Var = this.V;
        if (k9Var != null) {
            m90.jm.BG(b5Var, "session_transport", k9Var.CF);
        }
        Long l80 = this.W;
        if (l80 != null) {
            c68.p.W(l80, b5Var, "time_since_screen_active_ms");
        }
        Long l100 = this.X;
        if (l100 != null) {
            c68.p.W(l100, b5Var, "time_since_last_composer_edit_ms");
        }
        Boolean bool2 = this.Z;
        if (bool2 != null) {
            m90.jm.BD(b5Var, "has_text", bool2);
        }
        int i100 = this.B0;
        if (i100 != 0) {
            if (i100 != 1) {
                if (i100 == 2) {
                    str4 = "warm_precreate";
                } else {
                    if (i100 != 3) {
                        throw null;
                    }
                    str4 = "direct";
                }
            }
            m90.jm.BG(b5Var, "create_kind", str4);
        }
        mq mqVar = this.B1;
        if (mqVar != null) {
            m90.jm.BG(b5Var, "hub_service", mqVar.CF);
        }
        kb kbVar = this.B2;
        if (kbVar != null) {
            m90.jm.BG(b5Var, "code_surface", kbVar.CF);
        }
        Long l101 = this.B3;
        if (l101 != null) {
            c68.p.W(l101, b5Var, "pre_fetch_ms");
        }
        Long l102 = this.B4;
        if (l102 != null) {
            c68.p.W(l102, b5Var, "response_open_ms");
        }
    }

    public /* synthetic */ j1(String str, long j, boolean z, Long l, String str2, String str3, Long l52, String str4, Long l53, Long l74, int i, int i24, Long l76, Boolean bool, hw hwVar, int i39, k9 k9Var, Long l80, Long l100, Boolean bool2, int i100, mq mqVar, kb kbVar, Long l101, Long l102, int i101) {
        this(str, j, z, (i101 & 8) != 0 ? null : l, str2, str3, l52, str4, l53, l74, i, i24, (i101 & 4096) != 0 ? null : l76, bool, (i101 & 16384) != 0 ? null : hwVar, (32768 & i101) != 0 ? 0 : i39, k9Var, l80, (524288 & i101) != 0 ? null : l100, (1048576 & i101) != 0 ? null : bool2, i100, (4194304 & i101) != 0 ? null : mqVar, kbVar, l101, l102);
    }
}
