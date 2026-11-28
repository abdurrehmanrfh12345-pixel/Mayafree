package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: na2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6111na2 {
    public static final ReentrantLock c = new ReentrantLock();
    public static C6111na2 d;
    public final ReentrantLock a = new ReentrantLock();
    public final SharedPreferences b;

    public C6111na2(Context context) {
        this.b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static C6111na2 a(Context context) {
        AbstractC8082vT2.k(context);
        ReentrantLock reentrantLock = c;
        reentrantLock.lock();
        try {
            if (d == null) {
                d = new C6111na2(context.getApplicationContext());
            }
            C6111na2 c6111na2 = d;
            reentrantLock.unlock();
            return c6111na2;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final String b(String str) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            return this.b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
