package defpackage;

import android.content.res.Resources;

/* renamed from: Tv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2062Tv0 {
    public final Resources.Theme a;
    public final int b;

    public C2062Tv0(Resources.Theme theme, int i) {
        this.a = theme;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2062Tv0)) {
            return false;
        }
        C2062Tv0 c2062Tv0 = (C2062Tv0) obj;
        return TX2.b(this.a, c2062Tv0.a) && this.b == c2062Tv0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.a);
        sb.append(", id=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
