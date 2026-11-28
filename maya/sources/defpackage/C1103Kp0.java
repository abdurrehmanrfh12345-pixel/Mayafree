package defpackage;

import org.json.JSONObject;

/* renamed from: Kp0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1103Kp0 {
    public final int a;
    public final byte[] b;

    public C1103Kp0(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public final String a() {
        return new String(this.b, GC.a);
    }

    public final JSONObject b() {
        Object rk1;
        try {
            rk1 = new JSONObject(a());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return (JSONObject) rk1;
    }
}
