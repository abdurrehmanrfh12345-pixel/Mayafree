package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: Lw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1233Lw {
    public static final long i;
    public static final long j;
    public final int a;
    public final Executor b;
    public final C6446ow c;
    public final C8893yj d;
    public final boolean e;
    public long f = i;
    public final ArrayList g = new ArrayList();
    public final C1026Jw h = new C1026Jw(this);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        i = timeUnit.toNanos(1L);
        j = timeUnit.toNanos(5L);
    }

    public C1233Lw(int i2, Executor executor, C6446ow c6446ow, boolean z, C8893yj c8893yj) {
        this.a = i2;
        this.b = executor;
        this.c = c6446ow;
        this.e = z;
        this.d = c8893yj;
    }
}
