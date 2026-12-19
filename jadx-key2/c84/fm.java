package c84;

/* JADX INFO: loaded from: classes3.dex */
public final class fm {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static g3 B(String str, f3 f3Var, c8 c8Var, Boolean bool, String str2) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -2053818084:
                if (str.equals("tool_use_limit")) {
                    return new g0(str2);
                }
                break;
            case -1351032994:
                if (str.equals("conversation_length_limit")) {
                    return new fn(str2);
                }
                break;
            case -983248288:
                if (str.equals("tool_use")) {
                    return fz.CH;
                }
                break;
            case -857971195:
                if (str.equals("compaction")) {
                    return fl.CH;
                }
                break;
            case -675587812:
                if (str.equals("model_context_window_exceeded")) {
                    return fs.CH;
                }
                break;
            case -72622451:
                if (str.equals("user_canceled")) {
                    return g2.CH;
                }
                break;
            case -47162074:
                if (str.equals("pause_turn")) {
                    return ft.CH;
                }
                break;
            case 96784904:
                if (str.equals("error")) {
                    return new fq(c8Var, bool, str2);
                }
                break;
            case 1085547100:
                if (str.equals("refusal")) {
                    return new fw(f3Var);
                }
                break;
            case 1349567701:
                if (str.equals("max_tokens")) {
                    return new fr(str2);
                }
                break;
            case 1654356338:
                if (str.equals("prompt_injection_risk")) {
                    return fv.CH;
                }
                break;
            case 1719370590:
                if (str.equals("stop_sequence")) {
                    return new fx("");
                }
                break;
            case 1725563233:
                if (str.equals("end_turn")) {
                    return fp.CH;
                }
                break;
        }
        return new g1(str);
    }

    public static /* synthetic */ g3 C(String str, f3 f3Var, int i) {
        if ((i & 2) != 0) {
            f3Var = null;
        }
        return B(str, f3Var, null, null, null);
    }
}
