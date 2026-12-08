package com.huayuanshe.app.data;

import a7.o;
import com.huayuanshe.app.data.Bookshelf;
import s6.l;
import t5.j;
import t6.h;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Bookshelf$rename$1 extends h implements l {
    final /* synthetic */ String $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bookshelf$rename$1(String str) {
        super(1);
        this.$t = str;
    }

    @Override // s6.l
    public final Bookshelf.Book invoke(Bookshelf.Book book) {
        j.r(book, "it");
        return Bookshelf.Book.copy$default(book, null, o.b2(60, this.$t), null, 0L, 0, 0.0f, 0, null, null, null, null, 0, 0, 0L, 16381, null);
    }
}
