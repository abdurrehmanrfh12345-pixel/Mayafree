package defpackage;

/* loaded from: classes.dex */
public final class WL0 {
    public static final WL0 e = new WL0(false, false, false, "off");
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final String d;

    public WL0(boolean z, boolean z2, boolean z3, String str) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WL0)) {
            return false;
        }
        WL0 wl0 = (WL0) obj;
        return this.a == wl0.a && this.b == wl0.b && this.c == wl0.c && TX2.b(this.d, wl0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(appLockOn=");
        sb.append(this.a);
        sb.append(", privateSession=");
        sb.append(this.b);
        sb.append(", inApp=");
        sb.append(this.c);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
