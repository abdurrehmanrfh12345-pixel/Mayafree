package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v0 Bh0, still in use, count: 1, list:
  (r6v0 Bh0) from 0x003c: SPUT (r6v0 Bh0) Bh0.Q Bh0
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:238)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: Bh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0135Bh0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF6("FLASH_LITE_38", "gemini-3.8-flash-lite-tts", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF24("FLASH_38", "gemini-3.8-flash-tts", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF38("FLASH_31", "gemini-3.1-flash-tts-preview", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF51("FLASH_25", "gemini-2.5-flash-preview-tts", false);

    public static final EnumC0135Bh0 Q;
    public final String N;
    public final boolean O;
    public final boolean P;

    static {
        Q = r6;
    }

    public EnumC0135Bh0(String str, String str2, boolean z) {
        boolean z2 = (r4 & 4) != 0;
        z = (r4 & 8) != 0 ? false : z;
        this.N = str2;
        this.O = z2;
        this.P = z;
    }

    public static EnumC0135Bh0 valueOf(String str) {
        return (EnumC0135Bh0) Enum.valueOf(EnumC0135Bh0.class, str);
    }

    public static EnumC0135Bh0[] values() {
        return (EnumC0135Bh0[]) R.clone();
    }
}
