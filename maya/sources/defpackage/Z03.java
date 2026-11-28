package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class Z03 {
    public final AbstractC6051nL2 a;

    public /* synthetic */ Z03(C9126ze2 c9126ze2) {
        this.a = (AbstractC6051nL2) c9126ze2.O;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Z03) {
            return AbstractC8312wO2.a(this.a, ((Z03) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
