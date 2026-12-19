package f60;

/* JADX INFO: loaded from: classes4.dex */
public interface gc {
    c84.p C1();

    default boolean H6(c84.p pVar) {
        if (!(this instanceof g9)) {
            if (pVar == null) {
                return true;
            }
            String str = pVar.D;
            return (str == null || str.equals(((gb) this).B)) ? false : true;
        }
        c84.r rVar = pVar != null ? pVar.B : null;
        c84.p pVar2 = ((g9) this).B;
        if (rVar != pVar2.B) {
            return false;
        }
        String str2 = pVar2.D;
        if (str2 == null) {
            return true;
        }
        String str3 = pVar != null ? pVar.D : null;
        return str3 != null ? str3.equals(str2) : false;
    }
}
