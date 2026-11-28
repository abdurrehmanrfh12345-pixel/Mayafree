package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: hG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4529hG1 {
    public static final EnumC4529hG1 N;
    public static final EnumC4529hG1 O;
    public static final /* synthetic */ EnumC4529hG1[] P;

    /* JADX WARN: Type inference failed for: r0v0, types: [hG1, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [hG1, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NEXT", 0);
        N = r0;
        ?? r1 = new Enum("PREVIOUS", 1);
        O = r1;
        P = new EnumC4529hG1[]{r0, r1};
    }

    public static EnumC4529hG1 valueOf(String str) {
        return (EnumC4529hG1) Enum.valueOf(EnumC4529hG1.class, str);
    }

    public static EnumC4529hG1[] values() {
        return (EnumC4529hG1[]) P.clone();
    }
}
