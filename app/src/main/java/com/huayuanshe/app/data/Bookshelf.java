package com.huayuanshe.app.data;

import a7.a;
import a7.n;
import a7.o;
import android.content.Context;
import android.support.v4.media.c;
import c7.d;
import c7.t;
import g6.f;
import g6.g;
import g6.h;
import g6.u;
import h6.l;
import h6.m;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import m7.q0;
import n7.b;
import q7.b0;
import q7.d0;
import q7.v;
import q7.x;
import t5.j;
import t6.e;
import u7.i;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Bookshelf {
    public static final Bookshelf INSTANCE = new Bookshelf();
    private static final b json = d.u(Bookshelf$json$1.INSTANCE);

    public static final class Book {
        public static final Companion Companion = new Companion(null);
        private final long addedAt;
        private final String author;
        private final String cover;
        private final int fetched;
        private final String file;
        private final String id;
        private final String intro;
        private final int lastChapter;
        private final long lastReadAt;
        private final float progress;
        private final int sizeChars;
        private final String source;
        private final String title;
        private final int total;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(e eVar) {
                this();
            }

            public final KSerializer serializer() {
                return Bookshelf$Book$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Book(int i9, String str, String str2, String str3, long j9, int i10, float f9, int i11, String str4, String str5, String str6, String str7, int i12, int i13, long j10, q0 q0Var) {
            if (31 != (i9 & 31)) {
                t.a0(i9, 31, Bookshelf$Book$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.id = str;
            this.title = str2;
            this.file = str3;
            this.addedAt = j9;
            this.sizeChars = i10;
            this.progress = (i9 & 32) == 0 ? 0.0f : f9;
            if ((i9 & 64) == 0) {
                this.lastChapter = 0;
            } else {
                this.lastChapter = i11;
            }
            if ((i9 & 128) == 0) {
                this.author = "";
            } else {
                this.author = str4;
            }
            if ((i9 & 256) == 0) {
                this.intro = "";
            } else {
                this.intro = str5;
            }
            if ((i9 & 512) == 0) {
                this.cover = "";
            } else {
                this.cover = str6;
            }
            if ((i9 & 1024) == 0) {
                this.source = "";
            } else {
                this.source = str7;
            }
            if ((i9 & 2048) == 0) {
                this.fetched = 0;
            } else {
                this.fetched = i12;
            }
            if ((i9 & 4096) == 0) {
                this.total = 0;
            } else {
                this.total = i13;
            }
            this.lastReadAt = (i9 & 8192) == 0 ? 0L : j10;
        }

        public static /* synthetic */ Book copy$default(Book book, String str, String str2, String str3, long j9, int i9, float f9, int i10, String str4, String str5, String str6, String str7, int i11, int i12, long j10, int i13, Object obj) {
            return book.copy((i13 & 1) != 0 ? book.id : str, (i13 & 2) != 0 ? book.title : str2, (i13 & 4) != 0 ? book.file : str3, (i13 & 8) != 0 ? book.addedAt : j9, (i13 & 16) != 0 ? book.sizeChars : i9, (i13 & 32) != 0 ? book.progress : f9, (i13 & 64) != 0 ? book.lastChapter : i10, (i13 & 128) != 0 ? book.author : str4, (i13 & 256) != 0 ? book.intro : str5, (i13 & 512) != 0 ? book.cover : str6, (i13 & 1024) != 0 ? book.source : str7, (i13 & 2048) != 0 ? book.fetched : i11, (i13 & 4096) != 0 ? book.total : i12, (i13 & 8192) != 0 ? book.lastReadAt : j10);
        }

        public static final void write$Self$app_release(Book book, l7.b bVar, SerialDescriptor serialDescriptor) {
            d dVar = (d) bVar;
            dVar.W(serialDescriptor, 0, book.id);
            dVar.W(serialDescriptor, 1, book.title);
            dVar.W(serialDescriptor, 2, book.file);
            dVar.U(serialDescriptor, 3, book.addedAt);
            dVar.T(4, book.sizeChars, serialDescriptor);
            if (dVar.o(serialDescriptor) || Float.compare(book.progress, 0.0f) != 0) {
                float f9 = book.progress;
                dVar.R(serialDescriptor, 5);
                dVar.f(f9);
            }
            if (dVar.o(serialDescriptor) || book.lastChapter != 0) {
                dVar.T(6, book.lastChapter, serialDescriptor);
            }
            if (dVar.o(serialDescriptor) || !j.f(book.author, "")) {
                dVar.W(serialDescriptor, 7, book.author);
            }
            if (dVar.o(serialDescriptor) || !j.f(book.intro, "")) {
                dVar.W(serialDescriptor, 8, book.intro);
            }
            if (dVar.o(serialDescriptor) || !j.f(book.cover, "")) {
                dVar.W(serialDescriptor, 9, book.cover);
            }
            if (dVar.o(serialDescriptor) || !j.f(book.source, "")) {
                dVar.W(serialDescriptor, 10, book.source);
            }
            if (dVar.o(serialDescriptor) || book.fetched != 0) {
                dVar.T(11, book.fetched, serialDescriptor);
            }
            if (dVar.o(serialDescriptor) || book.total != 0) {
                dVar.T(12, book.total, serialDescriptor);
            }
            if (dVar.o(serialDescriptor) || book.lastReadAt != 0) {
                dVar.U(serialDescriptor, 13, book.lastReadAt);
            }
        }

        public final String component1() {
            return this.id;
        }

        public final String component10() {
            return this.cover;
        }

        public final String component11() {
            return this.source;
        }

        public final int component12() {
            return this.fetched;
        }

        public final int component13() {
            return this.total;
        }

        public final long component14() {
            return this.lastReadAt;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.file;
        }

        public final long component4() {
            return this.addedAt;
        }

        public final int component5() {
            return this.sizeChars;
        }

        public final float component6() {
            return this.progress;
        }

        public final int component7() {
            return this.lastChapter;
        }

        public final String component8() {
            return this.author;
        }

        public final String component9() {
            return this.intro;
        }

        public final Book copy(String str, String str2, String str3, long j9, int i9, float f9, int i10, String str4, String str5, String str6, String str7, int i11, int i12, long j10) {
            j.r(str, "id");
            j.r(str2, "title");
            j.r(str3, "file");
            j.r(str4, "author");
            j.r(str5, "intro");
            j.r(str6, "cover");
            j.r(str7, "source");
            return new Book(str, str2, str3, j9, i9, f9, i10, str4, str5, str6, str7, i11, i12, j10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Book)) {
                return false;
            }
            Book book = (Book) obj;
            return j.f(this.id, book.id) && j.f(this.title, book.title) && j.f(this.file, book.file) && this.addedAt == book.addedAt && this.sizeChars == book.sizeChars && Float.compare(this.progress, book.progress) == 0 && this.lastChapter == book.lastChapter && j.f(this.author, book.author) && j.f(this.intro, book.intro) && j.f(this.cover, book.cover) && j.f(this.source, book.source) && this.fetched == book.fetched && this.total == book.total && this.lastReadAt == book.lastReadAt;
        }

        public final long getAddedAt() {
            return this.addedAt;
        }

        public final String getAuthor() {
            return this.author;
        }

        public final String getCover() {
            return this.cover;
        }

        public final int getFetched() {
            return this.fetched;
        }

        public final String getFile() {
            return this.file;
        }

        public final String getId() {
            return this.id;
        }

        public final String getIntro() {
            return this.intro;
        }

        public final int getLastChapter() {
            return this.lastChapter;
        }

        public final long getLastReadAt() {
            return this.lastReadAt;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final int getSizeChars() {
            return this.sizeChars;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return Long.hashCode(this.lastReadAt) + c.b(this.total, c.b(this.fetched, c.c(this.source, c.c(this.cover, c.c(this.intro, c.c(this.author, c.b(this.lastChapter, (Float.hashCode(this.progress) + c.b(this.sizeChars, (Long.hashCode(this.addedAt) + c.c(this.file, c.c(this.title, this.id.hashCode() * 31, 31), 31)) * 31, 31)) * 31, 31), 31), 31), 31), 31), 31), 31);
        }

        public String toString() {
            return "Book(id=" + this.id + ", title=" + this.title + ", file=" + this.file + ", addedAt=" + this.addedAt + ", sizeChars=" + this.sizeChars + ", progress=" + this.progress + ", lastChapter=" + this.lastChapter + ", author=" + this.author + ", intro=" + this.intro + ", cover=" + this.cover + ", source=" + this.source + ", fetched=" + this.fetched + ", total=" + this.total + ", lastReadAt=" + this.lastReadAt + ")";
        }

        public Book(String str, String str2, String str3, long j9, int i9, float f9, int i10, String str4, String str5, String str6, String str7, int i11, int i12, long j10) {
            j.r(str, "id");
            j.r(str2, "title");
            j.r(str3, "file");
            j.r(str4, "author");
            j.r(str5, "intro");
            j.r(str6, "cover");
            j.r(str7, "source");
            this.id = str;
            this.title = str2;
            this.file = str3;
            this.addedAt = j9;
            this.sizeChars = i9;
            this.progress = f9;
            this.lastChapter = i10;
            this.author = str4;
            this.intro = str5;
            this.cover = str6;
            this.source = str7;
            this.fetched = i11;
            this.total = i12;
            this.lastReadAt = j10;
        }

        public /* synthetic */ Book(String str, String str2, String str3, long j9, int i9, float f9, int i10, String str4, String str5, String str6, String str7, int i11, int i12, long j10, int i13, e eVar) {
            this(str, str2, str3, j9, i9, (i13 & 32) != 0 ? 0.0f : f9, (i13 & 64) != 0 ? 0 : i10, (i13 & 128) != 0 ? "" : str4, (i13 & 256) != 0 ? "" : str5, (i13 & 512) != 0 ? "" : str6, (i13 & 1024) != 0 ? "" : str7, (i13 & 2048) != 0 ? 0 : i11, (i13 & 4096) != 0 ? 0 : i12, (i13 & 8192) != 0 ? 0L : j10);
        }
    }

    private Bookshelf() {
    }

    public static /* synthetic */ Book import$default(Bookshelf bookshelf, Context context, String str, byte[] bArr, String str2, String str3, String str4, int i9, int i10, int i11, Object obj) {
        return bookshelf.m1import(context, str, bArr, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? "" : str4, (i11 & 64) != 0 ? 0 : i9, (i11 & 128) != 0 ? 0 : i10);
    }

    private final File metaFile(Context context) {
        return new File(dir(context), "books.json");
    }

    private final void save(Context context, List<Book> list) {
        File metaFile = metaFile(context);
        b bVar = json;
        bVar.getClass();
        v0.j.K0(metaFile, bVar.b(new m7.c(Book.Companion.serializer()), list));
    }

    public final Book appendText(Context context, Book book, String str, int i9) {
        Object S;
        j.r(context, "context");
        j.r(book, "book");
        j.r(str, "extra");
        if (n.t1(str)) {
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(dir(context), book.getFile()), true);
            try {
                byte[] bytes = str.getBytes(a.f259a);
                j.q(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                j.y(fileOutputStream, null);
                S = u.f5284a;
            } finally {
            }
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (h.a(S) != null) {
            return null;
        }
        return update(context, book.getId(), new Bookshelf$appendText$3(str.length() + book.getSizeChars(), i9));
    }

    public final File coverFile(Context context, Book book) {
        j.r(context, "context");
        j.r(book, "book");
        if (n.t1(book.getCover())) {
            return null;
        }
        File file = new File(dir(context), book.getCover());
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [g6.g] */
    public final String decode(byte[] bArr) {
        String str;
        j.r(bArr, "bytes");
        String str2 = new String(bArr, a.f259a);
        int min = Math.min(str2.length(), 200000);
        if (min == 0) {
            return str2;
        }
        int i9 = 0;
        for (int q12 = n.q1(str2, (char) 65533, 0, false, 6); q12 >= 0 && q12 < min; q12 = n.q1(str2, (char) 65533, q12 + 1, false, 4)) {
            i9++;
        }
        if (i9 * 100 <= min) {
            return str2;
        }
        try {
            Charset forName = Charset.forName("GBK");
            j.q(forName, "forName(...)");
            str = new String(bArr, forName);
        } catch (Throwable th) {
            str = v0.j.S(th);
        }
        if (!(str instanceof g)) {
            str2 = str;
        }
        return str2;
    }

    public final boolean delete(Context context, String str) {
        Object obj;
        j.r(context, "context");
        j.r(str, "id");
        ArrayList L0 = m.L0(list(context));
        Iterator it = L0.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (j.f(((Book) obj).getId(), str)) {
                break;
            }
        }
        Book book = (Book) obj;
        if (book == null) {
            return false;
        }
        new File(dir(context), book.getFile()).delete();
        l.r0(L0, new Bookshelf$delete$1(str));
        save(context, L0);
        return true;
    }

    public final File dir(Context context) {
        j.r(context, "context");
        File file = new File(context.getFilesDir(), "books");
        file.mkdirs();
        return file;
    }

    public final Book find(Context context, String str) {
        Object obj;
        j.r(context, "context");
        j.r(str, "id");
        Iterator<T> it = list(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (j.f(((Book) obj).getId(), str)) {
                break;
            }
        }
        return (Book) obj;
    }

    /* renamed from: import, reason: not valid java name */
    public final Book m1import(Context context, String str, byte[] bArr, String str2, String str3, String str4, int i9, int i10) {
        j.r(context, "context");
        j.r(str, "title");
        j.r(bArr, "bytes");
        j.r(str2, "author");
        j.r(str3, "intro");
        j.r(str4, "source");
        String i11 = p.a.i("b_", Long.toString(System.currentTimeMillis(), 36));
        String d9 = p.a.d(i11, ".txt");
        v0.j.J0(new File(dir(context), d9), bArr);
        Book book = new Book(i11, o.b2(60, str), d9, System.currentTimeMillis(), decode(bArr).length(), 0.0f, 0, o.b2(40, str2), o.b2(500, str3), (String) null, str4, i9, i10, 0L, 8800, (e) null);
        save(context, m.E0(book, list(context)));
        return book;
    }

    public final f importFromUrl(Context context, String str, v vVar) {
        j.r(context, "context");
        j.r(str, "url");
        j.r(vVar, "client");
        try {
            x xVar = new x();
            xVar.d(str);
            b0 c6 = new i(vVar, xVar.a(), false).c();
            try {
                if (!c6.b()) {
                    f fVar = new f(null, "HTTP " + c6.f10010j);
                    j.y(c6, null);
                    return fVar;
                }
                d0 d0Var = c6.f10012s;
                if (d0Var == null) {
                    f fVar2 = new f(null, "空响应");
                    j.y(c6, null);
                    return fVar2;
                }
                byte[] a9 = d0Var.a();
                String T1 = n.T1(n.Q1(str, '/', str));
                if (n.t1(T1)) {
                    T1 = "未命名";
                }
                f fVar3 = new f(import$default(INSTANCE, context, T1, a9, null, null, null, 0, 0, 248, null), "");
                j.y(c6, null);
                return fVar3;
            } finally {
            }
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "下载失败";
            }
            return new f(null, message);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [g6.g] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    public final List<Book> list(Context context) {
        h6.o oVar;
        j.r(context, "context");
        File metaFile = metaFile(context);
        boolean exists = metaFile.exists();
        h6.o oVar2 = h6.o.f5543b;
        if (!exists) {
            return oVar2;
        }
        try {
            b bVar = json;
            String v02 = v0.j.v0(metaFile);
            bVar.getClass();
            oVar = (List) bVar.a(new m7.c(Book.Companion.serializer()), v02);
        } catch (Throwable th) {
            oVar = v0.j.S(th);
        }
        if (!(oVar instanceof g)) {
            oVar2 = oVar;
        }
        return oVar2;
    }

    public final String readFile(Context context, Book book) {
        j.r(context, "context");
        j.r(book, "book");
        return decode(v0.j.s0(new File(dir(context), book.getFile())));
    }

    public final boolean rename(Context context, String str, String str2) {
        j.r(context, "context");
        j.r(str, "id");
        j.r(str2, "newTitle");
        String obj = n.V1(str2).toString();
        return ((obj.length() == 0) || update(context, str, new Bookshelf$rename$1(obj)) == null) ? false : true;
    }

    public final String saveCover(Context context, String str, byte[] bArr) {
        Object S;
        j.r(context, "context");
        j.r(str, "id");
        j.r(bArr, "bytes");
        if (bArr.length < 200) {
            return null;
        }
        String n8 = c.n("cover_", str, ".img");
        try {
            v0.j.J0(new File(dir(context), n8), bArr);
            S = u.f5284a;
        } catch (Throwable th) {
            S = v0.j.S(th);
        }
        if (h.a(S) != null) {
            return null;
        }
        update(context, str, new Bookshelf$saveCover$3(n8));
        return n8;
    }

    public final void setProgress(Context context, String str, float f9, int i9) {
        j.r(context, "context");
        j.r(str, "id");
        ArrayList L0 = m.L0(list(context));
        Iterator it = L0.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (j.f(((Book) it.next()).getId(), str)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        L0.set(i10, Book.copy$default((Book) L0.get(i10), null, null, null, 0L, 0, f9, i9, null, null, null, null, 0, 0, System.currentTimeMillis(), 8095, null));
        save(context, L0);
    }

    public final void touch(Context context, String str) {
        j.r(context, "context");
        j.r(str, "id");
        update(context, str, Bookshelf$touch$1.INSTANCE);
    }

    public final Book update(Context context, String str, s6.l lVar) {
        j.r(context, "context");
        j.r(str, "id");
        j.r(lVar, "block");
        ArrayList L0 = m.L0(list(context));
        Iterator it = L0.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            }
            if (j.f(((Book) it.next()).getId(), str)) {
                break;
            }
            i9++;
        }
        if (i9 < 0) {
            return null;
        }
        Book book = (Book) lVar.invoke(L0.get(i9));
        L0.set(i9, book);
        save(context, L0);
        return book;
    }
}
