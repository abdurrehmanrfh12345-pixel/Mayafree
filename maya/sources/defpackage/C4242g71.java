package defpackage;

import android.net.Uri;

/* renamed from: g71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4242g71 {
    public final String a;
    public final Uri b;
    public final EnumC3991f71 c;
    public final String d;
    public final long e;

    public C4242g71(String str, Uri uri, EnumC3991f71 enumC3991f71, String str2, long j) {
        this.a = str;
        this.b = uri;
        this.c = enumC3991f71;
        this.d = str2;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4242g71)) {
            return false;
        }
        C4242g71 c4242g71 = (C4242g71) obj;
        return TX2.b(this.a, c4242g71.a) && TX2.b(this.b, c4242g71.b) && this.c == c4242g71.c && TX2.b(this.d, c4242g71.d) && this.e == c4242g71.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC2628Zg2.i((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaItem(name=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", mimeType=");
        sb.append(this.d);
        sb.append(", dateModified=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
