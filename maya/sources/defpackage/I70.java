package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class I70 {
    public static final I70 N;
    public static final I70 O;
    public static final /* synthetic */ I70[] P;
    public static final /* synthetic */ C2980b50 Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [I70, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [I70, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [I70, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [I70, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [I70, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [I70, java.lang.Enum] */
    static {
        ?? r0 = new Enum("STRAIGHT", 0);
        N = r0;
        ?? r1 = new Enum("LEFT", 1);
        ?? r2 = new Enum("RIGHT", 2);
        ?? r3 = new Enum("UP", 3);
        ?? r4 = new Enum("DOWN", 4);
        ?? r5 = new Enum("DONE", 5);
        O = r5;
        I70[] i70Arr = {r0, r1, r2, r3, r4, r5};
        P = i70Arr;
        Q = new C2980b50(i70Arr);
    }

    public static I70 valueOf(String str) {
        return (I70) Enum.valueOf(I70.class, str);
    }

    public static I70[] values() {
        return (I70[]) P.clone();
    }
}
