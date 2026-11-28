package defpackage;

/* renamed from: Ht0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0807Ht0 extends AbstractC1015Jt0 {
    public final String a;
    public final boolean b;
    public final EnumC1430Nt0 c;

    public C0807Ht0(String str, boolean z, EnumC1430Nt0 enumC1430Nt0) {
        this.a = str;
        this.b = z;
        this.c = enumC1430Nt0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0807Ht0)) {
            return false;
        }
        C0807Ht0 c0807Ht0 = (C0807Ht0) obj;
        return TX2.b(this.a, c0807Ht0.a) && this.b == c0807Ht0.b && this.c == c0807Ht0.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Error(reason=" + this.a + ", rateLimited=" + this.b + ", trouble=" + this.c + ")";
    }

    public /* synthetic */ C0807Ht0(String str, boolean z) {
        this(str, z, EnumC1430Nt0.Q);
    }
}
