.class public final Lcom/anthropic/claude/pewterorchard/tiles/PewterStorePage;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/d0;
.implements Lk58/bn;
.implements Lk58/bm;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/pewterorchard/tiles/PewterStorePage;

.field public static final a:Ljava/lang/String; = "po.e\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/pewterorchard/tiles/PewterStorePage;

    const v1, 0x41bdf405

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/pewterorchard/tiles/PewterStorePage;->INSTANCE:Lcom/anthropic/claude/pewterorchard/tiles/PewterStorePage;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final Q8()Ljava/lang/Object;
    .locals 0

    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "PewterStorePage"

    return-object v0
.end method
