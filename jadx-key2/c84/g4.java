package c84;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g4 {
    public static final Set B = p52.t.D9(new String[]{"end_turn", "max_tokens", "stop_sequence", "refusal", "prompt_injection_risk", "conversation_length_limit", "model_context_window_exceeded", "user_canceled", "usage_limit", "error"});
    public static final Set C = p52.t.D9(new String[]{null, "end_turn", "max_tokens", "stop_sequence", "tool_use", "tool_use_limit", "pause_turn", "compaction", "conversation_length_limit", "model_context_window_exceeded", "user_canceled", "usage_limit", "error"});

    @NeverInline
    public static boolean B(String str) {
        return (str == null || str.equals("tool_use") || str.equals("pause_turn") || str.equals("compaction")) ? false : true;
    }

    public static boolean C(String str) {
        return p70.q.H(str, "end_turn") || p70.q.H(str, "max_tokens") || p70.q.H(str, "stop_sequence") || p70.q.H(str, "usage_limit");
    }

    public static boolean D(String str) {
        return p52.b2.BQ(B, str);
    }

    public static boolean F(String str) {
        return str == null || str.equals("error");
    }

    public static boolean G(String str) {
        return !C.contains(str);
    }
}
