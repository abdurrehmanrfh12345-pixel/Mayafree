package defpackage;

import java.util.Set;

/* renamed from: tL2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7550tL2 extends AbstractC3046bL2 implements Set {
    public transient AbstractC6051nL2 O;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC4088fV2.h(this);
    }
}
