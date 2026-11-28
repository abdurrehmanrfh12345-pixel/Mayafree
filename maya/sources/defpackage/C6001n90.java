package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: n90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6001n90 {
    public final List a;
    public final boolean b;

    public C6001n90(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6001n90)) {
            return false;
        }
        C6001n90 c6001n90 = (C6001n90) obj;
        return TX2.b(this.a, c6001n90.a) && this.b == c6001n90.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Decoded(people=" + this.a + ", healed=" + this.b + ")";
    }
}
