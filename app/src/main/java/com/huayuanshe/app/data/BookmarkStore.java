package com.huayuanshe.app.data;

import a7.n;
import android.content.Context;
import android.support.v4.media.c;
import c7.d;
import c7.t;
import com.huayuanshe.app.data.BookmarkStore;
import f4.f0;
import g6.g;
import h6.m;
import h6.o;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import m7.q0;
import m7.u0;
import n7.b;
import p.a;
import t5.j;
import t6.e;
import x6.f;

/* loaded from: /root/hys/unzip/classes.dex */
public final class BookmarkStore {
    public static final BookmarkStore INSTANCE = new BookmarkStore();
    private static final b json = d.u(BookmarkStore$json$1.INSTANCE);

    public static final class Bookmark {
        public static final Companion Companion = new Companion(null);
        private final String desc;
        private final String folder;
        private final String icon;
        private final String id;
        private final String name;
        private final int order;
        private final boolean pinned;
        private final boolean showOnHome;
        private final String url;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(e eVar) {
                this();
            }

            public final KSerializer serializer() {
                return BookmarkStore$Bookmark$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Bookmark(int i9, String str, String str2, String str3, String str4, String str5, boolean z8, int i10, String str6, boolean z9, q0 q0Var) {
            if (7 != (i9 & 7)) {
                t.a0(i9, 7, BookmarkStore$Bookmark$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.id = str;
            this.name = str2;
            this.url = str3;
            if ((i9 & 8) == 0) {
                this.desc = "";
            } else {
                this.desc = str4;
            }
            if ((i9 & 16) == 0) {
                this.folder = "";
            } else {
                this.folder = str5;
            }
            if ((i9 & 32) == 0) {
                this.pinned = false;
            } else {
                this.pinned = z8;
            }
            if ((i9 & 64) == 0) {
                this.order = 0;
            } else {
                this.order = i10;
            }
            if ((i9 & 128) == 0) {
                this.icon = "";
            } else {
                this.icon = str6;
            }
            if ((i9 & 256) == 0) {
                this.showOnHome = true;
            } else {
                this.showOnHome = z9;
            }
        }

        public static /* synthetic */ Bookmark copy$default(Bookmark bookmark, String str, String str2, String str3, String str4, String str5, boolean z8, int i9, String str6, boolean z9, int i10, Object obj) {
            return bookmark.copy((i10 & 1) != 0 ? bookmark.id : str, (i10 & 2) != 0 ? bookmark.name : str2, (i10 & 4) != 0 ? bookmark.url : str3, (i10 & 8) != 0 ? bookmark.desc : str4, (i10 & 16) != 0 ? bookmark.folder : str5, (i10 & 32) != 0 ? bookmark.pinned : z8, (i10 & 64) != 0 ? bookmark.order : i9, (i10 & 128) != 0 ? bookmark.icon : str6, (i10 & 256) != 0 ? bookmark.showOnHome : z9);
        }

        public static final /* synthetic */ void write$Self$app_release(Bookmark bookmark, l7.b bVar, SerialDescriptor serialDescriptor) {
            d dVar = (d) bVar;
            dVar.W(serialDescriptor, 0, bookmark.id);
            dVar.W(serialDescriptor, 1, bookmark.name);
            dVar.W(serialDescriptor, 2, bookmark.url);
            if (dVar.o(serialDescriptor) || !j.f(bookmark.desc, "")) {
                dVar.W(serialDescriptor, 3, bookmark.desc);
            }
            if (dVar.o(serialDescriptor) || !j.f(bookmark.folder, "")) {
                dVar.W(serialDescriptor, 4, bookmark.folder);
            }
            if (dVar.o(serialDescriptor) || bookmark.pinned) {
                dVar.P(serialDescriptor, 5, bookmark.pinned);
            }
            if (dVar.o(serialDescriptor) || bookmark.order != 0) {
                dVar.T(6, bookmark.order, serialDescriptor);
            }
            if (dVar.o(serialDescriptor) || !j.f(bookmark.icon, "")) {
                dVar.W(serialDescriptor, 7, bookmark.icon);
            }
            if (dVar.o(serialDescriptor) || !bookmark.showOnHome) {
                dVar.P(serialDescriptor, 8, bookmark.showOnHome);
            }
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.url;
        }

        public final String component4() {
            return this.desc;
        }

        public final String component5() {
            return this.folder;
        }

        public final boolean component6() {
            return this.pinned;
        }

        public final int component7() {
            return this.order;
        }

        public final String component8() {
            return this.icon;
        }

        public final boolean component9() {
            return this.showOnHome;
        }

        public final Bookmark copy(String str, String str2, String str3, String str4, String str5, boolean z8, int i9, String str6, boolean z9) {
            j.r(str, "id");
            j.r(str2, "name");
            j.r(str3, "url");
            j.r(str4, "desc");
            j.r(str5, "folder");
            j.r(str6, "icon");
            return new Bookmark(str, str2, str3, str4, str5, z8, i9, str6, z9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bookmark)) {
                return false;
            }
            Bookmark bookmark = (Bookmark) obj;
            return j.f(this.id, bookmark.id) && j.f(this.name, bookmark.name) && j.f(this.url, bookmark.url) && j.f(this.desc, bookmark.desc) && j.f(this.folder, bookmark.folder) && this.pinned == bookmark.pinned && this.order == bookmark.order && j.f(this.icon, bookmark.icon) && this.showOnHome == bookmark.showOnHome;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getFolder() {
            return this.folder;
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

        public final int getOrder() {
            return this.order;
        }

        public final boolean getPinned() {
            return this.pinned;
        }

        public final boolean getShowOnHome() {
            return this.showOnHome;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showOnHome) + c.c(this.icon, c.b(this.order, (Boolean.hashCode(this.pinned) + c.c(this.folder, c.c(this.desc, c.c(this.url, c.c(this.name, this.id.hashCode() * 31, 31), 31), 31), 31)) * 31, 31), 31);
        }

        public String toString() {
            return "Bookmark(id=" + this.id + ", name=" + this.name + ", url=" + this.url + ", desc=" + this.desc + ", folder=" + this.folder + ", pinned=" + this.pinned + ", order=" + this.order + ", icon=" + this.icon + ", showOnHome=" + this.showOnHome + ")";
        }

        public Bookmark(String str, String str2, String str3, String str4, String str5, boolean z8, int i9, String str6, boolean z9) {
            j.r(str, "id");
            j.r(str2, "name");
            j.r(str3, "url");
            j.r(str4, "desc");
            j.r(str5, "folder");
            j.r(str6, "icon");
            this.id = str;
            this.name = str2;
            this.url = str3;
            this.desc = str4;
            this.folder = str5;
            this.pinned = z8;
            this.order = i9;
            this.icon = str6;
            this.showOnHome = z9;
        }

        public /* synthetic */ Bookmark(String str, String str2, String str3, String str4, String str5, boolean z8, int i9, String str6, boolean z9, int i10, e eVar) {
            this(str, str2, str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? false : z8, (i10 & 64) != 0 ? 0 : i9, (i10 & 128) != 0 ? "" : str6, (i10 & 256) != 0 ? true : z9);
        }
    }

    private BookmarkStore() {
    }

    private final String foldersKey(String str) {
        return a.i("bookmarks_folders_", str);
    }

    private final String itemsKey(String str) {
        return a.i("bookmarks_items_", str);
    }

    private final void saveFolders(Context context, String str, List<String> list) {
        Prefs.INSTANCE.set(context, foldersKey(str), json.b(f0.a(u0.f8489a), list));
    }

    public final void add(Context context, String str, String str2, String str3, String str4, String str5) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "name");
        j.r(str3, "url");
        j.r(str4, "desc");
        j.r(str5, "folder");
        add(context, str, str2, str3, str4, str5, "");
    }

    public final void createFolder(Context context, String str, String str2) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "name");
        ArrayList L0 = m.L0(folders(context, str));
        if (!(!n.t1(str2)) || L0.contains(str2)) {
            return;
        }
        L0.add(str2);
        saveFolders(context, str, L0);
    }

    public final void delete(Context context, String str, String str2) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "id");
        ArrayList L0 = m.L0(load(context, str));
        Iterator it = L0.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            } else if (j.f(((Bookmark) it.next()).getId(), str2)) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 >= 0) {
            L0.remove(i9);
            save(context, str, L0);
        }
    }

    public final void deleteFolder(Context context, String str, String str2) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "name");
        List<String> folders = folders(context, str);
        j.r(folders, "<this>");
        ArrayList arrayList = new ArrayList(h6.j.p0(folders, 10));
        boolean z8 = false;
        for (Object obj : folders) {
            boolean z9 = true;
            if (!z8 && j.f(obj, str2)) {
                z8 = true;
                z9 = false;
            }
            if (z9) {
                arrayList.add(obj);
            }
        }
        saveFolders(context, str, arrayList);
        List<Bookmark> load = load(context, str);
        List<Bookmark> arrayList2 = new ArrayList<>(h6.j.p0(load, 10));
        for (Bookmark bookmark : load) {
            if (j.f(bookmark.getFolder(), str2)) {
                bookmark = Bookmark.copy$default(bookmark, null, null, null, null, "", false, 0, null, false, 495, null);
            }
            arrayList2.add(bookmark);
        }
        save(context, str, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [g6.g] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    public final List<String> folders(Context context, String str) {
        o oVar;
        j.r(context, "ctx");
        j.r(str, "category");
        String str2 = Prefs.INSTANCE.get(context, foldersKey(str), "");
        boolean t12 = n.t1(str2);
        o oVar2 = o.f5543b;
        if (t12) {
            return oVar2;
        }
        try {
            oVar = (List) json.a(f0.a(u0.f8489a), str2);
        } catch (Throwable th) {
            oVar = v0.j.S(th);
        }
        if (!(oVar instanceof g)) {
            oVar2 = oVar;
        }
        return oVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [g6.g] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.List] */
    public final List<Bookmark> load(Context context, String str) {
        o oVar;
        j.r(context, "ctx");
        j.r(str, "category");
        String str2 = Prefs.INSTANCE.get(context, itemsKey(str), "");
        boolean t12 = n.t1(str2);
        o oVar2 = o.f5543b;
        if (t12) {
            return oVar2;
        }
        try {
            oVar = (List) json.a(f0.a(Bookmark.Companion.serializer()), str2);
        } catch (Throwable th) {
            oVar = v0.j.S(th);
        }
        if (!(oVar instanceof g)) {
            oVar2 = oVar;
        }
        final Comparator comparator = new Comparator() { // from class: com.huayuanshe.app.data.BookmarkStore$load$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t8, T t9) {
                return j.A(Boolean.valueOf(((BookmarkStore.Bookmark) t9).getPinned()), Boolean.valueOf(((BookmarkStore.Bookmark) t8).getPinned()));
            }
        };
        List G0 = m.G0(oVar2, new Comparator() { // from class: com.huayuanshe.app.data.BookmarkStore$load$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t8, T t9) {
                int compare = comparator.compare(t8, t9);
                return compare != 0 ? compare : j.A(Integer.valueOf(((BookmarkStore.Bookmark) t8).getOrder()), Integer.valueOf(((BookmarkStore.Bookmark) t9).getOrder()));
            }
        });
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : G0) {
            if (hashSet.add(((Bookmark) obj).getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void move(Context context, String str, String str2, int i9) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "id");
        ArrayList L0 = m.L0(load(context, str));
        Iterator it = L0.iterator();
        boolean z8 = false;
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (j.f(((Bookmark) it.next()).getId(), str2)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        int i11 = i10 + i9;
        while (true) {
            if (!(i11 >= 0 && i11 < L0.size()) || j.f(((Bookmark) L0.get(i11)).getFolder(), ((Bookmark) L0.get(i10)).getFolder())) {
                break;
            } else {
                i11 += i9;
            }
        }
        if (i11 >= 0 && i11 < L0.size()) {
            z8 = true;
        }
        if (z8) {
            Bookmark bookmark = (Bookmark) L0.get(i10);
            L0.set(i10, L0.get(i11));
            L0.set(i11, bookmark);
            save(context, str, L0);
        }
    }

    public final void moveToFolder(Context context, String str, String str2, String str3) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "id");
        j.r(str3, "folder");
        ArrayList L0 = m.L0(load(context, str));
        Iterator it = L0.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            } else if (j.f(((Bookmark) it.next()).getId(), str2)) {
                break;
            } else {
                i9++;
            }
        }
        int i10 = i9;
        if (i10 < 0) {
            return;
        }
        L0.set(i10, Bookmark.copy$default((Bookmark) L0.get(i10), null, null, null, null, str3, false, 0, null, false, 495, null));
        save(context, str, L0);
    }

    public final void renameFolder(Context context, String str, String str2, String str3) {
        ArrayList arrayList;
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "oldName");
        j.r(str3, "newName");
        List<String> folders = folders(context, str);
        ArrayList arrayList2 = new ArrayList(h6.j.p0(folders, 10));
        for (String str4 : folders) {
            if (j.f(str4, str2)) {
                str4 = str3;
            }
            arrayList2.add(str4);
        }
        saveFolders(context, str, arrayList2);
        List<Bookmark> load = load(context, str);
        ArrayList arrayList3 = new ArrayList(h6.j.p0(load, 10));
        for (Bookmark bookmark : load) {
            if (j.f(bookmark.getFolder(), str2)) {
                bookmark = Bookmark.copy$default(bookmark, null, null, null, null, str3, false, 0, null, false, 495, null);
                arrayList = arrayList3;
            } else {
                arrayList = arrayList3;
            }
            arrayList.add(bookmark);
            arrayList3 = arrayList;
        }
        save(context, str, arrayList3);
    }

    public final void save(Context context, String str, List<Bookmark> list) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(list, "items");
        ArrayList arrayList = new ArrayList(h6.j.p0(list, 10));
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                j5.e.k0();
                throw null;
            }
            arrayList.add(Bookmark.copy$default((Bookmark) obj, null, null, null, null, null, false, i9, null, false, 447, null));
            i9 = i10;
        }
        Prefs.INSTANCE.set(context, itemsKey(str), json.b(f0.a(Bookmark.Companion.serializer()), arrayList));
    }

    public final void setShowOnHome(Context context, String str, String str2, boolean z8) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "id");
        ArrayList L0 = m.L0(load(context, str));
        Iterator it = L0.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            } else if (j.f(((Bookmark) it.next()).getId(), str2)) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 < 0) {
            return;
        }
        L0.set(i9, Bookmark.copy$default((Bookmark) L0.get(i9), null, null, null, null, null, false, 0, null, z8, 255, null));
        save(context, str, L0);
    }

    public final void togglePinned(Context context, String str, String str2) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "id");
        ArrayList L0 = m.L0(load(context, str));
        Iterator it = L0.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            } else if (j.f(((Bookmark) it.next()).getId(), str2)) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 < 0) {
            return;
        }
        L0.set(i9, Bookmark.copy$default((Bookmark) L0.get(i9), null, null, null, null, null, !((Bookmark) L0.get(i9)).getPinned(), 0, null, false, 479, null));
        save(context, str, L0);
    }

    public final void add(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "name");
        j.r(str3, "url");
        j.r(str4, "desc");
        j.r(str5, "folder");
        j.r(str6, "icon");
        add(context, str, str2, str3, str4, str5, str6, true);
    }

    public final void add(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z8) {
        j.r(context, "ctx");
        j.r(str, "category");
        j.r(str2, "name");
        j.r(str3, "url");
        j.r(str4, "desc");
        j.r(str5, "folder");
        j.r(str6, "icon");
        ArrayList L0 = m.L0(load(context, str));
        long currentTimeMillis = System.currentTimeMillis();
        f fVar = new f(1000, 9999);
        v6.d dVar = v6.e.f11796b;
        j.r(dVar, "random");
        try {
            L0.add(new Bookmark("bm_" + currentTimeMillis + "_" + j.p0(dVar, fVar), str2, str3, str4, str5, false, L0.size(), str6, z8, 32, (e) null));
            save(context, str, L0);
        } catch (IllegalArgumentException e5) {
            throw new NoSuchElementException(e5.getMessage());
        }
    }
}
