package p70;

/* JADX INFO: loaded from: classes2.dex */
public final class b9 {
    public static String B(l lVar) {
        String string = lVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
