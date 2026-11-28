package defpackage;

import java.util.List;

/* renamed from: qD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6769qD2 {
    public final String a;
    public final List b;

    public C6769qD2(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6769qD2)) {
            return false;
        }
        C6769qD2 c6769qD2 = (C6769qD2) obj;
        return TX2.b(this.a, c6769qD2.a) && TX2.b(this.b, c6769qD2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WhiteboardState(title=" + this.a + ", elements=" + this.b + ")";
    }

    public /* synthetic */ C6769qD2() {
        this("", H30.N);
    }
}
