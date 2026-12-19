package d37;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public final class gg implements d38.v {
    public final i36.dg CF;

    public gg(i36.dg dgVar) {
        this.CF = dgVar;
    }

    @Override // d38.v
    public final void C(g21.k kVar) {
        if (kVar.J()) {
            SharedPreferences sharedPreferences = this.CF.B;
            q.C.getClass();
            g21.m mVarF = g21.p.F(kVar, q.BC());
            Boolean boolValueOf = mVarF != null ? Boolean.valueOf(mVarF.C.C()) : null;
            if (p70.q.H(boolValueOf, sharedPreferences.contains("plain_event_job_next_launch_2") ? Boolean.valueOf(sharedPreferences.getBoolean("plain_event_job_next_launch_2", false)) : null)) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.getClass();
            if (boolValueOf == null) {
                editorEdit.remove("plain_event_job_next_launch_2");
            } else {
                editorEdit.putBoolean("plain_event_job_next_launch_2", boolValueOf.booleanValue());
            }
            editorEdit.apply();
        }
    }
}
