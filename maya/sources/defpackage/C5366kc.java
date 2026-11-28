package defpackage;

import android.text.TextUtils;
import javax.net.ssl.SSLSocket;

/* renamed from: kc, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5366kc implements InterfaceC6092nW, InterfaceC7226s30 {
    public final String N;

    public /* synthetic */ C5366kc(String str) {
        this.N = str;
    }

    @Override // defpackage.InterfaceC6092nW
    public boolean a(SSLSocket sSLSocket) {
        return AbstractC2396Xa2.u(sSLSocket.getClass().getName(), this.N + '.', false);
    }

    @Override // defpackage.InterfaceC7226s30
    public Object b() {
        return this;
    }

    @Override // defpackage.InterfaceC6092nW
    public F62 c(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new C5616lc(cls2);
    }

    @Override // defpackage.InterfaceC7226s30
    public boolean d(CharSequence charSequence, int i, int i2, C2144Up2 c2144Up2) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.N)) {
            return true;
        }
        c2144Up2.c = (c2144Up2.c & 3) | 4;
        return false;
    }

    public C5366kc() {
        this.N = "com.google.android.gms.org.conscrypt";
    }
}
