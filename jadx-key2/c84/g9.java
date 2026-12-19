package c84;

/* JADX INFO: loaded from: classes3.dex */
@q14.k(discriminator = "type")
public abstract class g9 {
    public static final b B = null;
    public static final c C = null;
    public static final String a = "com.anthropic.claude.api.chat.ToolStateContentBlock\ns@Ám0m1";

    /* JADX INFO: loaded from: classes5.dex */
    public static final class b extends g9 {
        public static final String a = "image\ndata\nmedia_type\nc@Á:T:T";
        public final String B;
        public final String C;

        public b(String str, String str2) {
            this.B = str;
            this.C = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return p70.q.H(this.B, bVar.B) && p70.q.H(this.C, bVar.C);
        }

        public final int hashCode() {
            return (this.B.hashCode() * 31) + this.C.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class c extends g9 {
        public static final String a = "text\ntext\nc@Á:T";
        public final String B;

        public c(String str) {
            this.B = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && p70.q.H(this.B, ((c) obj).B);
        }

        public final int hashCode() {
            return this.B.hashCode();
        }
    }
}
