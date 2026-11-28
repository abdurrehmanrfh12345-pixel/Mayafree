package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* renamed from: Co1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0268Co1 {
    public final OutputConfiguration a;
    public long b = 1;

    public C0268Co1(OutputConfiguration outputConfiguration) {
        this.a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0268Co1)) {
            return false;
        }
        C0268Co1 c0268Co1 = (C0268Co1) obj;
        return Objects.equals(this.a, c0268Co1.a) && this.b == c0268Co1.b;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() ^ 31;
        return Long.hashCode(this.b) ^ ((hashCode << 5) - hashCode);
    }
}
