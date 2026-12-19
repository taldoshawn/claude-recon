package e32;

import android.content.Context;
import android.view.TextureView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bs implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ byte[] CG;

    public /* synthetic */ bs(byte[] bArr, byte b) {
        this.CF = b;
        this.CG = bArr;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte[] bArr = this.CG;
        switch (b) {
            case 0:
                ((q41.m) obj).write(bArr);
                return b2Var;
            case 1:
                ((q41.m) obj).write(bArr);
                return b2Var;
            case 2:
                TextureView textureView = new TextureView((Context) obj);
                textureView.setSurfaceTextureListener(new k87.c4(textureView, bArr));
                return textureView;
            case 3:
                int iIntValue = ((Integer) obj).intValue() * 2;
                return Short.valueOf((short) ((bArr[iIntValue] & 255) | (bArr[iIntValue + 1] << 8)));
            default:
                return Boolean.valueOf(((l33.w) obj).D(bArr));
        }
    }
}
