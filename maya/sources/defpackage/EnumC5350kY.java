package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5350kY implements Executor {
    public static final EnumC5350kY N;
    public static final /* synthetic */ EnumC5350kY[] O;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, kY] */
    static {
        ?? r0 = new Enum("INSTANCE", 0);
        N = r0;
        O = new EnumC5350kY[]{r0};
    }

    public static EnumC5350kY valueOf(String str) {
        return (EnumC5350kY) Enum.valueOf(EnumC5350kY.class, str);
    }

    public static EnumC5350kY[] values() {
        return (EnumC5350kY[]) O.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
