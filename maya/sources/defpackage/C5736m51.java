package defpackage;

import java.util.List;

/* renamed from: m51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5736m51 extends X03 {
    public final List a;

    public C5736m51(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5736m51) && TX2.b(this.a, ((C5736m51) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Like(characteristics="), this.a, ")");
    }
}
