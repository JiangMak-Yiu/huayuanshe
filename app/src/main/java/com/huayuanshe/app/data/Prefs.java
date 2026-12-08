package com.huayuanshe.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import e6.c1;
import e6.d1;
import e6.e1;
import g6.f;
import h6.m;
import j5.e;
import java.util.List;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Prefs {
    public static final Prefs INSTANCE = new Prefs();
    private static final String NAME = "hy_prefs";
    public static final int THEME_DARK = 2;
    public static final int THEME_LIGHT = 1;
    public static final int THEME_SYSTEM = -1;

    private Prefs() {
    }

    private final SharedPreferences sp(Context context) {
        return context.getSharedPreferences(NAME, 0);
    }

    public final long apiCheckAt(Context context) {
        j.r(context, "c");
        return sp(context).getLong("api_check_at", 0L);
    }

    public final String apiCheckInput(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("api_check_input", "");
        j.n(string);
        return string;
    }

    public final String apiCheckResults(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("api_check_results", "");
        j.n(string);
        return string;
    }

    public final long appliedConfigVersion(Context context) {
        j.r(context, "c");
        return sp(context).getLong("config_version", 0L);
    }

    public final String bookSources(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("book_sources", "");
        j.n(string);
        return string;
    }

    public final String configUrl(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("config_url", "");
        j.n(string);
        return string;
    }

    public final boolean desktopUaDefault(Context context) {
        j.r(context, "c");
        return sp(context).getBoolean("desktop_ua", false);
    }

    public final float fabOffsetX(Context context) {
        j.r(context, "c");
        return sp(context).getFloat("fab_x", 0.0f);
    }

    public final float fabOffsetY(Context context) {
        j.r(context, "c");
        return sp(context).getFloat("fab_y", 0.0f);
    }

    public final String get(Context context, String str, String str2) {
        j.r(context, "c");
        j.r(str, "key");
        j.r(str2, "def");
        String string = sp(context).getString(str, str2);
        j.n(string);
        return string;
    }

    public final boolean loginHintShown(Context context, String str) {
        j.r(context, "c");
        j.r(str, "siteId");
        return sp(context).getBoolean("login_hint_".concat(str), false);
    }

    public final String musicApi(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("music_api", "");
        j.n(string);
        return string;
    }

    public final long noticeVersion(Context context) {
        j.r(context, "c");
        return sp(context).getLong("notice_version", 0L);
    }

    public final boolean notifyEnabled(Context context) {
        j.r(context, "c");
        return sp(context).getBoolean("notify_on", false);
    }

    public final String notifyEndpoint(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("notify_endpoint", "");
        j.n(string);
        return string;
    }

    public final int notifyIntervalMin(Context context) {
        j.r(context, "c");
        return sp(context).getInt("notify_interval", 15);
    }

    public final boolean notifyPermissionAsked(Context context) {
        j.r(context, "c");
        return sp(context).getBoolean("notify_perm_asked", false);
    }

    public final String notifyProvider(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("notify_provider", "weiyun_direct");
        j.n(string);
        return string;
    }

    public final String notifyToken(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("notify_token", "");
        j.n(string);
        return string;
    }

    public final int onlineFontSp(Context context) {
        j.r(context, "c");
        return sp(context).getInt("online_font_sp", 18);
    }

    public final int onlineProgress(Context context, String str) {
        j.r(context, "c");
        j.r(str, "key");
        return sp(context).getInt("online_progress_".concat(str), 0);
    }

    public final int popupNoticeSeen(Context context) {
        j.r(context, "c");
        return sp(context).getInt("popup_notice_hash", 0);
    }

    public final boolean privacyAccepted(Context context) {
        j.r(context, "c");
        return sp(context).getBoolean("privacy_ok", false);
    }

    public final int searchEngine(Context context) {
        j.r(context, "c");
        return sp(context).getInt("search_engine", 0);
    }

    public final f searchEngineSel(Context context) {
        j.r(context, "c");
        SharedPreferences sp = sp(context);
        if (sp.contains("search_engine_cat")) {
            return new f(Integer.valueOf(sp.getInt("search_engine_cat", 0)), Integer.valueOf(sp.getInt("search_engine_eng", 0)));
        }
        List list = e1.f4032a;
        String str = (String) m.y0(sp.getInt("search_engine", 0), e1.f4033b);
        if (str == null) {
            return new f(0, 0);
        }
        int i9 = 0;
        for (Object obj : e1.f4032a) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                e.k0();
                throw null;
            }
            int i11 = 0;
            for (Object obj2 : ((c1) obj).f4012c) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    e.k0();
                    throw null;
                }
                if (j.f(((d1) obj2).f4023a, str)) {
                    return new f(Integer.valueOf(i9), Integer.valueOf(i11));
                }
                i11 = i12;
            }
            i9 = i10;
        }
        return new f(0, 0);
    }

    public final void set(Context context, String str, String str2) {
        j.r(context, "c");
        j.r(str, "key");
        j.r(str2, "v");
        sp(context).edit().putString(str, str2).apply();
    }

    public final void setApiCheckAt(Context context, long j9) {
        j.r(context, "c");
        sp(context).edit().putLong("api_check_at", j9).apply();
    }

    public final void setApiCheckInput(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("api_check_input", str).apply();
    }

    public final void setApiCheckResults(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("api_check_results", str).apply();
    }

    public final void setAppliedConfigVersion(Context context, long j9) {
        j.r(context, "c");
        sp(context).edit().putLong("config_version", j9).apply();
    }

    public final void setBookSources(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("book_sources", str).apply();
    }

    public final void setConfigUrl(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("config_url", str).apply();
    }

    public final void setDesktopUaDefault(Context context, boolean z8) {
        j.r(context, "c");
        sp(context).edit().putBoolean("desktop_ua", z8).apply();
    }

    public final void setFabOffset(Context context, float f9, float f10) {
        j.r(context, "c");
        sp(context).edit().putFloat("fab_x", f9).putFloat("fab_y", f10).apply();
    }

    public final void setLoginHintShown(Context context, String str) {
        j.r(context, "c");
        j.r(str, "siteId");
        sp(context).edit().putBoolean("login_hint_".concat(str), true).apply();
    }

    public final void setMusicApi(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("music_api", str).apply();
    }

    public final void setNoticeVersion(Context context, long j9) {
        j.r(context, "c");
        sp(context).edit().putLong("notice_version", j9).apply();
    }

    public final void setNotifyEnabled(Context context, boolean z8) {
        j.r(context, "c");
        sp(context).edit().putBoolean("notify_on", z8).apply();
    }

    public final void setNotifyEndpoint(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("notify_endpoint", str).apply();
    }

    public final void setNotifyIntervalMin(Context context, int i9) {
        j.r(context, "c");
        sp(context).edit().putInt("notify_interval", i9).apply();
    }

    public final void setNotifyPermissionAsked(Context context) {
        j.r(context, "c");
        sp(context).edit().putBoolean("notify_perm_asked", true).apply();
    }

    public final void setNotifyProvider(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("notify_provider", str).apply();
    }

    public final void setNotifyToken(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("notify_token", str).apply();
    }

    public final void setOnlineFontSp(Context context, int i9) {
        j.r(context, "c");
        sp(context).edit().putInt("online_font_sp", i9).apply();
    }

    public final void setOnlineProgress(Context context, String str, int i9) {
        j.r(context, "c");
        j.r(str, "key");
        sp(context).edit().putInt("online_progress_".concat(str), i9).apply();
    }

    public final void setPopupNoticeSeen(Context context, int i9) {
        j.r(context, "c");
        sp(context).edit().putInt("popup_notice_hash", i9).apply();
    }

    public final void setPrivacyAccepted(Context context, boolean z8) {
        j.r(context, "c");
        sp(context).edit().putBoolean("privacy_ok", z8).apply();
    }

    public final void setSearchEngine(Context context, int i9) {
        j.r(context, "c");
        sp(context).edit().putInt("search_engine", i9).apply();
    }

    public final void setSearchEngineSel(Context context, int i9, int i10) {
        j.r(context, "c");
        sp(context).edit().putInt("search_engine_cat", i9).putInt("search_engine_eng", i10).apply();
    }

    public final void setThemeMode(Context context, int i9) {
        j.r(context, "c");
        sp(context).edit().putInt("theme_mode", i9).apply();
    }

    public final void setVideoSources(Context context, String str) {
        j.r(context, "c");
        j.r(str, "v");
        sp(context).edit().putString("video_sources", str).apply();
    }

    public final int themeMode(Context context) {
        j.r(context, "c");
        return sp(context).getInt("theme_mode", -1);
    }

    public final String videoSources(Context context) {
        j.r(context, "c");
        String string = sp(context).getString("video_sources", "");
        j.n(string);
        return string;
    }
}
