package defpackage;

/* renamed from: Sr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1942Sr0 {
    public final String a;
    public final boolean b;
    public final InterfaceC0772Hk1 c;
    public final InterfaceC7403sl1 d;
    public final long e;
    public final InterfaceC2639Zj1 f;
    public final EnumC5169jp1 g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final EnumC2046Tr0 m;

    public C1942Sr0(String str, boolean z, InterfaceC0772Hk1 interfaceC0772Hk1, InterfaceC7403sl1 interfaceC7403sl1, long j, InterfaceC2639Zj1 interfaceC2639Zj1, EnumC5169jp1 enumC5169jp1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, EnumC2046Tr0 enumC2046Tr0) {
        this.a = str;
        this.b = z;
        this.c = interfaceC0772Hk1;
        this.d = interfaceC7403sl1;
        this.e = j;
        this.f = interfaceC2639Zj1;
        this.g = enumC5169jp1;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = z6;
        this.m = enumC2046Tr0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1942Sr0)) {
            return false;
        }
        C1942Sr0 c1942Sr0 = (C1942Sr0) obj;
        return TX2.b(this.a, c1942Sr0.a) && this.b == c1942Sr0.b && TX2.b(this.c, c1942Sr0.c) && TX2.b(this.d, c1942Sr0.d) && this.e == c1942Sr0.e && TX2.b(this.f, c1942Sr0.f) && this.g == c1942Sr0.g && this.h == c1942Sr0.h && this.i == c1942Sr0.i && this.j == c1942Sr0.j && this.k == c1942Sr0.k && this.l == c1942Sr0.l && this.m == c1942Sr0.m;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
        InterfaceC0772Hk1 interfaceC0772Hk1 = this.c;
        int b = YK1.b(this.e, (this.d.hashCode() + ((h + (interfaceC0772Hk1 == null ? 0 : interfaceC0772Hk1.hashCode())) * 31)) * 31, 31);
        InterfaceC2639Zj1 interfaceC2639Zj1 = this.f;
        return this.m.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h((this.g.hashCode() + ((b + (interfaceC2639Zj1 != null ? interfaceC2639Zj1.hashCode() : 0)) * 31)) * 31, 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l);
    }

    public final String toString() {
        return "Facts(storedVoice=" + this.a + ", tierAllows=" + this.b + ", support=" + this.c + ", pack=" + this.d + ", packBytes=" + this.e + ", speed=" + this.f + ", key=" + this.g + ", hasServerKey=" + this.h + ", ownPack=" + this.i + ", earlier=" + this.j + ", updateOffered=" + this.k + ", announceAllows=" + this.l + ", planVoice=" + this.m + ")";
    }
}
