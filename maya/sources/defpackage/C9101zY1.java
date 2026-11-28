package defpackage;

import android.content.Context;
import java.util.UUID;

/* renamed from: zY1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9101zY1 {
    public static final VL b;
    public final Context a;

    static {
        C8861yb a = VL.a(C9101zY1.class);
        a.a(new SW(1, 0, C0732Ha1.class));
        a.a(new SW(1, 0, Context.class));
        a.Q = new C2366Wt0(21);
        b = a.b();
    }

    public C9101zY1(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
