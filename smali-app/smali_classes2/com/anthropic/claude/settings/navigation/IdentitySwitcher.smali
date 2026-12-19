.class public final Lcom/anthropic/claude/settings/navigation/IdentitySwitcher;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Overlay;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/navigation/IdentitySwitcher;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.navigation.IdentitySwitcher\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/navigation/IdentitySwitcher;

    const v1, -0x1a3ee8b1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/navigation/IdentitySwitcher;->INSTANCE:Lcom/anthropic/claude/settings/navigation/IdentitySwitcher;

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

    const-string v0, "IdentitySwitcher"

    return-object v0
.end method
