package k67;

import com.anthropic.claude.core.telemetry.SilentException;
import d54.ss;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g7 {
    public static final p79.v B = new p79.v("%(\\d+\\$)?[sd]");

    public static final void B(String str) {
        String strN = ss.N("String resource ", str, " has a %s or %d placeholder (such as %1$s). annotatedStringResource does not fill these, so users see the placeholder as written. Format the string with getString and its arguments, and show the result as plain text (for a snackbar, send ErrorMessage.RawMessage). If no other code formats this string, you can instead write its placeholders as ^1, ^2. Keep the same key only if the string is not on main yet, because lint-android-strings fails a placeholder change under a key already on main. Otherwise add the text under a new key, use that key here, and delete the old one (docs/best-practices/android/localization.md).");
        f04.dp.C8(p52.v.T("annotated_string_formatter_placeholder", str), g59.z.CH, strN, new SilentException(strN), true, null, null, 200);
    }

    public static final String C(String str, CharSequence charSequence) {
        return str + " (\"" + ((Object) charSequence) + "\")";
    }

    public static final void D(String str, IllegalArgumentException illegalArgumentException) {
        String strB5 = d98.fq.B5("Cannot fill the styled string ", str, " (", illegalArgumentException.getMessage(), "): the call passed fewer values than the string has ^1 to ^9 placeholders (or the string has a ^0, or the call passed more than nine), in its words (formatArgs) or in a link's address (formatUrls, which only annotatedStringResource(key, formatUrls = …) takes). See docs/android/shared-module-strings.md#strings-with-inline-markup. Builds that do not throw here show a missing ^N as written and show a link without an address as plain words.");
        f04.dp.C8(p52.v.T("styled_string_unfilled_placeholder", str), g59.z.CH, strB5, new SilentException(strB5, illegalArgumentException), true, null, null, 200);
    }
}
