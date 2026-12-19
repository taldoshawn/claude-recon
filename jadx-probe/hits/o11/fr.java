package o11;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public final class fr extends n66.b {
    public static final Parcelable.Creator CREATOR = new fs();
    public final int CF;
    public final bk CG;

    public fr(int i, bk bkVar) {
        this.CF = i;
        this.CG = bkVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i24 = this.CF;
        int iB = n66.c.B(parcel);
        n66.c.R(parcel, 2, i24);
        n66.c.X(parcel, 3, this.CG, i, false);
        n66.c.C(parcel, iB);
    }
}
