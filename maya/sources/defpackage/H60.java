package defpackage;

/* loaded from: classes.dex */
public abstract class H60 {
    public static final G60 a = new Object();
    public static final G60 b;

    /* JADX WARN: Type inference failed for: r0v0, types: [G60, java.lang.Object] */
    static {
        G60 g60 = null;
        try {
            g60 = (G60) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = g60;
    }
}
