package j10;

import com.anthropic.voice.internal.conversation.CallEventQueue$ACallListenerThrew;
import java.util.Iterator;
import l19.zq;

/* JADX INFO: loaded from: classes6.dex */
public final class hd extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(byte b) {
        super(2, null);
        this.CH = b;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                p51.j.F(obj);
                return Boolean.TRUE;
            case 1:
                p51.j.F(obj);
                return km.CH;
            case 2:
                p51.j.F(obj);
                return kk.CH;
            case 3:
                p51.j.F(obj);
                return Boolean.TRUE;
            case 4:
                p51.j.F(obj);
                return null;
            case 5:
                p51.j.F(obj);
                return b2Var;
            case 6:
                p51.j.F(obj);
                return b2Var;
            case 7:
                p51.j.F(obj);
                return b2Var;
            case 8:
                p51.j.F(obj);
                return null;
            case 9:
                p51.j.F(obj);
                return b2Var;
            case 10:
                p51.j.F(obj);
                return b2Var;
            case 11:
                p51.j.F(obj);
                return b2Var;
            case 12:
                p51.j.F(obj);
                return b2Var;
            case 13:
                p51.j.F(obj);
                return Boolean.TRUE;
            case 14:
                p51.j.F(obj);
                return null;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                throw new CallEventQueue$ACallListenerThrew();
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                return Boolean.TRUE;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                return null;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                Iterator it = ((Iterable) zq.B.get()).iterator();
                while (it.hasNext()) {
                    ((p69.b) it.next()).invoke();
                }
                return b2Var;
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
            default:
                p51.j.F(obj);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CH = b;
    }
}
