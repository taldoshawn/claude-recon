package j10;

import com.anthropic.claude.api.errors.ClaudeApiError$SessionConflictError;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j {
    public static final Set B = p52.t.D9(new String[]{"control_response_replayed", "control_response_stale"});

    public static final boolean B(d27.d dVar) {
        if (!(dVar instanceof d27.b)) {
            return false;
        }
        com.anthropic.claude.api.errors.b bVar = ((d27.b) dVar).CG;
        return (bVar instanceof ClaudeApiError$SessionConflictError) || d27.n.T(dVar, "session") || p52.b2.BQ(B, bVar.R());
    }
}
