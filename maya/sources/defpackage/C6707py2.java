package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: py2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6707py2 {
    public final String a;
    public final E72 b;
    public final E72 c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public C6707py2(String str, E72 e72, E72 e722, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        e722 = (i & 4) != 0 ? null : e722;
        str2 = (i & 8) != 0 ? "" : str2;
        str3 = (i & 16) != 0 ? "" : str3;
        z = (i & 32) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        z3 = (i & 128) != 0 ? false : z3;
        z4 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z4;
        this.a = str;
        this.b = e72;
        this.c = e722;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final void a() {
        this.b.g();
        E72 e72 = this.c;
        if (e72 != null) {
            e72.g();
        }
    }
}
