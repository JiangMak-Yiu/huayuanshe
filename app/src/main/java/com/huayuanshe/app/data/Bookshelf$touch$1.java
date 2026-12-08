package com.huayuanshe.app.data;

import com.huayuanshe.app.data.Bookshelf;
import s6.l;
import t5.j;
import t6.h;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Bookshelf$touch$1 extends h implements l {
    public static final Bookshelf$touch$1 INSTANCE = new Bookshelf$touch$1();

    public Bookshelf$touch$1() {
        super(1);
    }

    @Override // s6.l
    public final Bookshelf.Book invoke(Bookshelf.Book book) {
        j.r(book, "it");
        return Bookshelf.Book.copy$default(book, null, null, null, 0L, 0, 0.0f, 0, null, null, null, null, 0, 0, System.currentTimeMillis(), 8191, null);
    }
}
