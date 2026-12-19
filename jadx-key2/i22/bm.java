package i22;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface bm {
    default String C() {
        return null;
    }

    default String D(String str) {
        return (String) p52.b2.CF(G(str));
    }

    List G(String str);

    int T();

    default String getProtocol() {
        return null;
    }
}
