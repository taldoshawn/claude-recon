package c84;

/* JADX INFO: loaded from: classes5.dex */
public final class cc {
    public static final String a = "com.anthropic.claude.api.chat.ImageAsset\nurl\nimage_width\nimage_height\nmessageId\ncacheKey\nc:Tn?In?InVÈ?Çc0T";
    public final String B;
    public final Integer C;
    public final Integer D;
    public final String F;
    public final String G;

    public cc(String str, Integer num, Integer num2, String str2, int i) {
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        str2 = (i & 8) != 0 ? null : str2;
        this.B = str;
        this.C = num;
        this.D = num2;
        this.F = str2;
        this.G = (str2 != null ? new k32.d5(str2) : "null") + "_" + str;
    }

    public static Object a(int i, Object obj) {
        cc ccVar = (cc) obj;
        String str = ccVar.F;
        return (str != null ? new k32.d5(str) : "null") + "_" + ccVar.B;
    }

    public final Integer B() {
        return this.D;
    }

    public final Integer C() {
        return this.C;
    }

    public final String D() {
        return this.B;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc)) {
            return false;
        }
        cc ccVar = (cc) obj;
        if (!p70.q.H(this.B, ccVar.B) || !p70.q.H(this.C, ccVar.C) || !p70.q.H(this.D, ccVar.D)) {
            return false;
        }
        String str = this.F;
        String str2 = ccVar.F;
        if (str == null) {
            zEquals = true;
            if (str2 != null) {
                zEquals = false;
            }
        } else if (str2 != null) {
            zEquals = str.equals(str2);
        } else {
            zEquals = false;
        }
        return zEquals;
    }

    public final int hashCode() {
        int iHashCode = this.B.hashCode() * 31;
        Integer num = this.C;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.D;
        int iHashCode3 = (iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str = this.F;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }
}
