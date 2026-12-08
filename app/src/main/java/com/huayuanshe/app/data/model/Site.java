package com.huayuanshe.app.data.model;

import android.support.v4.media.c;
import c7.d;
import c7.t;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import l7.b;
import m7.q0;
import t5.j;
import t6.e;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Site {
    public static final Companion Companion = new Companion(null);
    private final boolean allowJs;
    private final boolean builtin;
    private final String desc;
    private final String group;
    private final String icon;
    private final String id;
    private final String name;
    private final boolean needLogin;
    private final String openMode;
    private final int order;
    private final String slot;
    private final String tab;
    private final String ua;
    private final String url;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final KSerializer serializer() {
            return Site$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Site(int i9, String str, String str2, String str3, String str4, String str5, int i10, boolean z8, String str6, String str7, boolean z9, boolean z10, String str8, String str9, String str10, q0 q0Var) {
        if (7 != (i9 & 7)) {
            t.a0(i9, 7, Site$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.name = str2;
        this.url = str3;
        if ((i9 & 8) == 0) {
            this.icon = "";
        } else {
            this.icon = str4;
        }
        this.slot = (i9 & 16) == 0 ? "drawer" : str5;
        this.order = (i9 & 32) == 0 ? 999 : i10;
        if ((i9 & 64) == 0) {
            this.builtin = false;
        } else {
            this.builtin = z8;
        }
        this.openMode = (i9 & 128) == 0 ? "inapp" : str6;
        this.ua = (i9 & 256) == 0 ? "mobile" : str7;
        this.allowJs = (i9 & 512) == 0 ? true : z9;
        if ((i9 & 1024) == 0) {
            this.needLogin = false;
        } else {
            this.needLogin = z10;
        }
        this.tab = (i9 & 2048) == 0 ? "nav" : str8;
        if ((i9 & 4096) == 0) {
            this.desc = "";
        } else {
            this.desc = str9;
        }
        if ((i9 & 8192) == 0) {
            this.group = "";
        } else {
            this.group = str10;
        }
    }

    public static final /* synthetic */ void write$Self$app_release(Site site, b bVar, SerialDescriptor serialDescriptor) {
        d dVar = (d) bVar;
        dVar.W(serialDescriptor, 0, site.id);
        dVar.W(serialDescriptor, 1, site.name);
        dVar.W(serialDescriptor, 2, site.url);
        if (dVar.o(serialDescriptor) || !j.f(site.icon, "")) {
            dVar.W(serialDescriptor, 3, site.icon);
        }
        if (dVar.o(serialDescriptor) || !j.f(site.slot, "drawer")) {
            dVar.W(serialDescriptor, 4, site.slot);
        }
        if (dVar.o(serialDescriptor) || site.order != 999) {
            dVar.T(5, site.order, serialDescriptor);
        }
        if (dVar.o(serialDescriptor) || site.builtin) {
            dVar.P(serialDescriptor, 6, site.builtin);
        }
        if (dVar.o(serialDescriptor) || !j.f(site.openMode, "inapp")) {
            dVar.W(serialDescriptor, 7, site.openMode);
        }
        if (dVar.o(serialDescriptor) || !j.f(site.ua, "mobile")) {
            dVar.W(serialDescriptor, 8, site.ua);
        }
        if (dVar.o(serialDescriptor) || !site.allowJs) {
            dVar.P(serialDescriptor, 9, site.allowJs);
        }
        if (dVar.o(serialDescriptor) || site.needLogin) {
            dVar.P(serialDescriptor, 10, site.needLogin);
        }
        if (dVar.o(serialDescriptor) || !j.f(site.tab, "nav")) {
            dVar.W(serialDescriptor, 11, site.tab);
        }
        if (dVar.o(serialDescriptor) || !j.f(site.desc, "")) {
            dVar.W(serialDescriptor, 12, site.desc);
        }
        if (dVar.o(serialDescriptor) || !j.f(site.group, "")) {
            dVar.W(serialDescriptor, 13, site.group);
        }
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.allowJs;
    }

    public final boolean component11() {
        return this.needLogin;
    }

    public final String component12() {
        return this.tab;
    }

    public final String component13() {
        return this.desc;
    }

    public final String component14() {
        return this.group;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.icon;
    }

    public final String component5() {
        return this.slot;
    }

    public final int component6() {
        return this.order;
    }

    public final boolean component7() {
        return this.builtin;
    }

    public final String component8() {
        return this.openMode;
    }

    public final String component9() {
        return this.ua;
    }

    public final Site copy(String str, String str2, String str3, String str4, String str5, int i9, boolean z8, String str6, String str7, boolean z9, boolean z10, String str8, String str9, String str10) {
        j.r(str, "id");
        j.r(str2, "name");
        j.r(str3, "url");
        j.r(str4, "icon");
        j.r(str5, "slot");
        j.r(str6, "openMode");
        j.r(str7, "ua");
        j.r(str8, "tab");
        j.r(str9, "desc");
        j.r(str10, "group");
        return new Site(str, str2, str3, str4, str5, i9, z8, str6, str7, z9, z10, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Site)) {
            return false;
        }
        Site site = (Site) obj;
        return j.f(this.id, site.id) && j.f(this.name, site.name) && j.f(this.url, site.url) && j.f(this.icon, site.icon) && j.f(this.slot, site.slot) && this.order == site.order && this.builtin == site.builtin && j.f(this.openMode, site.openMode) && j.f(this.ua, site.ua) && this.allowJs == site.allowJs && this.needLogin == site.needLogin && j.f(this.tab, site.tab) && j.f(this.desc, site.desc) && j.f(this.group, site.group);
    }

    public final boolean getAllowJs() {
        return this.allowJs;
    }

    public final boolean getBuiltin() {
        return this.builtin;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNeedLogin() {
        return this.needLogin;
    }

    public final String getOpenMode() {
        return this.openMode;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getSlot() {
        return this.slot;
    }

    public final String getTab() {
        return this.tab;
    }

    public final String getUa() {
        return this.ua;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.group.hashCode() + c.c(this.desc, c.c(this.tab, (Boolean.hashCode(this.needLogin) + ((Boolean.hashCode(this.allowJs) + c.c(this.ua, c.c(this.openMode, (Boolean.hashCode(this.builtin) + c.b(this.order, c.c(this.slot, c.c(this.icon, c.c(this.url, c.c(this.name, this.id.hashCode() * 31, 31), 31), 31), 31), 31)) * 31, 31), 31)) * 31)) * 31, 31), 31);
    }

    public String toString() {
        return "Site(id=" + this.id + ", name=" + this.name + ", url=" + this.url + ", icon=" + this.icon + ", slot=" + this.slot + ", order=" + this.order + ", builtin=" + this.builtin + ", openMode=" + this.openMode + ", ua=" + this.ua + ", allowJs=" + this.allowJs + ", needLogin=" + this.needLogin + ", tab=" + this.tab + ", desc=" + this.desc + ", group=" + this.group + ")";
    }

    public Site(String str, String str2, String str3, String str4, String str5, int i9, boolean z8, String str6, String str7, boolean z9, boolean z10, String str8, String str9, String str10) {
        j.r(str, "id");
        j.r(str2, "name");
        j.r(str3, "url");
        j.r(str4, "icon");
        j.r(str5, "slot");
        j.r(str6, "openMode");
        j.r(str7, "ua");
        j.r(str8, "tab");
        j.r(str9, "desc");
        j.r(str10, "group");
        this.id = str;
        this.name = str2;
        this.url = str3;
        this.icon = str4;
        this.slot = str5;
        this.order = i9;
        this.builtin = z8;
        this.openMode = str6;
        this.ua = str7;
        this.allowJs = z9;
        this.needLogin = z10;
        this.tab = str8;
        this.desc = str9;
        this.group = str10;
    }

    public /* synthetic */ Site(String str, String str2, String str3, String str4, String str5, int i9, boolean z8, String str6, String str7, boolean z9, boolean z10, String str8, String str9, String str10, int i10, e eVar) {
        this(str, str2, str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "drawer" : str5, (i10 & 32) != 0 ? 999 : i9, (i10 & 64) != 0 ? false : z8, (i10 & 128) != 0 ? "inapp" : str6, (i10 & 256) != 0 ? "mobile" : str7, (i10 & 512) != 0 ? true : z9, (i10 & 1024) != 0 ? false : z10, (i10 & 2048) != 0 ? "nav" : str8, (i10 & 4096) != 0 ? "" : str9, (i10 & 8192) != 0 ? "" : str10);
    }
}
