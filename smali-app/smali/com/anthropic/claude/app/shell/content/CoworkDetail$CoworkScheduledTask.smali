.class public final Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/shell/content/CoworkDetail;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/shell/content/CoworkDetail;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CoworkScheduledTask"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "cowork/ClaudeAppDestination.Detail.CoworkScheduledTask\ntriggerId\ntaskName\nc:V\u00ee\u00ef:T"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;->C:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;->B:Ljava/lang/String;

    invoke-static {p0}, Lk32/fq;->B(Ljava/lang/String;)Lk32/fq;

    move-result-object v0

    return-object v0
.end method
