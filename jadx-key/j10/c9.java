package j10;

/* JADX INFO: loaded from: classes2.dex */
public interface c9 {
    static i22.n B(c9 c9Var, String str, String str2, String str3, String str4, String str5, boolean z, boolean z8, boolean z10, int i) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        boolean z11 = (i & 256) == 0;
        i22.m mVar = new i22.m(i22.bh.CF, "v1/code/channels/{channel_id}/messages/stream");
        mVar.H("Accept", "text/event-stream");
        mVar.J(((p80.j) ((mk) c9Var).G.invoke()).CF);
        mVar.N("channel_id", str);
        mVar.S("scope", str2);
        if (str3 == null) {
            str3 = null;
        }
        mVar.S("thread_id", str3);
        if (str4 == null) {
            str4 = null;
        }
        mVar.S("from_id", str4);
        mVar.S("from", str5);
        Boolean boolValueOf = Boolean.valueOf(z11);
        if (!z11) {
            boolValueOf = null;
        }
        mVar.R("thread_outputs_changed", boolValueOf);
        Boolean boolValueOf2 = Boolean.valueOf(z8);
        if (!z8) {
            boolValueOf2 = null;
        }
        mVar.R("template_data_changed", boolValueOf2);
        Boolean boolValueOf3 = Boolean.valueOf(z10);
        if (!z10) {
            boolValueOf3 = null;
        }
        mVar.R("session_artifact_draft", boolValueOf3);
        mVar.S("thread_progress_rows", z ? "1" : null);
        return mVar.C();
    }
}
