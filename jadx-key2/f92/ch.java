package f92;

import com.anthropic.claude.conversation.rust.NativeChatCore;
import java.util.ArrayList;
import k84.hp;

/* JADX INFO: loaded from: classes2.dex */
public final class ch extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(h80.v vVar, String str) {
        super(2, null);
        this.CH = (byte) 14;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                p51.j.F(obj);
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (i3.b.BN(g08.b.CHAT_LISTS)) {
                    return NativeChatCore.B;
                }
                return null;
            case 2:
                p51.j.F(obj);
                return b2Var;
            case 3:
                p51.j.F(obj);
                return t5.j.C();
            case 4:
                p51.j.F(obj);
                return t5.j.C();
            case 5:
                p51.j.F(obj);
                g59.b1 b1Var = g59.b1.B;
                g59.b1.K(g59.z.CH, "A picker's window could not be marked not important for autofill: its Compose view has no parent view", new g59.b2[0], null, null, 24);
                return b2Var;
            case 6:
                p51.j.F(obj);
                return b2Var;
            case 7:
                p51.j.F(obj);
                return b2Var;
            case 8:
                p51.j.F(obj);
                return b2Var;
            case 9:
                p51.j.F(obj);
                return b2Var;
            case 10:
                p51.j.F(obj);
                return Boolean.FALSE;
            case 11:
                p51.j.F(obj);
                return Boolean.FALSE;
            case 12:
                p51.j.F(obj);
                return b2Var;
            case 13:
                p51.j.F(obj);
                return b2Var;
            case 14:
                p51.j.F(obj);
                return new ArrayList();
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                return h88.l.CH;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                return Boolean.TRUE;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                return Boolean.FALSE;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                int i = i02.gt.CF;
                return hp.B();
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                return g66.g.CG;
            case 21:
                p51.j.F(obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                return b2Var;
            case 24:
                p51.j.F(obj);
                return b2Var;
            case 25:
                p51.j.F(obj);
                return b2Var;
            case 26:
                p51.j.F(obj);
                return b2Var;
            case 27:
                p51.j.F(obj);
                return b2Var;
            case 28:
                p51.j.F(obj);
                return Boolean.FALSE;
            default:
                p51.j.F(obj);
                return Boolean.FALSE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(i02.gm gmVar) {
        super(2, null);
        this.CH = (byte) 19;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ch(byte b) {
        super(2, null);
        this.CH = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ch(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CH = b;
    }
}
