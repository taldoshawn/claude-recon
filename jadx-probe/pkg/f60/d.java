package f60;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends g51.c implements h {
    public final List B;
    public final List C;
    public final String D;
    public final List F;
    public final List G;

    public d(List list, List list2, String str, List list3, List list4) {
        this.B = list;
        this.C = list2;
        this.D = str;
        this.F = list3;
        this.G = list4;
    }

    public static d B38(d dVar, ArrayList arrayList, String str) {
        return new d(dVar.B, arrayList, str, dVar.F, dVar.G);
    }

    public final List B39() {
        return this.C;
    }

    public final String B40() {
        return this.D;
    }

    public final List B41() {
        return this.B;
    }

    public final List B42() {
        return this.F;
    }

    public final String toString() {
        return "Put";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ d(String str, List list, List list2) {
        p52.b9 b9Var = p52.b9.CF;
        this(list, list2, str, b9Var, b9Var);
    }

    public /* synthetic */ d(List list, List list2, String str, List list3, List list4, int i) {
        this(list, list2, str, list3, list4);
    }
}
