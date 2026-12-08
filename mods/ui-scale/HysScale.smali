.class public final Lf/HysScale;
.super Ljava/lang/Object;
.source "HysScale.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static pct(Landroid/content/Context;)I
    .locals 3

    const/16 v0, 0x64

    :try_start_0
    const-string v1, "hy_prefs"

    const/4 v2, 0x0

    invoke-virtual {p0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    move-result-object v1

    const-string v2, "ui_scale"

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I
    move-result v0
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/16 v1, 0x46

    if-ge v0, v1, :low

    const/16 v1, 0x96

    if-le v0, v1, :high

    return v0

    :low
    const/16 v0, 0x46

    return v0

    :high
    const/16 v0, 0x96

    return v0
.end method

.method public static setPct(Landroid/content/Context;I)V
    .locals 2

    :try_start_0
    const-string v0, "hy_prefs"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;
    move-result-object v0

    const-string v1, "ui_scale"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    return-void
.end method

.method public static wrap(Landroid/content/Context;)Landroid/content/Context;
    .locals 5

    invoke-static {p0}, Lf/HysScale;->pct(Landroid/content/Context;)I
    move-result v0

    const/16 v1, 0x64

    if-eq v0, v1, :do_wrap

    return-object p0

    :do_wrap
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;
    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;
    move-result-object v1

    new-instance v2, Landroid/content/res/Configuration;

    invoke-direct {v2, v1}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    iget v1, v2, Landroid/content/res/Configuration;->densityDpi:I

    if-lez v1, :fallback

    mul-int v3, v1, v0

    const/16 v4, 0x64

    div-int/2addr v3, v4

    if-lez v3, :fallback

    iput v3, v2, Landroid/content/res/Configuration;->densityDpi:I

    invoke-virtual {p0, v2}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;
    move-result-object v1

    if-eqz v1, :fallback

    return-object v1

    :fallback
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-object p0
.end method
