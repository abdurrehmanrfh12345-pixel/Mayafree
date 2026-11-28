package defpackage;

import java.io.File;

/* renamed from: au2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2935au2 implements InterfaceC3186bu2 {
    public final File a;

    public C2935au2(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2935au2) && TX2.b(this.a, ((C2935au2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(file=" + this.a + ")";
    }
}
