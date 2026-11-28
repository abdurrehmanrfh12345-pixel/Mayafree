package defpackage;

import android.graphics.Matrix;

/* renamed from: ll, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5652ll implements InterfaceC3434cu0 {
    public final C8380wf2 a;
    public final long b;
    public final int c;
    public final Matrix d;

    public C5652ll(C8380wf2 c8380wf2, long j, int i, Matrix matrix) {
        if (c8380wf2 == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.a = c8380wf2;
        this.b = j;
        this.c = i;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.d = matrix;
    }

    @Override // defpackage.InterfaceC3434cu0
    public final int a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC3434cu0
    public final void c(C3234c60 c3234c60) {
        c3234c60.d(this.c);
    }

    @Override // defpackage.InterfaceC3434cu0
    public final C8380wf2 d() {
        return this.a;
    }

    @Override // defpackage.InterfaceC3434cu0
    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5652ll)) {
            return false;
        }
        C5652ll c5652ll = (C5652ll) obj;
        return this.a.equals(c5652ll.a) && this.b == c5652ll.b && this.c == c5652ll.c && this.d.equals(c5652ll.d);
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((((hashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.a + ", timestamp=" + this.b + ", rotationDegrees=" + this.c + ", sensorToBufferTransformMatrix=" + this.d + "}";
    }
}
