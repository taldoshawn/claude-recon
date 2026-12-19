.class public final Lcom/anthropic/claude/app/shell/content/IncognitoChatApartRoot;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/l;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/shell/content/IncognitoChatApartRoot;

.field public static final a:Ljava/lang/String; = "incognitoChatApart\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/shell/content/IncognitoChatApartRoot;

    const v1, 0x27541d13

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/shell/content/IncognitoChatApartRoot;->INSTANCE:Lcom/anthropic/claude/app/shell/content/IncognitoChatApartRoot;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "IncognitoChatApartRoot"

    return-object v0
.end method
