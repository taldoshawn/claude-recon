package b96;

import android.os.Parcel;
import android.util.SparseIntArray;
import d0.j;
import d54.ss;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends c {
    public final SparseIntArray F;
    public final Parcel G;
    public final int H;
    public final int J;
    public final String K;
    public int L;
    public int M;
    public int N;

    public d(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new j(0), new j(0), new j(0));
    }

    @Override // b96.c
    public final d B() {
        Parcel parcel = this.G;
        int iDataPosition = parcel.dataPosition();
        int i = this.M;
        if (i == this.H) {
            i = this.J;
        }
        return new d(parcel, iDataPosition, i, ss.P(new StringBuilder(), this.K, "  "), this.B, this.C, this.D);
    }

    @Override // b96.c
    public final boolean G(int i) {
        while (true) {
            int i24 = this.M;
            int i39 = this.N;
            if (i24 >= this.J) {
                return i39 == i;
            }
            if (i39 == i) {
                return true;
            }
            if (String.valueOf(i39).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i100 = this.M;
            Parcel parcel = this.G;
            parcel.setDataPosition(i100);
            int i101 = parcel.readInt();
            this.N = parcel.readInt();
            this.M = i101 + this.M;
        }
    }

    @Override // b96.c
    public final void L(int i) {
        int i24 = this.L;
        SparseIntArray sparseIntArray = this.F;
        Parcel parcel = this.G;
        if (i24 >= 0) {
            int i39 = sparseIntArray.get(i24);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i39);
            parcel.writeInt(iDataPosition - i39);
            parcel.setDataPosition(iDataPosition);
        }
        this.L = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public d(Parcel parcel, int i, int i24, String str, j jVar, j jVar2, j jVar3) {
        super(jVar, jVar2, jVar3);
        this.F = new SparseIntArray();
        this.L = -1;
        this.N = -1;
        this.G = parcel;
        this.H = i;
        this.J = i24;
        this.M = i;
        this.K = str;
    }
}
