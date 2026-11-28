package defpackage;

/* renamed from: va0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC8108va0 {
    public static final MA0 a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [MA0] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    static {
        ?? r0;
        try {
            Class.forName("java.nio.file.Files");
            r0 = new Object();
        } catch (ClassNotFoundException unused) {
            r0 = new Object();
        }
        a = r0;
        String str = C5173jq1.O;
        C3180bt0.l(System.getProperty("java.io.tmpdir"), false);
        new C6796qK1(C6796qK1.class.getClassLoader());
    }

    public abstract void a(C5173jq1 c5173jq1, C5173jq1 c5173jq12);

    public abstract void b(C5173jq1 c5173jq1);

    public abstract void c(C5173jq1 c5173jq1);

    public final boolean d(C5173jq1 c5173jq1) {
        return e(c5173jq1) != null;
    }

    public abstract M50 e(C5173jq1 c5173jq1);

    public abstract LA0 f(C5173jq1 c5173jq1);

    public abstract LA0 g(C5173jq1 c5173jq1);

    public abstract InterfaceC6994r72 h(C5173jq1 c5173jq1);
}
