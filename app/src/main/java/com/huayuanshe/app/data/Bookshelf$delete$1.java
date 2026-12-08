package com.huayuanshe.app.data;

import com.huayuanshe.app.data.Bookshelf;
import s6.l;
import t5.j;
import t6.h;

/* loaded from: /root/hys/unzip/classes.dex */
public final class Bookshelf$delete$1 extends h implements l {
    final /* synthetic */ String $id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bookshelf$delete$1(String str) {
        super(1);
        this.$id = str;
    }

    @Override // s6.l
    public final Boolean invoke(Bookshelf.Book book) {
        j.r(book, "it");
        return Boolean.valueOf(j.f(book.getId(), this.$id));
    }
}
