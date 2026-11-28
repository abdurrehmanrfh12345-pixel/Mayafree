package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ws, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC2361Ws {
    public static final EnumC2361Ws N;
    public static final EnumC2361Ws O;
    public static final /* synthetic */ EnumC2361Ws[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Ws] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Ws] */
    static {
        ?? r0 = new Enum("ACTIVE", 0);
        N = r0;
        ?? r1 = new Enum("INACTIVE", 1);
        O = r1;
        P = new EnumC2361Ws[]{r0, r1};
    }

    public static EnumC2361Ws valueOf(String str) {
        return (EnumC2361Ws) Enum.valueOf(EnumC2361Ws.class, str);
    }

    public static EnumC2361Ws[] values() {
        return (EnumC2361Ws[]) P.clone();
    }
}
