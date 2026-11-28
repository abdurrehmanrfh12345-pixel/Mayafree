package defpackage;

/* loaded from: classes.dex */
public abstract class AP0 {
    public static final C9064zP0 a;
    public static final C9064zP0 b;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, zP0] */
    static {
        C9064zP0 c9064zP0 = null;
        try {
            c9064zP0 = (C9064zP0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = c9064zP0;
        b = new Object();
    }
}
