package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: fK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4042fK0 {
    public final List a;
    public final boolean b;

    public C4042fK0(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4042fK0)) {
            return false;
        }
        C4042fK0 c4042fK0 = (C4042fK0) obj;
        return TX2.b(this.a, c4042fK0.a) && this.b == c4042fK0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Sent(pids=" + this.a + ", scanOk=" + this.b + ")";
    }
}
