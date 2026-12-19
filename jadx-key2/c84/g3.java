package c84;

/* JADX INFO: loaded from: classes3.dex */
public interface g3 {
    default f3 B09() {
        return null;
    }

    default String BV() {
        if (equals(fp.CH)) {
            return "end_turn";
        }
        if (this instanceof fr) {
            return "max_tokens";
        }
        if (this instanceof fx) {
            return "stop_sequence";
        }
        if (equals(fz.CH)) {
            return "tool_use";
        }
        if (this instanceof g0) {
            return "tool_use_limit";
        }
        if (equals(ft.CH)) {
            return "pause_turn";
        }
        if (equals(fl.CH)) {
            return "compaction";
        }
        if (this instanceof fw) {
            return "refusal";
        }
        if (equals(fv.CH)) {
            return "prompt_injection_risk";
        }
        if (this instanceof fn) {
            return "conversation_length_limit";
        }
        if (equals(fs.CH)) {
            return "model_context_window_exceeded";
        }
        if (equals(g2.CH)) {
            return "user_canceled";
        }
        if (this instanceof fq) {
            return "error";
        }
        if (this instanceof g1) {
            return ((g1) this).B;
        }
        o80.k.X();
        return null;
    }

    default Boolean C5() {
        return null;
    }

    default boolean FT() {
        return equals(new fx("usage_limit")) || equals(new g1("usage_limit"));
    }

    default c8 L2() {
        return null;
    }

    default String PD() {
        return null;
    }
}
