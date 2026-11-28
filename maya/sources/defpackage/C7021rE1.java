package defpackage;

import java.util.List;

/* renamed from: rE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7021rE1 {
    public final float a;
    public final List b;

    public C7021rE1(float f, List list) {
        this.a = f;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7021rE1)) {
            return false;
        }
        C7021rE1 c7021rE1 = (C7021rE1) obj;
        return Float.compare(this.a, c7021rE1.a) == 0 && TX2.b(this.b, c7021rE1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Fit(fontSize=" + this.a + ", lines=" + this.b + ")";
    }
}
