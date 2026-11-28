package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: jI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5035jI extends YZ2 {
    public final List b;

    public C5035jI(ArrayList arrayList) {
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5035jI) && TX2.b(this.b, ((C5035jI) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ambiguous(slugs="), this.b, ")");
    }
}
