.class public final Lcom/anthropic/claude/sessions/types/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq09/d;


# static fields
.field public static final C:Lcom/anthropic/claude/sessions/types/b;


# instance fields
.field public final synthetic B:Lg51/n;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/sessions/types/b;

    invoke-direct {v0}, Lcom/anthropic/claude/sessions/types/b;-><init>()V

    sput-object v0, Lcom/anthropic/claude/sessions/types/b;->C:Lcom/anthropic/claude/sessions/types/b;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-class v0, Lj18/m4;

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/sessions/types/b;->B:Lg51/n;

    return-void
.end method


# virtual methods
.method public final deserialize(Lq12/f;)Ljava/lang/Object;
    .locals 3

    :try_start_0
    const-class v0, Lj18/m4;

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v0

    invoke-virtual {v0, p1}, Lg51/n;->deserialize(Lq12/f;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/m4;
    :try_end_0
    .catch Lkotlinx/serialization/json/JsonDecodingException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lkotlinx/serialization/SerializationException; {:try_start_0 .. :try_end_0} :catch_1

    return-object v0

    :catch_0
    move-exception v0

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    throw v0
    :try_end_1
    .catch Lkotlinx/serialization/SerializationException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/sessions/types/UnreadableCommit;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final getDescriptor()Lq11/g;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/types/b;->B:Lg51/n;

    invoke-virtual {p0}, Lg51/n;->C()Lg51/n$b;

    move-result-object v0

    return-object v0
.end method

.method public final serialize(Lq12/g;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Lj18/m4;

    iget-object p0, p0, Lcom/anthropic/claude/sessions/types/b;->B:Lg51/n;

    invoke-virtual {p0, p1, p2}, Lg51/n;->serialize(Lq12/g;Ljava/lang/Object;)V

    return-void
.end method
