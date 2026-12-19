package i22;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends g51.c implements t {
    public final IOException JX;
    public final long JZ;

    public r(long j, IOException iOException) {
        this.JX = iOException;
        this.JZ = j;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{this.JX, Long.valueOf(this.JZ)};
    }

    public final IOException B38() {
        return this.JX;
    }
}
