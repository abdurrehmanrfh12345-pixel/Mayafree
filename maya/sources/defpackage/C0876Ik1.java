package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Ik1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0876Ik1 implements InterfaceC1188Lk1 {
    public final List a;

    public C0876Ik1(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0876Ik1) && TX2.b(this.a, ((C0876Ik1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Lines(segments="), this.a, ")");
    }
}
