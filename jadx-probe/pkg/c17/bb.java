package c17;

import f72.c0;
import m90.l2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bb implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ int CH;

    public /* synthetic */ bb(String str, int i, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = i;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        String str = this.CG;
        switch (b) {
            case 0:
                b87.d dVarGX = ((b87.b) obj).GX("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                try {
                    dVarGX.C2(1, str);
                    dVarGX.B6(2, i);
                    dVarGX.GS();
                    return b2Var;
                } finally {
                    dVarGX.close();
                }
            case 1:
                l2.J(2);
                String string = Integer.toString(i, 2);
                string.getClass();
                n1.b6.BG(str.concat(p79.b5.C2(p79.b5.C2(string, '0', ' '), '1', (char) 160)), (n1.b9) obj);
                return b2Var;
            case 2:
                String str2 = ((Integer) obj).intValue() + ":draft-send:" + str + ":" + i;
                int iCharAt = -2128831035;
                for (int i24 = 0; i24 < str2.length(); i24++) {
                    iCharAt = (iCharAt ^ str2.charAt(i24)) * 16777619;
                }
                l2.J(16);
                return p79.x.DB(p51.j.K(((long) iCharAt) & 4294967295L, 16), 8, '0');
            default:
                return ((c0) obj).B(str, i);
        }
    }
}
