package defpackage;

import java.util.Arrays;

/* renamed from: hY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4602hY2 {
    public final EnumC4351gY2 a;
    public final Integer b;

    public /* synthetic */ C4602hY2(C7700tx0 c7700tx0) {
        this.a = (EnumC4351gY2) c7700tx0.O;
        this.b = (Integer) c7700tx0.P;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4602hY2)) {
            return false;
        }
        C4602hY2 c4602hY2 = (C4602hY2) obj;
        return AbstractC8312wO2.a(this.a, c4602hY2.a) && AbstractC8312wO2.a(this.b, c4602hY2.b) && AbstractC8312wO2.a(null, null) && AbstractC8312wO2.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
