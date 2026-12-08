package com.huayuanshe.app.data;

import a7.a;
import a7.n;
import android.content.Context;
import com.huayuanshe.app.data.model.Site;
import com.huayuanshe.app.data.model.SiteConfig;
import g6.g;
import h6.l;
import h6.m;
import h6.o;
import java.io.File;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import m7.c;
import n7.b;
import t5.j;
import t6.e;
import v6.d;
import x6.f;

/* loaded from: /root/hys/unzip/classes.dex */
public final class SiteRepository {
    public static final Companion Companion = new Companion(null);
    private static volatile SiteRepository instance;
    private List<Site> builtinSites;
    private volatile long builtinVersion;
    private final Context context;
    private final File homeFile;
    private List<Site> homeUsers;
    private volatile boolean integrityOk;
    private final b json;
    private final File remoteFile;
    private final File userFile;
    private List<Site> users;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final SiteRepository get(Context context) {
            j.r(context, "context");
            SiteRepository siteRepository = SiteRepository.instance;
            if (siteRepository == null) {
                synchronized (this) {
                    siteRepository = SiteRepository.instance;
                    if (siteRepository == null) {
                        Context applicationContext = context.getApplicationContext();
                        j.q(applicationContext, "getApplicationContext(...)");
                        siteRepository = new SiteRepository(applicationContext, null);
                        SiteRepository.instance = siteRepository;
                    }
                }
            }
            return siteRepository;
        }
    }

    public static abstract class RemoteResult {

        public static final class Invalid extends RemoteResult {
            public static final Invalid INSTANCE = new Invalid();

            private Invalid() {
                super(null);
            }
        }

        public static final class Ok extends RemoteResult {
            public static final Ok INSTANCE = new Ok();

            private Ok() {
                super(null);
            }
        }

        public static final class TooOld extends RemoteResult {
            private final long local;
            private final long remote;

            public TooOld(long j9, long j10) {
                super(null);
                this.remote = j9;
                this.local = j10;
            }

            public static /* synthetic */ TooOld copy$default(TooOld tooOld, long j9, long j10, int i9, Object obj) {
                if ((i9 & 1) != 0) {
                    j9 = tooOld.remote;
                }
                if ((i9 & 2) != 0) {
                    j10 = tooOld.local;
                }
                return tooOld.copy(j9, j10);
            }

            public final long component1() {
                return this.remote;
            }

            public final long component2() {
                return this.local;
            }

            public final TooOld copy(long j9, long j10) {
                return new TooOld(j9, j10);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TooOld)) {
                    return false;
                }
                TooOld tooOld = (TooOld) obj;
                return this.remote == tooOld.remote && this.local == tooOld.local;
            }

            public final long getLocal() {
                return this.local;
            }

            public final long getRemote() {
                return this.remote;
            }

            public int hashCode() {
                return Long.hashCode(this.local) + (Long.hashCode(this.remote) * 31);
            }

            public String toString() {
                return "TooOld(remote=" + this.remote + ", local=" + this.local + ")";
            }
        }

        private RemoteResult() {
        }

        public /* synthetic */ RemoteResult(e eVar) {
            this();
        }
    }

    public /* synthetic */ SiteRepository(Context context, e eVar) {
        this(context);
    }

    public static /* synthetic */ Site addSite$default(SiteRepository siteRepository, String str, String str2, String str3, String str4, boolean z8, String str5, int i9, Object obj) {
        if ((i9 & 16) != 0) {
            z8 = false;
        }
        boolean z9 = z8;
        if ((i9 & 32) != 0) {
            str5 = "drawer";
        }
        return siteRepository.addSite(str, str2, str3, str4, z9, str5);
    }

    private final List<Site> all() {
        return m.F0(this.homeUsers, m.F0(this.users, this.builtinSites));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (a7.n.m1(a7.j.V0(r4, androidx.lifecycle.j0.I), "b6f7d33fc63fc969091bbc4031e5fdd6fe83eea6e81385ad802804dfe4d97e68") != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void loadBuiltin() {
        byte[] bArr;
        boolean z8;
        Object S;
        Object S2;
        List sites;
        InputStream open;
        boolean z9 = false;
        try {
            open = this.context.getAssets().open("sites_builtin.json");
        } catch (Throwable unused) {
            bArr = new byte[0];
        }
        try {
            j.n(open);
            bArr = v0.j.t0(open);
            j.y(open, null);
            if (!n.t1("b6f7d33fc63fc969091bbc4031e5fdd6fe83eea6e81385ad802804dfe4d97e68")) {
                if (!(bArr.length == 0)) {
                    byte[] digest = MessageDigest.getInstance("SHA-256").digest(bArr);
                    j.q(digest, "digest(...)");
                }
                this.integrityOk = z9;
                z8 = this.integrityOk;
                List list = o.f5543b;
                if (z8) {
                    this.builtinSites = list;
                    this.builtinVersion = 0L;
                    return;
                }
                try {
                    b bVar = this.json;
                    String str = new String(bArr, a.f259a);
                    bVar.getClass();
                    S = (SiteConfig) bVar.a(SiteConfig.Companion.serializer(), str);
                } catch (Throwable th) {
                    S = v0.j.S(th);
                }
                if (S instanceof g) {
                    S = null;
                }
                SiteConfig siteConfig = (SiteConfig) S;
                try {
                    b bVar2 = this.json;
                    String v02 = v0.j.v0(this.remoteFile);
                    bVar2.getClass();
                    S2 = (SiteConfig) bVar2.a(SiteConfig.Companion.serializer(), v02);
                } catch (Throwable th2) {
                    S2 = v0.j.S(th2);
                }
                SiteConfig siteConfig2 = (SiteConfig) (S2 instanceof g ? null : S2);
                if ((siteConfig2 != null && siteConfig != null && siteConfig2.getVersion() >= siteConfig.getVersion()) || siteConfig == null) {
                    siteConfig = siteConfig2;
                }
                if (siteConfig != null && (sites = siteConfig.getSites()) != null) {
                    list = sites;
                }
                this.builtinSites = list;
                this.builtinVersion = siteConfig != null ? siteConfig.getVersion() : 0L;
                return;
            }
            z9 = true;
            this.integrityOk = z9;
            z8 = this.integrityOk;
            List list2 = o.f5543b;
            if (z8) {
            }
        } finally {
        }
    }

    private final List<Site> loadHomeUser() {
        Object S;
        if (!this.homeFile.exists()) {
            return new ArrayList();
        }
        try {
            b bVar = this.json;
            String v02 = v0.j.v0(this.homeFile);
            bVar.getClass();
            S = m.L0((Collection) bVar.a(new c(Site.Companion.serializer()), v02));
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        Object arrayList = new ArrayList();
        if (S instanceof g) {
            S = arrayList;
        }
        return (List) S;
    }

    private final List<Site> loadUser() {
        Object S;
        if (!this.userFile.exists()) {
            return new ArrayList();
        }
        try {
            b bVar = this.json;
            String v02 = v0.j.v0(this.userFile);
            bVar.getClass();
            S = m.L0((Collection) bVar.a(new c(Site.Companion.serializer()), v02));
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        Object arrayList = new ArrayList();
        if (S instanceof g) {
            S = arrayList;
        }
        return (List) S;
    }

    private final void persistHomeUser() {
        File file = new File(this.homeFile.getParentFile(), p.a.d(this.homeFile.getName(), ".tmp"));
        b bVar = this.json;
        List K0 = m.K0(this.homeUsers);
        bVar.getClass();
        v0.j.K0(file, bVar.b(new c(Site.Companion.serializer()), K0));
        if (file.renameTo(this.homeFile)) {
            return;
        }
        v0.j.K0(this.homeFile, v0.j.v0(file));
        file.delete();
    }

    private final void persistUser() {
        File file = new File(this.userFile.getParentFile(), p.a.d(this.userFile.getName(), ".tmp"));
        b bVar = this.json;
        List K0 = m.K0(this.users);
        bVar.getClass();
        v0.j.K0(file, bVar.b(new c(Site.Companion.serializer()), K0));
        if (file.renameTo(this.userFile)) {
            return;
        }
        v0.j.K0(this.userFile, v0.j.v0(file));
        file.delete();
    }

    public final Site addSite(String str, String str2, String str3, String str4, boolean z8, String str5) {
        Integer num;
        j.r(str, "name");
        j.r(str2, "url");
        j.r(str3, "icon");
        j.r(str4, "ua");
        j.r(str5, "scope");
        List<Site> list = j.f(str5, "home") ? this.homeUsers : this.users;
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(((Site) it.next()).getOrder());
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((Site) it.next()).getOrder());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        int intValue = (num != null ? num.intValue() : 0) + 1;
        String l8 = Long.toString(System.currentTimeMillis(), 36);
        f fVar = new f(0, 9);
        d dVar = v6.e.f11796b;
        j.r(dVar, "random");
        try {
            Site site = new Site("u_" + l8 + "_" + j.p0(dVar, fVar), str, str2, str3, j.f(str5, "home") ? "home" : "drawer", intValue, false, (String) null, str4, false, z8, (String) null, (String) null, (String) null, 14976, (e) null);
            list.add(site);
            if (j.f(str5, "home")) {
                persistHomeUser();
            } else {
                persistUser();
            }
            return site;
        } catch (IllegalArgumentException e5) {
            throw new NoSuchElementException(e5.getMessage());
        }
    }

    public final List<Site> allSitesForHome() {
        return homeUserSites();
    }

    public final RemoteResult applyRemoteConfig(String str) {
        Object S;
        j.r(str, "text");
        try {
            b bVar = this.json;
            bVar.getClass();
            S = (SiteConfig) bVar.a(SiteConfig.Companion.serializer(), str);
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (S instanceof g) {
            S = null;
        }
        SiteConfig siteConfig = (SiteConfig) S;
        if (siteConfig == null) {
            return RemoteResult.Invalid.INSTANCE;
        }
        if (siteConfig.getVersion() <= this.builtinVersion) {
            return new RemoteResult.TooOld(siteConfig.getVersion(), this.builtinVersion);
        }
        File file = new File(this.remoteFile.getParentFile(), p.a.d(this.remoteFile.getName(), ".tmp"));
        b bVar2 = this.json;
        bVar2.getClass();
        v0.j.K0(file, bVar2.b(SiteConfig.Companion.serializer(), siteConfig));
        if (!file.renameTo(this.remoteFile)) {
            v0.j.K0(this.remoteFile, v0.j.v0(file));
        }
        reload();
        return RemoteResult.Ok.INSTANCE;
    }

    public final List<Site> bottomSites() {
        return SiteMerge.INSTANCE.bottom(all());
    }

    public final int deleteDrawerSites(Set<String> set) {
        j.r(set, "ids");
        List<Site> list = this.users;
        int i9 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (set.contains(((Site) it.next()).getId()) && (i9 = i9 + 1) < 0) {
                    j5.e.j0();
                    throw null;
                }
            }
        }
        if (i9 > 0) {
            l.r0(this.users, new SiteRepository$deleteDrawerSites$1(set));
            persistUser();
        }
        return i9;
    }

    public final int deleteHomeSites(Set<String> set) {
        j.r(set, "ids");
        List<Site> list = this.homeUsers;
        int i9 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (set.contains(((Site) it.next()).getId()) && (i9 = i9 + 1) < 0) {
                    j5.e.j0();
                    throw null;
                }
            }
        }
        if (i9 > 0) {
            l.r0(this.homeUsers, new SiteRepository$deleteHomeSites$1(set));
            persistHomeUser();
        }
        return i9;
    }

    public final boolean deleteSite(String str) {
        j.r(str, "id");
        boolean r02 = l.r0(this.users, new SiteRepository$deleteSite$a$1(str));
        boolean r03 = l.r0(this.homeUsers, new SiteRepository$deleteSite$b$1(str));
        if (r02) {
            persistUser();
        }
        if (r03) {
            persistHomeUser();
        }
        return r02 || r03;
    }

    public final List<Site> drawerBuiltin() {
        return SiteMerge.INSTANCE.drawerBuiltin(all());
    }

    public final String exportJson() {
        b bVar = this.json;
        List K0 = m.K0(m.F0(this.homeUsers, this.users));
        bVar.getClass();
        return bVar.b(new c(Site.Companion.serializer()), K0);
    }

    public final Site find(String str) {
        Object obj;
        j.r(str, "id");
        Iterator<T> it = all().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (j.f(((Site) obj).getId(), str)) {
                break;
            }
        }
        return (Site) obj;
    }

    public final Site findByName(String str) {
        Object obj;
        j.r(str, "name");
        Iterator<T> it = all().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (j.f(((Site) obj).getName(), str)) {
                break;
            }
        }
        return (Site) obj;
    }

    public final Site findUser(String str) {
        Object obj;
        Object obj2;
        j.r(str, "id");
        Iterator<T> it = this.users.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (j.f(((Site) obj2).getId(), str)) {
                break;
            }
        }
        Site site = (Site) obj2;
        if (site != null) {
            return site;
        }
        Iterator<T> it2 = this.homeUsers.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (j.f(((Site) next).getId(), str)) {
                obj = next;
                break;
            }
        }
        return (Site) obj;
    }

    public final long getBuiltinVersion() {
        return this.builtinVersion;
    }

    public final boolean getIntegrityOk() {
        return this.integrityOk;
    }

    public final List<Site> groupedBuiltin() {
        List<Site> list = this.builtinSites;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!n.t1(((Site) obj).getGroup())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<Site> homeUserSites() {
        List<Site> all = all();
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            Site site = (Site) obj;
            if (!site.getBuiltin() && j.f(site.getSlot(), "home")) {
                arrayList.add(obj);
            }
        }
        return m.G0(arrayList, new Comparator() { // from class: com.huayuanshe.app.data.SiteRepository$homeUserSites$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t8, T t9) {
                return j.A(Integer.valueOf(((Site) t8).getOrder()), Integer.valueOf(((Site) t9).getOrder()));
            }
        });
    }

    public final int importJson(String str) {
        Object S;
        Site copy;
        j.r(str, "text");
        try {
            b bVar = this.json;
            bVar.getClass();
            S = (List) bVar.a(new c(Site.Companion.serializer()), str);
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        Integer num = null;
        if (S instanceof g) {
            S = null;
        }
        List<Site> list = (List) S;
        if (list == null) {
            return -1;
        }
        List<Site> list2 = this.users;
        ArrayList arrayList = new ArrayList(h6.j.p0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Site) it.next()).getUrl());
        }
        Set M0 = m.M0(arrayList);
        Iterator<T> it2 = this.users.iterator();
        if (it2.hasNext()) {
            num = Integer.valueOf(((Site) it2.next()).getOrder());
            while (it2.hasNext()) {
                Integer valueOf = Integer.valueOf(((Site) it2.next()).getOrder());
                if (num.compareTo(valueOf) < 0) {
                    num = valueOf;
                }
            }
        }
        int i9 = 0;
        int intValue = num != null ? num.intValue() : 0;
        for (Site site : list) {
            if (!site.getBuiltin() && !j.f(site.getSlot(), "bottom") && !M0.contains(site.getUrl())) {
                intValue++;
                List<Site> list3 = this.users;
                copy = site.copy((r30 & 1) != 0 ? site.id : "u_" + Long.toString(System.currentTimeMillis(), 36) + "_" + i9, (r30 & 2) != 0 ? site.name : null, (r30 & 4) != 0 ? site.url : null, (r30 & 8) != 0 ? site.icon : null, (r30 & 16) != 0 ? site.slot : "drawer", (r30 & 32) != 0 ? site.order : intValue, (r30 & 64) != 0 ? site.builtin : false, (r30 & 128) != 0 ? site.openMode : null, (r30 & 256) != 0 ? site.ua : null, (r30 & 512) != 0 ? site.allowJs : false, (r30 & 1024) != 0 ? site.needLogin : false, (r30 & 2048) != 0 ? site.tab : null, (r30 & 4096) != 0 ? site.desc : null, (r30 & 8192) != 0 ? site.group : null);
                list3.add(copy);
                i9++;
            }
        }
        if (i9 > 0) {
            persistUser();
        }
        return i9;
    }

    public final void moveTop(String str) {
        boolean z8;
        Object obj;
        Site copy;
        j.r(str, "id");
        List<Site> list = this.homeUsers;
        int i9 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (j.f(((Site) it.next()).getId(), str)) {
                    z8 = true;
                    break;
                }
            }
        }
        z8 = false;
        List<Site> list2 = z8 ? this.homeUsers : this.users;
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (j.f(((Site) obj).getId(), str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Site site = (Site) obj;
        if (site == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (!j.f(((Site) obj2).getId(), str)) {
                arrayList.add(obj2);
            }
        }
        ArrayList F0 = m.F0(arrayList, j5.e.H(site));
        ArrayList arrayList2 = new ArrayList(h6.j.p0(F0, 10));
        Iterator it3 = F0.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            int i10 = i9 + 1;
            if (i9 < 0) {
                j5.e.k0();
                throw null;
            }
            copy = r9.copy((r30 & 1) != 0 ? r9.id : null, (r30 & 2) != 0 ? r9.name : null, (r30 & 4) != 0 ? r9.url : null, (r30 & 8) != 0 ? r9.icon : null, (r30 & 16) != 0 ? r9.slot : null, (r30 & 32) != 0 ? r9.order : i10, (r30 & 64) != 0 ? r9.builtin : false, (r30 & 128) != 0 ? r9.openMode : null, (r30 & 256) != 0 ? r9.ua : null, (r30 & 512) != 0 ? r9.allowJs : false, (r30 & 1024) != 0 ? r9.needLogin : false, (r30 & 2048) != 0 ? r9.tab : null, (r30 & 4096) != 0 ? r9.desc : null, (r30 & 8192) != 0 ? ((Site) next).group : null);
            arrayList2.add(copy);
            i9 = i10;
        }
        list2.clear();
        list2.addAll(arrayList2);
        if (z8) {
            persistHomeUser();
        } else {
            persistUser();
        }
    }

    public final void reload() {
        loadBuiltin();
        this.users = loadUser();
        this.homeUsers = loadHomeUser();
    }

    public final void reorder(List<String> list) {
        j.r(list, "ids");
        List<Site> reordered = SiteMerge.INSTANCE.reordered(this.users, list);
        this.users.clear();
        this.users.addAll(reordered);
        persistUser();
    }

    public final void reorderHome(List<String> list) {
        j.r(list, "ids");
        List<Site> reordered = SiteMerge.INSTANCE.reordered(this.homeUsers, list);
        this.homeUsers.clear();
        this.homeUsers.addAll(reordered);
        persistHomeUser();
    }

    public final List<Site> sitesForTab(String str) {
        j.r(str, "tab");
        List<Site> all = all();
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            if (j.f(((Site) obj).getTab(), str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int totalCount() {
        return this.homeUsers.size() + this.users.size() + this.builtinSites.size();
    }

    public final boolean updateSite(Site site) {
        int i9;
        j.r(site, "site");
        Iterator<Site> it = this.users.iterator();
        int i10 = 0;
        while (true) {
            i9 = -1;
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (j.f(it.next().getId(), site.getId())) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            this.users.set(i10, site);
            persistUser();
            return true;
        }
        Iterator<Site> it2 = this.homeUsers.iterator();
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (j.f(it2.next().getId(), site.getId())) {
                i9 = i11;
                break;
            }
            i11++;
        }
        if (i9 < 0) {
            return false;
        }
        this.homeUsers.set(i9, site);
        persistHomeUser();
        return true;
    }

    public final int userCount() {
        return this.homeUsers.size() + this.users.size();
    }

    public final List<Site> userSites() {
        return SiteMerge.INSTANCE.userSites(all());
    }

    private SiteRepository(Context context) {
        this.context = context;
        this.json = c7.d.u(SiteRepository$json$1.INSTANCE);
        this.userFile = new File(context.getFilesDir(), "sites_user.json");
        this.homeFile = new File(context.getFilesDir(), "sites_user_home.json");
        this.remoteFile = new File(context.getFilesDir(), "sites_builtin_remote.json");
        this.integrityOk = true;
        this.builtinSites = o.f5543b;
        this.users = new ArrayList();
        this.homeUsers = new ArrayList();
        reload();
    }
}
