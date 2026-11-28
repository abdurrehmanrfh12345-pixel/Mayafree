package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: vz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8208vz0 {
    public final List a;
    public final boolean b;

    public C8208vz0(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8208vz0)) {
            return false;
        }
        C8208vz0 c8208vz0 = (C8208vz0) obj;
        return TX2.b(this.a, c8208vz0.a) && this.b == c8208vz0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Decoded(entries=" + this.a + ", healed=" + this.b + ")";
    }
}
