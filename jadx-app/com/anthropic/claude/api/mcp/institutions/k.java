package com.anthropic.claude.api.mcp.institutions;

import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements q09.d {
    public final q09.d B;

    public k(q09.d dVar) {
        this.B = dVar;
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) throws Throwable {
        try {
            try {
                return this.B.deserialize(fVar);
            } catch (JsonDecodingException e) {
                Throwable cause = e.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e;
            }
        } catch (SerializationException e14) {
            throw new UnreadableElement(null, e14);
        }
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return this.B.getDescriptor();
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        this.B.serialize(gVar, obj);
    }
}
