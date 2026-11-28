package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: v32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7978v32 extends AbstractC8478x32 {
    public final C3857ea2 a;
    public final A42 b;
    public final List c;
    public final boolean d;

    public C7978v32(C3857ea2 c3857ea2, A42 a42, ArrayList arrayList, boolean z) {
        this.a = c3857ea2;
        this.b = a42;
        this.c = arrayList;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7978v32)) {
            return false;
        }
        C7978v32 c7978v32 = (C7978v32) obj;
        return TX2.b(this.a, c7978v32.a) && TX2.b(this.b, c7978v32.b) && TX2.b(this.c, c7978v32.c) && this.d == c7978v32.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC8232w42.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Played(step=" + this.a + ", before=" + this.b + ", seats=" + this.c + ", forHim=" + this.d + ")";
    }
}
