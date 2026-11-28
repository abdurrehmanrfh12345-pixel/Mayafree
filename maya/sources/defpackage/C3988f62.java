package defpackage;

import java.util.Arrays;

/* renamed from: f62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3988f62 {
    public static final C3988f62 c = new C3988f62(8, 0);
    public final int a;
    public final int b;

    public C3988f62(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final String a() {
        return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)}, 2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3988f62)) {
            return false;
        }
        C3988f62 c3988f62 = (C3988f62) obj;
        return this.a == c3988f62.a && this.b == c3988f62.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TimeOfDay(hour=");
        sb.append(this.a);
        sb.append(", minute=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
