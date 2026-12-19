package e32;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: loaded from: classes3.dex */
public final class s6 implements m4.d7 {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ m4.d7 CG;

    public /* synthetic */ s6(m4.d7 d7Var, byte b) {
        this.CF = b;
        this.CG = d7Var;
    }

    @Override // m4.d7
    public final InputConnection C(EditorInfo editorInfo) {
        byte b = this.CF;
        m4.d7 d7Var = this.CG;
        switch (b) {
            case 0:
                InputConnection inputConnectionC = d7Var.C(editorInfo);
                editorInfo.imeOptions |= 16777216;
                return inputConnectionC;
            default:
                InputConnection inputConnectionC2 = d7Var.C(editorInfo);
                editorInfo.imeOptions |= 16777216;
                return inputConnectionC2;
        }
    }
}
