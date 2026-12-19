.class public final Lcom/anthropic/claude/artifact/navigation/ChatArtifactPage;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/bn;


# static fields
.field public static final F:Lk32/z; = null

.field public static final G:Lk32/b1; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.artifact.navigation.ChatArtifactPage\nchatId\nartifact\nidentifier\nc:V\u00ca\u00c9:Vm3#0:Vm4#1"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/navigation/ChatArtifactPage;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/navigation/ChatArtifactPage;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/navigation/ChatArtifactPage;->D:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-eqz p0, :cond_0

    sget-object v0, Lk32/b0;->B:Lk32/b0;

    return-object v0

    :cond_0
    sget-object v0, Lk32/x;->B:Lk32/x;

    return-object v0
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final CT()Ll04/c;
    .locals 1

    sget-object v0, Lj67/b;->CH:Lj67/b;

    return-object v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/artifact/navigation/ChatArtifactPage;->C:Ljava/lang/String;

    invoke-static {p0}, Lk32/z;->B(Ljava/lang/String;)Lk32/z;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/artifact/navigation/ChatArtifactPage;->B:Ljava/lang/String;

    invoke-static {v0}, Lk32/bp;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/artifact/navigation/ChatArtifactPage;->C:Ljava/lang/String;

    invoke-static {p0}, Lk32/z;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ", artifact="

    const-string v3, ")"

    const-string v4, "ChatArtifactPage(chatId="

    invoke-static {v4, v0, v2, v1, v3}, Ld98/fq;->B5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
