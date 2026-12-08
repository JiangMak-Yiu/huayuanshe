package com.huayuanshe.app.data;

import com.huayuanshe.app.data.model.Site;
import s6.l;
import t5.j;
import t6.h;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SiteRepository$deleteSite$a$1 extends h implements l {
    final /* synthetic */ String $id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SiteRepository$deleteSite$a$1(String str) {
        super(1);
        this.$id = str;
    }

    @Override // s6.l
    public final Boolean invoke(Site site) {
        j.r(site, "it");
        return Boolean.valueOf(j.f(site.getId(), this.$id));
    }
}
