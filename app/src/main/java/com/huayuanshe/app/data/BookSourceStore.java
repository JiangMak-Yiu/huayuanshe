package com.huayuanshe.app.data;

import a7.n;
import android.content.Context;
import android.support.v4.media.c;
import c7.d;
import g6.f;
import g6.g;
import h6.m;
import h6.o;
import j5.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import n7.b;
import n7.i;
import n7.s;
import n7.w;
import t5.j;

/* loaded from: /root/hys/unzip/classes.dex */
public final class BookSourceStore {
    private static final String FILE = "book_sources.json";
    public static final BookSourceStore INSTANCE = new BookSourceStore();
    private static final b json = d.u(BookSourceStore$json$1.INSTANCE);

    public static final class Source {
        private final boolean enabled;
        private final String group;
        private final String name;
        private final s raw;
        private final String url;

        public Source(String str, String str2, String str3, boolean z8, s sVar) {
            j.r(str, "name");
            j.r(str2, "url");
            j.r(str3, "group");
            j.r(sVar, "raw");
            this.name = str;
            this.url = str2;
            this.group = str3;
            this.enabled = z8;
            this.raw = sVar;
        }

        public static /* synthetic */ Source copy$default(Source source, String str, String str2, String str3, boolean z8, s sVar, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = source.name;
            }
            if ((i9 & 2) != 0) {
                str2 = source.url;
            }
            String str4 = str2;
            if ((i9 & 4) != 0) {
                str3 = source.group;
            }
            String str5 = str3;
            if ((i9 & 8) != 0) {
                z8 = source.enabled;
            }
            boolean z9 = z8;
            if ((i9 & 16) != 0) {
                sVar = source.raw;
            }
            return source.copy(str, str4, str5, z9, sVar);
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.url;
        }

        public final String component3() {
            return this.group;
        }

        public final boolean component4() {
            return this.enabled;
        }

        public final s component5() {
            return this.raw;
        }

        public final Source copy(String str, String str2, String str3, boolean z8, s sVar) {
            j.r(str, "name");
            j.r(str2, "url");
            j.r(str3, "group");
            j.r(sVar, "raw");
            return new Source(str, str2, str3, z8, sVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Source)) {
                return false;
            }
            Source source = (Source) obj;
            return j.f(this.name, source.name) && j.f(this.url, source.url) && j.f(this.group, source.group) && this.enabled == source.enabled && j.f(this.raw, source.raw);
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final String getGroup() {
            return this.group;
        }

        public final s getHeader() {
            return obj("header");
        }

        public final String getName() {
            return this.name;
        }

        public final s getRaw() {
            return this.raw;
        }

        public final s getRuleBookInfo() {
            return obj("ruleBookInfo");
        }

        public final s getRuleContent() {
            return obj("ruleContent");
        }

        public final s getRuleSearch() {
            return obj("ruleSearch");
        }

        public final s getRuleToc() {
            return obj("ruleToc");
        }

        public final String getSearchUrl() {
            return str("searchUrl");
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.raw.hashCode() + ((Boolean.hashCode(this.enabled) + c.c(this.group, c.c(this.url, this.name.hashCode() * 31, 31), 31)) * 31);
        }

        public final s obj(String str) {
            j.r(str, "key");
            Object obj = this.raw.get(str);
            if (obj instanceof s) {
                return (s) obj;
            }
            return null;
        }

        public final String str(String str) {
            String a9;
            j.r(str, "key");
            Object obj = this.raw.get(str);
            w wVar = obj instanceof w ? (w) obj : null;
            return (wVar == null || (a9 = wVar.a()) == null) ? "" : a9;
        }

        public String toString() {
            return "Source(name=" + this.name + ", url=" + this.url + ", group=" + this.group + ", enabled=" + this.enabled + ", raw=" + this.raw + ")";
        }
    }

    private BookSourceStore() {
    }

    private final File file(Context context) {
        return new File(context.getFilesDir(), FILE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [h6.o, java.util.List<com.huayuanshe.app.data.BookSourceStore$Source>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    private final List<Source> parseList(String str) {
        Object S;
        String obj = n.V1(str).toString();
        boolean z8 = obj.length() == 0;
        ?? r12 = o.f5543b;
        if (z8) {
            return r12;
        }
        try {
            S = json.c(obj);
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (S instanceof g) {
            S = null;
        }
        Object obj2 = (i) S;
        if (obj2 == null) {
            return r12;
        }
        if (obj2 instanceof n7.c) {
            r12 = new ArrayList();
            for (Object obj3 : (Iterable) obj2) {
                if (obj3 instanceof s) {
                    r12.add(obj3);
                }
            }
        } else if (obj2 instanceof s) {
            r12 = e.H(obj2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = r12.iterator();
        while (it.hasNext()) {
            Source source = INSTANCE.toSource((s) it.next());
            if (source != null) {
                arrayList.add(source);
            }
        }
        return arrayList;
    }

    private final void save(Context context, List<Source> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            s raw = ((Source) it.next()).getRaw();
            j.r(raw, "element");
            arrayList.add(raw);
        }
        try {
            v0.j.K0(file(context), json.b(n7.c.Companion.serializer(), new n7.c(arrayList)));
        } catch (Throwable th) {
            v0.j.S(th);
        }
    }

    private final Source toSource(s sVar) {
        String a9;
        Boolean U1;
        String a10;
        String a11;
        Object obj = sVar.get("bookSourceName");
        w wVar = obj instanceof w ? (w) obj : null;
        String obj2 = (wVar == null || (a11 = wVar.a()) == null) ? null : n.V1(a11).toString();
        String str = obj2 == null ? "" : obj2;
        Object obj3 = sVar.get("bookSourceUrl");
        w wVar2 = obj3 instanceof w ? (w) obj3 : null;
        String obj4 = (wVar2 == null || (a10 = wVar2.a()) == null) ? null : n.V1(a10).toString();
        String str2 = obj4 == null ? "" : obj4;
        if (!(str.length() == 0)) {
            if (!(str2.length() == 0)) {
                Object obj5 = sVar.get("bookSourceGroup");
                w wVar3 = obj5 instanceof w ? (w) obj5 : null;
                String a12 = wVar3 != null ? wVar3.a() : null;
                if (a12 == null) {
                    a12 = "";
                }
                Object obj6 = sVar.get("enabled");
                w wVar4 = obj6 instanceof w ? (w) obj6 : null;
                return new Source(str, str2, a12, (wVar4 == null || (a9 = wVar4.a()) == null || (U1 = n.U1(a9)) == null) ? true : U1.booleanValue(), sVar);
            }
        }
        return null;
    }

    public final void clear(Context context) {
        j.r(context, "c");
        try {
            file(context).delete();
        } catch (Throwable th) {
            v0.j.S(th);
        }
    }

    public final List<Source> enabled(Context context) {
        j.r(context, "c");
        List<Source> list = list(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Source) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: import, reason: not valid java name */
    public final f m0import(Context context, String str) {
        j.r(context, "c");
        j.r(str, "text");
        List<Source> parseList = parseList(str);
        int i9 = 0;
        if (parseList.isEmpty()) {
            return new f(0, 0);
        }
        List<Source> list = list(context);
        int m02 = v0.j.m0(h6.j.p0(list, 10));
        if (m02 < 16) {
            m02 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m02);
        for (Object obj : list) {
            linkedHashMap.put(((Source) obj).getUrl(), obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        int i10 = 0;
        for (Source source : parseList) {
            if (linkedHashMap2.containsKey(source.getUrl())) {
                i10++;
            } else {
                i9++;
            }
            linkedHashMap2.put(source.getUrl(), source);
        }
        save(context, m.K0(linkedHashMap2.values()));
        return new f(Integer.valueOf(i9), Integer.valueOf(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [g6.g] */
    public final List<Source> list(Context context) {
        Object S;
        List<Source> list;
        j.r(context, "c");
        File file = file(context);
        boolean exists = file.exists();
        List<Source> list2 = o.f5543b;
        if (!exists) {
            return list2;
        }
        try {
            S = v0.j.v0(file);
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (S instanceof g) {
            S = "";
        }
        try {
            list = parseList((String) S);
        } catch (Throwable th2) {
            list = v0.j.S(th2);
        }
        if (!(list instanceof g)) {
            list2 = list;
        }
        return list2;
    }

    public final void remove(Context context, String str) {
        j.r(context, "c");
        j.r(str, "url");
        List<Source> list = list(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!j.f(((Source) obj).getUrl(), str)) {
                arrayList.add(obj);
            }
        }
        save(context, arrayList);
    }

    public final void setEnabled(Context context, String str, boolean z8) {
        j.r(context, "c");
        j.r(str, "url");
        List<Source> list = list(context);
        ArrayList arrayList = new ArrayList(h6.j.p0(list, 10));
        for (Source source : list) {
            if (j.f(source.getUrl(), str)) {
                source = Source.copy$default(source, null, null, null, z8, new s(a7.j.X0(source.getRaw(), new f("enabled", n7.j.a(Boolean.valueOf(z8))))), 7, null);
            }
            arrayList.add(source);
        }
        save(context, arrayList);
    }
}
