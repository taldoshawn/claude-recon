package com.anthropic.claude.conversation.cache;

import b76.b2;
import f62.bv;
import f81.b7;
import f81.m;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p51.j;
import p51.p;
import p52.b9;
import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public final class ConversationCacheDatabase_Impl extends ConversationCacheDatabase {
    public final p M = j.D(new bv(this, 2));

    @Override // b76.bf
    public final List C() {
        return new ArrayList();
    }

    @Override // b76.bf
    public final b2 D() {
        return new b2(this, new LinkedHashMap(), new LinkedHashMap(), "executed_client_tools", "snapshot_headers", "snapshot_messages");
    }

    @Override // b76.bf
    public final m F() {
        return new m(this);
    }

    @Override // b76.bf
    public final Set H() {
        return new LinkedHashSet();
    }

    @Override // b76.bf
    public final Map J() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(b8.B(b7.class), b9.CF);
        return linkedHashMap;
    }

    @Override // b76.bf
    public final Map K() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(b8.B(b7.class), b9.CF);
        return linkedHashMap;
    }

    @Override // com.anthropic.claude.conversation.cache.ConversationCacheDatabase
    public final b7 M() {
        return (b7) this.M.getValue();
    }
}
