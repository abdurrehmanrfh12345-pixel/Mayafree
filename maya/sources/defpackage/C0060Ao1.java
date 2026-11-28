package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import java.util.Objects;

/* renamed from: Ao1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0060Ao1 {
    public final OutputConfiguration a;
    public String b;
    public long c = 1;

    public C0060Ao1(OutputConfiguration outputConfiguration) {
        this.a = outputConfiguration;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0060Ao1)) {
            return false;
        }
        C0060Ao1 c0060Ao1 = (C0060Ao1) obj;
        return Objects.equals(this.a, c0060Ao1.a) && this.c == c0060Ao1.c && Objects.equals(this.b, c0060Ao1.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() ^ 31;
        int i = (hashCode << 5) - hashCode;
        String str = this.b;
        int hashCode2 = (str == null ? 0 : str.hashCode()) ^ i;
        return Long.hashCode(this.c) ^ ((hashCode2 << 5) - hashCode2);
    }
}
