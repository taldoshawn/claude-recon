.class public final Lcom/anthropic/claude/chat/navigation/AllChatsList;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/l;
.implements Lk58/d0;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/navigation/AllChatsList;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.navigation.AllChatsList\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/navigation/AllChatsList;

    const v1, 0x577e04fd

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/navigation/AllChatsList;->INSTANCE:Lcom/anthropic/claude/chat/navigation/AllChatsList;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final BD()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final CT()Ll04/c;
    .locals 1

    sget-object v0, Lj67/b;->CH:Lj67/b;

    return-object v0
.end method

.method public final VM()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "AllChatsList"

    return-object v0
.end method
