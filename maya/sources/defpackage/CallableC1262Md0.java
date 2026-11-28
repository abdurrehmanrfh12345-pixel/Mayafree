package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* renamed from: Md0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC1262Md0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ C6484p5 d;
    public final /* synthetic */ int e;

    public /* synthetic */ CallableC1262Md0(String str, Context context, C6484p5 c6484p5, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = context;
        this.d = c6484p5;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return AbstractC1470Od0.a(this.b, this.c, this.d, this.e);
            default:
                try {
                    return AbstractC1470Od0.a(this.b, this.c, this.d, this.e);
                } catch (Throwable unused) {
                    return new C1366Nd0(-3);
                }
        }
    }
}
