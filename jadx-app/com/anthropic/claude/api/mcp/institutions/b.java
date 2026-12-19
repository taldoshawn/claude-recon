package com.anthropic.claude.api.mcp.institutions;

import d09.d5;
import f62.bs;
import k33.b1;
import q02.b9;
import q02.bb;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p69.g {
    public final /* synthetic */ byte CF;

    @Override // p69.g
    public final Object invoke(Object obj) {
        String str = (String) obj;
        switch (this.CF) {
            case 0:
                if (str.length() == 0) {
                    throw new NoText();
                }
                b9 b9VarB = bb.B(str);
                if (b9VarB != null) {
                    return b9VarB;
                }
                bs.H("not an ISO month");
                return null;
            case 1:
                if (str.length() == 0) {
                    throw new NoText();
                }
                int i = 0;
                if (b1.L(str) <= 200) {
                    for (int i24 = 0; i24 < str.length(); i24++) {
                        if (str.charAt(i24) == '\n') {
                            i++;
                        }
                    }
                    int iF = 0;
                    if (i < 4) {
                        while (true) {
                            int iF2 = 0;
                            if (iF < str.length()) {
                                int iJ = b1.J(str, iF);
                                iF += b1.F(iJ);
                                if (iJ == 10 || (!d5.F.contains(Integer.valueOf(iJ)) && !d5.B(iJ))) {
                                }
                            } else {
                                while (iF2 < str.length()) {
                                    int iJ2 = b1.J(str, iF2);
                                    iF2 += b1.F(iJ2);
                                    if (!d5.F.contains(Integer.valueOf(iJ2)) && !Character.isWhitespace(iJ2) && !Character.isSpaceChar(iJ2)) {
                                        return str;
                                    }
                                }
                            }
                        }
                    }
                }
                p99.d.B3("Failed requirement.");
                return null;
            default:
                if (str.length() != 0) {
                    return str;
                }
                throw new NoText();
        }
    }
}
