package defpackage;

import java.util.Set;

/* renamed from: vi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8140vi0 {
    public static final Set e = AbstractC7835uU1.h("find_tool", "run_tool", "get_current_time", "go_to_sleep");
    public int a;
    public long b;
    public boolean c;
    public Boolean d;

    public final synchronized C8390wi0 a(long j, boolean z, boolean z2) {
        long j2 = this.b;
        boolean b = TX2.b(this.d, Boolean.TRUE);
        this.b = 0L;
        this.c = false;
        this.d = null;
        if (j2 == 0) {
            return null;
        }
        if ((!z || z2) && !b) {
            return null;
        }
        return new C8390wi0(BU2.m(j - j2, 0L, 900000L), b);
    }

    public final synchronized void b(long j) {
        try {
            if (this.b == 0) {
                this.b = BU2.f(j, 1L);
                this.a++;
                this.c = false;
                this.d = null;
            } else if (!this.c) {
                this.b = BU2.f(j, 1L);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(int i, String str, boolean z, boolean z2) {
        if (this.b != 0 && i == this.a) {
            this.c = true;
            if (e.contains(str)) {
                return;
            }
            this.d = Boolean.valueOf(z && !z2);
        }
    }
}
