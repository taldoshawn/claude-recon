.class public final Lcom/anthropic/claude/conversation/rust/NativeChatCore;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lcom/anthropic/claude/conversation/rust/NativeChatCore;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/conversation/rust/NativeChatCore;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/conversation/rust/NativeChatCore;->B:Lcom/anthropic/claude/conversation/rust/NativeChatCore;

    return-void
.end method


# virtual methods
.method public native call(JJ[B)[B
.end method

.method public native close(J)V
.end method

.method public native open([B)J
.end method

.method public native step(JJJJ[B)[B
.end method
