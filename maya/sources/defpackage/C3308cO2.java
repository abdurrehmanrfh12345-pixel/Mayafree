package defpackage;

import java.util.Arrays;

/* renamed from: cO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3308cO2 {
    public final BY2 a;
    public final Boolean b;
    public final Z03 c;
    public final AbstractC6051nL2 d;
    public final AbstractC6051nL2 e;

    public /* synthetic */ C3308cO2(C6484p5 c6484p5) {
        this.a = (BY2) c6484p5.b;
        this.b = (Boolean) c6484p5.c;
        this.c = (Z03) c6484p5.d;
        this.d = (AbstractC6051nL2) c6484p5.e;
        this.e = (AbstractC6051nL2) c6484p5.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3308cO2)) {
            return false;
        }
        C3308cO2 c3308cO2 = (C3308cO2) obj;
        return AbstractC8312wO2.a(this.a, c3308cO2.a) && AbstractC8312wO2.a(null, null) && AbstractC8312wO2.a(this.b, c3308cO2.b) && AbstractC8312wO2.a(null, null) && AbstractC8312wO2.a(this.c, c3308cO2.c) && AbstractC8312wO2.a(this.d, c3308cO2.d) && AbstractC8312wO2.a(this.e, c3308cO2.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null, this.b, null, this.c, this.d, this.e});
    }
}
