package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: if0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4878if0 extends AbstractC7074rR2 {
    public final List a;

    public C4878if0(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4878if0) && TX2.b(this.a, ((C4878if0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Many(friends="), this.a, ")");
    }
}
