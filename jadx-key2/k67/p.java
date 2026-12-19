package k67;

import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p {
    public static final Map B = p52.bk.BC(new p51.k("aqua", new k3.b1(-71776123356184576L)), new p51.k("black", new k3.b1(-72057594037927936L)), new p51.k("blue", new k3.b1(-72056498821267456L)), new p51.k("cyan", new k3.b1(-71776123356184576L)), new p51.k("darkgray", new k3.b1(-52842236773138432L)), new p51.k("darkgrey", new k3.b1(-52842236773138432L)), new p51.k("fuchsia", new k3.b1(-280379760050176L)), new p51.k("gray", new k3.b1(-33626879508348928L)), new p51.k("green", new k3.b1(-71777218572845056L)), new p51.k("grey", new k3.b1(-33626879508348928L)), new p51.k("lightgray", new k3.b1(-14411522243559424L)), new p51.k("lightgrey", new k3.b1(-14411522243559424L)), new p51.k("lime", new k3.b1(-71777218572845056L)), new p51.k("magenta", new k3.b1(-280379760050176L)), new p51.k("maroon", new k3.b1(-36028797018963968L)), new p51.k("navy", new k3.b1(-72057044282114048L)), new p51.k("olive", new k3.b1(-35888059530608640L)), new p51.k("purple", new k3.b1(-36028247263150080L)), new p51.k("red", new k3.b1(-281474976710656L)), new p51.k("silver", new k3.b1(-17802467643228160L)), new p51.k("teal", new k3.b1(-71916306793758720L)), new p51.k("white", new k3.b1(-4294967296L)), new p51.k("yellow", new k3.b1(-1099511627776L)));

    public static final long B(String str, long j) {
        if (str != null && str.length() != 0) {
            if (p79.x.DT(str, '#')) {
                k3.b1 b1VarBQ = fq.BQ(str);
                if (b1VarBQ != null) {
                    return b1VarBQ.B;
                }
            } else {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                k3.b1 b1Var = (k3.b1) B.get(lowerCase);
                if (b1Var != null) {
                    return b1Var.B;
                }
            }
        }
        return j;
    }
}
