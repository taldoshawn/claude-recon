package c70;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends mj {
    public final /* synthetic */ byte B = 2;
    public final String C;
    public final String D;
    public final int F;
    public final Boolean G;
    public final String H;
    public final Object J;
    public final Object K;

    public f0(int i, String str, String str2, Integer num, String str3, String str4, Boolean bool) {
        this.F = i;
        this.C = str;
        this.D = str2;
        this.J = num;
        this.H = str3;
        this.K = str4;
        this.G = bool;
    }

    @Override // c70.p
    public final String B() {
        switch (this.B) {
            case 0:
                return "mobile_conversation_retry_completion";
            case 1:
                return "claudeai.code.artifact.opened";
            default:
                return "mobile.iap.pro.store_view.purchase.error";
        }
    }

    @Override // c70.mj
    public Set C() {
        switch (this.B) {
            case 2:
                return p52.t.D9(new String[]{"error_message", "google_debug_message"});
            default:
                return super.C();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // c70.mj
    public final void K(q14.b5 b5Var) {
        byte b = this.B;
        String str = "unspecified";
        Boolean bool = this.G;
        Object obj = this.K;
        String str2 = this.H;
        Object obj2 = this.J;
        String str3 = this.D;
        String str4 = this.C;
        int i = this.F;
        switch (b) {
            case 0:
                m90.jm.BG(b5Var, "conversation_uuid", str4);
                m90.jm.BD(b5Var, "is_temporary_chat", bool);
                if (i != 0) {
                    switch (i) {
                        case 1:
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        case 2:
                            str = "chat_footer";
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        case 3:
                            str = "fallback_model";
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        case 4:
                            str = "partial_response_error";
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        case 5:
                            str = "interrupted_banner";
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        case 6:
                            str = "keyboard";
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        case 7:
                            str = "resting_failure_banner";
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        case 8:
                            str = "message_menu";
                            m90.jm.BG(b5Var, "reason", str);
                            break;
                        default:
                            throw null;
                    }
                }
                if (str3 != null) {
                    m90.jm.BG(b5Var, "project_id", str3);
                }
                if (str2 != null) {
                    m90.jm.BG(b5Var, "retried_from_message_uuid", str2);
                }
                m2 m2Var = (m2) obj2;
                if (m2Var != null) {
                    m90.jm.BG(b5Var, "store_type", m2Var.CF);
                }
                sm smVar = (sm) obj;
                if (smVar != null) {
                    m90.jm.BG(b5Var, "session_kind", smVar.CF);
                    return;
                }
                return;
            case 1:
                m90.jm.BG(b5Var, "session_id", str4);
                m90.jm.BG(b5Var, "env", str3);
                if (i != 1) {
                    if (i == 2) {
                        str = "viewer";
                    } else {
                        if (i != 3) {
                            throw null;
                        }
                        str = "browser";
                    }
                }
                m90.jm.BG(b5Var, "destination", str);
                m90.jm.BG(b5Var, "source", ((hm) obj2).CF);
                kb kbVar = (kb) obj;
                if (kbVar != null) {
                    m90.jm.BG(b5Var, "surface", kbVar.CF);
                }
                if (bool != null) {
                    m90.jm.BD(b5Var, "is_preloaded", bool);
                }
                if (str2 != null) {
                    m90.jm.BG(b5Var, "showing_id", str2);
                    return;
                }
                return;
            default:
                if (i != 0) {
                    m90.jm.BG(b5Var, "error_kind", s2.D(i));
                }
                m90.jm.BG(b5Var, "google_product_id", str4);
                if (str3 != null) {
                    m90.jm.BG(b5Var, "google_base_plan_id", str3);
                }
                p52.b9 b9Var = p52.b9.CF;
                mj.H(b5Var, "apple_underlying_error_domains", b9Var);
                mj.F(b5Var, "apple_underlying_error_codes", b9Var);
                Integer num = (Integer) obj2;
                if (num != null) {
                    c68.p.V(num, b5Var, "google_sub_response_code");
                }
                if (str2 != null) {
                    m90.jm.BG(b5Var, "google_debug_message", str2);
                }
                String str5 = (String) obj;
                if (str5 != null) {
                    m90.jm.BG(b5Var, "storefront", str5);
                }
                m90.jm.BD(b5Var, "replaces_recent_listing", bool);
                return;
        }
    }

    public f0(String str, Boolean bool, int i, String str2, String str3, m2 m2Var, sm smVar) {
        this.C = str;
        this.G = bool;
        this.F = i;
        this.D = str2;
        this.H = str3;
        this.J = m2Var;
        this.K = smVar;
    }

    public f0(String str, String str2, int i, hm hmVar, kb kbVar, Boolean bool, String str3) {
        this.C = str;
        this.D = str2;
        this.F = i;
        this.J = hmVar;
        this.K = kbVar;
        this.G = bool;
        this.H = str3;
    }
}
