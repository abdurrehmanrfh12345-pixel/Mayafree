package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;

/* renamed from: Yo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2556Yo2 {
    public static volatile C8833yU e;
    public final C5182js2 a;
    public final C5182js2 b;
    public final EO1 c;
    public final C4431gs2 d;

    public C2556Yo2(C5182js2 c5182js2, C5182js2 c5182js22, EO1 eo1, C4431gs2 c4431gs2, TE2 te2) {
        this.a = c5182js2;
        this.b = c5182js22;
        this.c = eo1;
        this.d = c4431gs2;
        te2.getClass();
        te2.a.execute(new RunnableC3353ca(te2, 14));
    }

    public static C2556Yo2 a() {
        C8833yU c8833yU = e;
        if (c8833yU != null) {
            return (C2556Yo2) c8833yU.R.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, xU] */
    public static void b(Context context) {
        if (e == null) {
            synchronized (C2556Yo2.class) {
                try {
                    if (e == null) {
                        ?? obj = new Object();
                        context.getClass();
                        obj.a = context;
                        e = obj.b();
                    }
                } finally {
                }
            }
        }
    }

    public final C0556Fi1 c(Q30 q30) {
        Set singleton;
        byte[] bytes;
        if (q30 instanceof Q30) {
            ((C2932au) q30).getClass();
            singleton = Collections.unmodifiableSet(C2932au.d);
        } else {
            singleton = Collections.singleton(new C7230s40("proto"));
        }
        EnumC7763uC1 enumC7763uC1 = EnumC7763uC1.N;
        q30.getClass();
        C2932au c2932au = (C2932au) q30;
        String str = c2932au.a;
        String str2 = c2932au.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            bytes = AbstractC3830eU.k("1$", str, "\\", str2 != null ? str2 : "").getBytes(Charset.forName("UTF-8"));
        }
        return new C0556Fi1(singleton, new C2125Ul("cct", bytes, enumC7763uC1), this, 14);
    }
}
