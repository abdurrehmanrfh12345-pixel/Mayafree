package defpackage;

/* renamed from: a, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC2705a {
    public static final byte[] a;

    static {
        C2677Zt c2677Zt = new C2677Zt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".getBytes(GC.a));
        c2677Zt.P = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
        a = c2677Zt.N;
        new C2677Zt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".getBytes(GC.a)).P = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";
    }
}
