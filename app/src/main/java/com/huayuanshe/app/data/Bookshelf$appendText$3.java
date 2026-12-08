package com.huayuanshe.app.data;

import com.huayuanshe.app.data.Bookshelf;
import s6.l;
import t5.j;
import t6.h;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Bookshelf$appendText$3 extends h implements l {
    final /* synthetic */ int $extraChapters;
    final /* synthetic */ int $newSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bookshelf$appendText$3(int i9, int i10) {
        super(1);
        this.$newSize = i9;
        this.$extraChapters = i10;
    }

    @Override // s6.l
    public final Bookshelf.Book invoke(Bookshelf.Book book) {
        j.r(book, "it");
        return Bookshelf.Book.copy$default(book, null, null, null, 0L, this.$newSize, 0.0f, 0, null, null, null, null, book.getFetched() + this.$extraChapters, 0, 0L, 14319, null);
    }
}
