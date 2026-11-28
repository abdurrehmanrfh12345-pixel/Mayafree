package defpackage;

import java.util.Set;

/* renamed from: kH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5282kH extends SZ2 {
    public final Set c;

    public C5282kH(Set set) {
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5282kH) && TX2.b(this.c, ((C5282kH) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "PlayOneOf(ucis=" + this.c + ")";
    }
}
