.class public final Lcom/anthropic/claude/wickerblossom/WickerBlossomPage;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/bn;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.wickerblossom.WickerBlossomPage\ns\ni\ncn?In?T"


# instance fields
.field public final B:Ljava/lang/Integer;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/Integer;Ljava/lang/String;)V
    .locals 1

    and-int/lit8 v0, p1, 0x1

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/wickerblossom/WickerBlossomPage;->B:Ljava/lang/Integer;

    iput-object p3, p0, Lcom/anthropic/claude/wickerblossom/WickerBlossomPage;->C:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final SD()I
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/wickerblossom/WickerBlossomPage;->C:Ljava/lang/String;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0
.end method
