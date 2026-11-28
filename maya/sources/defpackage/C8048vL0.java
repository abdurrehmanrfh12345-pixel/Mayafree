package defpackage;

import java.util.Locale;

/* renamed from: vL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8048vL0 {
    public final Locale a;

    public C8048vL0(Locale locale) {
        this.a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C8048vL0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return TX2.b(this.a.toLanguageTag(), ((C8048vL0) obj).a.toLanguageTag());
    }

    public final int hashCode() {
        return this.a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.a.toLanguageTag();
    }
}
