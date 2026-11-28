package defpackage;

/* renamed from: Ls, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1217Ls {
    public static final C6534pH1 a = new C6534pH1("\\([^)]*Android[^)]*\\)");

    public static boolean a(String str) {
        return str != null && (AbstractC2396Xa2.u(str, "https://", true) || AbstractC2396Xa2.u(str, "http://", true));
    }
}
