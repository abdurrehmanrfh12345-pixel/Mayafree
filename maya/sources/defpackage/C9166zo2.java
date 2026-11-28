package defpackage;

import java.io.File;

/* renamed from: zo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9166zo2 extends AbstractC0061Ao2 {
    public final File a;

    public C9166zo2(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9166zo2) && TX2.b(this.a, ((C9166zo2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Verified(part=" + this.a + ")";
    }
}
