package defpackage;

import android.os.SystemClock;
import java.util.List;

/* renamed from: oz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6458oz {
    public final int a;
    public final String b;
    public final String c;
    public volatile boolean f;
    public volatile long g;
    public volatile J70 d = new J70(SystemClock.elapsedRealtime());
    public volatile List e = H30.N;
    public final M92 h = AbstractC8066vP2.b(new C8707xz());

    public C6458oz(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }
}
