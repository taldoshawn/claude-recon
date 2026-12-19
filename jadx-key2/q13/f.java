package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends bg {
    public final /* synthetic */ byte C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(q11.g gVar, byte b) {
        super(gVar);
        this.C = b;
    }

    @Override // q11.g
    public final String DG() {
        switch (this.C) {
            case 0:
                return "kotlin.collections.ArrayList";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
