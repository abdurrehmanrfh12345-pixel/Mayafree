package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class KW extends AbstractC6293oJ2 {
    public final List b;

    public KW(List list) {
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KW) && TX2.b(this.b, ((KW) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC5894mj.o(new StringBuilder("Ok(chosen="), this.b, ")");
    }
}
