package com.huayuanshe.app.data;

import com.huayuanshe.app.data.model.Site;
import java.util.Set;
import s6.l;
import t5.j;
import t6.h;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SiteRepository$deleteDrawerSites$1 extends h implements l {
    final /* synthetic */ Set<String> $ids;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SiteRepository$deleteDrawerSites$1(Set<String> set) {
        super(1);
        this.$ids = set;
    }

    @Override // s6.l
    public final Boolean invoke(Site site) {
        j.r(site, "it");
        return Boolean.valueOf(this.$ids.contains(site.getId()));
    }
}
