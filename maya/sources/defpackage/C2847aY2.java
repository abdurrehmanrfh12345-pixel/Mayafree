package defpackage;

import android.os.Parcel;

/* renamed from: aY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2847aY2 extends AbstractC5785mH2 {
    public final InterfaceC8930ys0 h(BinderC3387ci1 binderC3387ci1, String str, int i) {
        Parcel c = c();
        BK2.c(c, binderC3387ci1);
        c.writeString(str);
        c.writeInt(i);
        Parcel b = b(c, 2);
        InterfaceC8930ys0 h = BinderC3387ci1.h(b.readStrongBinder());
        b.recycle();
        return h;
    }

    public final InterfaceC8930ys0 i(BinderC3387ci1 binderC3387ci1, String str, int i, BinderC3387ci1 binderC3387ci12) {
        Parcel c = c();
        BK2.c(c, binderC3387ci1);
        c.writeString(str);
        c.writeInt(i);
        BK2.c(c, binderC3387ci12);
        Parcel b = b(c, 8);
        InterfaceC8930ys0 h = BinderC3387ci1.h(b.readStrongBinder());
        b.recycle();
        return h;
    }

    public final InterfaceC8930ys0 j(BinderC3387ci1 binderC3387ci1, String str, int i) {
        Parcel c = c();
        BK2.c(c, binderC3387ci1);
        c.writeString(str);
        c.writeInt(i);
        Parcel b = b(c, 4);
        InterfaceC8930ys0 h = BinderC3387ci1.h(b.readStrongBinder());
        b.recycle();
        return h;
    }

    public final InterfaceC8930ys0 k(BinderC3387ci1 binderC3387ci1, String str, boolean z, long j) {
        Parcel c = c();
        BK2.c(c, binderC3387ci1);
        c.writeString(str);
        c.writeInt(z ? 1 : 0);
        c.writeLong(j);
        Parcel b = b(c, 7);
        InterfaceC8930ys0 h = BinderC3387ci1.h(b.readStrongBinder());
        b.recycle();
        return h;
    }
}
