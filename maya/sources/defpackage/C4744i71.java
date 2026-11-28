package defpackage;

import android.content.ContentValues;

/* renamed from: i71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4744i71 extends CP2 {
    public static final ContentValues P = new ContentValues();
    public final C7651tl O;

    public C4744i71(C7651tl c7651tl) {
        super(c7651tl);
        this.O = c7651tl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4744i71)) {
            return false;
        }
        return this.O.equals(((C4744i71) obj).O);
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    public final String toString() {
        return this.O.toString().replaceFirst("MediaStoreOutputOptionsInternal", "MediaStoreOutputOptions");
    }
}
