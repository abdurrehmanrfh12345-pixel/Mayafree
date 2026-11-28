package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;

/* renamed from: tl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7651tl {
    public final long a;
    public final long b;
    public final ContentResolver c;
    public final Uri d;
    public final ContentValues e;

    public C7651tl(long j, long j2, ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        this.a = j;
        this.b = j2;
        this.c = contentResolver;
        this.d = uri;
        this.e = contentValues;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7651tl)) {
            return false;
        }
        C7651tl c7651tl = (C7651tl) obj;
        return this.a == c7651tl.a && this.b == c7651tl.b && this.c.equals(c7651tl.c) && this.d.equals(c7651tl.d) && this.e.equals(c7651tl.e);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return ((((((i ^ ((int) ((j2 >>> 32) ^ j2))) * (-721379959)) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        return "MediaStoreOutputOptionsInternal{fileSizeLimit=" + this.a + ", durationLimitMillis=" + this.b + ", location=null, contentResolver=" + this.c + ", collectionUri=" + this.d + ", contentValues=" + this.e + "}";
    }
}
