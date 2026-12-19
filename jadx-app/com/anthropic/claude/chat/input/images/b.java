package com.anthropic.claude.chat.input.images;

import e38.fk;
import g12.j;
import java.io.IOException;
import p90.b8;
import p90.b9;
import q41.bj;
import q41.m;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final fk B;
    public final j C;

    public b(fk fkVar, j jVar) {
        this.B = fkVar;
        this.C = jVar;
    }

    public static void B(b8 b8Var, bj bjVar, m mVar, long j) throws IOException {
        long j30 = 0;
        while (true) {
            long jCC = bjVar.CC(mVar.B0(), 65536L);
            if (jCC == -1) {
                return;
            }
            j30 += jCC;
            if (j30 > j) {
                throw new IOException() { // from class: com.anthropic.claude.chat.input.images.ImageUploadFastPath$CopyCapExceeded
                };
            }
            mVar.C0();
            b9.Z(b8Var);
        }
    }
}
