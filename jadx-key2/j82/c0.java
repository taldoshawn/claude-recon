package j82;

import com.anthropic.claude.core.telemetry.SilentException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 {
    public static final List B = p52.v.T("native_link", "consent");

    public static void B() {
        g59.b1.M(g59.b1.B, new SilentException("The app began its second and last round of finish_native_link_session calls for a \"Reconnect\", and a status read after it still said started. The app sends no more finish calls for this link, so it does not know whether the bank server recorded what the person agreed to. If these reports come often, turn off claudeai_section_k_reconnect_sheet."), null, g59.z.CG, null, p52.b2.D2(B, new String[]{"could_not_confirm"}), 26);
    }

    public static List C() {
        return B;
    }

    public static void D() {
        g59.b1.M(g59.b1.B, new SilentException("The app went on with a \"Reconnect\" from its record on the phone: it had begun to send finish_native_link_session, and did not yet know how the link ended. This is expected after the app restarts, or after status reads that got no answer. No action is needed."), null, g59.z.CF, null, p52.b2.D2(B, new String[]{"went_on_from_the_record"}), 26);
    }
}
