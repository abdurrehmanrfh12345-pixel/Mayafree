package defpackage;

import java.util.Locale;

/* renamed from: yL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8798yL0 {
    public final BL0 a;

    static {
        AbstractC8548xL0.a(new Locale[0]);
    }

    public C8798yL0(BL0 bl0) {
        this.a = bl0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8798yL0) {
            if (this.a.equals(((C8798yL0) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
