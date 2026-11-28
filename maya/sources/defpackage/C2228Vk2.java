package defpackage;

import java.util.List;

/* renamed from: Vk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2228Vk2 {
    public final C9119zd a;
    public final C6655pl2 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final PW g;
    public final HD0 h;
    public final InterfaceC0119Bd0 i;
    public final long j;

    public C2228Vk2(C9119zd c9119zd, C6655pl2 c6655pl2, List list, int i, boolean z, int i2, PW pw, HD0 hd0, InterfaceC0119Bd0 interfaceC0119Bd0, long j) {
        this.a = c9119zd;
        this.b = c6655pl2;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = pw;
        this.h = hd0;
        this.i = interfaceC0119Bd0;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2228Vk2)) {
            return false;
        }
        C2228Vk2 c2228Vk2 = (C2228Vk2) obj;
        return TX2.b(this.a, c2228Vk2.a) && TX2.b(this.b, c2228Vk2.b) && TX2.b(this.c, c2228Vk2.c) && this.d == c2228Vk2.d && this.e == c2228Vk2.e && EO2.a(this.f, c2228Vk2.f) && TX2.b(this.g, c2228Vk2.g) && this.h == c2228Vk2.h && TX2.b(this.i, c2228Vk2.i) && JQ.c(this.j, c2228Vk2.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + IB0.d(this.f, AbstractC2628Zg2.h((AbstractC8232w42.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + ((Object) EO2.h(this.f)) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + ((Object) JQ.l(this.j)) + ')';
    }
}
