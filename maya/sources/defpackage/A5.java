package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class A5 implements C5 {
    public final List a;
    public final String b;

    public A5(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A5)) {
            return false;
        }
        A5 a5 = (A5) obj;
        return TX2.b(this.a, a5.a) && TX2.b(this.b, a5.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Replanned(steps=" + this.a + ", note=" + this.b + ")";
    }
}
