package defpackage;

/* renamed from: xC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8511xC extends C8761yC {
    public final Throwable a;

    public C8511xC(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8511xC) {
            if (TX2.b(this.a, ((C8511xC) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // defpackage.C8761yC
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
