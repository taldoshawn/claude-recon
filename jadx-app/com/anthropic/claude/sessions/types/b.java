package com.anthropic.claude.sessions.types;

import g51.n;
import g51.p;
import j18.m4;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonDecodingException;
import q09.d;
import q11.g;
import q12.f;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements d {
    public static final b C = new b();
    public final /* synthetic */ n B = p.B(m4.class);

    @Override // q09.c
    public final Object deserialize(f fVar) throws Throwable {
        try {
            try {
                return (m4) p.B(m4.class).deserialize(fVar);
            } catch (JsonDecodingException e) {
                Throwable cause = e.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e;
            }
        } catch (SerializationException e14) {
            throw new UnreadableCommit(null, e14);
        }
    }

    @Override // q09.j, q09.c
    public final g getDescriptor() {
        return this.B.C();
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) throws IllegalAccessException, NoSuchFieldException {
        this.B.serialize(gVar, (m4) obj);
    }
}
