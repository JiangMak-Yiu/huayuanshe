package com.huayuanshe.app.data;

import com.huayuanshe.app.data.model.Site;
import h6.m;
import j5.e;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SiteMerge {
    public static final SiteMerge INSTANCE = new SiteMerge();

    private SiteMerge() {
    }

    public final List<Site> bottom(List<Site> list) {
        j.r(list, "all");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Site site = (Site) obj;
            if (site.getBuiltin() && j.f(site.getSlot(), "bottom")) {
                arrayList.add(obj);
            }
        }
        return m.H0(m.G0(arrayList, new Comparator() { // from class: com.huayuanshe.app.data.SiteMerge$bottom$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t8, T t9) {
                return j.A(Integer.valueOf(((Site) t8).getOrder()), Integer.valueOf(((Site) t9).getOrder()));
            }
        }), 5);
    }

    public final List<Site> drawerBuiltin(List<Site> list) {
        j.r(list, "all");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Site site = (Site) obj;
            if (site.getBuiltin() && j.f(site.getSlot(), "drawer")) {
                arrayList.add(obj);
            }
        }
        return m.G0(arrayList, new Comparator() { // from class: com.huayuanshe.app.data.SiteMerge$drawerBuiltin$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t8, T t9) {
                return j.A(Integer.valueOf(((Site) t8).getOrder()), Integer.valueOf(((Site) t9).getOrder()));
            }
        });
    }

    public final List<Site> reordered(List<Site> list, List<String> list2) {
        Site copy;
        Site copy2;
        j.r(list, "users");
        j.r(list2, "ids");
        int m02 = v0.j.m0(h6.j.p0(list, 10));
        if (m02 < 16) {
            m02 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m02);
        for (Object obj : list) {
            linkedHashMap.put(((Site) obj).getId(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Site site = (Site) linkedHashMap.get((String) it.next());
            if (site != null) {
                arrayList.add(site);
            }
        }
        ArrayList arrayList2 = new ArrayList(h6.j.p0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        int i9 = 0;
        int i10 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                e.k0();
                throw null;
            }
            copy2 = r9.copy((r30 & 1) != 0 ? r9.id : null, (r30 & 2) != 0 ? r9.name : null, (r30 & 4) != 0 ? r9.url : null, (r30 & 8) != 0 ? r9.icon : null, (r30 & 16) != 0 ? r9.slot : null, (r30 & 32) != 0 ? r9.order : i11, (r30 & 64) != 0 ? r9.builtin : false, (r30 & 128) != 0 ? r9.openMode : null, (r30 & 256) != 0 ? r9.ua : null, (r30 & 512) != 0 ? r9.allowJs : false, (r30 & 1024) != 0 ? r9.needLogin : false, (r30 & 2048) != 0 ? r9.tab : null, (r30 & 4096) != 0 ? r9.desc : null, (r30 & 8192) != 0 ? ((Site) next).group : null);
            arrayList2.add(copy2);
            i10 = i11;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (!m.M0(list2).contains(((Site) obj2).getId())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(h6.j.p0(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            int i12 = i9 + 1;
            if (i9 < 0) {
                e.k0();
                throw null;
            }
            copy = r9.copy((r30 & 1) != 0 ? r9.id : null, (r30 & 2) != 0 ? r9.name : null, (r30 & 4) != 0 ? r9.url : null, (r30 & 8) != 0 ? r9.icon : null, (r30 & 16) != 0 ? r9.slot : null, (r30 & 32) != 0 ? r9.order : arrayList2.size() + i9 + 1, (r30 & 64) != 0 ? r9.builtin : false, (r30 & 128) != 0 ? r9.openMode : null, (r30 & 256) != 0 ? r9.ua : null, (r30 & 512) != 0 ? r9.allowJs : false, (r30 & 1024) != 0 ? r9.needLogin : false, (r30 & 2048) != 0 ? r9.tab : null, (r30 & 4096) != 0 ? r9.desc : null, (r30 & 8192) != 0 ? ((Site) next2).group : null);
            arrayList4.add(copy);
            i9 = i12;
        }
        return m.F0(arrayList4, arrayList2);
    }

    public final int total(List<Site> list) {
        j.r(list, "all");
        return list.size();
    }

    public final List<Site> userSites(List<Site> list) {
        j.r(list, "all");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Site site = (Site) obj;
            if (!site.getBuiltin() && j.f(site.getSlot(), "drawer")) {
                arrayList.add(obj);
            }
        }
        return m.G0(arrayList, new Comparator() { // from class: com.huayuanshe.app.data.SiteMerge$userSites$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t8, T t9) {
                return j.A(Integer.valueOf(((Site) t8).getOrder()), Integer.valueOf(((Site) t9).getOrder()));
            }
        });
    }
}
